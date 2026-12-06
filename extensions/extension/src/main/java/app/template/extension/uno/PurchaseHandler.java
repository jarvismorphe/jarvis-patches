package app.template.extension.uno;

import android.os.Bundle;

import java.lang.reflect.Method;

public final class PurchaseHandler {
    private static final String CALLBACK_METHOD = "onPaymentSuccess";

    private PurchaseHandler() {
    }

    public static void completePurchase(Object params, Object callback) {
        Bundle data = new Bundle();
        long goodsId = callLong(params, "getGoodsId");
        data.putLong("goods_id", goodsId);
        putString(data, "channel_product_id", callString(params, "getGameProductId"));
        putString(data, "game_ext_info", callString(params, "getExtInfo"));
        addSyntheticOrderFields(data, goodsId);
        notifySuccess(callback, data);
    }

    public static void completeRestore(Object callback) {
        Bundle data = new Bundle();
        addSyntheticOrderFields(data, 0L);
        notifySuccess(callback, data);
    }

    private static void addSyntheticOrderFields(Bundle data, long goodsId) {
        data.putString("sdk_order_id", "morphe-" + goodsId + "-" + System.currentTimeMillis());
        data.putString("price", "0");
        data.putString("store_price", "0");
        data.putString("price_currency_code", "USD");
    }

    private static void putString(Bundle data, String key, String value) {
        if (value != null) {
            data.putString(key, value);
        }
    }

    private static long callLong(Object target, String methodName) {
        Object value = call(target, methodName);
        return value instanceof Number ? ((Number) value).longValue() : 0L;
    }

    private static String callString(Object target, String methodName) {
        Object value = call(target, methodName);
        return value instanceof String ? (String) value : null;
    }

    private static Object call(Object target, String methodName) {
        if (target == null) {
            return null;
        }
        try {
            Method method = target.getClass().getMethod(methodName);
            return method.invoke(target);
        } catch (ReflectiveOperationException exception) {
            throw new IllegalStateException("Unable to read UNO purchase parameters", exception);
        }
    }

    private static void notifySuccess(Object callback, Bundle data) {
        if (callback == null) {
            throw new IllegalArgumentException("UNO payment callback is null");
        }
        try {
            Method method = callback.getClass().getMethod(CALLBACK_METHOD, Bundle.class);
            method.invoke(callback, data);
        } catch (ReflectiveOperationException exception) {
            throw new IllegalStateException("Unable to complete UNO purchase", exception);
        }
    }
}
