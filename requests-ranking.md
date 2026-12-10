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
| 1 | AdGuard VPN — private proxy | `com.adguard.vpn` | 492 | #646 | — |
| 2 | 8 Ball Pool | `com.miniclip.eightballpool` | 316 | #1351 | ran |
| 3 | Balatro | `com.playstack.balatro.android` | 283 | #570 | ran |
| 4 | FL Studio Mobile | `com.imageline.FLM` | 275 | #568 | — |
| 5 | DeepL Translate | `com.deepl.mobiletranslator` | 269 | #387 | — |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 263 | #1352 | ran |
| 7 | Geometry Dash | `com.robtopx.geometryjump` | 246 | #551 | ran |
| 8 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 222 | #274 | — |
| 9 | Signal Private Messenger | `org.thoughtcrime.securesms` | 206 | #379 | — |
| 10 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 202 | #262 | — |
| 11 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 200 | #487 | — |
| 12 | Google Translate | `com.google.android.apps.translate` | 197 | #337 | — |
| 13 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 186 | #525 | ran |
| 14 | TP-Link Tapo | `com.tplink.iot` | 181 | #620 | ran |
| 15 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 176 | #413 | — |
| 16 | Google Lens | `com.google.ar.lens` | 170 | #248 | — |
| 17 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 167 | #427 | — |
| 18 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 166 | #560 | — |
| 19 | Snapseed | `com.niksoftware.snapseed` | 159 | #299 | — |
| 20 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 158 | #440 | ran |
| 21 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 157 | #490 | — |
| 22 | Temp Mail - Temporary Email | `com.tempmail` | 157 | #1349 | ran |
| 23 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 148 | #355 | — |
| 24 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 132 | #574 | — |
| 25 | AdGuard Mail & Temp Mail | `com.adguard.email` | 126 | #613 | — |
| 26 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 123 | #402 | — |
| 27 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 123 | #631 | — |
| 28 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 119 | #439 | — |
| 29 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 117 | #241 | — |
| 30 | YouTube Studio | `com.google.android.apps.youtube.creator` | 113 | #391 | — |
| 31 | Notion: AI Workspace | `notion.id` | 112 | #290 | — |
| 32 | Dead Cells | `com.playdigious.deadcells.mobile` | 109 | #435 | — |
| 33 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 108 | #397 | — |
| 34 | Character AI: Chat, Talk, Text | `ai.character.app` | 107 | #507 | — |
| 35 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 105 | #519 | — |
| 36 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 104 | #189 | ran |
| 37 | Google Assistant | `com.google.android.apps.googleassistant` | 102 | #233 | — |
| 38 | Wallpaper Engine | `io.wallpaperengine.weclient` | 98 | #185 | ran |
| 39 | Google Keep - Notes and lists | `com.google.android.keep` | 97 | #272 | — |
| 40 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 96 | #491 | ran |
| 41 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 96 | #479 | ran |
| 42 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 95 | #495 | ran |
| 43 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 93 | #626 | — |
| 44 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 91 | #576 | — |
| 45 | Udemy - Online Courses | `com.udemy.android` | 90 | #168 | — |
| 46 | Ludo King® | `com.ludo.king` | 87 | #377 | — |
| 47 | TuneIn Radio: Music & Sports | `tunein.player` | 86 | #1350 | ran |
| 48 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 85 | #587 | — |
| 49 | Brawl Stars | `com.supercell.brawlstars` | 84 | #425 | — |
| 50 | Photoroom: AI Photo & Video | `com.photoroom.app` | 83 | #539 | — |
| 51 | Wallpapers | `com.google.android.apps.wallpaper` | 83 | #416 | — |
| 52 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 83 | #597 | — |
| 53 | Google Docs | `com.google.android.apps.docs.editors.docs` | 81 | #252 | — |
| 54 | Zomato: Food Delivery & Dining | `com.application.zomato` | 80 | #628 | — |
| 55 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 79 | #577 | — |
| 56 | Aloha Browser - Private VPN | `com.aloha.browser` | 77 | #1353 | ran |
| 57 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 58 | Uber: Rides, eats, hotels | `com.ubercab` | 75 | #346 | — |
| 59 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 74 | #608 | — |
| 60 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 74 | #545 | — |
| 61 | addy.io | `host.stjin.anonaddy` | 72 | #323 | — |
| 62 | Getcontact | `app.source.getcontact` | 72 | #634 | — |
| 63 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 72 | #538 | — |
| 64 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 72 | #314 | — |
| 65 | Google Meet | `com.google.android.apps.tachyon` | 69 | #596 | — |
| 66 | Stumble Guys | `com.kitkagames.fallbuddies` | 67 | #367 | — |
| 67 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 66 | #481 | — |
| 68 | Kagi | `com.kagi.search` | 66 | #322 | — |
| 69 | Gallery | `com.google.android.apps.photosgo` | 65 | #235 | — |
| 70 | Google Earth | `com.google.earth` | 65 | #245 | — |
| 71 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 65 | #599 | — |
| 72 | Xiaomi Home | `com.xiaomi.smarthome` | 65 | #380 | — |
| 73 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 62 | #593 | — |
| 74 | BALL x PIT | `com.devolverdigital.ballxpit` | 61 | #522 | — |
| 75 | Coursera: Grow your career | `org.coursera.android` | 59 | #176 | — |
| 76 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 59 | #433 | — |
| 77 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 59 | #629 | — |
| 78 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 58 | #285 | — |
| 79 | Steam Link | `com.valvesoftware.steamlink` | 58 | #284 | — |
| 80 | eFootBase: DB & Community | `com.wildpluto.efbase` | 57 | #592 | — |
| 81 | Vinted: Shop & sell pre-loved | `fr.vinted` | 57 | #426 | ran |
| 82 | KMPlayer - All Video Player | `com.kmplayer` | 56 | #615 | — |
| 83 | Mobolist: Phone Prices & Specs | `com.mobolist` | 56 | #586 | — |
| 84 | Amazon Kindle: Reading App | `com.amazon.kindle` | 55 | #220 | — |
| 85 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 55 | #210 | — |
| 86 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 55 | #591 | — |
| 87 | Google Tasks | `com.google.android.apps.tasks` | 54 | #243 | — |
| 88 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 54 | #635 | — |
| 89 | Google Cloud | `com.google.android.apps.cloudconsole` | 53 | #232 | — |
| 90 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 53 | #567 | — |
| 91 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 52 | #524 | — |
| 92 | Anker soundcore | `com.oceanwing.soundcore` | 52 | #430 | — |
| 93 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 52 | #506 | — |
| 94 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 52 | #142 | — |
| 95 | Blitzer.de PRO | `de.blitzer.plus` | 50 | #465 | — |
| 96 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 50 | #342 | — |
| 97 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 49 | #386 | — |
| 98 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 49 | #513 | — |
| 99 | Evo Pop | `com.zeptolab.evopop` | 48 | #110 | — |
| 100 | Felicity Music Player (Trial) | `app.simple.felicity` | 48 | #627 | — |
| 101 | Instant Mail - disposable mail | `com.temporary.email.pro` | 48 | #643 | — |
| 102 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 48 | #499 | — |
| 103 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 48 | #149 | — |
| 104 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 47 | #624 | — |
| 105 | Qobuz: Music & Editorial | `com.qobuz.music` | 47 | #419 | — |
| 106 | Calculator | `com.google.android.calculator` | 46 | #234 | — |
| 107 | Google’s Find Hub | `com.google.android.apps.adm` | 46 | #251 | — |
| 108 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 45 | #622 | — |
| 109 | Grow Empire: Rome | `com.empire.grow.rome` | 44 | #143 | — |
| 110 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 44 | #555 | — |
| 111 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 43 | #589 | — |
| 112 | Clock | `com.google.android.deskclock` | 43 | #362 | — |
| 113 | rednote | `com.xingin.xhs` | 43 | #378 | — |
| 114 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 43 | #155 | — |
| 115 | 魔法使いの夜 | `com.aniplex.mahoyo` | 43 | #293 | — |
| 116 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 42 | #529 | — |
| 117 | METROV Launcher | `com.tuzkituan.metrov` | 42 | #473 | — |
| 118 | Readle: Learn Languages Daily | `com.langster.languages` | 42 | #480 | — |
| 119 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 42 | #34 | — |
| 120 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 40 | #45 | — |
| 121 | Google Classroom | `com.google.android.apps.classroom` | 40 | #249 | — |
| 122 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 40 | #250 | — |
| 123 | HelloTalk - Learn Languages | `com.hellotalk` | 40 | #409 | — |
| 124 | Indeed Job Search | `com.indeed.android.jobsearch` | 40 | #206 | — |
| 125 | Last.fm | `fm.last.android` | 40 | #308 | — |
| 126 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 40 | #353 | — |
| 127 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 40 | #384 | — |
| 128 | stats.fm for Spotify | `dev.netlob.spotistats` | 40 | #167 | — |
| 129 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 39 | #404 | — |
| 130 | Electrical Calculations | `it.Ettore.calcolielettrici` | 39 | #288 | — |
| 131 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 39 | #648 | — |
| 132 | Friday Night Funkin' | `me.funkin.fnf` | 39 | #559 | — |
| 133 | HoYoLAB | `com.mihoyo.hoyolab` | 39 | #316 | — |
| 134 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 39 | #406 | — |
| 135 | Radio Garden | `com.jonathanpuckey.radiogarden` | 38 | #160 | — |
| 136 | Electrical Cost | `it.Ettore.spesaelettrica` | 37 | #47 | — |
| 137 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 37 | #175 | — |
| 138 | RaiPlay | `it.rainet` | 37 | #459 | — |
| 139 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 140 | StoryGraph | `com.thestorygraph.thestorygraph` | 37 | #159 | — |
| 141 | Aloha Browser (Beta) | `com.alohamobile.browser` | 36 | #453 | — |
| 142 | Meta AI | `com.facebook.stella` | 36 | #109 | — |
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
| 154 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 33 | #301 | — |
| 155 | Vice 6 Companion | `com.vice6.companion` | 33 | #298 | — |
| 156 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 33 | #510 | — |
| 157 | LightElf | `com.canwin.lightelf` | 32 | #40 | — |
| 158 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 32 | #489 | — |
| 159 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 32 | #122 | — |
| 160 | Redact: Delete Tweets & Posts | `dev.redact.app` | 32 | #431 | — |
| 161 | Windy.app - Enhanced forecast | `co.windyapp.android` | 32 | #610 | — |
| 162 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 163 | Any.do - To do list & Calendar | `com.anydo` | 31 | #585 | — |
| 164 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 165 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 166 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 31 | #350 | — |
| 167 | lares 4.0 | `it.kseniasecurity.lares4` | 31 | #41 | — |
| 168 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 31 | #418 | — |
| 169 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 31 | #370 | — |
| 170 | Health Connect | `com.google.android.apps.healthdata` | 30 | #246 | — |
| 171 | Link to Windows | `com.microsoft.appmanager` | 30 | #125 | — |
| 172 | Loklok：HD Movie&TV | `com.risa.umbra` | 30 | #486 | — |
| 173 | Microsoft Authenticator | `com.azure.authenticator` | 30 | #133 | — |
| 174 | Moises: The Musician's AI App | `ai.moises` | 30 | #139 | — |
| 175 | Nintendo Switch App | `com.nintendo.znca` | 30 | #184 | — |
| 176 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 30 | #221 | — |
| 177 | Shopee Indonesia | `com.shopee.id` | 30 | #505 | — |
| 178 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 30 | #238 | — |
| 179 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 29 | #520 | — |
| 180 | Forum, a Facebook app | `com.facebook.ember` | 29 | #317 | — |
| 181 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 29 | #302 | — |
| 182 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 29 | #516 | — |
| 183 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 28 | #464 | — |
| 184 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 28 | #590 | — |
| 185 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 28 | #632 | — |
| 186 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 28 | #174 | ran |
| 187 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 28 | #644 | — |
| 188 | Bingers: TV & Movie Tracker | `app.bingers` | 27 | #636 | — |
| 189 | Expressive Island | `app.expressiveisland` | 27 | #1322 | — |
| 190 | Fable: Track & Discuss Books | `co.fable.fable` | 27 | #203 | — |
| 191 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 27 | #496 | — |
| 192 | Google Chat | `com.google.android.apps.dynamite` | 27 | #239 | — |
| 193 | Google Go | `com.google.android.apps.searchlite` | 27 | #236 | — |
| 194 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 195 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 27 | #254 | — |
| 196 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 197 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 27 | #92 | — |
| 198 | V380 Pro | `com.macrovideo.v380pro` | 27 | #488 | — |
| 199 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 26 | #469 | — |
| 200 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 26 | #511 | — |
| 201 | Google Slides | `com.google.android.apps.docs.editors.slides` | 26 | #244 | — |
| 202 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 26 | #501 | — |
| 203 | Microsoft Translator | `com.microsoft.translator` | 26 | #188 | — |
| 204 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 26 | #229 | — |
| 205 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 25 | #485 | — |
| 206 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 25 | #606 | — |
| 207 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 25 | #300 | — |
| 208 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 25 | #414 | — |
| 209 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 25 | #509 | — |
| 210 | Mango Languages Learning | `com.mango.android` | 25 | #410 | — |
| 211 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 25 | #515 | — |
| 212 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 25 | #14 | — |
| 213 | Widget Pro | `com.ayman.widget` | 25 | #598 | — |
| 214 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 24 | #401 | — |
| 215 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 24 | #470 | — |
| 216 | Forest: Stay Focused | `cc.forestapp` | 24 | #295 | — |
| 217 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 24 | #260 | — |
| 218 | ITVX | `air.ITVMobilePlayer` | 24 | #640 | — |
| 219 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 24 | #307 | — |
| 220 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 24 | #225 | — |
| 221 | Shopee: Mua Sắm Online | `com.shopee.vn` | 24 | #303 | — |
| 222 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 23 | #434 | — |
| 223 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 23 | #383 | — |
| 224 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 23 | #447 | — |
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
| 235 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 21 | #57 | — |
| 236 | Cookie Clicker | `org.dashnet.cookieclicker` | 20 | #572 | — |
| 237 | Google Family Link | `com.google.android.apps.kids.familylink` | 20 | #247 | — |
| 238 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 20 | #237 | — |
| 239 | Hik-Connect - for End User | `com.connect.enduser` | 20 | #36 | — |
| 240 | mymind | `com.mymind.access` | 20 | #304 | — |
| 241 | Preply: Language lessons | `com.preply` | 20 | #212 | — |
| 242 | Too Good To Go: End Food Waste | `com.app.tgtg` | 20 | #158 | — |
| 243 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 244 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 245 | UNiDAYS: Student Coupons | `com.myunidays` | 20 | #637 | — |
| 246 | Whering:Digital Closet Stylist | `com.whering.app` | 20 | #483 | — |
| 247 | Carrion | `com.devolverdigital.carrion` | 19 | #497 | — |
| 248 | Chord ai - learn any song | `com.chordai` | 19 | #456 | — |
| 249 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 19 | #330 | — |
| 250 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 19 | #450 | — |
| 251 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 19 | #546 | — |
| 252 | Homescapes | `com.playrix.homescapes` | 19 | #343 | — |
| 253 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 254 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 19 | #368 | — |
| 255 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 19 | #398 | — |
| 256 | Remote Gamepad | `com.remotegamepad` | 19 | #594 | — |
| 257 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 19 | #32 | — |
| 258 | Stimuler AI: English Fluency | `com.stimuler` | 19 | #478 | — |
| 259 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 260 | Falou - Fast language learning | `com.moymer.falou` | 18 | #80 | — |
| 261 | HiNative - Language Learning | `com.lang8.hinative` | 18 | #204 | — |
| 262 | italki: learn any language | `com.italki.app` | 18 | #270 | — |
| 263 | Kik — Messaging & Chat App | `kik.android` | 18 | #457 | — |
| 264 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 265 | Netto plus | `com.valuephone.vpnetto` | 18 | #373 | — |
| 266 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 267 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 18 | #518 | — |
| 268 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 17 | #84 | — |
| 269 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 17 | #332 | — |
| 270 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 271 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 17 | #258 | — |
| 272 | SHEIN-Shopping Online | `com.zzkko` | 17 | #392 | — |
| 273 | Shopee: Black Friday 2026 | `com.shopee.br` | 17 | #468 | — |
| 274 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 17 | #99 | — |
| 275 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 276 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 16 | #633 | — |
| 277 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 16 | #461 | — |
| 278 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 16 | #328 | — |
| 279 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 15 | #403 | — |
| 280 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 15 | #358 | — |
| 281 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 15 | #69 | — |
| 282 | AlfredCamera Home Security app | `com.ivuu` | 15 | #441 | — |
| 283 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 284 | Atoms - from Atomic Habits | `app.getatoms.android` | 15 | #198 | — |
| 285 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 286 | Digital Wellbeing | `com.samsung.android.wellbeing` | 15 | #65 | — |
| 287 | DuoCards - Vocabulary Builder | `com.duocards.app` | 15 | #407 | — |
| 288 | Farm Heroes Saga | `com.king.farmheroessaga` | 15 | #417 | — |
| 289 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 15 | #381 | — |
| 290 | Meta Horizon | `com.oculus.twilight` | 15 | #335 | — |
| 291 | Music Speed Changer | `com.smp.musicspeed` | 15 | #542 | — |
| 292 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 15 | #259 | — |
| 293 | Samsung Theme Park | `com.samsung.android.themedesigner` | 15 | #54 | — |
| 294 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 295 | Speak: Language Learning | `com.selabs.speak` | 15 | #78 | — |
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
| 306 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 14 | #614 | — |
| 307 | My Stocks Portfolio | `co.peeksoft.stocks` | 14 | #647 | — |
| 308 | Nice Catch | `com.samsung.android.app.goodcatch` | 14 | #56 | — |
| 309 | Oura | `com.ouraring.oura` | 14 | #163 | — |
| 310 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 14 | #432 | — |
| 311 | Samsung Cloud | `com.samsung.android.scloud` | 14 | #64 | — |
| 312 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 14 | #66 | — |
| 313 | Samsung NotiStar | `com.samsung.systemui.notilus` | 14 | #52 | — |
| 314 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 315 | Speak English with Loora AI | `com.loora.app` | 14 | #347 | — |
| 316 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 14 | #583 | — |
| 317 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 14 | #641 | — |
| 318 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 13 | #390 | — |
| 319 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 13 | #399 | — |
| 320 | Anonymous Chat / AnonChat | `io.anonchat` | 13 | #336 | — |
| 321 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 322 | Compress Image Size KB MB | `com.iloveimg` | 13 | #321 | — |
| 323 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 13 | #33 | — |
| 324 | Drawboard PDF | `com.drawboard.pdf` | 13 | #1367 | — |
| 325 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 326 | HeeSay: LGBTQ+ Community | `com.blued.international` | 13 | #562 | — |
| 327 | Learn Languages with Music | `com.elasthink.lyricstraining` | 13 | #199 | — |
| 328 | Metronome Beats | `com.andymstone.metronome` | 13 | #448 | — |
| 329 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 13 | #207 | — |
| 330 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 331 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 13 | #48 | — |
| 332 | Samsung Routines + | `com.samsung.android.app.routineplus` | 13 | #50 | — |
| 333 | Samsung Sound | `com.sec.android.av.samsungsound` | 13 | #223 | — |
| 334 | Taobao | `com.taobao.taobao` | 13 | #411 | — |
| 335 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 13 | #667 | ran |
| 336 | Vigloo - Premier Short Dramas | `com.vigloo` | 13 | #652 | ran |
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
| 411 | Yoga \| Down Dog | `com.downdogapp` | 10 | #618 | — |
| 412 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 413 | Al Quran Indonesia | `com.andi.alquran.id` | 9 | #477 | — |
| 414 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 415 | Audio Remote | `com.samsung.samsungband` | 9 | #60 | — |
| 416 | Capybara Go! | `com.habby.capybara` | 9 | #548 | — |
| 417 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 418 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 419 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 420 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 9 | #442 | — |
| 421 | Gumtree – Buy & Sell | `com.gumtree.android` | 9 | #216 | — |
| 422 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 423 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 9 | #263 | — |
| 424 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 9 | #642 | — |
| 425 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 9 | #91 | — |
| 426 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 427 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 428 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 429 | MusWall: Music Album Wallpaper | `com.automan.albumwallpaper` | 9 | #1328 | — |
| 430 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 9 | #334 | — |
| 431 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 9 | #344 | — |
| 432 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | ran |
| 433 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 434 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 435 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 9 | #70 | — |
| 436 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 9 | #73 | — |
| 437 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 9 | #63 | — |
| 438 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 439 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 440 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 441 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 442 | Samsung Tips | `com.samsung.android.app.tips` | 9 | #59 | — |
| 443 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 444 | Score! Hero | `com.firsttouchgames.story` | 9 | #665 | ran |
| 445 | Speech Recognition & Synthesis | `com.google.android.tts` | 9 | #121 | — |
| 446 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 9 | #533 | — |
| 447 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 9 | #103 | — |
| 448 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 449 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 450 | Veicolo | `it.talimac.veicolo` | 9 | #1314 | ran |
| 451 | Voidpet Garden: Mental Health | `com.voidpet` | 9 | #90 | — |
| 452 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 9 | #376 | — |
| 453 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 8 | #278 | — |
| 454 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 455 | Emochi: Chat With Character | `com.flow.mobile` | 8 | #1317 | — |
| 456 | Eventbrite App | `com.eventbrite.attendee` | 8 | #215 | — |
| 457 | Find Me Gluten Free | `com.fmgf.free` | 8 | #454 | — |
| 458 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 459 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 8 | #528 | — |
| 460 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 8 | #1083 | ran |
| 461 | Gemini Notebook | `com.google.android.apps.labs.language.tailwind` | 8 | #1356 | ran |
| 462 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 463 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 464 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 465 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 8 | #194 | — |
| 466 | Mealbird: Macro Meal Planner | `app.mealbird` | 8 | #395 | — |
| 467 | Nest | `com.nest.android` | 8 | #279 | — |
| 468 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 469 | PlayStation Family | `com.playstation.ohana.android` | 8 | #181 | — |
| 470 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 8 | #219 | — |
| 471 | Randonautica | `com.randonautica.app` | 8 | #296 | — |
| 472 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 473 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 474 | AccuRadio | `com.slipstream.accuradio` | 7 | #86 | — |
| 475 | Alta Daily: Digital AI Closet | `com.alta` | 7 | #218 | — |
| 476 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 477 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 478 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 479 | Deepstash: Smarter Every Day! | `com.deepstash` | 7 | #1363 | — |
| 480 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 481 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 482 | GoodShort - Short Dramas Hub | `com.newreading.goodreels` | 7 | #1326 | — |
| 483 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | ran |
| 484 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 485 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 486 | Krakio: Daily Trivia Dive | `com.krillion.app` | 7 | #424 | — |
| 487 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 488 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 489 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 490 | Masterstrap | `com.masterstrap.app` | 7 | #666 | ran |
| 491 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 7 | #494 | — |
| 492 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 493 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 494 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 7 | #421 | — |
| 495 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 496 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 497 | Save, earn, thrive with TOTUM | `com.totum.student` | 7 | #38 | — |
| 498 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 499 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 500 | Skool | `com.skool.skoolcommunities` | 7 | #88 | — |
| 501 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 502 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 503 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 7 | #79 | — |
| 504 | Whicons - White Icon Pack | `com.whicons.iconpack` | 7 | #196 | — |
| 505 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 506 | Another Page: Read to Unlock | `app.anotherpage` | 6 | #1373 | — |
| 507 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 508 | Fuji X Weekly — Film Recipes | `com.fujixweekly.FujiXWeekly` | 6 | #1339 | ran |
| 509 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 510 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 511 | INSMART Health | `com.lefu.insmart` | 6 | #170 | — |
| 512 | JBL Headphones | `jbl.stc.com` | 6 | #240 | — |
| 513 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 514 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 515 | Lumosity: Brain Training Games | `com.lumoslabs.lumosity` | 6 | #1369 | — |
| 516 | mObywatel | `pl.nask.mobywatel` | 6 | #1360 | ran |
| 517 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
| 518 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 6 | #437 | — |
| 519 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 520 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 521 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 522 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 523 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 524 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 525 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 526 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 6 | #423 | — |
| 527 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 6 | #6 | — |
| 528 | zeta: AI Chat, Story, Play | `com.scatterlab.messenger` | 6 | #1354 | ran |
| 529 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 530 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | ran |
| 531 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 532 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 533 | Bump - real life is happening | `co.amo.android.location` | 5 | #1362 | — |
| 534 | Catholic Study Bible App | `org.lighthousecatholicmedia.lcmbible` | 5 | #1368 | — |
| 535 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 536 | djay - DJ App & AI Mixer | `com.algoriddim.djay_free` | 5 | #1378 | — |
| 537 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 538 | Frameo: Share to photo frames | `net.frameo.app` | 5 | #1348 | ran |
| 539 | Friends – Raise AI Companions | `com.slay.pengu` | 5 | #1372 | — |
| 540 | Gold Digger FRVR | `com.frvr.golddigger` | 5 | #1370 | — |
| 541 | Hindu Calendar - Drik Panchang | `com.drikp.core` | 5 | #1365 | — |
| 542 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 543 | Influenster | `com.influenster` | 5 | #267 | — |
| 544 | InstAddr | `air.kukulive.mailnow` | 5 | #1376 | — |
| 545 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 546 | Kea: Button Remapper | `com.techiboystudios.kea` | 5 | #1375 | — |
| 547 | Lotus Chess – Trainer | `com.lotuschess.app` | 5 | #1364 | — |
| 548 | Melolo - Short Dramas & Reels | `com.worldance.drama` | 5 | #1377 | — |
| 549 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 550 | Pattern Health | `health.pattern.android` | 5 | #150 | — |
| 551 | PKP INTERCITY - Kupuj bilety | `pkp.ic.eicmobile` | 5 | #1359 | ran |
| 552 | POLREGIO - bilety kolejowe | `pl.polregio` | 5 | #1358 | ran |
| 553 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 554 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 555 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 556 | SMS Organizer | `com.microsoft.android.smsorganizer` | 5 | #1371 | — |
| 557 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 5 | #201 | — |
| 558 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 559 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 560 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 561 | Yousician: Learn & Play Guitar | `com.yousician.yousician` | 5 | #1374 | — |
| 562 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 563 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 564 | BitLife | `com.candywriter.bitlife` | 4 | #1338 | ran |
<!-- AI_PATCH_RANKING_END -->