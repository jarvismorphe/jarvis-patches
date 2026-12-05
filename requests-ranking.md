# Community request ranking

Every open request mirrored from
[morphe-patches.software](https://morphe-patches.software/requests), highest votes
first. `.github/workflows/requests-sync.yml` regenerates this file on every board update,
and `.github/workflows/ai-patch-queue.yml` starts the AI patch agent for the
highest-voted request that has not run yet. A request is marked `ran` as soon as a run is
approved for it, so an app runs once even when it loses votes afterwards: the queue skips
it and moves down the list, and it starts nothing while an agent run is active.

<!-- AI_PATCH_RANKING_START -->
| # | App | Package | Votes | Issue | AI patch |
|---|---|---|---|---|---|
| 1 | Spotify | `com.spotify.music` | 612 | #566 | — |
| 2 | AdGuard VPN — private proxy | `com.adguard.vpn` | 398 | #646 | — |
| 3 | Obsidian | `md.obsidian` | 267 | #183 | — |
| 4 | 8 Ball Pool | `com.miniclip.eightballpool` | 262 | #482 | — |
| 5 | Balatro | `com.playstack.balatro.android` | 243 | #570 | ran |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 231 | #563 | ran |
| 7 | DeepL Translate | `com.deepl.mobiletranslator` | 226 | #387 | — |
| 8 | FL Studio Mobile | `com.imageline.FLM` | 223 | #568 | — |
| 9 | Geometry Dash | `com.robtopx.geometryjump` | 206 | #551 | ran |
| 10 | Instagram Lite | `com.instagram.lite` | 194 | #436 | — |
| 11 | MediaFire | `com.mediafire.android` | 184 | #389 | — |
| 12 | Steam | `com.valvesoftware.android.steam.community` | 183 | #283 | — |
| 13 | Glassify: Widgets & Themes | `com.mahmoudzadah.glassifywidgets` | 172 | #600 | ran |
| 14 | Google Drive | `com.google.android.apps.docs` | 170 | #273 | — |
| 15 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 166 | #487 | — |
| 16 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 159 | #525 | ran |
| 17 | Signal Private Messenger | `org.thoughtcrime.securesms` | 159 | #379 | — |
| 18 | TP-Link Tapo | `com.tplink.iot` | 158 | #620 | ran |
| 19 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 156 | #274 | — |
| 20 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 155 | #262 | — |
| 21 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 152 | #413 | — |
| 22 | Google Translate | `com.google.android.apps.translate` | 146 | #337 | — |
| 23 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 143 | #427 | — |
| 24 | Temp Mail - Temporary Email | `com.tempmail` | 140 | #352 | — |
| 25 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 138 | #560 | — |
| 26 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 138 | #440 | ran |
| 27 | Truecaller | `com.truecaller` | 138 | #369 | — |
| 28 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 132 | #490 | — |
| 29 | BitLife - Life Simulator | `com.candywriter.bitlife` | 129 | #512 | — |
| 30 | WhatsApp | `com.whatsapp` | 129 | #500 | — |
| 31 | Google Lens | `com.google.ar.lens` | 128 | #248 | — |
| 32 | Blinkit: Groceries & more | `com.grofers.customerapp` | 126 | #630 | — |
| 33 | Grindr - Gay Dating & Chat | `com.grindrapp.android` | 124 | #588 | — |
| 34 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 119 | #355 | — |
| 35 | Snapseed | `com.niksoftware.snapseed` | 118 | #299 | — |
| 36 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 115 | #631 | — |
| 37 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 112 | #574 | — |
| 38 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 106 | #402 | — |
| 39 | Files by Google | `com.google.android.apps.nbu.files` | 103 | #360 | — |
| 40 | AdGuard Mail & Temp Mail | `com.adguard.email` | 102 | #613 | — |
| 41 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 101 | #439 | — |
| 42 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 97 | #519 | — |
| 43 | YouTube Studio | `com.google.android.apps.youtube.creator` | 97 | #391 | — |
| 44 | Dead Cells | `com.playdigious.deadcells.mobile` | 94 | #435 | — |
| 45 | Character AI: Chat, Talk, Text | `ai.character.app` | 93 | #507 | — |
| 46 | Snapchat | `com.snapchat.android` | 93 | #128 | — |
| 47 | Notion: AI Workspace | `notion.id` | 92 | #290 | — |
| 48 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 90 | #397 | — |
| 49 | Google Assistant | `com.google.android.apps.googleassistant` | 86 | #233 | — |
| 50 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 85 | #241 | — |
| 51 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 85 | #626 | — |
| 52 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 84 | #189 | ran |
| 53 | Readest: EPUB & PDF Reader | `com.bilingify.readest` | 80 | #412 | ran |
| 54 | Wallpaper Engine | `io.wallpaperengine.weclient` | 79 | #185 | ran |
| 55 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 79 | #479 | ran |
| 56 | TuneIn Radio: Music & Sports | `tunein.player` | 78 | #455 | — |
| 57 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 78 | #491 | ran |
| 58 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 59 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 76 | #576 | — |
| 60 | Google Keep - Notes and lists | `com.google.android.keep` | 76 | #272 | — |
| 61 | Udemy - Online Courses | `com.udemy.android` | 76 | #168 | — |
| 62 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 76 | #495 | ran |
| 63 | Zomato: Food Delivery & Dining | `com.application.zomato` | 74 | #628 | — |
| 64 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 65 | Aloha Browser - Private VPN | `com.aloha.browser` | 70 | #619 | — |
| 66 | Brawl Stars | `com.supercell.brawlstars` | 70 | #425 | — |
| 67 | Google Docs | `com.google.android.apps.docs.editors.docs` | 70 | #252 | — |
| 68 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 70 | #587 | — |
| 69 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 70 | #577 | — |
| 70 | Wallpapers | `com.google.android.apps.wallpaper` | 68 | #416 | — |
| 71 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 68 | #597 | — |
| 72 | Ludo King® | `com.ludo.king` | 66 | #377 | — |
| 73 | Photoroom: AI Photo & Video | `com.photoroom.app` | 66 | #539 | — |
| 74 | Uber: Rides, eats, hotels | `com.ubercab` | 66 | #346 | — |
| 75 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 65 | #608 | — |
| 76 | Google Meet | `com.google.android.apps.tachyon` | 63 | #596 | — |
| 77 | Getcontact | `app.source.getcontact` | 60 | #634 | — |
| 78 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 59 | #481 | — |
| 79 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 59 | #314 | — |
| 80 | Netflix | `com.netflix.mediaclient` | 58 | #396 | — |
| 81 | addy.io | `host.stjin.anonaddy` | 57 | #323 | — |
| 82 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 57 | #538 | — |
| 83 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 57 | #599 | — |
| 84 | Shopee MY: No Shipping Fee | `com.shopee.my` | 57 | #611 | — |
| 85 | TDM: Files Download Manager | `com.tdm.manager` | 57 | #582 | — |
| 86 | Stumble Guys | `com.kitkagames.fallbuddies` | 56 | #367 | — |
| 87 | Automatic Tag Editor | `com.fillobotto.mp3tagger` | 55 | #372 | — |
| 88 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 89 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 54 | #593 | — |
| 90 | Google Earth | `com.google.earth` | 54 | #245 | — |
| 91 | Xiaomi Home | `com.xiaomi.smarthome` | 54 | #380 | — |
| 92 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 54 | #629 | — |
| 93 | Gallery | `com.google.android.apps.photosgo` | 53 | #235 | — |
| 94 | Mobolist: Phone Prices & Specs | `com.mobolist` | 53 | #586 | — |
| 95 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 53 | #514 | — |
| 96 | Coursera: Grow your career | `org.coursera.android` | 52 | #176 | — |
| 97 | Kagi | `com.kagi.search` | 51 | #322 | — |
| 98 | BALL x PIT | `com.devolverdigital.ballxpit` | 50 | #522 | — |
| 99 | Google Home | `com.google.android.apps.chromecast.app` | 50 | #286 | — |
| 100 | Canva | `com.canva.editor` | 49 | #471 | — |
| 101 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 49 | #433 | — |
| 102 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 49 | #591 | — |
| 103 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 48 | #524 | — |
| 104 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 48 | #210 | — |
| 105 | Oxford Dictionary & Thesaurus | `com.mobisystems.msdict.embedded.wireless.oxford.dictionaryofenglish` | 48 | #502 | — |
| 106 | Google Tasks | `com.google.android.apps.tasks` | 47 | #243 | — |
| 107 | Vinted: Shop & sell pre-loved | `fr.vinted` | 47 | #426 | ran |
| 108 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 46 | #506 | — |
| 109 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 46 | #285 | — |
| 110 | Steam Link | `com.valvesoftware.steamlink` | 46 | #284 | — |
| 111 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 112 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 46 | #635 | — |
| 113 | Anker soundcore | `com.oceanwing.soundcore` | 45 | #430 | — |
| 114 | KMPlayer - All Video Player | `com.kmplayer` | 44 | #615 | — |
| 115 | Qobuz: Music & Editorial | `com.qobuz.music` | 44 | #419 | — |
| 116 | Google Cloud | `com.google.android.apps.cloudconsole` | 43 | #232 | — |
| 117 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 43 | #567 | — |
| 118 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 42 | #386 | — |
| 119 | Evo Pop | `com.zeptolab.evopop` | 42 | #110 | — |
| 120 | Amazon Kindle: Reading App | `com.amazon.kindle` | 41 | #220 | — |
| 121 | Blitzer.de PRO | `de.blitzer.plus` | 41 | #465 | — |
| 122 | Calculator | `com.google.android.calculator` | 41 | #234 | — |
| 123 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 41 | #513 | — |
| 124 | Google’s Find Hub | `com.google.android.apps.adm` | 40 | #251 | — |
| 125 | Instant Mail - disposable mail | `com.temporary.email.pro` | 40 | #643 | — |
| 126 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 39 | #499 | — |
| 127 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 39 | #353 | — |
| 128 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 39 | #624 | — |
| 129 | rednote | `com.xingin.xhs` | 39 | #378 | — |
| 130 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 39 | #155 | — |
| 131 | 魔法使いの夜 | `com.aniplex.mahoyo` | 39 | #293 | — |
| 132 | Grow Empire: Rome | `com.empire.grow.rome` | 38 | #143 | — |
| 133 | The Catapult | `com.byv.TheCatapult` | 38 | #141 | — |
| 134 | Clock | `com.google.android.deskclock` | 37 | #362 | — |
| 135 | HoYoLAB | `com.mihoyo.hoyolab` | 37 | #316 | — |
| 136 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 37 | #384 | — |
| 137 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 138 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 36 | #589 | — |
| 139 | Felicity Music Player (Trial) | `app.simple.felicity` | 36 | #627 | — |
| 140 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 36 | #250 | — |
| 141 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 36 | #342 | — |
| 142 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 35 | #648 | — |
| 143 | Friday Night Funkin' | `me.funkin.fnf` | 35 | #559 | — |
| 144 | Google Classroom | `com.google.android.apps.classroom` | 35 | #249 | — |
| 145 | Readle: Learn Languages Daily | `com.langster.languages` | 35 | #480 | — |
| 146 | Tap To Translate Screen | `com.tap_to_translate.snap_translate` | 35 | #365 | — |
| 147 | Brain Out®: Can you pass it? | `com.mind.quiz.brain.out` | 34 | #547 | — |
| 148 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 34 | #404 | — |
| 149 | Crunchyroll | `com.crunchyroll.crunchyroid` | 34 | #253 | — |
| 150 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 34 | #622 | — |
| 151 | Indeed Job Search | `com.indeed.android.jobsearch` | 34 | #206 | — |
| 152 | Last.fm | `fm.last.android` | 34 | #308 | — |
| 153 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 34 | #555 | — |
| 154 | Locus Map Outdoor Navigation | `menion.android.locus` | 33 | #446 | — |
| 155 | stats.fm for Spotify | `dev.netlob.spotistats` | 33 | #167 | — |
| 156 | Aurora Store (gitlab version) | `com.aurora.store` | 32 | #68 | — |
| 157 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 32 | #443 | — |
| 158 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 32 | #557 | — |
| 159 | METROV Launcher | `com.tuzkituan.metrov` | 32 | #473 | — |
| 160 | MovieBox TV | `com.community.mbox.tv` | 32 | #22 | — |
| 161 | Slice & Dice | `com.com.tann.dice` | 32 | #503 | — |
| 162 | VSCO | `com.vsco.cam` | 32 | #29 | — |
| 163 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 164 | zFont 3 - Emoji & Font Changer | `com.htetznaing.zfont2` | 32 | #341 | — |
| 165 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 31 | #529 | — |
| 166 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 167 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 168 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 31 | #175 | — |
| 169 | HelloTalk - Learn Languages | `com.hellotalk` | 31 | #409 | — |
| 170 | MAPS.ME: Offline maps GPS Nav | `com.mapswithme.maps.pro` | 31 | #349 | — |
| 171 | Poweramp | `com.maxmpz.audioplayer` | 31 | #28 | — |
| 172 | RaiPlay | `it.rainet` | 31 | #459 | — |
| 173 | Redact: Delete Tweets & Posts | `dev.redact.app` | 31 | #431 | — |
| 174 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 31 | #301 | — |
| 175 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 176 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 30 | #406 | — |
| 177 | Meta AI | `com.facebook.stella` | 30 | #109 | — |
| 178 | Aloha Browser (Beta) | `com.alohamobile.browser` | 29 | #453 | — |
| 179 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 29 | #331 | — |
| 180 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 29 | #492 | — |
| 181 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 29 | #350 | — |
| 182 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 29 | #149 | — |
| 183 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 29 | #370 | — |
| 184 | Any.do - To do list & Calendar | `com.anydo` | 28 | #585 | — |
| 185 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 28 | #418 | — |
| 186 | Zalo | `com.zing.zalo` | 28 | #116 | — |
| 187 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 28 | #34 | — |
| 188 | Airbrush: Face & Photo Editor | `com.magicv.airbrush` | 27 | #537 | — |
| 189 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 190 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 27 | #489 | — |
| 191 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 192 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 27 | #644 | — |
| 193 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 27 | #510 | — |
| 194 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 27 | #238 | — |
| 195 | ChatGPT | `com.openai.chatgpt` | 26 | #428 | — |
| 196 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 26 | #520 | — |
| 197 | Google Chat | `com.google.android.apps.dynamite` | 26 | #239 | — |
| 198 | MemeOS Enhancer: for HyperOS | `en.hyperosdownloader` | 26 | #604 | — |
| 199 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 26 | #146 | — |
| 200 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 26 | #302 | — |
| 201 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 26 | #632 | — |
| 202 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 26 | #221 | — |
| 203 | Simply Piano: Learn Piano Fast | `com.joytunes.simplypiano` | 26 | #173 | — |
| 204 | StoryGraph | `com.thestorygraph.thestorygraph` | 26 | #159 | — |
| 205 | Bingers: TV & Movie Tracker | `app.bingers` | 25 | #636 | — |
| 206 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 25 | #464 | — |
| 207 | Forum, a Facebook app | `com.facebook.ember` | 25 | #317 | — |
| 208 | Health Connect | `com.google.android.apps.healthdata` | 25 | #246 | — |
| 209 | Loklok：HD Movie&TV | `com.risa.umbra` | 25 | #486 | — |
| 210 | Nintendo Switch App | `com.nintendo.znca` | 25 | #184 | — |
| 211 | Shopee Indonesia | `com.shopee.id` | 25 | #505 | — |
| 212 | Vidio: Sports, Movies, Series | `com.vidio.android` | 25 | #527 | — |
| 213 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 24 | #469 | — |
| 214 | Apple Music | `com.apple.android.music` | 24 | #135 | — |
| 215 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 216 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 24 | #496 | — |
| 217 | Google Go | `com.google.android.apps.searchlite` | 24 | #236 | — |
| 218 | Google Slides | `com.google.android.apps.docs.editors.slides` | 24 | #244 | — |
| 219 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 24 | #147 | — |
| 220 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 24 | #254 | — |
| 221 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 24 | #515 | — |
| 222 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 24 | #122 | — |
| 223 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 24 | #174 | ran |
| 224 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 24 | #516 | — |
| 225 | V380 Pro | `com.macrovideo.v380pro` | 24 | #488 | — |
| 226 | Vice 6 Companion | `com.vice6.companion` | 24 | #298 | — |
| 227 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 23 | #401 | — |
| 228 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 23 | #606 | — |
| 229 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 23 | #501 | — |
| 230 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 231 | JioHotstar | `in.startv.hotstar` | 23 | #291 | — |
| 232 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 23 | #590 | — |
| 233 | OldRoll - Vintage Film Camera | `com.accordion.analogcam` | 23 | #602 | — |
| 234 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 23 | #307 | — |
| 235 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 23 | #92 | — |
| 236 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 23 | #229 | — |
| 237 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 22 | #511 | — |
| 238 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 239 | Starbucks | `com.starbucks.mobilecard` | 22 | #616 | — |
| 240 | Fable: Track & Discuss Books | `co.fable.fable` | 21 | #203 | — |
| 241 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 21 | #383 | — |
| 242 | Mango Languages Learning | `com.mango.android` | 21 | #410 | — |
| 243 | Plato: Fun Multiplayer Games | `com.plato.android` | 21 | #530 | — |
| 244 | Samsung Members | `com.samsung.android.voc` | 21 | #228 | — |
| 245 | Shopee: Mua Sắm Online | `com.shopee.vn` | 21 | #303 | — |
| 246 | Zero Cleaner: clear cache | `com.redsoft.zerocleaner` | 21 | #452 | — |
| 247 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 20 | #485 | — |
| 248 | eFHUB™ 27 | `com.nova.peshub22` | 20 | #543 | — |
| 249 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 20 | #470 | — |
| 250 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 20 | #414 | — |
| 251 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 20 | #309 | — |
| 252 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 20 | #526 | — |
| 253 | Radio Garden | `com.jonathanpuckey.radiogarden` | 20 | #160 | — |
| 254 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 20 | #225 | — |
| 255 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 256 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 257 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 19 | #260 | — |
| 258 | Google Family Link | `com.google.android.apps.kids.familylink` | 19 | #247 | — |
| 259 | Link to Windows | `com.microsoft.appmanager` | 19 | #125 | — |
| 260 | Microsoft Translator | `com.microsoft.translator` | 19 | #188 | — |
| 261 | mymind | `com.mymind.access` | 19 | #304 | — |
| 262 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 263 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 19 | #345 | — |
| 264 | UNiDAYS: Student Coupons | `com.myunidays` | 19 | #637 | — |
| 265 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 19 | #451 | — |
| 266 | Widget Pro | `com.ayman.widget` | 19 | #598 | — |
| 267 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 268 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 18 | #330 | — |
| 269 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 18 | #546 | — |
| 270 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 18 | #237 | — |
| 271 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 272 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 18 | #509 | — |
| 273 | Microsoft Authenticator | `com.azure.authenticator` | 18 | #133 | — |
| 274 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 275 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 276 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 18 | #398 | — |
| 277 | Preply: Language lessons | `com.preply` | 18 | #212 | — |
| 278 | Carrion | `com.devolverdigital.carrion` | 17 | #497 | — |
| 279 | Chord ai - learn any song | `com.chordai` | 17 | #456 | — |
| 280 | Cookie Clicker | `org.dashnet.cookieclicker` | 17 | #572 | — |
| 281 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 17 | #450 | — |
| 282 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 17 | #434 | — |
| 283 | Forest: Stay Focused | `cc.forestapp` | 17 | #295 | — |
| 284 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 17 | #224 | — |
| 285 | HiNative - Language Learning | `com.lang8.hinative` | 17 | #204 | — |
| 286 | Homescapes | `com.playrix.homescapes` | 17 | #343 | — |
| 287 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 288 | italki: learn any language | `com.italki.app` | 17 | #270 | — |
| 289 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 17 | #447 | — |
| 290 | Remote Gamepad | `com.remotegamepad` | 17 | #594 | — |
| 291 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 292 | Falou - Fast language learning | `com.moymer.falou` | 16 | #80 | — |
| 293 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 16 | #332 | — |
| 294 | Moises: The Musician's AI App | `ai.moises` | 16 | #139 | — |
| 295 | Netto plus | `com.valuephone.vpnetto` | 16 | #373 | — |
| 296 | SHEIN-Shopping Online | `com.zzkko` | 16 | #392 | — |
| 297 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 16 | #32 | — |
| 298 | Stimuler AI: English Fluency | `com.stimuler` | 16 | #478 | — |
| 299 | Whering:Digital Closet Stylist | `com.whering.app` | 16 | #483 | — |
| 300 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 16 | #99 | — |
| 301 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 302 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 303 | Kik — Messaging & Chat App | `kik.android` | 15 | #457 | — |
| 304 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 15 | #57 | — |
| 305 | Shopee: Black Friday 2026 | `com.shopee.br` | 15 | #468 | — |
| 306 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 15 | #328 | — |
| 307 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 308 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 15 | #518 | — |
| 309 | Too Good To Go: End Food Waste | `com.app.tgtg` | 15 | #158 | — |
| 310 | AlfredCamera Home Security app | `com.ivuu` | 14 | #441 | — |
| 311 | Atoms - from Atomic Habits | `app.getatoms.android` | 14 | #198 | — |
| 312 | DuoCards - Vocabulary Builder | `com.duocards.app` | 14 | #407 | — |
| 313 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 314 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 315 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 316 | Google Messages | `com.google.android.apps.messaging` | 14 | #108 | — |
| 317 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 14 | #381 | — |
| 318 | Hik-Connect - for End User | `com.connect.enduser` | 14 | #36 | — |
| 319 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 14 | #258 | — |
| 320 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 321 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 14 | #311 | — |
| 322 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 14 | #14 | — |
| 323 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 14 | #318 | — |
| 324 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 325 | Calculator | `com.miui.calculator` | 13 | #438 | — |
| 326 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 327 | German Dictionary for Learners | `de.verbformen.app` | 13 | #463 | — |
| 328 | Grok | `ai.x.grok` | 13 | #338 | — |
| 329 | Home Connect | `com.bshg.homeconnect.android.release` | 13 | #37 | — |
| 330 | JioGames: Play Cloud Games | `com.jio.jiogames` | 13 | #161 | — |
| 331 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 13 | #461 | — |
| 332 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 13 | #614 | — |
| 333 | Meta Horizon | `com.oculus.twilight` | 13 | #335 | — |
| 334 | Music Speed Changer | `com.smp.musicspeed` | 13 | #542 | — |
| 335 | My Stocks Portfolio | `co.peeksoft.stocks` | 13 | #647 | — |
| 336 | Oura | `com.ouraring.oura` | 13 | #163 | — |
| 337 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 13 | #432 | — |
| 338 | SoundCloud | `com.soundcloud.android` | 13 | #111 | — |
| 339 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 13 | #583 | — |
| 340 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 341 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 342 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 12 | #403 | — |
| 343 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 12 | #399 | — |
| 344 | Anonymous Chat / AnonChat | `io.anonchat` | 12 | #336 | — |
| 345 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 346 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 347 | Compress Image Size KB MB | `com.iloveimg` | 12 | #321 | — |
| 348 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 12 | #312 | — |
| 349 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 350 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 351 | Resplash - Wallpapers | `com.b_lam.resplash` | 12 | #415 | — |
| 352 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 12 | #259 | — |
| 353 | Samsung Sound | `com.sec.android.av.samsungsound` | 12 | #223 | — |
| 354 | Samsung Theme Park | `com.samsung.android.themedesigner` | 12 | #54 | — |
| 355 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 356 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 357 | WEBTOON | `com.naver.linewebtoon` | 12 | #324 | — |
| 358 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 359 | YouTube for Android TV | `com.google.android.youtube.tv` | 12 | #130 | — |
| 360 | AMap Global | `com.autonavi.minimap` | 11 | #310 | — |
| 361 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 362 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 363 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 11 | #605 | — |
| 364 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 365 | Digital Wellbeing | `com.samsung.android.wellbeing` | 11 | #65 | — |
| 366 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 11 | #33 | — |
| 367 | EWA: Learn Languages | `com.ewa.ewaapp` | 11 | #444 | — |
| 368 | Financial Times: Business News | `com.ft.news` | 11 | #556 | — |
| 369 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 370 | HeeSay: LGBTQ+ Community | `com.blued.international` | 11 | #562 | — |
| 371 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 372 | Learn Languages with Music | `com.elasthink.lyricstraining` | 11 | #199 | — |
| 373 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 11 | #540 | — |
| 374 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 11 | #517 | — |
| 375 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 376 | Pitch Trainer - Ear Training | `com.eartraining.pitchtrainer` | 11 | #462 | — |
| 377 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 11 | #230 | — |
| 378 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 379 | Samsung Cloud | `com.samsung.android.scloud` | 11 | #64 | — |
| 380 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 381 | Samsung Music | `com.sec.android.app.music` | 11 | #242 | — |
| 382 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 383 | Speak English with Loora AI | `com.loora.app` | 11 | #347 | — |
| 384 | Speak: Language Learning | `com.selabs.speak` | 11 | #78 | — |
| 385 | Sprechübung | `ai.englishcoach.intensiv` | 11 | #523 | — |
| 386 | Vigloo - Premier Short Dramas | `com.vigloo` | 11 | #652 | — |
| 387 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 10 | #69 | — |
| 388 | Air Explorer | `com.mobile.airexplorer` | 10 | #992 | — |
| 389 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 10 | #532 | — |
| 390 | Bubble Screen Translate | `com.niven.translator` | 10 | #393 | — |
| 391 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 10 | #571 | — |
| 392 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 393 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 10 | #45 | — |
| 394 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 395 | Electrical Calculations | `it.Ettore.calcolielettrici` | 10 | #288 | — |
| 396 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 397 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 398 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 399 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 10 | #633 | — |
| 400 | Glovo: Food & Grocery Delivery | `com.glovo` | 10 | #340 | — |
| 401 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 402 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 403 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 10 | #400 | — |
| 404 | Metronome Beats | `com.andymstone.metronome` | 10 | #448 | — |
| 405 | Nice Catch | `com.samsung.android.app.goodcatch` | 10 | #56 | — |
| 406 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 407 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 10 | #333 | — |
| 408 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 10 | #554 | — |
| 409 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 410 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 10 | #48 | — |
| 411 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 10 | #66 | — |
| 412 | Samsung NotiStar | `com.samsung.systemui.notilus` | 10 | #52 | — |
| 413 | Shadow Fight 2 | `com.nekki.shadowfight` | 10 | #97 | — |
| 414 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 415 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 10 | #553 | — |
| 416 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | — |
| 417 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 418 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 9 | #358 | — |
| 419 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 9 | #390 | — |
| 420 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 421 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 422 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 9 | #385 | — |
| 423 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 9 | #84 | — |
| 424 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 425 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 426 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 427 | Display Assistant | `com.samsung.android.displayassistant` | 9 | #51 | — |
| 428 | Electrical Cost | `it.Ettore.spesaelettrica` | 9 | #47 | — |
| 429 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 430 | HBO Max | `com.wbd.hbomax` | 9 | #126 | — |
| 431 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 9 | #71 | — |
| 432 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 433 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 434 | Minecraft | `com.mojang.minecraftpe` | 9 | #102 | — |
| 435 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 436 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | ran |
| 437 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 438 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 439 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 9 | #601 | — |
| 440 | Proton VPN | `ch.protonvpn.android` | 9 | #117 | — |
| 441 | PS Remote Play | `com.playstation.remoteplay` | 9 | #182 | — |
| 442 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 9 | #180 | — |
| 443 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 9 | #179 | — |
| 444 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 445 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 446 | Root: Community Chat & Voice | `com.rootapp.mobile` | 9 | #422 | — |
| 447 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 9 | #55 | — |
| 448 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 449 | Samsung Routines + | `com.samsung.android.app.routineplus` | 9 | #50 | — |
| 450 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 451 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 452 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 9 | #580 | — |
| 453 | Tapas – Comics and Novels | `com.tapastic` | 9 | #83 | — |
| 454 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 455 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 9 | #498 | — |
| 456 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 9 | #474 | — |
| 457 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 9 | #667 | — |
| 458 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 9 | #429 | — |
| 459 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 460 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 461 | VNeID | `com.vnid` | 9 | #294 | — |
| 462 | Waze | `com.waze` | 9 | #114 | — |
| 463 | Al Quran Indonesia | `com.andi.alquran.id` | 8 | #477 | — |
| 464 | ArduController | `it.Ettore.arducontroller` | 8 | #43 | — |
| 465 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 466 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 8 | #371 | — |
| 467 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 468 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 8 | #53 | — |
| 469 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 470 | Depop - Buy & Sell Clothes | `com.depop` | 8 | #565 | — |
| 471 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 8 | #623 | — |
| 472 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 8 | #442 | — |
| 473 | Dunk Shot | `com.ketchapp.dunkshot` | 8 | #625 | — |
| 474 | Ethaf إتحاف | `com.ASC.Ethaaf` | 8 | #202 | — |
| 475 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 476 | Govee Home | `com.govee.home` | 8 | #277 | — |
| 477 | Gumtree – Buy & Sell | `com.gumtree.android` | 8 | #216 | — |
| 478 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 479 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 480 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 481 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 8 | #91 | — |
| 482 | Mapy.com | `cz.seznam.mapy` | 8 | #287 | — |
| 483 | MovieBox | `com.community.oneroom` | 8 | #564 | — |
| 484 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 8 | #334 | — |
| 485 | MyJio: For Everything Jio | `com.jio.myjio` | 8 | #325 | — |
| 486 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 8 | #344 | — |
| 487 | Nest | `com.nest.android` | 8 | #279 | — |
| 488 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 489 | PaperKnife Plus - PDF Editor | `paperknife.plus` | 8 | #75 | — |
| 490 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 8 | #289 | — |
| 491 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 492 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 8 | #73 | — |
| 493 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 8 | #63 | — |
| 494 | RaspController | `it.Ettore.raspcontroller` | 8 | #44 | — |
| 495 | Samsung News | `com.samsung.android.app.spage` | 8 | #39 | — |
| 496 | Shuffles by Pinterest | `com.pinterest.shuffles` | 8 | #420 | — |
| 497 | SonarFace | `it.ettoregallina.sonarface` | 8 | #42 | — |
| 498 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 499 | Suno | `com.suno.android` | 8 | #123 | — |
| 500 | TeraBox | `com.dubox.drive` | 8 | #98 | — |
| 501 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 8 | #87 | — |
| 502 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 503 | Voidpet Garden: Mental Health | `com.voidpet` | 8 | #90 | — |
| 504 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 8 | #376 | — |
| 505 | Yoga \| Down Dog | `com.downdogapp` | 8 | #618 | — |
| 506 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 507 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 7 | #278 | — |
| 508 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 509 | Bluetooth Keyboard & Mouse | `io.appground.blek` | 7 | #134 | — |
| 510 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 511 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 512 | Disney+ | `com.disney.disneyplus` | 7 | #120 | — |
| 513 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 514 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 515 | F-Droid | `org.fdroid.fdroid` | 7 | #35 | — |
| 516 | Find Me Gluten Free | `com.fmgf.free` | 7 | #454 | — |
| 517 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 7 | #528 | — |
| 518 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 519 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 7 | #255 | — |
| 520 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 7 | #263 | — |
| 521 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | — |
| 522 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 7 | #642 | — |
| 523 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 524 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 525 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 526 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 7 | #194 | — |
| 527 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 7 | #46 | — |
| 528 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 529 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 530 | Masterstrap | `com.masterstrap.app` | 7 | #666 | — |
| 531 | Mealbird: Macro Meal Planner | `app.mealbird` | 7 | #395 | — |
| 532 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 533 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 534 | Pentastic | `com.samsung.android.pentastic` | 7 | #67 | — |
| 535 | PlayStation Family | `com.playstation.ohana.android` | 7 | #181 | — |
| 536 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 537 | PrinterShare | `com.dynamixsoftware.printershare` | 7 | #136 | — |
| 538 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 7 | #219 | — |
| 539 | Randonautica | `com.randonautica.app` | 7 | #296 | — |
| 540 | Samsung Tips | `com.samsung.android.app.tips` | 7 | #59 | — |
| 541 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 542 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 543 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 544 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 545 | TIDAL | `com.aspiro.tidal` | 7 | #9 | — |
| 546 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 7 | #103 | — |
| 547 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 548 | YouTube TV | `com.google.android.apps.youtube.unplugged` | 7 | #129 | — |
| 549 | ZEE5 (Android TV) | `com.graymatrix.did` | 7 | #95 | — |
| 550 | AccuRadio | `com.slipstream.accuradio` | 6 | #86 | — |
| 551 | Alta Daily: Digital AI Closet | `com.alta` | 6 | #218 | — |
| 552 | BandLab | `com.bandlab.bandlab` | 6 | #76 | — |
| 553 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 554 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 6 | #1083 | — |
| 555 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 556 | Google Chrome | `com.android.chrome` | 6 | #256 | — |
| 557 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 558 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 559 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 560 | lares 4.0 | `it.kseniasecurity.lares4` | 6 | #41 | — |
| 561 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 562 | LightElf | `com.canwin.lightelf` | 6 | #40 | — |
| 563 | McDonald's | `com.mcdonalds.mobileapp` | 6 | #209 | — |
| 564 | NetMirror | `app.netmirror.netmirrornew` | 6 | #359 | — |
| 565 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 566 | Prime Video | `com.amazon.avod.thirdpartyclient` | 6 | #101 | — |
| 567 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 568 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 569 | Samsung Kids | `com.sec.android.app.kidshome` | 6 | #49 | — |
| 570 | Save, earn, thrive with TOTUM | `com.totum.student` | 6 | #38 | — |
| 571 | Skool | `com.skool.skoolcommunities` | 6 | #88 | — |
| 572 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 573 | Telegram | `org.telegram.messenger` | 6 | #113 | — |
| 574 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 575 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 576 | UNO | `com.matteljv.uno` | 6 | #995 | ran |
| 577 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 578 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 6 | #79 | — |
| 579 | Whicons - White Icon Pack | `com.whicons.iconpack` | 6 | #196 | — |
| 580 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 581 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | — |
| 582 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 583 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 584 | Bumble | `com.bumble.app` | 5 | #25 | — |
| 585 | Deezer | `deezer.android.app` | 5 | #8 | — |
| 586 | DramaBox | `com.storymatrix.drama` | 5 | #21 | — |
| 587 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 588 | F-Droid Basic | `org.fdroid.basic` | 5 | #809 | — |
| 589 | Gmail | `com.google.android.gm` | 5 | #5 | — |
| 590 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 591 | Influenster | `com.influenster` | 5 | #267 | — |
| 592 | INSMART Health | `com.lefu.insmart` | 5 | #170 | — |
| 593 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 594 | JBL Headphones | `jbl.stc.com` | 5 | #240 | — |
| 595 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 5 | #494 | — |
| 596 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 597 | Ninja Arashi 3 | `com.bpg.ninjaarashi3` | 5 | #18 | — |
| 598 | Northern train tickets & times | `org.northernrail.android` | 5 | #271 | — |
| 599 | Pattern Health | `health.pattern.android` | 5 | #150 | — |
| 600 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 5 | #437 | — |
| 601 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 602 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 603 | Score! Hero | `com.firsttouchgames.story` | 5 | #665 | — |
| 604 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 605 | SonyLIV (Android TV) | `com.sonyliv` | 5 | #118 | — |
| 606 | Speech Recognition & Synthesis | `com.google.android.tts` | 5 | #121 | — |
| 607 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 5 | #201 | — |
| 608 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 609 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 610 | The Hindu: India & World News | `com.mobstac.thehindu` | 5 | #351 | — |
| 611 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 5 | #10 | — |
| 612 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 5 | #423 | — |
| 613 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 5 | #6 | — |
| 614 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 615 | Wink | `com.meitu.wink` | 5 | #31 | — |
| 616 | Yandex Music | `ru.yandex.music` | 5 | #16 | — |
| 617 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 618 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 619 | AdGuard | `com.adguard.android` | 4 | #23 | — |
| 620 | APKMirror Installer | `com.apkmirror.helper.prod` | 4 | #140 | — |
| 621 | atvTools | `dev.vodik7.atvtools` | 4 | #1149 | ran |
| 622 | DramaWave | `com.dramawave.app` | 4 | #115 | — |
| 623 | Google | `com.google.android.googlequicksearchbox` | 4 | #364 | — |
| 624 | iPusnas | `mam.reader.ipusnas` | 4 | #595 | — |
| 625 | LINE | `jp.naver.line.android` | 4 | #20 | — |
| 626 | MEGA | `mega.privacy.android.app` | 4 | #26 | — |
| 627 | Opera Browser | `com.opera.browser` | 4 | #1266 | — |
| 628 | Pinterest | `com.pinterest` | 4 | #758 | — |
| 629 | Screen Translate | `com.spaceship.screen.textcopy` | 4 | #297 | — |
| 630 | ScreenZen | `com.screenzen` | 4 | #127 | — |
| 631 | Tinder | `com.tinder` | 4 | #269 | — |
| 632 | TradingView | `com.tradingview.tradingviewapp` | 4 | #854 | — |
| 633 | VK Video | `com.vk.vkvideo` | 4 | #3 | — |
| 634 | 1DM+ | `idm.internet.download.manager.plus` | 3 | #7 | — |
| 635 | Android Auto | `com.google.android.projection.gearhead` | 3 | #15 | — |
| 636 | Anghami | `com.anghami` | 3 | #131 | — |
| 637 | Angry Birds 2 | `com.rovio.baba` | 3 | #991 | — |
| 638 | Apple TV | `com.apple.atve.androidtv.appletv` | 3 | #1267 | — |
| 639 | CamScanner | `com.intsig.camscanner` | 3 | #100 | — |
| 640 | Coddy | `tech.coddy.coddyapp` | 3 | #104 | — |
| 641 | Cronometer | `com.cronometer.android.gold` | 3 | #30 | — |
| 642 | Facebook Lite | `com.facebook.lite` | 3 | #4 | — |
| 643 | Flipkart | `com.flipkart.android` | 3 | #363 | — |
| 644 | Life360 | `com.life360.android.safetymapd` | 3 | #106 | — |
| 645 | MX Player Pro | `com.mxtech.videoplayer.pro` | 3 | #19 | — |
| 646 | My Talking Tom 2 | `com.outfit7.mytalkingtom2` | 3 | #1002 | ran |
| 647 | Netflix (Android TV) | `com.netflix.ninja` | 3 | #96 | — |
| 648 | Niagara Launcher | `bitpit.launcher` | 3 | #901 | — |
| 649 | Pdb | `pdb.app` | 3 | #11 | — |
| 650 | Plague Inc. | `com.miniclip.plagueinc` | 3 | #807 | — |
| 651 | ReadEra | `org.readera` | 3 | #119 | — |
| 652 | Samsung Keyboard | `com.samsung.android.honeyboard` | 3 | #1221 | — |
| 653 | Samsung Notes | `com.samsung.android.app.notes` | 3 | #107 | — |
| 654 | Sensu | `com.piyush.pie` | 3 | #759 | — |
| 655 | Spotify (TV) | `com.spotify.tv.android` | 3 | #112 | — |
| 656 | Stick War: Legacy | `com.maxgames.stickwarlegacy` | 3 | #1313 | — |
| 657 | Stremio Android TV | `com.stremio.one` | 3 | #105 | — |
| 658 | Video Player All Format | `video.player.videoplayer` | 3 | #1174 | — |
| 659 | YouTube VR | `com.google.android.apps.youtube.vr.oculus` | 3 | #27 | — |
| 660 | Zedge Wallpapers & Ringtones | `net.zedge.android` | 3 | #663 | — |
<!-- AI_PATCH_RANKING_END -->