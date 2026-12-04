package app.template.extension.bikeindoor;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class PremiumHandler {
    private static final long PURCHASE_TIME_MILLIS = 1704067200000L;
    private static final String PURCHASE_TIME = "2024-01-01T00:00:00Z";
    private static final long EXPIRATION_TIME_MILLIS = 2145916800000L;
    private static final String EXPIRATION_TIME = "2038-01-01T00:00:00Z";

    private static final String[] ENTITLEMENT_IDS = {
            "weflow_team",
            "seja_fit",
            "seja_pro",
            "seja_fit_anual",
            "seja_fit_mensal",
            "seja_fit_trimestral",
            "seja_pro_anual",
            "seja_pro_mensal",
            "seja_pro_trimestral"
    };

    private static final String[] PRODUCT_IDS = {
            "seja_fit_anual",
            "seja_fit_mensal",
            "seja_fit_trimestral",
            "seja_pro_anual",
            "seja_pro_mensal",
            "seja_pro_trimestral"
    };

    private PremiumHandler() {
    }

    public static Map<String, Object> forcePremium(Map<String, Object> customerInfo) {
        Map<String, Object> all = new LinkedHashMap<>();
        Map<String, Object> active = new LinkedHashMap<>();
        String verification = "VERIFIED";

        Object rawEntitlements = customerInfo.get("entitlements");
        if (rawEntitlements instanceof Map) {
            Map<?, ?> entitlements = (Map<?, ?>) rawEntitlements;
            copyStringMap(entitlements.get("all"), all);
            copyStringMap(entitlements.get("active"), active);

            Object rawVerification = entitlements.get("verification");
            if (rawVerification instanceof String) {
                verification = (String) rawVerification;
            }
        }

        for (String entitlementId : ENTITLEMENT_IDS) {
            if (!all.containsKey(entitlementId)) {
                all.put(entitlementId, createEntitlement(entitlementId));
            }
            if (!active.containsKey(entitlementId)) {
                active.put(entitlementId, all.get(entitlementId));
            }
        }

        Map<String, Object> entitlements = new LinkedHashMap<>();
        entitlements.put("all", all);
        entitlements.put("active", active);
        entitlements.put("verification", verification);
        customerInfo.put("entitlements", entitlements);

        List<String> products = new ArrayList<>();
        for (String productId : PRODUCT_IDS) {
            products.add(productId);
        }
        customerInfo.put("activeSubscriptions", products);
        customerInfo.put("allPurchasedProductIds", new ArrayList<>(products));

        return customerInfo;
    }

    private static void copyStringMap(Object source, Map<String, Object> destination) {
        if (!(source instanceof Map)) {
            return;
        }

        for (Map.Entry<?, ?> entry : ((Map<?, ?>) source).entrySet()) {
            if (entry.getKey() instanceof String) {
                destination.put((String) entry.getKey(), entry.getValue());
            }
        }
    }

    private static Map<String, Object> createEntitlement(String entitlementId) {
        Map<String, Object> entitlement = new LinkedHashMap<>();
        entitlement.put("identifier", entitlementId);
        entitlement.put("isActive", true);
        entitlement.put("willRenew", false);
        entitlement.put("periodType", "NORMAL");
        entitlement.put("latestPurchaseDateMillis", PURCHASE_TIME_MILLIS);
        entitlement.put("latestPurchaseDate", PURCHASE_TIME);
        entitlement.put("originalPurchaseDateMillis", PURCHASE_TIME_MILLIS);
        entitlement.put("originalPurchaseDate", PURCHASE_TIME);
        entitlement.put("expirationDateMillis", EXPIRATION_TIME_MILLIS);
        entitlement.put("expirationDate", EXPIRATION_TIME);
        entitlement.put("store", "PLAY_STORE");
        entitlement.put("productIdentifier", productFor(entitlementId));
        entitlement.put("productPlanIdentifier", null);
        entitlement.put("isSandbox", false);
        entitlement.put("unsubscribeDetectedAt", null);
        entitlement.put("unsubscribeDetectedAtMillis", null);
        entitlement.put("billingIssueDetectedAt", null);
        entitlement.put("billingIssueDetectedAtMillis", null);
        entitlement.put("ownershipType", "PURCHASED");
        entitlement.put("verification", "VERIFIED");
        return entitlement;
    }

    private static String productFor(String entitlementId) {
        if (entitlementId.contains("fit")) {
            return "seja_fit_anual";
        }
        return "seja_pro_anual";
    }
}
