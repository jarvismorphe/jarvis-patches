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
| 1 | AdGuard VPN — private proxy | `com.adguard.vpn` | 543 | #646 | — |
| 2 | 8 Ball Pool | `com.miniclip.eightballpool` | 342 | #1351 | ran |
| 3 | FL Studio Mobile | `com.imageline.FLM` | 306 | #568 | — |
| 4 | Balatro | `com.playstack.balatro.android` | 298 | #570 | ran |
| 5 | DeepL Translate | `com.deepl.mobiletranslator` | 286 | #387 | — |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 284 | #1352 | ran |
| 7 | Geometry Dash | `com.robtopx.geometryjump` | 265 | #551 | ran |
| 8 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 253 | #274 | — |
| 9 | Signal Private Messenger | `org.thoughtcrime.securesms` | 231 | #379 | — |
| 10 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 219 | #487 | — |
| 11 | Google Translate | `com.google.android.apps.translate` | 219 | #337 | — |
| 12 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 202 | #525 | ran |
| 13 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 196 | #413 | — |
| 14 | TP-Link Tapo | `com.tplink.iot` | 194 | #620 | ran |
| 15 | Google Lens | `com.google.ar.lens` | 189 | #248 | — |
| 16 | Snapseed | `com.niksoftware.snapseed` | 183 | #299 | — |
| 17 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 178 | #560 | — |
| 18 | Temp Mail - Temporary Email | `com.tempmail` | 178 | #1349 | ran |
| 19 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 175 | #427 | — |
| 20 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 170 | #440 | ran |
| 21 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 169 | #355 | — |
| 22 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 166 | #490 | — |
| 23 | AdGuard Mail & Temp Mail | `com.adguard.email` | 143 | #613 | — |
| 24 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 138 | #574 | — |
| 25 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 134 | #439 | — |
| 26 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 129 | #402 | — |
| 27 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 128 | #241 | — |
| 28 | Notion: AI Workspace | `notion.id` | 127 | #290 | — |
| 29 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 125 | #631 | — |
| 30 | Character AI: Chat, Talk, Text | `ai.character.app` | 122 | #507 | — |
| 31 | Google Assistant | `com.google.android.apps.googleassistant` | 118 | #233 | — |
| 32 | YouTube Studio | `com.google.android.apps.youtube.creator` | 117 | #391 | — |
| 33 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 116 | #397 | — |
| 34 | Dead Cells | `com.playdigious.deadcells.mobile` | 115 | #435 | — |
| 35 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 113 | #189 | ran |
| 36 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 110 | #519 | — |
| 37 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 110 | #491 | ran |
| 38 | Wallpaper Engine | `io.wallpaperengine.weclient` | 110 | #185 | ran |
| 39 | Google Keep - Notes and lists | `com.google.android.keep` | 106 | #272 | — |
| 40 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 103 | #495 | ran |
| 41 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 102 | #479 | ran |
| 42 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 98 | #576 | — |
| 43 | TuneIn Radio: Music & Sports | `tunein.player` | 98 | #1350 | ran |
| 44 | Udemy - Online Courses | `com.udemy.android` | 98 | #168 | — |
| 45 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 94 | #626 | — |
| 46 | Photoroom: AI Photo & Video | `com.photoroom.app` | 93 | #539 | — |
| 47 | Ludo King® | `com.ludo.king` | 92 | #377 | — |
| 48 | Wallpapers | `com.google.android.apps.wallpaper` | 92 | #416 | — |
| 49 | Brawl Stars | `com.supercell.brawlstars` | 90 | #425 | — |
| 50 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 89 | #577 | — |
| 51 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 87 | #587 | — |
| 52 | Google Docs | `com.google.android.apps.docs.editors.docs` | 86 | #252 | — |
| 53 | addy.io | `host.stjin.anonaddy` | 85 | #323 | — |
| 54 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 85 | #314 | — |
| 55 | Zomato: Food Delivery & Dining | `com.application.zomato` | 85 | #628 | — |
| 56 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 84 | #597 | — |
| 57 | Aloha Browser - Private VPN | `com.aloha.browser` | 83 | #1353 | ran |
| 58 | Uber: Rides, eats, hotels | `com.ubercab` | 82 | #346 | — |
| 59 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 80 | #538 | — |
| 60 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 78 | #608 | — |
| 61 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 62 | Kagi | `com.kagi.search` | 76 | #322 | — |
| 63 | Getcontact | `app.source.getcontact` | 75 | #634 | — |
| 64 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 74 | #545 | — |
| 65 | Google Meet | `com.google.android.apps.tachyon` | 73 | #596 | — |
| 66 | Gallery | `com.google.android.apps.photosgo` | 70 | #235 | — |
| 67 | Google Earth | `com.google.earth` | 70 | #245 | — |
| 68 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 69 | #481 | — |
| 69 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 69 | #599 | — |
| 70 | Xiaomi Home | `com.xiaomi.smarthome` | 69 | #380 | — |
| 71 | Stumble Guys | `com.kitkagames.fallbuddies` | 68 | #367 | — |
| 72 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 67 | #285 | — |
| 73 | Steam Link | `com.valvesoftware.steamlink` | 67 | #284 | — |
| 74 | KMPlayer - All Video Player | `com.kmplayer` | 66 | #615 | — |
| 75 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 64 | #433 | — |
| 76 | Coursera: Grow your career | `org.coursera.android` | 63 | #176 | — |
| 77 | Vinted: Shop & sell pre-loved | `fr.vinted` | 63 | #426 | ran |
| 78 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 63 | #629 | — |
| 79 | BALL x PIT | `com.devolverdigital.ballxpit` | 62 | #522 | — |
| 80 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 62 | #593 | — |
| 81 | Blitzer.de PRO | `de.blitzer.plus` | 60 | #465 | — |
| 82 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 59 | #342 | — |
| 83 | Amazon Kindle: Reading App | `com.amazon.kindle` | 58 | #220 | — |
| 84 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 58 | #210 | — |
| 85 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 58 | #591 | — |
| 86 | eFootBase: DB & Community | `com.wildpluto.efbase` | 57 | #592 | — |
| 87 | Evo Pop | `com.zeptolab.evopop` | 57 | #110 | — |
| 88 | Felicity Music Player (Trial) | `app.simple.felicity` | 57 | #627 | — |
| 89 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 57 | #149 | — |
| 90 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 57 | #635 | — |
| 91 | Google Tasks | `com.google.android.apps.tasks` | 56 | #243 | — |
| 92 | Mobolist: Phone Prices & Specs | `com.mobolist` | 56 | #586 | — |
| 93 | Anker soundcore | `com.oceanwing.soundcore` | 54 | #430 | — |
| 94 | Google Cloud | `com.google.android.apps.cloudconsole` | 54 | #232 | — |
| 95 | Grow Empire: Rome | `com.empire.grow.rome` | 54 | #143 | — |
| 96 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 53 | #622 | — |
| 97 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 53 | #506 | — |
| 98 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 53 | #555 | — |
| 99 | Radio Garden | `com.jonathanpuckey.radiogarden` | 53 | #160 | — |
| 100 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 53 | #567 | — |
| 101 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 52 | #524 | — |
| 102 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 52 | #624 | — |
| 103 | Calculator | `com.google.android.calculator` | 51 | #234 | — |
| 104 | Qobuz: Music & Editorial | `com.qobuz.music` | 51 | #419 | — |
| 105 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 51 | #34 | — |
| 106 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 50 | #386 | — |
| 107 | Instant Mail - disposable mail | `com.temporary.email.pro` | 50 | #643 | — |
| 108 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 49 | #499 | — |
| 109 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 49 | #513 | — |
| 110 | Clock | `com.google.android.deskclock` | 48 | #362 | — |
| 111 | Google’s Find Hub | `com.google.android.apps.adm` | 48 | #251 | — |
| 112 | METROV Launcher | `com.tuzkituan.metrov` | 48 | #473 | — |
| 113 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 47 | #406 | — |
| 114 | Google Classroom | `com.google.android.apps.classroom` | 46 | #249 | — |
| 115 | Last.fm | `fm.last.android` | 46 | #308 | — |
| 116 | Readle: Learn Languages Daily | `com.langster.languages` | 45 | #480 | — |
| 117 | rednote | `com.xingin.xhs` | 45 | #378 | — |
| 118 | 魔法使いの夜 | `com.aniplex.mahoyo` | 45 | #293 | — |
| 119 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 44 | #155 | — |
| 120 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 43 | #529 | — |
| 121 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 43 | #589 | — |
| 122 | Friday Night Funkin' | `me.funkin.fnf` | 43 | #559 | — |
| 123 | Indeed Job Search | `com.indeed.android.jobsearch` | 43 | #206 | — |
| 124 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 42 | #175 | — |
| 125 | HelloTalk - Learn Languages | `com.hellotalk` | 42 | #409 | — |
| 126 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 42 | #384 | — |
| 127 | stats.fm for Spotify | `dev.netlob.spotistats` | 42 | #167 | — |
| 128 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 41 | #648 | — |
| 129 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 41 | #250 | — |
| 130 | Meta AI | `com.facebook.stella` | 41 | #109 | — |
| 131 | RaiPlay | `it.rainet` | 41 | #459 | — |
| 132 | Vice 6 Companion | `com.vice6.companion` | 41 | #298 | — |
| 133 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 40 | #45 | — |
| 134 | HoYoLAB | `com.mihoyo.hoyolab` | 40 | #316 | — |
| 135 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 40 | #353 | — |
| 136 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 40 | #122 | — |
| 137 | StoryGraph | `com.thestorygraph.thestorygraph` | 40 | #159 | — |
| 138 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 39 | #443 | — |
| 139 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 39 | #404 | — |
| 140 | Electrical Calculations | `it.Ettore.calcolielettrici` | 39 | #288 | — |
| 141 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 39 | #146 | — |
| 142 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 39 | #147 | — |
| 143 | CARROT Weather | `com.grailr.carrotweather` | 38 | #1380 | — |
| 144 | Aloha Browser (Beta) | `com.alohamobile.browser` | 37 | #453 | — |
| 145 | Electrical Cost | `it.Ettore.spesaelettrica` | 37 | #47 | — |
| 146 | Link to Windows | `com.microsoft.appmanager` | 37 | #125 | — |
| 147 | Microsoft Authenticator | `com.azure.authenticator` | 37 | #133 | — |
| 148 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 149 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 36 | #331 | — |
| 150 | RaspController | `it.Ettore.raspcontroller` | 36 | #44 | — |
| 151 | SonarFace | `it.ettoregallina.sonarface` | 35 | #42 | — |
| 152 | ArduController | `it.Ettore.arducontroller` | 34 | #43 | — |
| 153 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 34 | #46 | — |
| 154 | Moises: The Musician's AI App | `ai.moises` | 34 | #139 | — |
| 155 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 34 | #289 | — |
| 156 | Slice & Dice | `com.com.tann.dice` | 34 | #503 | — |
| 157 | Widget Pro | `com.ayman.widget` | 34 | #598 | — |
| 158 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 33 | #520 | — |
| 159 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 33 | #492 | — |
| 160 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 33 | #350 | — |
| 161 | Redact: Delete Tweets & Posts | `dev.redact.app` | 33 | #431 | — |
| 162 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 33 | #301 | — |
| 163 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 33 | #418 | — |
| 164 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 33 | #510 | — |
| 165 | Zepp | `com.huami.watch.hmwatchmanager` | 33 | #458 | — |
| 166 | Any.do - To do list & Calendar | `com.anydo` | 32 | #585 | — |
| 167 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 32 | #445 | — |
| 168 | Expressive Island | `app.expressiveisland` | 32 | #1322 | — |
| 169 | LightElf | `com.canwin.lightelf` | 32 | #40 | — |
| 170 | Microsoft Translator | `com.microsoft.translator` | 32 | #188 | — |
| 171 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 32 | #489 | — |
| 172 | Nintendo Switch App | `com.nintendo.znca` | 32 | #184 | — |
| 173 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 32 | #221 | — |
| 174 | Shopee Indonesia | `com.shopee.id` | 32 | #505 | — |
| 175 | Windy.app - Enhanced forecast | `co.windyapp.android` | 32 | #610 | — |
| 176 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 32 | #238 | — |
| 177 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 178 | Google Go | `com.google.android.apps.searchlite` | 31 | #236 | — |
| 179 | Health Connect | `com.google.android.apps.healthdata` | 31 | #246 | — |
| 180 | lares 4.0 | `it.kseniasecurity.lares4` | 31 | #41 | — |
| 181 | Loklok：HD Movie&TV | `com.risa.umbra` | 31 | #486 | — |
| 182 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 31 | #370 | — |
| 183 | Fable: Track & Discuss Books | `co.fable.fable` | 30 | #203 | — |
| 184 | Forum, a Facebook app | `com.facebook.ember` | 30 | #317 | — |
| 185 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 30 | #590 | — |
| 186 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 30 | #516 | — |
| 187 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 29 | #464 | — |
| 188 | Mango Languages Learning | `com.mango.android` | 29 | #410 | — |
| 189 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 29 | #579 | — |
| 190 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 29 | #302 | — |
| 191 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 29 | #174 | ran |
| 192 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 29 | #644 | — |
| 193 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 28 | #511 | — |
| 194 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 28 | #496 | — |
| 195 | Google Chat | `com.google.android.apps.dynamite` | 28 | #239 | — |
| 196 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 28 | #254 | — |
| 197 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 28 | #632 | — |
| 198 | Bingers: TV & Movie Tracker | `app.bingers` | 27 | #636 | — |
| 199 | Forest: Stay Focused | `cc.forestapp` | 27 | #295 | — |
| 200 | Google Slides | `com.google.android.apps.docs.editors.slides` | 27 | #244 | — |
| 201 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 202 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 27 | #92 | — |
| 203 | V380 Pro | `com.macrovideo.v380pro` | 27 | #488 | — |
| 204 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 26 | #469 | — |
| 205 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 26 | #470 | — |
| 206 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 26 | #414 | — |
| 207 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 26 | #501 | — |
| 208 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 26 | #447 | — |
| 209 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 26 | #14 | — |
| 210 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 26 | #229 | — |
| 211 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 25 | #485 | — |
| 212 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 25 | #606 | — |
| 213 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 25 | #300 | — |
| 214 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 25 | #383 | — |
| 215 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 25 | #509 | — |
| 216 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 25 | #515 | — |
| 217 | Plato: Fun Multiplayer Games | `com.plato.android` | 25 | #530 | — |
| 218 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 25 | #225 | — |
| 219 | Shopee: Mua Sắm Online | `com.shopee.vn` | 25 | #303 | — |
| 220 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 24 | #401 | — |
| 221 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 24 | #260 | — |
| 222 | ITVX | `air.ITVMobilePlayer` | 24 | #640 | — |
| 223 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 24 | #309 | — |
| 224 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 24 | #307 | — |
| 225 | Samsung Members | `com.samsung.android.voc` | 24 | #228 | — |
| 226 | Starbucks | `com.starbucks.mobilecard` | 24 | #616 | — |
| 227 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 23 | #434 | — |
| 228 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 23 | #224 | — |
| 229 | Hik-Connect - for End User | `com.connect.enduser` | 23 | #36 | — |
| 230 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 23 | #526 | — |
| 231 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 23 | #57 | — |
| 232 | Too Good To Go: End Food Waste | `com.app.tgtg` | 23 | #158 | — |
| 233 | Whering:Digital Closet Stylist | `com.whering.app` | 23 | #483 | — |
| 234 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 23 | #451 | — |
| 235 | eFHUB™ 27 | `com.nova.peshub22` | 22 | #543 | — |
| 236 | Falou - Fast language learning | `com.moymer.falou` | 22 | #80 | — |
| 237 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 238 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 22 | #32 | — |
| 239 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 21 | #84 | — |
| 240 | Google Family Link | `com.google.android.apps.kids.familylink` | 21 | #247 | — |
| 241 | Homescapes | `com.playrix.homescapes` | 21 | #343 | — |
| 242 | mymind | `com.mymind.access` | 21 | #304 | — |
| 243 | Twilio Authy Authenticator | `com.authy.authy` | 21 | #214 | — |
| 244 | UNiDAYS: Student Coupons | `com.myunidays` | 21 | #637 | — |
| 245 | Cookie Clicker | `org.dashnet.cookieclicker` | 20 | #572 | — |
| 246 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 20 | #546 | — |
| 247 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 20 | #633 | — |
| 248 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 20 | #237 | — |
| 249 | Preply: Language lessons | `com.preply` | 20 | #212 | — |
| 250 | Stimuler AI: English Fluency | `com.stimuler` | 20 | #478 | — |
| 251 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 252 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 19 | #164 | — |
| 253 | Carrion | `com.devolverdigital.carrion` | 19 | #497 | — |
| 254 | Chord ai - learn any song | `com.chordai` | 19 | #456 | — |
| 255 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 19 | #330 | — |
| 256 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 19 | #450 | — |
| 257 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 19 | #187 | — |
| 258 | McDonald's | `com.mcdonalds.mobileapp` | 19 | #209 | — |
| 259 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 260 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 19 | #368 | — |
| 261 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 19 | #398 | — |
| 262 | Remote Gamepad | `com.remotegamepad` | 19 | #594 | — |
| 263 | Speak: Language Learning | `com.selabs.speak` | 19 | #78 | — |
| 264 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 19 | #667 | ran |
| 265 | HiNative - Language Learning | `com.lang8.hinative` | 18 | #204 | — |
| 266 | italki: learn any language | `com.italki.app` | 18 | #270 | — |
| 267 | Kik — Messaging & Chat App | `kik.android` | 18 | #457 | — |
| 268 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 269 | Netto plus | `com.valuephone.vpnetto` | 18 | #373 | — |
| 270 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 271 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 18 | #258 | — |
| 272 | Shopee: Black Friday 2026 | `com.shopee.br` | 18 | #468 | — |
| 273 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 18 | #518 | — |
| 274 | AlfredCamera Home Security app | `com.ivuu` | 17 | #441 | — |
| 275 | Daily Mail: Breaking News | `com.dailymail.online` | 17 | #561 | — |
| 276 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 17 | #332 | — |
| 277 | Gemini Notebook | `com.google.android.apps.labs.language.tailwind` | 17 | #1356 | ran |
| 278 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 17 | #259 | — |
| 279 | Samsung Theme Park | `com.samsung.android.themedesigner` | 17 | #54 | — |
| 280 | SHEIN-Shopping Online | `com.zzkko` | 17 | #392 | — |
| 281 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 17 | #10 | — |
| 282 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 17 | #99 | — |
| 283 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 16 | #358 | — |
| 284 | Atoms - from Atomic Habits | `app.getatoms.android` | 16 | #198 | — |
| 285 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 16 | #621 | — |
| 286 | Digital Wellbeing | `com.samsung.android.wellbeing` | 16 | #65 | — |
| 287 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 16 | #461 | — |
| 288 | Music Speed Changer | `com.smp.musicspeed` | 16 | #542 | — |
| 289 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 16 | #328 | — |
| 290 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 16 | #583 | — |
| 291 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 15 | #403 | — |
| 292 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 15 | #390 | — |
| 293 | AMap Global | `com.autonavi.minimap` | 15 | #310 | — |
| 294 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 295 | Compress Image Size KB MB | `com.iloveimg` | 15 | #321 | — |
| 296 | DuoCards - Vocabulary Builder | `com.duocards.app` | 15 | #407 | — |
| 297 | EWA: Learn Languages | `com.ewa.ewaapp` | 15 | #444 | — |
| 298 | Farm Heroes Saga | `com.king.farmheroessaga` | 15 | #417 | — |
| 299 | Friends – Raise AI Companions | `com.slay.pengu` | 15 | #1372 | — |
| 300 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 15 | #381 | — |
| 301 | Meta Horizon | `com.oculus.twilight` | 15 | #335 | — |
| 302 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 15 | #66 | — |
| 303 | Samsung NotiStar | `com.samsung.systemui.notilus` | 15 | #52 | — |
| 304 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 305 | Taobao | `com.taobao.taobao` | 15 | #411 | — |
| 306 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 15 | #311 | — |
| 307 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 15 | #318 | — |
| 308 | Anonymous Chat / AnonChat | `io.anonchat` | 14 | #336 | — |
| 309 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 14 | #292 | — |
| 310 | Calculator | `com.miui.calculator` | 14 | #438 | — |
| 311 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 14 | #33 | — |
| 312 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 14 | #312 | — |
| 313 | Financial Times: Business News | `com.ft.news` | 14 | #556 | — |
| 314 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 315 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 316 | German Dictionary for Learners | `de.verbformen.app` | 14 | #463 | — |
| 317 | Home Connect | `com.bshg.homeconnect.android.release` | 14 | #37 | — |
| 318 | JioGames: Play Cloud Games | `com.jio.jiogames` | 14 | #161 | — |
| 319 | Learn Languages with Music | `com.elasthink.lyricstraining` | 14 | #199 | — |
| 320 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 14 | #614 | — |
| 321 | My Stocks Portfolio | `co.peeksoft.stocks` | 14 | #647 | — |
| 322 | Nice Catch | `com.samsung.android.app.goodcatch` | 14 | #56 | — |
| 323 | Oura | `com.ouraring.oura` | 14 | #163 | — |
| 324 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 14 | #432 | — |
| 325 | Samsung Cloud | `com.samsung.android.scloud` | 14 | #64 | — |
| 326 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 14 | #55 | — |
| 327 | Samsung Sound | `com.sec.android.av.samsungsound` | 14 | #223 | — |
| 328 | Speak English with Loora AI | `com.loora.app` | 14 | #347 | — |
| 329 | Tapas – Comics and Novels | `com.tapastic` | 14 | #83 | — |
| 330 | Tor Browser | `org.torproject.torbrowser` | 14 | #1386 | — |
| 331 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 14 | #641 | — |
| 332 | Vigloo - Premier Short Dramas | `com.vigloo` | 14 | #652 | ran |
| 333 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 14 | #339 | — |
| 334 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 13 | #399 | — |
| 335 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 336 | HeeSay: LGBTQ+ Community | `com.blued.international` | 13 | #562 | — |
| 337 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 13 | #71 | — |
| 338 | Metronome Beats | `com.andymstone.metronome` | 13 | #448 | — |
| 339 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 13 | #207 | — |
| 340 | PS Remote Play | `com.playstation.remoteplay` | 13 | #182 | — |
| 341 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 13 | #333 | — |
| 342 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 343 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 13 | #230 | — |
| 344 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 13 | #48 | — |
| 345 | Samsung Routines + | `com.samsung.android.app.routineplus` | 13 | #50 | — |
| 346 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 12 | #208 | — |
| 347 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 12 | #532 | — |
| 348 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 12 | #605 | — |
| 349 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 350 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 12 | #385 | — |
| 351 | Bubble Screen Translate | `com.niven.translator` | 12 | #393 | — |
| 352 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 12 | #53 | — |
| 353 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 354 | Display Assistant | `com.samsung.android.displayassistant` | 12 | #51 | — |
| 355 | Drawboard PDF | `com.drawboard.pdf` | 12 | #1367 | — |
| 356 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 12 | #255 | — |
| 357 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 358 | Kickstarter | `com.kickstarter.kickstarter` | 12 | #266 | — |
| 359 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 12 | #540 | — |
| 360 | Mullvad VPN | `net.mullvad.mullvadvpn` | 12 | #1388 | — |
| 361 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 362 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 12 | #94 | ran |
| 363 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 12 | #180 | — |
| 364 | Sprechübung | `ai.englishcoach.intensiv` | 12 | #523 | — |
| 365 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 366 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 12 | #474 | — |
| 367 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 368 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 369 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 11 | #571 | — |
| 370 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 371 | Emochi: Chat With Character | `com.flow.mobile` | 11 | #1317 | — |
| 372 | Ethaf إتحاف | `com.ASC.Ethaaf` | 11 | #202 | — |
| 373 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 11 | #536 | — |
| 374 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 11 | #306 | — |
| 375 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 376 | Gold Digger FRVR | `com.frvr.golddigger` | 11 | #1370 | — |
| 377 | Gumtree – Buy & Sell | `com.gumtree.android` | 11 | #216 | — |
| 378 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 11 | #612 | — |
| 379 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 11 | #475 | — |
| 380 | K MANGA | `com.kodansha.kmanga` | 11 | #504 | — |
| 381 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 11 | #400 | — |
| 382 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 11 | #344 | — |
| 383 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 384 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 11 | #601 | — |
| 385 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 11 | #179 | — |
| 386 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 11 | #554 | — |
| 387 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 388 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 389 | Samsung News | `com.samsung.android.app.spage` | 11 | #39 | — |
| 390 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 391 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 11 | #429 | — |
| 392 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 11 | #553 | — |
| 393 | VNeID | `com.vnid` | 11 | #294 | — |
| 394 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 11 | #376 | — |
| 395 | Alright Messages | `dev.goodwy.messages` | 10 | #1392 | — |
| 396 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 10 | #186 | — |
| 397 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 10 | #371 | — |
| 398 | CapCut Pad | `com.lemon.ccpadpro` | 10 | #1381 | — |
| 399 | Capybara Go! | `com.habby.capybara` | 10 | #548 | — |
| 400 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 401 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 10 | #550 | — |
| 402 | Depop - Buy & Sell Clothes | `com.depop` | 10 | #565 | — |
| 403 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 10 | #623 | — |
| 404 | Dunk Shot | `com.ketchapp.dunkshot` | 10 | #625 | — |
| 405 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 406 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 407 | Govee Home | `com.govee.home` | 10 | #277 | — |
| 408 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 10 | #319 | — |
| 409 | InstAddr | `air.kukulive.mailnow` | 10 | #1376 | — |
| 410 | MyJio: For Everything Jio | `com.jio.myjio` | 10 | #325 | — |
| 411 | NFC Tools | `com.wakdev.wdnfc` | 10 | #1383 | — |
| 412 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 413 | Pentastic | `com.samsung.android.pentastic` | 10 | #67 | — |
| 414 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 10 | #145 | — |
| 415 | Root: Community Chat & Voice | `com.rootapp.mobile` | 10 | #422 | — |
| 416 | Shuffles by Pinterest | `com.pinterest.shuffles` | 10 | #420 | — |
| 417 | Speech Recognition & Synthesis | `com.google.android.tts` | 10 | #121 | — |
| 418 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 10 | #580 | — |
| 419 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 10 | #578 | — |
| 420 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 10 | #498 | — |
| 421 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 10 | #87 | — |
| 422 | Tomb Raider Reloaded | `com.squareenix.oko` | 10 | #1332 | — |
| 423 | Tor VPN Beta | `org.torproject.vpn` | 10 | #1389 | — |
| 424 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 425 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 426 | Yoga \| Down Dog | `com.downdogapp` | 10 | #618 | — |
| 427 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 428 | Al Quran Indonesia | `com.andi.alquran.id` | 9 | #477 | — |
| 429 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 430 | Alright Calendar | `dev.goodwy.calendar` | 9 | #1393 | — |
| 431 | Alright Contacts | `dev.goodwy.contacts` | 9 | #1391 | — |
| 432 | Alright Files | `dev.goodwy.filemanager` | 9 | #1394 | — |
| 433 | Audio Remote | `com.samsung.samsungband` | 9 | #60 | — |
| 434 | BritBox: Home of British TV | `com.britbox.us` | 9 | #85 | — |
| 435 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 436 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 437 | Deepstash: Smarter Every Day! | `com.deepstash` | 9 | #1363 | — |
| 438 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 9 | #442 | — |
| 439 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 9 | #1083 | ran |
| 440 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 9 | #263 | — |
| 441 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 9 | #642 | — |
| 442 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 9 | #91 | — |
| 443 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 444 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 445 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 446 | MusWall: Music Album Wallpaper | `com.automan.albumwallpaper` | 9 | #1328 | — |
| 447 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 9 | #334 | — |
| 448 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 449 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 450 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 9 | #70 | — |
| 451 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 9 | #73 | — |
| 452 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 9 | #63 | — |
| 453 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 454 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 455 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 456 | Samsung Tips | `com.samsung.android.app.tips` | 9 | #59 | — |
| 457 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 458 | Score! Hero | `com.firsttouchgames.story` | 9 | #665 | ran |
| 459 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 9 | #533 | — |
| 460 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 9 | #103 | — |
| 461 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 462 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 463 | Veicolo | `it.talimac.veicolo` | 9 | #1314 | ran |
| 464 | Voidpet Garden: Mental Health | `com.voidpet` | 9 | #90 | — |
| 465 | YouVersion Bible App + Audio | `com.sirma.mobile.bible.android` | 9 | #1385 | — |
| 466 | AccuRadio | `com.slipstream.accuradio` | 8 | #86 | — |
| 467 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 8 | #278 | — |
| 468 | Alright Calculator | `dev.goodwy.math` | 8 | #1395 | — |
| 469 | Alright Voice Recorder | `dev.goodwy.voicerecorder` | 8 | #1396 | — |
| 470 | Alta Daily: Digital AI Closet | `com.alta` | 8 | #218 | — |
| 471 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 8 | #484 | — |
| 472 | DraStic | `com.dsemu.drastic` | 8 | #74 | — |
| 473 | Eventbrite App | `com.eventbrite.attendee` | 8 | #215 | — |
| 474 | FAST Speed Test | `com.netflix.Speedtest` | 8 | #1399 | — |
| 475 | Find Me Gluten Free | `com.fmgf.free` | 8 | #454 | — |
| 476 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 477 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 8 | #528 | — |
| 478 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 8 | #375 | — |
| 479 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 480 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 481 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 8 | #194 | — |
| 482 | Lumosity: Brain Training Games | `com.lumoslabs.lumosity` | 8 | #1369 | — |
| 483 | Mealbird: Macro Meal Planner | `app.mealbird` | 8 | #395 | — |
| 484 | Nest | `com.nest.android` | 8 | #279 | — |
| 485 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 486 | PlayStation Family | `com.playstation.ohana.android` | 8 | #181 | — |
| 487 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 8 | #148 | — |
| 488 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 8 | #219 | — |
| 489 | Randonautica | `com.randonautica.app` | 8 | #296 | — |
| 490 | Skool | `com.skool.skoolcommunities` | 8 | #88 | — |
| 491 | Spoke Route Planner | `com.underwood.route_optimiser` | 8 | #584 | — |
| 492 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 493 | zeta: AI Chat, Story, Play | `com.scatterlab.messenger` | 8 | #1354 | ran |
| 494 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 495 | Alright Phone | `dev.goodwy.phone` | 7 | #1390 | — |
| 496 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 497 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 498 | djay - DJ App & AI Mixer | `com.algoriddim.djay_free` | 7 | #1378 | — |
| 499 | GoodShort - Short Dramas Hub | `com.newreading.goodreels` | 7 | #1326 | — |
| 500 | Google Flow | `com.google.android.apps.labs.whisk` | 7 | #1384 | — |
| 501 | Hindu Calendar - Drik Panchang | `com.drikp.core` | 7 | #1365 | — |
| 502 | JBL Headphones | `jbl.stc.com` | 7 | #240 | — |
| 503 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | ran |
| 504 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 505 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 506 | Krakio: Daily Trivia Dive | `com.krillion.app` | 7 | #424 | — |
| 507 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 508 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 509 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 510 | Masterstrap | `com.masterstrap.app` | 7 | #666 | ran |
| 511 | Melolo - Short Dramas & Reels | `com.worldance.drama` | 7 | #1377 | — |
| 512 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 7 | #494 | — |
| 513 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 514 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 515 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 7 | #421 | — |
| 516 | Rain Alarm | `de.mdiener.rain.usa` | 7 | #581 | — |
| 517 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 518 | Save, earn, thrive with TOTUM | `com.totum.student` | 7 | #38 | — |
| 519 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 520 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 521 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 7 | #201 | — |
| 522 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 523 | TrainPal - Cheap Train Tickets | `com.pal.train` | 7 | #153 | — |
| 524 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 7 | #79 | — |
| 525 | Whicons - White Icon Pack | `com.whicons.iconpack` | 7 | #196 | — |
| 526 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 527 | Yousician: Learn & Play Guitar | `com.yousician.yousician` | 7 | #1374 | — |
| 528 | Another Page: Read to Unlock | `app.anotherpage` | 6 | #1373 | — |
| 529 | Catholic Study Bible App | `org.lighthousecatholicmedia.lcmbible` | 6 | #1368 | — |
| 530 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 531 | Frameo: Share to photo frames | `net.frameo.app` | 6 | #1348 | ran |
| 532 | Fuji X Weekly — Film Recipes | `com.fujixweekly.FujiXWeekly` | 6 | #1339 | ran |
| 533 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 534 | Giant Boulder of Death | `com.pikpok.gbod` | 6 | #1397 | — |
| 535 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 536 | Influenster | `com.influenster` | 6 | #267 | — |
| 537 | INSMART Health | `com.lefu.insmart` | 6 | #170 | — |
| 538 | InviZible Pro: Tor & Firewall | `pan.alexander.tordnscrypt.gp` | 6 | #1398 | — |
| 539 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 540 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 541 | Lotus Chess – Trainer | `com.lotuschess.app` | 6 | #1364 | — |
| 542 | Lowcost VPN | `com.lowcostvpn` | 6 | #1400 | — |
| 543 | Mob Control | `com.vincentb.MobControl` | 6 | #1382 | — |
| 544 | mObywatel | `pl.nask.mobywatel` | 6 | #1360 | ran |
| 545 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
| 546 | Pattern Health | `health.pattern.android` | 6 | #150 | — |
| 547 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 6 | #437 | — |
| 548 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 6 | #152 | — |
| 549 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 550 | SMS Organizer | `com.microsoft.android.smsorganizer` | 6 | #1371 | — |
| 551 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 552 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 553 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 554 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 555 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 6 | #423 | — |
| 556 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 6 | #6 | — |
| 557 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 6 | #213 | — |
| 558 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 559 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | ran |
| 560 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 561 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 562 | Bump - real life is happening | `co.amo.android.location` | 5 | #1362 | — |
| 563 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 564 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 565 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 566 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 567 | Kea: Button Remapper | `com.techiboystudios.kea` | 5 | #1375 | — |
| 568 | Lj Video Downloader (m3u8,mp4) | `com.leavjenn.m3u8downloader` | 5 | #1401 | — |
| 569 | mewatch: Watch Video, Movies | `sg.mediacorp.android` | 5 | #1387 | — |
| 570 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 571 | PKP INTERCITY - Kupuj bilety | `pkp.ic.eicmobile` | 5 | #1359 | ran |
| 572 | POLREGIO - bilety kolejowe | `pl.polregio` | 5 | #1358 | ran |
| 573 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 574 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 575 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 576 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 577 | Tower War - Tactical Conquest | `games.vaveda.militaryoverturn` | 5 | #1402 | — |
| 578 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 579 | BitLife | `com.candywriter.bitlife` | 4 | #1338 | ran |
<!-- AI_PATCH_RANKING_END -->