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
| 1 | AdGuard VPN — private proxy | `com.adguard.vpn` | 497 | #646 | — |
| 2 | 8 Ball Pool | `com.miniclip.eightballpool` | 320 | #1351 | ran |
| 3 | Balatro | `com.playstack.balatro.android` | 287 | #570 | ran |
| 4 | FL Studio Mobile | `com.imageline.FLM` | 276 | #568 | — |
| 5 | DeepL Translate | `com.deepl.mobiletranslator` | 273 | #387 | — |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 266 | #1352 | ran |
| 7 | Geometry Dash | `com.robtopx.geometryjump` | 249 | #551 | ran |
| 8 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 227 | #274 | — |
| 9 | Signal Private Messenger | `org.thoughtcrime.securesms` | 207 | #379 | — |
| 10 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 204 | #262 | — |
| 11 | Google Translate | `com.google.android.apps.translate` | 202 | #337 | — |
| 12 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 201 | #487 | — |
| 13 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 187 | #525 | ran |
| 14 | TP-Link Tapo | `com.tplink.iot` | 184 | #620 | ran |
| 15 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 178 | #413 | — |
| 16 | Google Lens | `com.google.ar.lens` | 175 | #248 | — |
| 17 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 168 | #427 | — |
| 18 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 167 | #560 | — |
| 19 | Snapseed | `com.niksoftware.snapseed` | 160 | #299 | — |
| 20 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 159 | #440 | ran |
| 21 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 158 | #490 | — |
| 22 | Temp Mail - Temporary Email | `com.tempmail` | 157 | #1349 | ran |
| 23 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 148 | #355 | — |
| 24 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 132 | #574 | — |
| 25 | AdGuard Mail & Temp Mail | `com.adguard.email` | 126 | #613 | — |
| 26 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 124 | #402 | — |
| 27 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 123 | #631 | — |
| 28 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 120 | #241 | — |
| 29 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 119 | #439 | — |
| 30 | Notion: AI Workspace | `notion.id` | 113 | #290 | — |
| 31 | YouTube Studio | `com.google.android.apps.youtube.creator` | 113 | #391 | — |
| 32 | Dead Cells | `com.playdigious.deadcells.mobile` | 111 | #435 | — |
| 33 | Character AI: Chat, Talk, Text | `ai.character.app` | 110 | #507 | — |
| 34 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 108 | #397 | — |
| 35 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 105 | #519 | — |
| 36 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 105 | #189 | ran |
| 37 | Google Assistant | `com.google.android.apps.googleassistant` | 103 | #233 | — |
| 38 | Google Keep - Notes and lists | `com.google.android.keep` | 98 | #272 | — |
| 39 | Wallpaper Engine | `io.wallpaperengine.weclient` | 98 | #185 | ran |
| 40 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 96 | #491 | ran |
| 41 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 96 | #479 | ran |
| 42 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 95 | #495 | ran |
| 43 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 93 | #576 | — |
| 44 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 93 | #626 | — |
| 45 | Udemy - Online Courses | `com.udemy.android` | 91 | #168 | — |
| 46 | Ludo King® | `com.ludo.king` | 87 | #377 | — |
| 47 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 86 | #587 | — |
| 48 | TuneIn Radio: Music & Sports | `tunein.player` | 86 | #1350 | ran |
| 49 | Brawl Stars | `com.supercell.brawlstars` | 85 | #425 | — |
| 50 | Photoroom: AI Photo & Video | `com.photoroom.app` | 85 | #539 | — |
| 51 | Wallpapers | `com.google.android.apps.wallpaper` | 83 | #416 | — |
| 52 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 83 | #597 | — |
| 53 | Google Docs | `com.google.android.apps.docs.editors.docs` | 81 | #252 | — |
| 54 | Zomato: Food Delivery & Dining | `com.application.zomato` | 81 | #628 | — |
| 55 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 80 | #577 | — |
| 56 | Aloha Browser - Private VPN | `com.aloha.browser` | 78 | #1353 | ran |
| 57 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 58 | Uber: Rides, eats, hotels | `com.ubercab` | 75 | #346 | — |
| 59 | addy.io | `host.stjin.anonaddy` | 74 | #323 | — |
| 60 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 74 | #608 | — |
| 61 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 74 | #545 | — |
| 62 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 73 | #314 | — |
| 63 | Getcontact | `app.source.getcontact` | 72 | #634 | — |
| 64 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 72 | #538 | — |
| 65 | Google Meet | `com.google.android.apps.tachyon` | 69 | #596 | — |
| 66 | Stumble Guys | `com.kitkagames.fallbuddies` | 67 | #367 | — |
| 67 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 66 | #481 | — |
| 68 | Kagi | `com.kagi.search` | 66 | #322 | — |
| 69 | Xiaomi Home | `com.xiaomi.smarthome` | 66 | #380 | — |
| 70 | Gallery | `com.google.android.apps.photosgo` | 65 | #235 | — |
| 71 | Google Earth | `com.google.earth` | 65 | #245 | — |
| 72 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 65 | #599 | — |
| 73 | BALL x PIT | `com.devolverdigital.ballxpit` | 62 | #522 | — |
| 74 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 62 | #593 | — |
| 75 | Coursera: Grow your career | `org.coursera.android` | 60 | #176 | — |
| 76 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 60 | #629 | — |
| 77 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 59 | #433 | — |
| 78 | Steam Link | `com.valvesoftware.steamlink` | 59 | #284 | — |
| 79 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 58 | #285 | — |
| 80 | eFootBase: DB & Community | `com.wildpluto.efbase` | 57 | #592 | — |
| 81 | Vinted: Shop & sell pre-loved | `fr.vinted` | 57 | #426 | ran |
| 82 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 56 | #210 | — |
| 83 | KMPlayer - All Video Player | `com.kmplayer` | 56 | #615 | — |
| 84 | Mobolist: Phone Prices & Specs | `com.mobolist` | 56 | #586 | — |
| 85 | Amazon Kindle: Reading App | `com.amazon.kindle` | 55 | #220 | — |
| 86 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 55 | #591 | — |
| 87 | Google Tasks | `com.google.android.apps.tasks` | 54 | #243 | — |
| 88 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 54 | #142 | — |
| 89 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 54 | #635 | — |
| 90 | Google Cloud | `com.google.android.apps.cloudconsole` | 53 | #232 | — |
| 91 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 53 | #567 | — |
| 92 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 52 | #524 | — |
| 93 | Anker soundcore | `com.oceanwing.soundcore` | 52 | #430 | — |
| 94 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 52 | #506 | — |
| 95 | Blitzer.de PRO | `de.blitzer.plus` | 50 | #465 | — |
| 96 | Evo Pop | `com.zeptolab.evopop` | 50 | #110 | — |
| 97 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 50 | #342 | — |
| 98 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 49 | #386 | — |
| 99 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 49 | #513 | — |
| 100 | Felicity Music Player (Trial) | `app.simple.felicity` | 48 | #627 | — |
| 101 | Instant Mail - disposable mail | `com.temporary.email.pro` | 48 | #643 | — |
| 102 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 48 | #499 | — |
| 103 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 48 | #149 | — |
| 104 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 48 | #624 | — |
| 105 | Qobuz: Music & Editorial | `com.qobuz.music` | 47 | #419 | — |
| 106 | Calculator | `com.google.android.calculator` | 46 | #234 | — |
| 107 | Google’s Find Hub | `com.google.android.apps.adm` | 46 | #251 | — |
| 108 | Grow Empire: Rome | `com.empire.grow.rome` | 46 | #143 | — |
| 109 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 45 | #622 | — |
| 110 | Clock | `com.google.android.deskclock` | 44 | #362 | — |
| 111 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 44 | #555 | — |
| 112 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 43 | #589 | — |
| 113 | rednote | `com.xingin.xhs` | 43 | #378 | — |
| 114 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 43 | #155 | — |
| 115 | 魔法使いの夜 | `com.aniplex.mahoyo` | 43 | #293 | — |
| 116 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 42 | #529 | — |
| 117 | METROV Launcher | `com.tuzkituan.metrov` | 42 | #473 | — |
| 118 | Readle: Learn Languages Daily | `com.langster.languages` | 42 | #480 | — |
| 119 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 42 | #34 | — |
| 120 | Indeed Job Search | `com.indeed.android.jobsearch` | 41 | #206 | — |
| 121 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 40 | #45 | — |
| 122 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 40 | #648 | — |
| 123 | Friday Night Funkin' | `me.funkin.fnf` | 40 | #559 | — |
| 124 | Google Classroom | `com.google.android.apps.classroom` | 40 | #249 | — |
| 125 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 40 | #250 | — |
| 126 | HelloTalk - Learn Languages | `com.hellotalk` | 40 | #409 | — |
| 127 | Last.fm | `fm.last.android` | 40 | #308 | — |
| 128 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 40 | #353 | — |
| 129 | Radio Garden | `com.jonathanpuckey.radiogarden` | 40 | #160 | — |
| 130 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 40 | #384 | — |
| 131 | stats.fm for Spotify | `dev.netlob.spotistats` | 40 | #167 | — |
| 132 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 39 | #404 | — |
| 133 | Electrical Calculations | `it.Ettore.calcolielettrici` | 39 | #288 | — |
| 134 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 39 | #175 | — |
| 135 | HoYoLAB | `com.mihoyo.hoyolab` | 39 | #316 | — |
| 136 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 39 | #406 | — |
| 137 | Aloha Browser (Beta) | `com.alohamobile.browser` | 37 | #453 | — |
| 138 | Electrical Cost | `it.Ettore.spesaelettrica` | 37 | #47 | — |
| 139 | Meta AI | `com.facebook.stella` | 37 | #109 | — |
| 140 | RaiPlay | `it.rainet` | 37 | #459 | — |
| 141 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 142 | StoryGraph | `com.thestorygraph.thestorygraph` | 37 | #159 | — |
| 143 | RaspController | `it.Ettore.raspcontroller` | 36 | #44 | — |
| 144 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 35 | #443 | — |
| 145 | SonarFace | `it.ettoregallina.sonarface` | 35 | #42 | — |
| 146 | ArduController | `it.Ettore.arducontroller` | 34 | #43 | — |
| 147 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 34 | #46 | — |
| 148 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 34 | #146 | — |
| 149 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 34 | #147 | — |
| 150 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 34 | #289 | — |
| 151 | Slice & Dice | `com.com.tann.dice` | 34 | #503 | — |
| 152 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 33 | #331 | — |
| 153 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 33 | #492 | — |
| 154 | Redact: Delete Tweets & Posts | `dev.redact.app` | 33 | #431 | — |
| 155 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 33 | #301 | — |
| 156 | Vice 6 Companion | `com.vice6.companion` | 33 | #298 | — |
| 157 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 33 | #510 | — |
| 158 | Zepp | `com.huami.watch.hmwatchmanager` | 33 | #458 | — |
| 159 | LightElf | `com.canwin.lightelf` | 32 | #40 | — |
| 160 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 32 | #489 | — |
| 161 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 32 | #122 | — |
| 162 | Windy.app - Enhanced forecast | `co.windyapp.android` | 32 | #610 | — |
| 163 | Any.do - To do list & Calendar | `com.anydo` | 31 | #585 | — |
| 164 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 165 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 166 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 31 | #350 | — |
| 167 | lares 4.0 | `it.kseniasecurity.lares4` | 31 | #41 | — |
| 168 | Shopee Indonesia | `com.shopee.id` | 31 | #505 | — |
| 169 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 31 | #418 | — |
| 170 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 31 | #370 | — |
| 171 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 31 | #238 | — |
| 172 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 30 | #520 | — |
| 173 | Health Connect | `com.google.android.apps.healthdata` | 30 | #246 | — |
| 174 | Link to Windows | `com.microsoft.appmanager` | 30 | #125 | — |
| 175 | Loklok：HD Movie&TV | `com.risa.umbra` | 30 | #486 | — |
| 176 | Microsoft Authenticator | `com.azure.authenticator` | 30 | #133 | — |
| 177 | Moises: The Musician's AI App | `ai.moises` | 30 | #139 | — |
| 178 | Nintendo Switch App | `com.nintendo.znca` | 30 | #184 | — |
| 179 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 30 | #221 | — |
| 180 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 30 | #516 | — |
| 181 | Forum, a Facebook app | `com.facebook.ember` | 29 | #317 | — |
| 182 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 29 | #302 | — |
| 183 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 28 | #464 | — |
| 184 | Google Go | `com.google.android.apps.searchlite` | 28 | #236 | — |
| 185 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 28 | #590 | — |
| 186 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 28 | #254 | — |
| 187 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 28 | #632 | — |
| 188 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 28 | #174 | ran |
| 189 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 28 | #644 | — |
| 190 | Bingers: TV & Movie Tracker | `app.bingers` | 27 | #636 | — |
| 191 | Expressive Island | `app.expressiveisland` | 27 | #1322 | — |
| 192 | Fable: Track & Discuss Books | `co.fable.fable` | 27 | #203 | — |
| 193 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 27 | #496 | — |
| 194 | Google Chat | `com.google.android.apps.dynamite` | 27 | #239 | — |
| 195 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 196 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 197 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 27 | #92 | — |
| 198 | V380 Pro | `com.macrovideo.v380pro` | 27 | #488 | — |
| 199 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 26 | #469 | — |
| 200 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 26 | #511 | — |
| 201 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 26 | #414 | — |
| 202 | Google Slides | `com.google.android.apps.docs.editors.slides` | 26 | #244 | — |
| 203 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 26 | #501 | — |
| 204 | Microsoft Translator | `com.microsoft.translator` | 26 | #188 | — |
| 205 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 26 | #229 | — |
| 206 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 25 | #485 | — |
| 207 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 25 | #606 | — |
| 208 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 25 | #300 | — |
| 209 | Forest: Stay Focused | `cc.forestapp` | 25 | #295 | — |
| 210 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 25 | #509 | — |
| 211 | Mango Languages Learning | `com.mango.android` | 25 | #410 | — |
| 212 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 25 | #515 | — |
| 213 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 25 | #14 | — |
| 214 | Widget Pro | `com.ayman.widget` | 25 | #598 | — |
| 215 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 24 | #401 | — |
| 216 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 24 | #470 | — |
| 217 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 24 | #260 | — |
| 218 | ITVX | `air.ITVMobilePlayer` | 24 | #640 | — |
| 219 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 24 | #447 | — |
| 220 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 24 | #307 | — |
| 221 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 24 | #225 | — |
| 222 | Shopee: Mua Sắm Online | `com.shopee.vn` | 24 | #303 | — |
| 223 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 23 | #434 | — |
| 224 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 23 | #383 | — |
| 225 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 23 | #309 | — |
| 226 | Plato: Fun Multiplayer Games | `com.plato.android` | 23 | #530 | — |
| 227 | Samsung Members | `com.samsung.android.voc` | 23 | #228 | — |
| 228 | Starbucks | `com.starbucks.mobilecard` | 23 | #616 | — |
| 229 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 23 | #451 | — |
| 230 | eFHUB™ 27 | `com.nova.peshub22` | 22 | #543 | — |
| 231 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 232 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 22 | #224 | — |
| 233 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 22 | #526 | — |
| 234 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 22 | #345 | — |
| 235 | mymind | `com.mymind.access` | 21 | #304 | — |
| 236 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 21 | #57 | — |
| 237 | Cookie Clicker | `org.dashnet.cookieclicker` | 20 | #572 | — |
| 238 | Google Family Link | `com.google.android.apps.kids.familylink` | 20 | #247 | — |
| 239 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 20 | #237 | — |
| 240 | Hik-Connect - for End User | `com.connect.enduser` | 20 | #36 | — |
| 241 | Homescapes | `com.playrix.homescapes` | 20 | #343 | — |
| 242 | Preply: Language lessons | `com.preply` | 20 | #212 | — |
| 243 | Too Good To Go: End Food Waste | `com.app.tgtg` | 20 | #158 | — |
| 244 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 245 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 246 | UNiDAYS: Student Coupons | `com.myunidays` | 20 | #637 | — |
| 247 | Whering:Digital Closet Stylist | `com.whering.app` | 20 | #483 | — |
| 248 | Carrion | `com.devolverdigital.carrion` | 19 | #497 | — |
| 249 | Chord ai - learn any song | `com.chordai` | 19 | #456 | — |
| 250 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 19 | #330 | — |
| 251 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 19 | #450 | — |
| 252 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 19 | #546 | — |
| 253 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 254 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 19 | #368 | — |
| 255 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 19 | #398 | — |
| 256 | Remote Gamepad | `com.remotegamepad` | 19 | #594 | — |
| 257 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 19 | #32 | — |
| 258 | Stimuler AI: English Fluency | `com.stimuler` | 19 | #478 | — |
| 259 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 260 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 18 | #84 | — |
| 261 | Falou - Fast language learning | `com.moymer.falou` | 18 | #80 | — |
| 262 | HiNative - Language Learning | `com.lang8.hinative` | 18 | #204 | — |
| 263 | italki: learn any language | `com.italki.app` | 18 | #270 | — |
| 264 | Kik — Messaging & Chat App | `kik.android` | 18 | #457 | — |
| 265 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 266 | Netto plus | `com.valuephone.vpnetto` | 18 | #373 | — |
| 267 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 268 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 18 | #518 | — |
| 269 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 17 | #332 | — |
| 270 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 17 | #633 | — |
| 271 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 272 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 17 | #258 | — |
| 273 | SHEIN-Shopping Online | `com.zzkko` | 17 | #392 | — |
| 274 | Shopee: Black Friday 2026 | `com.shopee.br` | 17 | #468 | — |
| 275 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 17 | #99 | — |
| 276 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 16 | #621 | — |
| 277 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 278 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 16 | #461 | — |
| 279 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 16 | #328 | — |
| 280 | Speak: Language Learning | `com.selabs.speak` | 16 | #78 | — |
| 281 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 15 | #403 | — |
| 282 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 15 | #358 | — |
| 283 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 15 | #69 | — |
| 284 | AlfredCamera Home Security app | `com.ivuu` | 15 | #441 | — |
| 285 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 286 | Atoms - from Atomic Habits | `app.getatoms.android` | 15 | #198 | — |
| 287 | Digital Wellbeing | `com.samsung.android.wellbeing` | 15 | #65 | — |
| 288 | DuoCards - Vocabulary Builder | `com.duocards.app` | 15 | #407 | — |
| 289 | Farm Heroes Saga | `com.king.farmheroessaga` | 15 | #417 | — |
| 290 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 15 | #381 | — |
| 291 | Meta Horizon | `com.oculus.twilight` | 15 | #335 | — |
| 292 | Music Speed Changer | `com.smp.musicspeed` | 15 | #542 | — |
| 293 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 15 | #259 | — |
| 294 | Samsung Theme Park | `com.samsung.android.themedesigner` | 15 | #54 | — |
| 295 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 296 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 15 | #311 | — |
| 297 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 15 | #318 | — |
| 298 | Calculator | `com.miui.calculator` | 14 | #438 | — |
| 299 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 14 | #312 | — |
| 300 | EWA: Learn Languages | `com.ewa.ewaapp` | 14 | #444 | — |
| 301 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 302 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 303 | German Dictionary for Learners | `de.verbformen.app` | 14 | #463 | — |
| 304 | Home Connect | `com.bshg.homeconnect.android.release` | 14 | #37 | — |
| 305 | JioGames: Play Cloud Games | `com.jio.jiogames` | 14 | #161 | — |
| 306 | Learn Languages with Music | `com.elasthink.lyricstraining` | 14 | #199 | — |
| 307 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 14 | #614 | — |
| 308 | My Stocks Portfolio | `co.peeksoft.stocks` | 14 | #647 | — |
| 309 | Nice Catch | `com.samsung.android.app.goodcatch` | 14 | #56 | — |
| 310 | Oura | `com.ouraring.oura` | 14 | #163 | — |
| 311 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 14 | #432 | — |
| 312 | Samsung Cloud | `com.samsung.android.scloud` | 14 | #64 | — |
| 313 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 14 | #66 | — |
| 314 | Samsung NotiStar | `com.samsung.systemui.notilus` | 14 | #52 | — |
| 315 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 316 | Speak English with Loora AI | `com.loora.app` | 14 | #347 | — |
| 317 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 14 | #583 | — |
| 318 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 14 | #641 | — |
| 319 | Vigloo - Premier Short Dramas | `com.vigloo` | 14 | #652 | ran |
| 320 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 13 | #390 | — |
| 321 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 13 | #399 | — |
| 322 | Anonymous Chat / AnonChat | `io.anonchat` | 13 | #336 | — |
| 323 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 324 | Compress Image Size KB MB | `com.iloveimg` | 13 | #321 | — |
| 325 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 13 | #33 | — |
| 326 | Drawboard PDF | `com.drawboard.pdf` | 13 | #1367 | — |
| 327 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 328 | HeeSay: LGBTQ+ Community | `com.blued.international` | 13 | #562 | — |
| 329 | Metronome Beats | `com.andymstone.metronome` | 13 | #448 | — |
| 330 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 13 | #207 | — |
| 331 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 332 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 13 | #48 | — |
| 333 | Samsung Routines + | `com.samsung.android.app.routineplus` | 13 | #50 | — |
| 334 | Samsung Sound | `com.sec.android.av.samsungsound` | 13 | #223 | — |
| 335 | Taobao | `com.taobao.taobao` | 13 | #411 | — |
| 336 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 13 | #667 | ran |
| 337 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 338 | AMap Global | `com.autonavi.minimap` | 12 | #310 | — |
| 339 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 12 | #532 | — |
| 340 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 12 | #605 | — |
| 341 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 342 | Bubble Screen Translate | `com.niven.translator` | 12 | #393 | — |
| 343 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 12 | #53 | — |
| 344 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 345 | Display Assistant | `com.samsung.android.displayassistant` | 12 | #51 | — |
| 346 | Financial Times: Business News | `com.ft.news` | 12 | #556 | — |
| 347 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 348 | Kickstarter | `com.kickstarter.kickstarter` | 12 | #266 | — |
| 349 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 12 | #540 | — |
| 350 | McDonald's | `com.mcdonalds.mobileapp` | 12 | #209 | — |
| 351 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 352 | PS Remote Play | `com.playstation.remoteplay` | 12 | #182 | — |
| 353 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 12 | #180 | — |
| 354 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 12 | #333 | — |
| 355 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 12 | #230 | — |
| 356 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 12 | #55 | — |
| 357 | Sprechübung | `ai.englishcoach.intensiv` | 12 | #523 | — |
| 358 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 359 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 12 | #474 | — |
| 360 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 361 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 362 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 363 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 11 | #385 | — |
| 364 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 11 | #571 | — |
| 365 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 366 | Ethaf إتحاف | `com.ASC.Ethaaf` | 11 | #202 | — |
| 367 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 11 | #536 | — |
| 368 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 11 | #306 | — |
| 369 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 370 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 11 | #71 | — |
| 371 | K MANGA | `com.kodansha.kmanga` | 11 | #504 | — |
| 372 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 11 | #400 | — |
| 373 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 374 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 11 | #601 | — |
| 375 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 11 | #179 | — |
| 376 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 11 | #554 | — |
| 377 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 378 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 379 | Samsung News | `com.samsung.android.app.spage` | 11 | #39 | — |
| 380 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 381 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 11 | #429 | — |
| 382 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 11 | #10 | — |
| 383 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 11 | #553 | — |
| 384 | VNeID | `com.vnid` | 11 | #294 | — |
| 385 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 10 | #186 | — |
| 386 | AT Theme Studio | `com.at.studio` | 10 | #1366 | — |
| 387 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 10 | #371 | — |
| 388 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 389 | Depop - Buy & Sell Clothes | `com.depop` | 10 | #565 | — |
| 390 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 10 | #623 | — |
| 391 | Dunk Shot | `com.ketchapp.dunkshot` | 10 | #625 | — |
| 392 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 393 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 394 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 10 | #255 | — |
| 395 | Govee Home | `com.govee.home` | 10 | #277 | — |
| 396 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 397 | MyJio: For Everything Jio | `com.jio.myjio` | 10 | #325 | — |
| 398 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 399 | Pentastic | `com.samsung.android.pentastic` | 10 | #67 | — |
| 400 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 401 | Root: Community Chat & Voice | `com.rootapp.mobile` | 10 | #422 | — |
| 402 | Shuffles by Pinterest | `com.pinterest.shuffles` | 10 | #420 | — |
| 403 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 10 | #580 | — |
| 404 | Tapas – Comics and Novels | `com.tapastic` | 10 | #83 | — |
| 405 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 10 | #578 | — |
| 406 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 10 | #498 | — |
| 407 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 10 | #87 | — |
| 408 | Tomb Raider Reloaded | `com.squareenix.oko` | 10 | #1332 | — |
| 409 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 410 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 411 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 10 | #376 | — |
| 412 | Yoga \| Down Dog | `com.downdogapp` | 10 | #618 | — |
| 413 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 414 | Al Quran Indonesia | `com.andi.alquran.id` | 9 | #477 | — |
| 415 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 416 | Audio Remote | `com.samsung.samsungband` | 9 | #60 | — |
| 417 | Capybara Go! | `com.habby.capybara` | 9 | #548 | — |
| 418 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 419 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 420 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 421 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 9 | #442 | — |
| 422 | Gumtree – Buy & Sell | `com.gumtree.android` | 9 | #216 | — |
| 423 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 424 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 9 | #263 | — |
| 425 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 9 | #642 | — |
| 426 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 9 | #91 | — |
| 427 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 428 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 429 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 430 | MusWall: Music Album Wallpaper | `com.automan.albumwallpaper` | 9 | #1328 | — |
| 431 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 9 | #334 | — |
| 432 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 9 | #344 | — |
| 433 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | ran |
| 434 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 435 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 436 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 9 | #70 | — |
| 437 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 9 | #73 | — |
| 438 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 9 | #63 | — |
| 439 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 440 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 441 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 442 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 443 | Samsung Tips | `com.samsung.android.app.tips` | 9 | #59 | — |
| 444 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 445 | Score! Hero | `com.firsttouchgames.story` | 9 | #665 | ran |
| 446 | Speech Recognition & Synthesis | `com.google.android.tts` | 9 | #121 | — |
| 447 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 9 | #533 | — |
| 448 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 9 | #103 | — |
| 449 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 450 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 451 | Veicolo | `it.talimac.veicolo` | 9 | #1314 | ran |
| 452 | Voidpet Garden: Mental Health | `com.voidpet` | 9 | #90 | — |
| 453 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 8 | #278 | — |
| 454 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 8 | #484 | — |
| 455 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 456 | Emochi: Chat With Character | `com.flow.mobile` | 8 | #1317 | — |
| 457 | Eventbrite App | `com.eventbrite.attendee` | 8 | #215 | — |
| 458 | Find Me Gluten Free | `com.fmgf.free` | 8 | #454 | — |
| 459 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 460 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 8 | #528 | — |
| 461 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 8 | #1083 | ran |
| 462 | Gemini Notebook | `com.google.android.apps.labs.language.tailwind` | 8 | #1356 | ran |
| 463 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 464 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 465 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 466 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 8 | #194 | — |
| 467 | Lumosity: Brain Training Games | `com.lumoslabs.lumosity` | 8 | #1369 | — |
| 468 | Mealbird: Macro Meal Planner | `app.mealbird` | 8 | #395 | — |
| 469 | Nest | `com.nest.android` | 8 | #279 | — |
| 470 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 471 | PlayStation Family | `com.playstation.ohana.android` | 8 | #181 | — |
| 472 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 8 | #219 | — |
| 473 | Randonautica | `com.randonautica.app` | 8 | #296 | — |
| 474 | Skool | `com.skool.skoolcommunities` | 8 | #88 | — |
| 475 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 476 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 477 | AccuRadio | `com.slipstream.accuradio` | 7 | #86 | — |
| 478 | Alta Daily: Digital AI Closet | `com.alta` | 7 | #218 | — |
| 479 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 480 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 481 | Deepstash: Smarter Every Day! | `com.deepstash` | 7 | #1363 | — |
| 482 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 483 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 484 | Gold Digger FRVR | `com.frvr.golddigger` | 7 | #1370 | — |
| 485 | GoodShort - Short Dramas Hub | `com.newreading.goodreels` | 7 | #1326 | — |
| 486 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | ran |
| 487 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 488 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 489 | Krakio: Daily Trivia Dive | `com.krillion.app` | 7 | #424 | — |
| 490 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 491 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 492 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 493 | Masterstrap | `com.masterstrap.app` | 7 | #666 | ran |
| 494 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 7 | #494 | — |
| 495 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 496 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 497 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 7 | #421 | — |
| 498 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 499 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 500 | Save, earn, thrive with TOTUM | `com.totum.student` | 7 | #38 | — |
| 501 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 502 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 503 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 504 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 505 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 7 | #79 | — |
| 506 | Whicons - White Icon Pack | `com.whicons.iconpack` | 7 | #196 | — |
| 507 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 508 | Another Page: Read to Unlock | `app.anotherpage` | 6 | #1373 | — |
| 509 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 510 | Fuji X Weekly — Film Recipes | `com.fujixweekly.FujiXWeekly` | 6 | #1339 | ran |
| 511 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 512 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 513 | INSMART Health | `com.lefu.insmart` | 6 | #170 | — |
| 514 | JBL Headphones | `jbl.stc.com` | 6 | #240 | — |
| 515 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 516 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 517 | Melolo - Short Dramas & Reels | `com.worldance.drama` | 6 | #1377 | — |
| 518 | mObywatel | `pl.nask.mobywatel` | 6 | #1360 | ran |
| 519 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
| 520 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 6 | #437 | — |
| 521 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 522 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 523 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 524 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 525 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 526 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 527 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 528 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 6 | #423 | — |
| 529 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 6 | #6 | — |
| 530 | Yousician: Learn & Play Guitar | `com.yousician.yousician` | 6 | #1374 | — |
| 531 | zeta: AI Chat, Story, Play | `com.scatterlab.messenger` | 6 | #1354 | ran |
| 532 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 533 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | ran |
| 534 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 535 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 536 | Bump - real life is happening | `co.amo.android.location` | 5 | #1362 | — |
| 537 | Catholic Study Bible App | `org.lighthousecatholicmedia.lcmbible` | 5 | #1368 | — |
| 538 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 539 | djay - DJ App & AI Mixer | `com.algoriddim.djay_free` | 5 | #1378 | — |
| 540 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 541 | Frameo: Share to photo frames | `net.frameo.app` | 5 | #1348 | ran |
| 542 | Friends – Raise AI Companions | `com.slay.pengu` | 5 | #1372 | — |
| 543 | Hindu Calendar - Drik Panchang | `com.drikp.core` | 5 | #1365 | — |
| 544 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 545 | Influenster | `com.influenster` | 5 | #267 | — |
| 546 | InstAddr | `air.kukulive.mailnow` | 5 | #1376 | — |
| 547 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 548 | Kea: Button Remapper | `com.techiboystudios.kea` | 5 | #1375 | — |
| 549 | Lotus Chess – Trainer | `com.lotuschess.app` | 5 | #1364 | — |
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
| 561 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 562 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 563 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 564 | BitLife | `com.candywriter.bitlife` | 4 | #1338 | ran |
<!-- AI_PATCH_RANKING_END -->