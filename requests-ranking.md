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
| 1 | AdGuard VPN — private proxy | `com.adguard.vpn` | 477 | #646 | — |
| 2 | 8 Ball Pool | `com.miniclip.eightballpool` | 302 | #1351 | ran |
| 3 | Balatro | `com.playstack.balatro.android` | 278 | #570 | ran |
| 4 | FL Studio Mobile | `com.imageline.FLM` | 265 | #568 | — |
| 5 | DeepL Translate | `com.deepl.mobiletranslator` | 263 | #387 | — |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 258 | #1352 | ran |
| 7 | Geometry Dash | `com.robtopx.geometryjump` | 238 | #551 | ran |
| 8 | Steam | `com.valvesoftware.android.steam.community` | 230 | #283 | — |
| 9 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 213 | #274 | — |
| 10 | Google Drive | `com.google.android.apps.docs` | 210 | #273 | — |
| 11 | Signal Private Messenger | `org.thoughtcrime.securesms` | 200 | #379 | — |
| 12 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 197 | #487 | — |
| 13 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 193 | #262 | — |
| 14 | Google Translate | `com.google.android.apps.translate` | 185 | #337 | — |
| 15 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 180 | #525 | ran |
| 16 | TP-Link Tapo | `com.tplink.iot` | 179 | #620 | ran |
| 17 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 172 | #413 | — |
| 18 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 164 | #427 | — |
| 19 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 162 | #560 | — |
| 20 | Google Lens | `com.google.ar.lens` | 160 | #248 | — |
| 21 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 154 | #490 | — |
| 22 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 153 | #440 | ran |
| 23 | Snapseed | `com.niksoftware.snapseed` | 150 | #299 | — |
| 24 | Temp Mail - Temporary Email | `com.tempmail` | 149 | #1349 | ran |
| 25 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 140 | #355 | — |
| 26 | Blinkit: Groceries & more | `com.grofers.customerapp` | 131 | #630 | — |
| 27 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 130 | #574 | — |
| 28 | AdGuard Mail & Temp Mail | `com.adguard.email` | 122 | #613 | — |
| 29 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 122 | #631 | — |
| 30 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 119 | #402 | — |
| 31 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 117 | #439 | — |
| 32 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 113 | #241 | — |
| 33 | YouTube Studio | `com.google.android.apps.youtube.creator` | 109 | #391 | — |
| 34 | Notion: AI Workspace | `notion.id` | 108 | #290 | — |
| 35 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 106 | #397 | — |
| 36 | Dead Cells | `com.playdigious.deadcells.mobile` | 105 | #435 | — |
| 37 | Character AI: Chat, Talk, Text | `ai.character.app` | 104 | #507 | — |
| 38 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 103 | #519 | — |
| 39 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 100 | #189 | ran |
| 40 | Google Assistant | `com.google.android.apps.googleassistant` | 96 | #233 | — |
| 41 | Google Keep - Notes and lists | `com.google.android.keep` | 94 | #272 | — |
| 42 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 93 | #479 | ran |
| 43 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 92 | #491 | ran |
| 44 | Wallpaper Engine | `io.wallpaperengine.weclient` | 92 | #185 | ran |
| 45 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 91 | #626 | — |
| 46 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 90 | #495 | ran |
| 47 | Udemy - Online Courses | `com.udemy.android` | 88 | #168 | — |
| 48 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 85 | #576 | — |
| 49 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 83 | #587 | — |
| 50 | TuneIn Radio: Music & Sports | `tunein.player` | 83 | #1350 | ran |
| 51 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 82 | #597 | — |
| 52 | Brawl Stars | `com.supercell.brawlstars` | 81 | #425 | — |
| 53 | Ludo King® | `com.ludo.king` | 81 | #377 | — |
| 54 | Photoroom: AI Photo & Video | `com.photoroom.app` | 80 | #539 | — |
| 55 | Wallpapers | `com.google.android.apps.wallpaper` | 79 | #416 | — |
| 56 | Google Docs | `com.google.android.apps.docs.editors.docs` | 78 | #252 | — |
| 57 | Zomato: Food Delivery & Dining | `com.application.zomato` | 78 | #628 | — |
| 58 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 59 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 75 | #577 | — |
| 60 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 74 | #545 | — |
| 61 | Aloha Browser - Private VPN | `com.aloha.browser` | 73 | #1353 | ran |
| 62 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 73 | #608 | — |
| 63 | Uber: Rides, eats, hotels | `com.ubercab` | 73 | #346 | — |
| 64 | addy.io | `host.stjin.anonaddy` | 70 | #323 | — |
| 65 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 70 | #314 | — |
| 66 | Getcontact | `app.source.getcontact` | 68 | #634 | — |
| 67 | Google Meet | `com.google.android.apps.tachyon` | 68 | #596 | — |
| 68 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 68 | #538 | — |
| 69 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 65 | #481 | — |
| 70 | Stumble Guys | `com.kitkagames.fallbuddies` | 65 | #367 | — |
| 71 | Google Earth | `com.google.earth` | 64 | #245 | — |
| 72 | Kagi | `com.kagi.search` | 64 | #322 | — |
| 73 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 64 | #599 | — |
| 74 | Xiaomi Home | `com.xiaomi.smarthome` | 63 | #380 | — |
| 75 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 61 | #593 | — |
| 76 | Gallery | `com.google.android.apps.photosgo` | 61 | #235 | — |
| 77 | Shopee MY: No Shipping Fee | `com.shopee.my` | 61 | #611 | — |
| 78 | BALL x PIT | `com.devolverdigital.ballxpit` | 59 | #522 | — |
| 79 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 58 | #629 | — |
| 80 | Coursera: Grow your career | `org.coursera.android` | 57 | #176 | — |
| 81 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 57 | #514 | — |
| 82 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 57 | #433 | — |
| 83 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 84 | Steam Link | `com.valvesoftware.steamlink` | 55 | #284 | — |
| 85 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 54 | #210 | — |
| 86 | Mobolist: Phone Prices & Specs | `com.mobolist` | 54 | #586 | — |
| 87 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 54 | #285 | — |
| 88 | Vinted: Shop & sell pre-loved | `fr.vinted` | 54 | #426 | ran |
| 89 | Amazon Kindle: Reading App | `com.amazon.kindle` | 52 | #220 | — |
| 90 | Google Tasks | `com.google.android.apps.tasks` | 52 | #243 | — |
| 91 | KMPlayer - All Video Player | `com.kmplayer` | 52 | #615 | — |
| 92 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 52 | #591 | — |
| 93 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 51 | #524 | — |
| 94 | Google Cloud | `com.google.android.apps.cloudconsole` | 51 | #232 | — |
| 95 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 51 | #506 | — |
| 96 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 50 | #142 | — |
| 97 | Anker soundcore | `com.oceanwing.soundcore` | 49 | #430 | — |
| 98 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 49 | #567 | — |
| 99 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 49 | #635 | — |
| 100 | Blitzer.de PRO | `de.blitzer.plus` | 48 | #465 | — |
| 101 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 48 | #513 | — |
| 102 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 47 | #386 | — |
| 103 | Instant Mail - disposable mail | `com.temporary.email.pro` | 47 | #643 | — |
| 104 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 47 | #499 | — |
| 105 | Evo Pop | `com.zeptolab.evopop` | 46 | #110 | — |
| 106 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 46 | #342 | — |
| 107 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 46 | #624 | — |
| 108 | Qobuz: Music & Editorial | `com.qobuz.music` | 46 | #419 | — |
| 109 | Felicity Music Player (Trial) | `app.simple.felicity` | 45 | #627 | — |
| 110 | Google’s Find Hub | `com.google.android.apps.adm` | 45 | #251 | — |
| 111 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 45 | #149 | — |
| 112 | Calculator | `com.google.android.calculator` | 43 | #234 | — |
| 113 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 43 | #555 | — |
| 114 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 42 | #622 | — |
| 115 | Grow Empire: Rome | `com.empire.grow.rome` | 42 | #143 | — |
| 116 | Readle: Learn Languages Daily | `com.langster.languages` | 42 | #480 | — |
| 117 | rednote | `com.xingin.xhs` | 42 | #378 | — |
| 118 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 42 | #155 | — |
| 119 | 魔法使いの夜 | `com.aniplex.mahoyo` | 42 | #293 | — |
| 120 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 41 | #589 | — |
| 121 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 40 | #529 | — |
| 122 | Clock | `com.google.android.deskclock` | 40 | #362 | — |
| 123 | Last.fm | `fm.last.android` | 40 | #308 | — |
| 124 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 40 | #353 | — |
| 125 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 40 | #34 | — |
| 126 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 39 | #45 | — |
| 127 | Google Classroom | `com.google.android.apps.classroom` | 39 | #249 | — |
| 128 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 39 | #250 | — |
| 129 | HelloTalk - Learn Languages | `com.hellotalk` | 39 | #409 | — |
| 130 | METROV Launcher | `com.tuzkituan.metrov` | 39 | #473 | — |
| 131 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 39 | #384 | — |
| 132 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 38 | #404 | — |
| 133 | Electrical Calculations | `it.Ettore.calcolielettrici` | 38 | #288 | — |
| 134 | HoYoLAB | `com.mihoyo.hoyolab` | 38 | #316 | — |
| 135 | Indeed Job Search | `com.indeed.android.jobsearch` | 38 | #206 | — |
| 136 | Electrical Cost | `it.Ettore.spesaelettrica` | 37 | #47 | — |
| 137 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 37 | #648 | — |
| 138 | Friday Night Funkin' | `me.funkin.fnf` | 37 | #559 | — |
| 139 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 37 | #406 | — |
| 140 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 141 | stats.fm for Spotify | `dev.netlob.spotistats` | 37 | #167 | — |
| 142 | StoryGraph | `com.thestorygraph.thestorygraph` | 37 | #159 | — |
| 143 | RaiPlay | `it.rainet` | 36 | #459 | — |
| 144 | RaspController | `it.Ettore.raspcontroller` | 36 | #44 | — |
| 145 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 35 | #443 | — |
| 146 | Meta AI | `com.facebook.stella` | 35 | #109 | — |
| 147 | Radio Garden | `com.jonathanpuckey.radiogarden` | 35 | #160 | — |
| 148 | SonarFace | `it.ettoregallina.sonarface` | 35 | #42 | — |
| 149 | Aloha Browser (Beta) | `com.alohamobile.browser` | 34 | #453 | — |
| 150 | ArduController | `it.Ettore.arducontroller` | 34 | #43 | — |
| 151 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 34 | #175 | — |
| 152 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 34 | #46 | — |
| 153 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 34 | #289 | — |
| 154 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 33 | #492 | — |
| 155 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 33 | #557 | — |
| 156 | MAPS.ME: Offline maps GPS Nav | `com.mapswithme.maps.pro` | 33 | #349 | — |
| 157 | Slice & Dice | `com.com.tann.dice` | 33 | #503 | — |
| 158 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 33 | #510 | — |
| 159 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 32 | #331 | — |
| 160 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 32 | #146 | — |
| 161 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 32 | #147 | — |
| 162 | Redact: Delete Tweets & Posts | `dev.redact.app` | 32 | #431 | — |
| 163 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 32 | #301 | — |
| 164 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 165 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 166 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 167 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 31 | #350 | — |
| 168 | lares 4.0 | `it.kseniasecurity.lares4` | 31 | #41 | — |
| 169 | LightElf | `com.canwin.lightelf` | 31 | #40 | — |
| 170 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 31 | #489 | — |
| 171 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 31 | #418 | — |
| 172 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 173 | Any.do - To do list & Calendar | `com.anydo` | 30 | #585 | — |
| 174 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 30 | #370 | — |
| 175 | Vice 6 Companion | `com.vice6.companion` | 30 | #298 | — |
| 176 | Health Connect | `com.google.android.apps.healthdata` | 29 | #246 | — |
| 177 | Microsoft Authenticator | `com.azure.authenticator` | 29 | #133 | — |
| 178 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 29 | #122 | — |
| 179 | Shopee Indonesia | `com.shopee.id` | 29 | #505 | — |
| 180 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 29 | #238 | — |
| 181 | Forum, a Facebook app | `com.facebook.ember` | 28 | #317 | — |
| 182 | Link to Windows | `com.microsoft.appmanager` | 28 | #125 | — |
| 183 | Loklok：HD Movie&TV | `com.risa.umbra` | 28 | #486 | — |
| 184 | Moises: The Musician's AI App | `ai.moises` | 28 | #139 | — |
| 185 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 28 | #302 | — |
| 186 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 28 | #221 | — |
| 187 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 28 | #516 | — |
| 188 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 28 | #644 | — |
| 189 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 27 | #520 | — |
| 190 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 27 | #464 | — |
| 191 | Fable: Track & Discuss Books | `co.fable.fable` | 27 | #203 | — |
| 192 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 193 | Nintendo Switch App | `com.nintendo.znca` | 27 | #184 | — |
| 194 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 195 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 27 | #632 | — |
| 196 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 27 | #92 | — |
| 197 | Bingers: TV & Movie Tracker | `app.bingers` | 26 | #636 | — |
| 198 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 26 | #496 | — |
| 199 | Google Chat | `com.google.android.apps.dynamite` | 26 | #239 | — |
| 200 | Google Go | `com.google.android.apps.searchlite` | 26 | #236 | — |
| 201 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 26 | #590 | — |
| 202 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 26 | #254 | — |
| 203 | V380 Pro | `com.macrovideo.v380pro` | 26 | #488 | — |
| 204 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 25 | #469 | — |
| 205 | Google Slides | `com.google.android.apps.docs.editors.slides` | 25 | #244 | — |
| 206 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 25 | #501 | — |
| 207 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 25 | #174 | ran |
| 208 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 25 | #229 | — |
| 209 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 24 | #485 | — |
| 210 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 24 | #511 | — |
| 211 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 24 | #606 | — |
| 212 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 213 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 24 | #509 | — |
| 214 | Mango Languages Learning | `com.mango.android` | 24 | #410 | — |
| 215 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 24 | #515 | — |
| 216 | Widget Pro | `com.ayman.widget` | 24 | #598 | — |
| 217 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 23 | #401 | — |
| 218 | Expressive Island | `app.expressiveisland` | 23 | #1322 | — |
| 219 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 23 | #414 | — |
| 220 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 23 | #260 | — |
| 221 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 222 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 23 | #309 | — |
| 223 | Microsoft Translator | `com.microsoft.translator` | 23 | #188 | — |
| 224 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 23 | #307 | — |
| 225 | Shopee: Mua Sắm Online | `com.shopee.vn` | 23 | #303 | — |
| 226 | Starbucks | `com.starbucks.mobilecard` | 23 | #616 | — |
| 227 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 22 | #470 | — |
| 228 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 229 | Forest: Stay Focused | `cc.forestapp` | 22 | #295 | — |
| 230 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 22 | #383 | — |
| 231 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 22 | #447 | — |
| 232 | Plato: Fun Multiplayer Games | `com.plato.android` | 22 | #530 | — |
| 233 | Samsung Members | `com.samsung.android.voc` | 22 | #228 | — |
| 234 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 22 | #225 | — |
| 235 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 22 | #14 | — |
| 236 | eFHUB™ 27 | `com.nova.peshub22` | 21 | #543 | — |
| 237 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 21 | #434 | — |
| 238 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 21 | #224 | — |
| 239 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 21 | #526 | — |
| 240 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 21 | #345 | — |
| 241 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 21 | #451 | — |
| 242 | Google Family Link | `com.google.android.apps.kids.familylink` | 20 | #247 | — |
| 243 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 20 | #237 | — |
| 244 | mymind | `com.mymind.access` | 20 | #304 | — |
| 245 | Preply: Language lessons | `com.preply` | 20 | #212 | — |
| 246 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 20 | #57 | — |
| 247 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 248 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 249 | UNiDAYS: Student Coupons | `com.myunidays` | 20 | #637 | — |
| 250 | Chord ai - learn any song | `com.chordai` | 19 | #456 | — |
| 251 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 19 | #330 | — |
| 252 | Cookie Clicker | `org.dashnet.cookieclicker` | 19 | #572 | — |
| 253 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 19 | #546 | — |
| 254 | Hik-Connect - for End User | `com.connect.enduser` | 19 | #36 | — |
| 255 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 256 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 19 | #32 | — |
| 257 | Whering:Digital Closet Stylist | `com.whering.app` | 19 | #483 | — |
| 258 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 259 | Carrion | `com.devolverdigital.carrion` | 18 | #497 | — |
| 260 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 18 | #450 | — |
| 261 | Falou - Fast language learning | `com.moymer.falou` | 18 | #80 | — |
| 262 | HiNative - Language Learning | `com.lang8.hinative` | 18 | #204 | — |
| 263 | Homescapes | `com.playrix.homescapes` | 18 | #343 | — |
| 264 | italki: learn any language | `com.italki.app` | 18 | #270 | — |
| 265 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 266 | Netto plus | `com.valuephone.vpnetto` | 18 | #373 | — |
| 267 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 268 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 269 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 18 | #398 | — |
| 270 | Remote Gamepad | `com.remotegamepad` | 18 | #594 | — |
| 271 | Too Good To Go: End Food Waste | `com.app.tgtg` | 18 | #158 | — |
| 272 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 17 | #84 | — |
| 273 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 17 | #332 | — |
| 274 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 275 | Kik — Messaging & Chat App | `kik.android` | 17 | #457 | — |
| 276 | SHEIN-Shopping Online | `com.zzkko` | 17 | #392 | — |
| 277 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 17 | #518 | — |
| 278 | Stimuler AI: English Fluency | `com.stimuler` | 17 | #478 | — |
| 279 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 280 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 16 | #633 | — |
| 281 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 16 | #258 | — |
| 282 | Shopee: Black Friday 2026 | `com.shopee.br` | 16 | #468 | — |
| 283 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 16 | #328 | — |
| 284 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 16 | #99 | — |
| 285 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 15 | #69 | — |
| 286 | AlfredCamera Home Security app | `com.ivuu` | 15 | #441 | — |
| 287 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 288 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 289 | Digital Wellbeing | `com.samsung.android.wellbeing` | 15 | #65 | — |
| 290 | DuoCards - Vocabulary Builder | `com.duocards.app` | 15 | #407 | — |
| 291 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 15 | #381 | — |
| 292 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 15 | #461 | — |
| 293 | Music Speed Changer | `com.smp.musicspeed` | 15 | #542 | — |
| 294 | Samsung Theme Park | `com.samsung.android.themedesigner` | 15 | #54 | — |
| 295 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 296 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 14 | #403 | — |
| 297 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 14 | #358 | — |
| 298 | Atoms - from Atomic Habits | `app.getatoms.android` | 14 | #198 | — |
| 299 | Calculator | `com.miui.calculator` | 14 | #438 | — |
| 300 | EWA: Learn Languages | `com.ewa.ewaapp` | 14 | #444 | — |
| 301 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 302 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 303 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 304 | German Dictionary for Learners | `de.verbformen.app` | 14 | #463 | — |
| 305 | Home Connect | `com.bshg.homeconnect.android.release` | 14 | #37 | — |
| 306 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 14 | #614 | — |
| 307 | Meta Horizon | `com.oculus.twilight` | 14 | #335 | — |
| 308 | My Stocks Portfolio | `co.peeksoft.stocks` | 14 | #647 | — |
| 309 | Nice Catch | `com.samsung.android.app.goodcatch` | 14 | #56 | — |
| 310 | Oura | `com.ouraring.oura` | 14 | #163 | — |
| 311 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 14 | #432 | — |
| 312 | Samsung Cloud | `com.samsung.android.scloud` | 14 | #64 | — |
| 313 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 14 | #259 | — |
| 314 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 14 | #66 | — |
| 315 | Samsung NotiStar | `com.samsung.systemui.notilus` | 14 | #52 | — |
| 316 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 317 | Speak English with Loora AI | `com.loora.app` | 14 | #347 | — |
| 318 | Speak: Language Learning | `com.selabs.speak` | 14 | #78 | — |
| 319 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 14 | #583 | — |
| 320 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 14 | #311 | — |
| 321 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 14 | #318 | — |
| 322 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 13 | #399 | — |
| 323 | Anonymous Chat / AnonChat | `io.anonchat` | 13 | #336 | — |
| 324 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 325 | Compress Image Size KB MB | `com.iloveimg` | 13 | #321 | — |
| 326 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 327 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 13 | #312 | — |
| 328 | HeeSay: LGBTQ+ Community | `com.blued.international` | 13 | #562 | — |
| 329 | JioGames: Play Cloud Games | `com.jio.jiogames` | 13 | #161 | — |
| 330 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 331 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 13 | #48 | — |
| 332 | Samsung Sound | `com.sec.android.av.samsungsound` | 13 | #223 | — |
| 333 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 13 | #667 | ran |
| 334 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 335 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 336 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 12 | #390 | — |
| 337 | AMap Global | `com.autonavi.minimap` | 12 | #310 | — |
| 338 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 12 | #605 | — |
| 339 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 340 | Bubble Screen Translate | `com.niven.translator` | 12 | #393 | — |
| 341 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 12 | #53 | — |
| 342 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 343 | Display Assistant | `com.samsung.android.displayassistant` | 12 | #51 | — |
| 344 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 12 | #33 | — |
| 345 | Financial Times: Business News | `com.ft.news` | 12 | #556 | — |
| 346 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 347 | Learn Languages with Music | `com.elasthink.lyricstraining` | 12 | #199 | — |
| 348 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 12 | #540 | — |
| 349 | McDonald's | `com.mcdonalds.mobileapp` | 12 | #209 | — |
| 350 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 351 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 352 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 12 | #230 | — |
| 353 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 12 | #55 | — |
| 354 | Sprechübung | `ai.englishcoach.intensiv` | 12 | #523 | — |
| 355 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 356 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 357 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 12 | #474 | — |
| 358 | Vigloo - Premier Short Dramas | `com.vigloo` | 12 | #652 | ran |
| 359 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 360 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 361 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 362 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 11 | #532 | — |
| 363 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 11 | #385 | — |
| 364 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 11 | #571 | — |
| 365 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 366 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 367 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 368 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 11 | #400 | — |
| 369 | Metronome Beats | `com.andymstone.metronome` | 11 | #448 | — |
| 370 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 371 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 11 | #601 | — |
| 372 | PS Remote Play | `com.playstation.remoteplay` | 11 | #182 | — |
| 373 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 11 | #180 | — |
| 374 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 11 | #554 | — |
| 375 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 376 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 377 | Samsung News | `com.samsung.android.app.spage` | 11 | #39 | — |
| 378 | Samsung Routines + | `com.samsung.android.app.routineplus` | 11 | #50 | — |
| 379 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 380 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 11 | #553 | — |
| 381 | VNeID | `com.vnid` | 11 | #294 | — |
| 382 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 10 | #186 | — |
| 383 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 10 | #371 | — |
| 384 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 385 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 10 | #623 | — |
| 386 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 387 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 388 | Ethaf إتحاف | `com.ASC.Ethaaf` | 10 | #202 | — |
| 389 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 390 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 391 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 10 | #255 | — |
| 392 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 10 | #71 | — |
| 393 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 394 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 395 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 396 | Pentastic | `com.samsung.android.pentastic` | 10 | #67 | — |
| 397 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 10 | #179 | — |
| 398 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 10 | #333 | — |
| 399 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 400 | Tapas – Comics and Novels | `com.tapastic` | 10 | #83 | — |
| 401 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 10 | #498 | — |
| 402 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 403 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 10 | #429 | — |
| 404 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 10 | #10 | — |
| 405 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 406 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 407 | Al Quran Indonesia | `com.andi.alquran.id` | 9 | #477 | — |
| 408 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 409 | AT Theme Studio | `com.at.studio` | 9 | #1366 | — |
| 410 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 411 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 412 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 413 | Depop - Buy & Sell Clothes | `com.depop` | 9 | #565 | — |
| 414 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 9 | #442 | — |
| 415 | Dunk Shot | `com.ketchapp.dunkshot` | 9 | #625 | — |
| 416 | Govee Home | `com.govee.home` | 9 | #277 | — |
| 417 | Gumtree – Buy & Sell | `com.gumtree.android` | 9 | #216 | — |
| 418 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 419 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 9 | #91 | — |
| 420 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 421 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 422 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 423 | MusWall: Music Album Wallpaper | `com.automan.albumwallpaper` | 9 | #1328 | — |
| 424 | MyJio: For Everything Jio | `com.jio.myjio` | 9 | #325 | — |
| 425 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 9 | #344 | — |
| 426 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | ran |
| 427 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 428 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 429 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 9 | #73 | — |
| 430 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 9 | #63 | — |
| 431 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 432 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 433 | Root: Community Chat & Voice | `com.rootapp.mobile` | 9 | #422 | — |
| 434 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 435 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 436 | Samsung Tips | `com.samsung.android.app.tips` | 9 | #59 | — |
| 437 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 438 | Shuffles by Pinterest | `com.pinterest.shuffles` | 9 | #420 | — |
| 439 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 9 | #580 | — |
| 440 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 441 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 9 | #87 | — |
| 442 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 443 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 444 | Veicolo | `it.talimac.veicolo` | 9 | #1314 | ran |
| 445 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 9 | #376 | — |
| 446 | Yoga \| Down Dog | `com.downdogapp` | 9 | #618 | — |
| 447 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 8 | #278 | — |
| 448 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 449 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 450 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 451 | Find Me Gluten Free | `com.fmgf.free` | 8 | #454 | — |
| 452 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 453 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 8 | #528 | — |
| 454 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 8 | #1083 | ran |
| 455 | Gemini Notebook | `com.google.android.apps.labs.language.tailwind` | 8 | #1356 | ran |
| 456 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 457 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 458 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 459 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 8 | #263 | — |
| 460 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 8 | #194 | — |
| 461 | Mealbird: Macro Meal Planner | `app.mealbird` | 8 | #395 | — |
| 462 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 8 | #334 | — |
| 463 | Nest | `com.nest.android` | 8 | #279 | — |
| 464 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 465 | PlayStation Family | `com.playstation.ohana.android` | 8 | #181 | — |
| 466 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 467 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 8 | #219 | — |
| 468 | Randonautica | `com.randonautica.app` | 8 | #296 | — |
| 469 | Score! Hero | `com.firsttouchgames.story` | 8 | #665 | ran |
| 470 | Speech Recognition & Synthesis | `com.google.android.tts` | 8 | #121 | — |
| 471 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 472 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 473 | Tomb Raider Reloaded | `com.squareenix.oko` | 8 | #1332 | — |
| 474 | Voidpet Garden: Mental Health | `com.voidpet` | 8 | #90 | — |
| 475 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 476 | AccuRadio | `com.slipstream.accuradio` | 7 | #86 | — |
| 477 | Alta Daily: Digital AI Closet | `com.alta` | 7 | #218 | — |
| 478 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 479 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 480 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 481 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 482 | Drawboard PDF | `com.drawboard.pdf` | 7 | #1367 | — |
| 483 | Elevate - Brain Training Games | `com.wonder` | 7 | #1342 | ran |
| 484 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 485 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 486 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | ran |
| 487 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 7 | #642 | — |
| 488 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 489 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 490 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 491 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 492 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 493 | Masterstrap | `com.masterstrap.app` | 7 | #666 | ran |
| 494 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 495 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 496 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 497 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 498 | Save, earn, thrive with TOTUM | `com.totum.student` | 7 | #38 | — |
| 499 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 500 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 501 | Skool | `com.skool.skoolcommunities` | 7 | #88 | — |
| 502 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 503 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 504 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 7 | #103 | — |
| 505 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 7 | #79 | — |
| 506 | Whicons - White Icon Pack | `com.whicons.iconpack` | 7 | #196 | — |
| 507 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 508 | Deepstash: Smarter Every Day! | `com.deepstash` | 6 | #1363 | — |
| 509 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 510 | Emochi: Chat With Character | `com.flow.mobile` | 6 | #1317 | — |
| 511 | Fuji X Weekly — Film Recipes | `com.fujixweekly.FujiXWeekly` | 6 | #1339 | ran |
| 512 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 513 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 514 | INSMART Health | `com.lefu.insmart` | 6 | #170 | — |
| 515 | JBL Headphones | `jbl.stc.com` | 6 | #240 | — |
| 516 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 517 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 518 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 519 | mObywatel | `pl.nask.mobywatel` | 6 | #1360 | ran |
| 520 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 6 | #494 | — |
| 521 | Ninja Arashi 3 | `com.bpg.ninjaarashi3` | 6 | #18 | — |
| 522 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
| 523 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 6 | #437 | — |
| 524 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 525 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 526 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 527 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 528 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 529 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 530 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 531 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 532 | zeta: AI Chat, Story, Play | `com.scatterlab.messenger` | 6 | #1354 | ran |
| 533 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 534 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | ran |
| 535 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 536 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 537 | Bump - real life is happening | `co.amo.android.location` | 5 | #1362 | — |
| 538 | Catholic Study Bible App | `org.lighthousecatholicmedia.lcmbible` | 5 | #1368 | — |
| 539 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 540 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 541 | Frameo: Share to photo frames | `net.frameo.app` | 5 | #1348 | ran |
| 542 | Gold Digger FRVR | `com.frvr.golddigger` | 5 | #1370 | — |
| 543 | GoodShort - Short Dramas Hub | `com.newreading.goodreels` | 5 | #1326 | — |
| 544 | Hindu Calendar - Drik Panchang | `com.drikp.core` | 5 | #1365 | — |
| 545 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 546 | Influenster | `com.influenster` | 5 | #267 | — |
| 547 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 548 | Lotus Chess – Trainer | `com.lotuschess.app` | 5 | #1364 | — |
| 549 | Lumosity: Brain Training Games | `com.lumoslabs.lumosity` | 5 | #1369 | — |
| 550 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 551 | Pattern Health | `health.pattern.android` | 5 | #150 | — |
| 552 | PKP INTERCITY - Kupuj bilety | `pkp.ic.eicmobile` | 5 | #1359 | ran |
| 553 | POLREGIO - bilety kolejowe | `pl.polregio` | 5 | #1358 | ran |
| 554 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 555 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 556 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 557 | SMS Organizer | `com.microsoft.android.smsorganizer` | 5 | #1371 | — |
| 558 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 5 | #201 | — |
| 559 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 560 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 561 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 5 | #423 | — |
| 562 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 5 | #6 | — |
| 563 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 564 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 565 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 566 | BitLife | `com.candywriter.bitlife` | 4 | #1338 | ran |
<!-- AI_PATCH_RANKING_END -->