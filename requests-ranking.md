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
| 1 | AdGuard VPN — private proxy | `com.adguard.vpn` | 482 | #646 | — |
| 2 | 8 Ball Pool | `com.miniclip.eightballpool` | 307 | #1351 | ran |
| 3 | Balatro | `com.playstack.balatro.android` | 279 | #570 | ran |
| 4 | DeepL Translate | `com.deepl.mobiletranslator` | 267 | #387 | — |
| 5 | FL Studio Mobile | `com.imageline.FLM` | 267 | #568 | — |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 260 | #1352 | ran |
| 7 | Geometry Dash | `com.robtopx.geometryjump` | 240 | #551 | ran |
| 8 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 215 | #274 | — |
| 9 | Signal Private Messenger | `org.thoughtcrime.securesms` | 202 | #379 | — |
| 10 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 198 | #487 | — |
| 11 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 197 | #262 | — |
| 12 | Google Translate | `com.google.android.apps.translate` | 190 | #337 | — |
| 13 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 181 | #525 | ran |
| 14 | TP-Link Tapo | `com.tplink.iot` | 180 | #620 | ran |
| 15 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 173 | #413 | — |
| 16 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 165 | #427 | — |
| 17 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 164 | #560 | — |
| 18 | Google Lens | `com.google.ar.lens` | 162 | #248 | — |
| 19 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 154 | #490 | — |
| 20 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 154 | #440 | ran |
| 21 | Temp Mail - Temporary Email | `com.tempmail` | 153 | #1349 | ran |
| 22 | Snapseed | `com.niksoftware.snapseed` | 152 | #299 | — |
| 23 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 141 | #355 | — |
| 24 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 131 | #574 | — |
| 25 | AdGuard Mail & Temp Mail | `com.adguard.email` | 124 | #613 | — |
| 26 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 123 | #631 | — |
| 27 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 119 | #402 | — |
| 28 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 118 | #439 | — |
| 29 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 114 | #241 | — |
| 30 | Notion: AI Workspace | `notion.id` | 111 | #290 | — |
| 31 | YouTube Studio | `com.google.android.apps.youtube.creator` | 111 | #391 | — |
| 32 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 106 | #397 | — |
| 33 | Character AI: Chat, Talk, Text | `ai.character.app` | 106 | #507 | — |
| 34 | Dead Cells | `com.playdigious.deadcells.mobile` | 105 | #435 | — |
| 35 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 104 | #519 | — |
| 36 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 102 | #189 | ran |
| 37 | Google Assistant | `com.google.android.apps.googleassistant` | 98 | #233 | — |
| 38 | Google Keep - Notes and lists | `com.google.android.keep` | 95 | #272 | — |
| 39 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 95 | #479 | ran |
| 40 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 93 | #491 | ran |
| 41 | Wallpaper Engine | `io.wallpaperengine.weclient` | 93 | #185 | ran |
| 42 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 91 | #626 | — |
| 43 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 91 | #495 | ran |
| 44 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 88 | #576 | — |
| 45 | Udemy - Online Courses | `com.udemy.android` | 88 | #168 | — |
| 46 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 84 | #587 | — |
| 47 | Ludo King® | `com.ludo.king` | 84 | #377 | — |
| 48 | TuneIn Radio: Music & Sports | `tunein.player` | 84 | #1350 | ran |
| 49 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 83 | #597 | — |
| 50 | Brawl Stars | `com.supercell.brawlstars` | 81 | #425 | — |
| 51 | Photoroom: AI Photo & Video | `com.photoroom.app` | 81 | #539 | — |
| 52 | Wallpapers | `com.google.android.apps.wallpaper` | 80 | #416 | — |
| 53 | Google Docs | `com.google.android.apps.docs.editors.docs` | 79 | #252 | — |
| 54 | Zomato: Food Delivery & Dining | `com.application.zomato` | 79 | #628 | — |
| 55 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 56 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 76 | #577 | — |
| 57 | Uber: Rides, eats, hotels | `com.ubercab` | 75 | #346 | — |
| 58 | Aloha Browser - Private VPN | `com.aloha.browser` | 74 | #1353 | ran |
| 59 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 74 | #545 | — |
| 60 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 73 | #608 | — |
| 61 | addy.io | `host.stjin.anonaddy` | 71 | #323 | — |
| 62 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 70 | #314 | — |
| 63 | Getcontact | `app.source.getcontact` | 69 | #634 | — |
| 64 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 69 | #538 | — |
| 65 | Google Meet | `com.google.android.apps.tachyon` | 68 | #596 | — |
| 66 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 65 | #481 | — |
| 67 | Kagi | `com.kagi.search` | 65 | #322 | — |
| 68 | Stumble Guys | `com.kitkagames.fallbuddies` | 65 | #367 | — |
| 69 | Google Earth | `com.google.earth` | 64 | #245 | — |
| 70 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 64 | #599 | — |
| 71 | Xiaomi Home | `com.xiaomi.smarthome` | 63 | #380 | — |
| 72 | Gallery | `com.google.android.apps.photosgo` | 62 | #235 | — |
| 73 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 61 | #593 | — |
| 74 | BALL x PIT | `com.devolverdigital.ballxpit` | 59 | #522 | — |
| 75 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 59 | #433 | — |
| 76 | Coursera: Grow your career | `org.coursera.android` | 58 | #176 | — |
| 77 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 58 | #629 | — |
| 78 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 57 | #514 | — |
| 79 | Vinted: Shop & sell pre-loved | `fr.vinted` | 56 | #426 | ran |
| 80 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 81 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 55 | #285 | — |
| 82 | Steam Link | `com.valvesoftware.steamlink` | 55 | #284 | — |
| 83 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 54 | #210 | — |
| 84 | Mobolist: Phone Prices & Specs | `com.mobolist` | 54 | #586 | — |
| 85 | Amazon Kindle: Reading App | `com.amazon.kindle` | 53 | #220 | — |
| 86 | Google Tasks | `com.google.android.apps.tasks` | 53 | #243 | — |
| 87 | KMPlayer - All Video Player | `com.kmplayer` | 53 | #615 | — |
| 88 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 53 | #591 | — |
| 89 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 52 | #635 | — |
| 90 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 51 | #524 | — |
| 91 | Google Cloud | `com.google.android.apps.cloudconsole` | 51 | #232 | — |
| 92 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 51 | #506 | — |
| 93 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 51 | #567 | — |
| 94 | Anker soundcore | `com.oceanwing.soundcore` | 50 | #430 | — |
| 95 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 50 | #142 | — |
| 96 | Blitzer.de PRO | `de.blitzer.plus` | 49 | #465 | — |
| 97 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 48 | #386 | — |
| 98 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 48 | #513 | — |
| 99 | Instant Mail - disposable mail | `com.temporary.email.pro` | 47 | #643 | — |
| 100 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 47 | #342 | — |
| 101 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 47 | #499 | — |
| 102 | Evo Pop | `com.zeptolab.evopop` | 46 | #110 | — |
| 103 | Felicity Music Player (Trial) | `app.simple.felicity` | 46 | #627 | — |
| 104 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 46 | #149 | — |
| 105 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 46 | #624 | — |
| 106 | Qobuz: Music & Editorial | `com.qobuz.music` | 46 | #419 | — |
| 107 | Google’s Find Hub | `com.google.android.apps.adm` | 45 | #251 | — |
| 108 | Calculator | `com.google.android.calculator` | 44 | #234 | — |
| 109 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 43 | #622 | — |
| 110 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 43 | #555 | — |
| 111 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 42 | #589 | — |
| 112 | Grow Empire: Rome | `com.empire.grow.rome` | 42 | #143 | — |
| 113 | Readle: Learn Languages Daily | `com.langster.languages` | 42 | #480 | — |
| 114 | rednote | `com.xingin.xhs` | 42 | #378 | — |
| 115 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 42 | #155 | — |
| 116 | 魔法使いの夜 | `com.aniplex.mahoyo` | 42 | #293 | — |
| 117 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 41 | #529 | — |
| 118 | Clock | `com.google.android.deskclock` | 41 | #362 | — |
| 119 | Last.fm | `fm.last.android` | 40 | #308 | — |
| 120 | METROV Launcher | `com.tuzkituan.metrov` | 40 | #473 | — |
| 121 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 40 | #353 | — |
| 122 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 40 | #34 | — |
| 123 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 39 | #45 | — |
| 124 | Google Classroom | `com.google.android.apps.classroom` | 39 | #249 | — |
| 125 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 39 | #250 | — |
| 126 | HelloTalk - Learn Languages | `com.hellotalk` | 39 | #409 | — |
| 127 | Indeed Job Search | `com.indeed.android.jobsearch` | 39 | #206 | — |
| 128 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 39 | #384 | — |
| 129 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 38 | #404 | — |
| 130 | Electrical Calculations | `it.Ettore.calcolielettrici` | 38 | #288 | — |
| 131 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 38 | #648 | — |
| 132 | HoYoLAB | `com.mihoyo.hoyolab` | 38 | #316 | — |
| 133 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 38 | #406 | — |
| 134 | Electrical Cost | `it.Ettore.spesaelettrica` | 37 | #47 | — |
| 135 | Friday Night Funkin' | `me.funkin.fnf` | 37 | #559 | — |
| 136 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 137 | stats.fm for Spotify | `dev.netlob.spotistats` | 37 | #167 | — |
| 138 | StoryGraph | `com.thestorygraph.thestorygraph` | 37 | #159 | — |
| 139 | Radio Garden | `com.jonathanpuckey.radiogarden` | 36 | #160 | — |
| 140 | RaiPlay | `it.rainet` | 36 | #459 | — |
| 141 | RaspController | `it.Ettore.raspcontroller` | 36 | #44 | — |
| 142 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 35 | #443 | — |
| 143 | Meta AI | `com.facebook.stella` | 35 | #109 | — |
| 144 | SonarFace | `it.ettoregallina.sonarface` | 35 | #42 | — |
| 145 | Aloha Browser (Beta) | `com.alohamobile.browser` | 34 | #453 | — |
| 146 | ArduController | `it.Ettore.arducontroller` | 34 | #43 | — |
| 147 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 34 | #175 | — |
| 148 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 34 | #46 | — |
| 149 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 34 | #289 | — |
| 150 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 33 | #492 | — |
| 151 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 33 | #557 | — |
| 152 | Slice & Dice | `com.com.tann.dice` | 33 | #503 | — |
| 153 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 33 | #510 | — |
| 154 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 32 | #331 | — |
| 155 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 32 | #146 | — |
| 156 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 32 | #147 | — |
| 157 | Redact: Delete Tweets & Posts | `dev.redact.app` | 32 | #431 | — |
| 158 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 32 | #301 | — |
| 159 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 160 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 161 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 162 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 31 | #350 | — |
| 163 | lares 4.0 | `it.kseniasecurity.lares4` | 31 | #41 | — |
| 164 | LightElf | `com.canwin.lightelf` | 31 | #40 | — |
| 165 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 31 | #489 | — |
| 166 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 31 | #418 | — |
| 167 | Vice 6 Companion | `com.vice6.companion` | 31 | #298 | — |
| 168 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 169 | Any.do - To do list & Calendar | `com.anydo` | 30 | #585 | — |
| 170 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 30 | #122 | — |
| 171 | Shopee Indonesia | `com.shopee.id` | 30 | #505 | — |
| 172 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 30 | #370 | — |
| 173 | Health Connect | `com.google.android.apps.healthdata` | 29 | #246 | — |
| 174 | Link to Windows | `com.microsoft.appmanager` | 29 | #125 | — |
| 175 | Microsoft Authenticator | `com.azure.authenticator` | 29 | #133 | — |
| 176 | Moises: The Musician's AI App | `ai.moises` | 29 | #139 | — |
| 177 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 29 | #221 | — |
| 178 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 29 | #238 | — |
| 179 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 28 | #520 | — |
| 180 | Forum, a Facebook app | `com.facebook.ember` | 28 | #317 | — |
| 181 | Loklok：HD Movie&TV | `com.risa.umbra` | 28 | #486 | — |
| 182 | Nintendo Switch App | `com.nintendo.znca` | 28 | #184 | — |
| 183 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 28 | #302 | — |
| 184 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 28 | #632 | — |
| 185 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 28 | #516 | — |
| 186 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 28 | #644 | — |
| 187 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 27 | #464 | — |
| 188 | Fable: Track & Discuss Books | `co.fable.fable` | 27 | #203 | — |
| 189 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 190 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 191 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 27 | #92 | — |
| 192 | Bingers: TV & Movie Tracker | `app.bingers` | 26 | #636 | — |
| 193 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 26 | #496 | — |
| 194 | Google Chat | `com.google.android.apps.dynamite` | 26 | #239 | — |
| 195 | Google Go | `com.google.android.apps.searchlite` | 26 | #236 | — |
| 196 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 26 | #590 | — |
| 197 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 26 | #254 | — |
| 198 | V380 Pro | `com.macrovideo.v380pro` | 26 | #488 | — |
| 199 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 25 | #469 | — |
| 200 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 25 | #511 | — |
| 201 | Google Slides | `com.google.android.apps.docs.editors.slides` | 25 | #244 | — |
| 202 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 25 | #501 | — |
| 203 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 25 | #174 | ran |
| 204 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 25 | #229 | — |
| 205 | Widget Pro | `com.ayman.widget` | 25 | #598 | — |
| 206 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 24 | #485 | — |
| 207 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 24 | #606 | — |
| 208 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 209 | Expressive Island | `app.expressiveisland` | 24 | #1322 | — |
| 210 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 24 | #414 | — |
| 211 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 24 | #509 | — |
| 212 | Mango Languages Learning | `com.mango.android` | 24 | #410 | — |
| 213 | Microsoft Translator | `com.microsoft.translator` | 24 | #188 | — |
| 214 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 24 | #515 | — |
| 215 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 23 | #401 | — |
| 216 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 23 | #470 | — |
| 217 | Forest: Stay Focused | `cc.forestapp` | 23 | #295 | — |
| 218 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 23 | #260 | — |
| 219 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 220 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 23 | #383 | — |
| 221 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 23 | #309 | — |
| 222 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 23 | #307 | — |
| 223 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 23 | #225 | — |
| 224 | Shopee: Mua Sắm Online | `com.shopee.vn` | 23 | #303 | — |
| 225 | Starbucks | `com.starbucks.mobilecard` | 23 | #616 | — |
| 226 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 23 | #14 | — |
| 227 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 228 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 22 | #447 | — |
| 229 | Plato: Fun Multiplayer Games | `com.plato.android` | 22 | #530 | — |
| 230 | Samsung Members | `com.samsung.android.voc` | 22 | #228 | — |
| 231 | eFHUB™ 27 | `com.nova.peshub22` | 21 | #543 | — |
| 232 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 21 | #434 | — |
| 233 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 21 | #224 | — |
| 234 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 21 | #526 | — |
| 235 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 21 | #345 | — |
| 236 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 21 | #451 | — |
| 237 | Google Family Link | `com.google.android.apps.kids.familylink` | 20 | #247 | — |
| 238 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 20 | #237 | — |
| 239 | mymind | `com.mymind.access` | 20 | #304 | — |
| 240 | Preply: Language lessons | `com.preply` | 20 | #212 | — |
| 241 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 20 | #57 | — |
| 242 | Too Good To Go: End Food Waste | `com.app.tgtg` | 20 | #158 | — |
| 243 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 244 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 245 | UNiDAYS: Student Coupons | `com.myunidays` | 20 | #637 | — |
| 246 | Whering:Digital Closet Stylist | `com.whering.app` | 20 | #483 | — |
| 247 | Chord ai - learn any song | `com.chordai` | 19 | #456 | — |
| 248 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 19 | #330 | — |
| 249 | Cookie Clicker | `org.dashnet.cookieclicker` | 19 | #572 | — |
| 250 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 19 | #546 | — |
| 251 | Hik-Connect - for End User | `com.connect.enduser` | 19 | #36 | — |
| 252 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 253 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 19 | #32 | — |
| 254 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 255 | Carrion | `com.devolverdigital.carrion` | 18 | #497 | — |
| 256 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 18 | #450 | — |
| 257 | Falou - Fast language learning | `com.moymer.falou` | 18 | #80 | — |
| 258 | HiNative - Language Learning | `com.lang8.hinative` | 18 | #204 | — |
| 259 | Homescapes | `com.playrix.homescapes` | 18 | #343 | — |
| 260 | italki: learn any language | `com.italki.app` | 18 | #270 | — |
| 261 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 262 | Netto plus | `com.valuephone.vpnetto` | 18 | #373 | — |
| 263 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 264 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 265 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 18 | #398 | — |
| 266 | Remote Gamepad | `com.remotegamepad` | 18 | #594 | — |
| 267 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 17 | #84 | — |
| 268 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 17 | #332 | — |
| 269 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 270 | Kik — Messaging & Chat App | `kik.android` | 17 | #457 | — |
| 271 | SHEIN-Shopping Online | `com.zzkko` | 17 | #392 | — |
| 272 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 17 | #518 | — |
| 273 | Stimuler AI: English Fluency | `com.stimuler` | 17 | #478 | — |
| 274 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 275 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 16 | #633 | — |
| 276 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 16 | #258 | — |
| 277 | Shopee: Black Friday 2026 | `com.shopee.br` | 16 | #468 | — |
| 278 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 16 | #328 | — |
| 279 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 16 | #99 | — |
| 280 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 15 | #358 | — |
| 281 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 15 | #69 | — |
| 282 | AlfredCamera Home Security app | `com.ivuu` | 15 | #441 | — |
| 283 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 284 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 285 | Digital Wellbeing | `com.samsung.android.wellbeing` | 15 | #65 | — |
| 286 | DuoCards - Vocabulary Builder | `com.duocards.app` | 15 | #407 | — |
| 287 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 15 | #381 | — |
| 288 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 15 | #461 | — |
| 289 | Music Speed Changer | `com.smp.musicspeed` | 15 | #542 | — |
| 290 | Samsung Theme Park | `com.samsung.android.themedesigner` | 15 | #54 | — |
| 291 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 292 | Speak: Language Learning | `com.selabs.speak` | 15 | #78 | — |
| 293 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 14 | #403 | — |
| 294 | Atoms - from Atomic Habits | `app.getatoms.android` | 14 | #198 | — |
| 295 | Calculator | `com.miui.calculator` | 14 | #438 | — |
| 296 | EWA: Learn Languages | `com.ewa.ewaapp` | 14 | #444 | — |
| 297 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 298 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 299 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 300 | German Dictionary for Learners | `de.verbformen.app` | 14 | #463 | — |
| 301 | Home Connect | `com.bshg.homeconnect.android.release` | 14 | #37 | — |
| 302 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 14 | #614 | — |
| 303 | Meta Horizon | `com.oculus.twilight` | 14 | #335 | — |
| 304 | My Stocks Portfolio | `co.peeksoft.stocks` | 14 | #647 | — |
| 305 | Nice Catch | `com.samsung.android.app.goodcatch` | 14 | #56 | — |
| 306 | Oura | `com.ouraring.oura` | 14 | #163 | — |
| 307 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 14 | #432 | — |
| 308 | Samsung Cloud | `com.samsung.android.scloud` | 14 | #64 | — |
| 309 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 14 | #259 | — |
| 310 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 14 | #66 | — |
| 311 | Samsung NotiStar | `com.samsung.systemui.notilus` | 14 | #52 | — |
| 312 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 313 | Speak English with Loora AI | `com.loora.app` | 14 | #347 | — |
| 314 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 14 | #583 | — |
| 315 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 14 | #311 | — |
| 316 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 14 | #318 | — |
| 317 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 13 | #399 | — |
| 318 | Anonymous Chat / AnonChat | `io.anonchat` | 13 | #336 | — |
| 319 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 320 | Compress Image Size KB MB | `com.iloveimg` | 13 | #321 | — |
| 321 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 322 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 13 | #312 | — |
| 323 | HeeSay: LGBTQ+ Community | `com.blued.international` | 13 | #562 | — |
| 324 | JioGames: Play Cloud Games | `com.jio.jiogames` | 13 | #161 | — |
| 325 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 326 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 13 | #48 | — |
| 327 | Samsung Sound | `com.sec.android.av.samsungsound` | 13 | #223 | — |
| 328 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 13 | #667 | ran |
| 329 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 330 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 331 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 12 | #390 | — |
| 332 | AMap Global | `com.autonavi.minimap` | 12 | #310 | — |
| 333 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 12 | #605 | — |
| 334 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 335 | Bubble Screen Translate | `com.niven.translator` | 12 | #393 | — |
| 336 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 12 | #53 | — |
| 337 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 338 | Display Assistant | `com.samsung.android.displayassistant` | 12 | #51 | — |
| 339 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 12 | #33 | — |
| 340 | Financial Times: Business News | `com.ft.news` | 12 | #556 | — |
| 341 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 342 | Learn Languages with Music | `com.elasthink.lyricstraining` | 12 | #199 | — |
| 343 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 12 | #540 | — |
| 344 | McDonald's | `com.mcdonalds.mobileapp` | 12 | #209 | — |
| 345 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 346 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 347 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 12 | #333 | — |
| 348 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 12 | #230 | — |
| 349 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 12 | #55 | — |
| 350 | Sprechübung | `ai.englishcoach.intensiv` | 12 | #523 | — |
| 351 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 352 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 353 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 12 | #474 | — |
| 354 | Vigloo - Premier Short Dramas | `com.vigloo` | 12 | #652 | ran |
| 355 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 356 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 357 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 358 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 11 | #532 | — |
| 359 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 11 | #385 | — |
| 360 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 11 | #571 | — |
| 361 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 362 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 363 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 11 | #71 | — |
| 364 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 365 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 11 | #400 | — |
| 366 | Metronome Beats | `com.andymstone.metronome` | 11 | #448 | — |
| 367 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 368 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 11 | #601 | — |
| 369 | PS Remote Play | `com.playstation.remoteplay` | 11 | #182 | — |
| 370 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 11 | #180 | — |
| 371 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 11 | #554 | — |
| 372 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 373 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 374 | Samsung News | `com.samsung.android.app.spage` | 11 | #39 | — |
| 375 | Samsung Routines + | `com.samsung.android.app.routineplus` | 11 | #50 | — |
| 376 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 377 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 11 | #10 | — |
| 378 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 11 | #553 | — |
| 379 | VNeID | `com.vnid` | 11 | #294 | — |
| 380 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 10 | #186 | — |
| 381 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 10 | #371 | — |
| 382 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 383 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 10 | #623 | — |
| 384 | Drawboard PDF | `com.drawboard.pdf` | 10 | #1367 | — |
| 385 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 386 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 387 | Ethaf إتحاف | `com.ASC.Ethaaf` | 10 | #202 | — |
| 388 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 389 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 390 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 10 | #255 | — |
| 391 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 392 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 393 | MyJio: For Everything Jio | `com.jio.myjio` | 10 | #325 | — |
| 394 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 395 | Pentastic | `com.samsung.android.pentastic` | 10 | #67 | — |
| 396 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 10 | #179 | — |
| 397 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 398 | Tapas – Comics and Novels | `com.tapastic` | 10 | #83 | — |
| 399 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 10 | #498 | — |
| 400 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 401 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 10 | #429 | — |
| 402 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 403 | Yoga \| Down Dog | `com.downdogapp` | 10 | #618 | — |
| 404 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 405 | Al Quran Indonesia | `com.andi.alquran.id` | 9 | #477 | — |
| 406 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 407 | AT Theme Studio | `com.at.studio` | 9 | #1366 | — |
| 408 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 409 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 410 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 411 | Depop - Buy & Sell Clothes | `com.depop` | 9 | #565 | — |
| 412 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 9 | #442 | — |
| 413 | Dunk Shot | `com.ketchapp.dunkshot` | 9 | #625 | — |
| 414 | Govee Home | `com.govee.home` | 9 | #277 | — |
| 415 | Gumtree – Buy & Sell | `com.gumtree.android` | 9 | #216 | — |
| 416 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 417 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 9 | #91 | — |
| 418 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 419 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 420 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 421 | MusWall: Music Album Wallpaper | `com.automan.albumwallpaper` | 9 | #1328 | — |
| 422 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 9 | #344 | — |
| 423 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | ran |
| 424 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 425 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 426 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 9 | #73 | — |
| 427 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 9 | #63 | — |
| 428 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 429 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 430 | Root: Community Chat & Voice | `com.rootapp.mobile` | 9 | #422 | — |
| 431 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 432 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 433 | Samsung Tips | `com.samsung.android.app.tips` | 9 | #59 | — |
| 434 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 435 | Score! Hero | `com.firsttouchgames.story` | 9 | #665 | ran |
| 436 | Shuffles by Pinterest | `com.pinterest.shuffles` | 9 | #420 | — |
| 437 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 9 | #580 | — |
| 438 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 439 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 9 | #87 | — |
| 440 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 441 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 442 | Veicolo | `it.talimac.veicolo` | 9 | #1314 | ran |
| 443 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 9 | #376 | — |
| 444 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 8 | #278 | — |
| 445 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 446 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 447 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 448 | Find Me Gluten Free | `com.fmgf.free` | 8 | #454 | — |
| 449 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 450 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 8 | #528 | — |
| 451 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 8 | #1083 | ran |
| 452 | Gemini Notebook | `com.google.android.apps.labs.language.tailwind` | 8 | #1356 | ran |
| 453 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 454 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 455 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 456 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 8 | #263 | — |
| 457 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 8 | #642 | — |
| 458 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 8 | #194 | — |
| 459 | Mealbird: Macro Meal Planner | `app.mealbird` | 8 | #395 | — |
| 460 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 8 | #334 | — |
| 461 | Nest | `com.nest.android` | 8 | #279 | — |
| 462 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 463 | PlayStation Family | `com.playstation.ohana.android` | 8 | #181 | — |
| 464 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 465 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 8 | #219 | — |
| 466 | Randonautica | `com.randonautica.app` | 8 | #296 | — |
| 467 | Speech Recognition & Synthesis | `com.google.android.tts` | 8 | #121 | — |
| 468 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 469 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 8 | #103 | — |
| 470 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 471 | Tomb Raider Reloaded | `com.squareenix.oko` | 8 | #1332 | — |
| 472 | Voidpet Garden: Mental Health | `com.voidpet` | 8 | #90 | — |
| 473 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 474 | AccuRadio | `com.slipstream.accuradio` | 7 | #86 | — |
| 475 | Alta Daily: Digital AI Closet | `com.alta` | 7 | #218 | — |
| 476 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 477 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 478 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 479 | Deepstash: Smarter Every Day! | `com.deepstash` | 7 | #1363 | — |
| 480 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 481 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 482 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 483 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | ran |
| 484 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 485 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 486 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 487 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 488 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 489 | Masterstrap | `com.masterstrap.app` | 7 | #666 | ran |
| 490 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 491 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 492 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 493 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 494 | Save, earn, thrive with TOTUM | `com.totum.student` | 7 | #38 | — |
| 495 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 496 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 497 | Skool | `com.skool.skoolcommunities` | 7 | #88 | — |
| 498 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 499 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 500 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 7 | #79 | — |
| 501 | Whicons - White Icon Pack | `com.whicons.iconpack` | 7 | #196 | — |
| 502 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 503 | Another Page: Read to Unlock | `app.anotherpage` | 6 | #1373 | — |
| 504 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 505 | Emochi: Chat With Character | `com.flow.mobile` | 6 | #1317 | — |
| 506 | Fuji X Weekly — Film Recipes | `com.fujixweekly.FujiXWeekly` | 6 | #1339 | ran |
| 507 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 508 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 509 | INSMART Health | `com.lefu.insmart` | 6 | #170 | — |
| 510 | JBL Headphones | `jbl.stc.com` | 6 | #240 | — |
| 511 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 512 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 513 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 514 | mObywatel | `pl.nask.mobywatel` | 6 | #1360 | ran |
| 515 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 6 | #494 | — |
| 516 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
| 517 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 6 | #437 | — |
| 518 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 519 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 520 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 521 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 522 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 523 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 524 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 525 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 526 | zeta: AI Chat, Story, Play | `com.scatterlab.messenger` | 6 | #1354 | ran |
| 527 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 528 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | ran |
| 529 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 530 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 531 | Bump - real life is happening | `co.amo.android.location` | 5 | #1362 | — |
| 532 | Catholic Study Bible App | `org.lighthousecatholicmedia.lcmbible` | 5 | #1368 | — |
| 533 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 534 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 535 | Frameo: Share to photo frames | `net.frameo.app` | 5 | #1348 | ran |
| 536 | Friends – Raise AI Companions | `com.slay.pengu` | 5 | #1372 | — |
| 537 | Gold Digger FRVR | `com.frvr.golddigger` | 5 | #1370 | — |
| 538 | GoodShort - Short Dramas Hub | `com.newreading.goodreels` | 5 | #1326 | — |
| 539 | Hindu Calendar - Drik Panchang | `com.drikp.core` | 5 | #1365 | — |
| 540 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 541 | Influenster | `com.influenster` | 5 | #267 | — |
| 542 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 543 | Lotus Chess – Trainer | `com.lotuschess.app` | 5 | #1364 | — |
| 544 | Lumosity: Brain Training Games | `com.lumoslabs.lumosity` | 5 | #1369 | — |
| 545 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 546 | Pattern Health | `health.pattern.android` | 5 | #150 | — |
| 547 | PKP INTERCITY - Kupuj bilety | `pkp.ic.eicmobile` | 5 | #1359 | ran |
| 548 | POLREGIO - bilety kolejowe | `pl.polregio` | 5 | #1358 | ran |
| 549 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 550 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 551 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 552 | SMS Organizer | `com.microsoft.android.smsorganizer` | 5 | #1371 | — |
| 553 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 5 | #201 | — |
| 554 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 555 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 556 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 5 | #423 | — |
| 557 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 5 | #6 | — |
| 558 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 559 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 560 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 561 | BitLife | `com.candywriter.bitlife` | 4 | #1338 | ran |
<!-- AI_PATCH_RANKING_END -->