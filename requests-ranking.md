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
| 1 | AdGuard VPN — private proxy | `com.adguard.vpn` | 507 | #646 | — |
| 2 | 8 Ball Pool | `com.miniclip.eightballpool` | 324 | #1351 | ran |
| 3 | Balatro | `com.playstack.balatro.android` | 288 | #570 | ran |
| 4 | FL Studio Mobile | `com.imageline.FLM` | 278 | #568 | — |
| 5 | DeepL Translate | `com.deepl.mobiletranslator` | 274 | #387 | — |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 269 | #1352 | ran |
| 7 | Geometry Dash | `com.robtopx.geometryjump` | 251 | #551 | ran |
| 8 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 232 | #274 | — |
| 9 | Signal Private Messenger | `org.thoughtcrime.securesms` | 211 | #379 | — |
| 10 | Google Translate | `com.google.android.apps.translate` | 205 | #337 | — |
| 11 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 202 | #487 | — |
| 12 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 188 | #525 | ran |
| 13 | TP-Link Tapo | `com.tplink.iot` | 188 | #620 | ran |
| 14 | Google Lens | `com.google.ar.lens` | 179 | #248 | — |
| 15 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 179 | #413 | — |
| 16 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 170 | #427 | — |
| 17 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 168 | #560 | — |
| 18 | Snapseed | `com.niksoftware.snapseed` | 164 | #299 | — |
| 19 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 161 | #490 | — |
| 20 | Temp Mail - Temporary Email | `com.tempmail` | 161 | #1349 | ran |
| 21 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 161 | #440 | ran |
| 22 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 152 | #355 | — |
| 23 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 133 | #574 | — |
| 24 | AdGuard Mail & Temp Mail | `com.adguard.email` | 129 | #613 | — |
| 25 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 125 | #402 | — |
| 26 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 123 | #631 | — |
| 27 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 121 | #439 | — |
| 28 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 120 | #241 | — |
| 29 | Notion: AI Workspace | `notion.id` | 114 | #290 | — |
| 30 | YouTube Studio | `com.google.android.apps.youtube.creator` | 113 | #391 | — |
| 31 | Character AI: Chat, Talk, Text | `ai.character.app` | 111 | #507 | — |
| 32 | Dead Cells | `com.playdigious.deadcells.mobile` | 111 | #435 | — |
| 33 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 109 | #397 | — |
| 34 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 106 | #519 | — |
| 35 | Google Assistant | `com.google.android.apps.googleassistant` | 105 | #233 | — |
| 36 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 105 | #189 | ran |
| 37 | Wallpaper Engine | `io.wallpaperengine.weclient` | 101 | #185 | ran |
| 38 | Google Keep - Notes and lists | `com.google.android.keep` | 100 | #272 | — |
| 39 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 97 | #491 | ran |
| 40 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 97 | #479 | ran |
| 41 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 95 | #495 | ran |
| 42 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 94 | #576 | — |
| 43 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 94 | #626 | — |
| 44 | Udemy - Online Courses | `com.udemy.android` | 91 | #168 | — |
| 45 | Ludo King® | `com.ludo.king` | 88 | #377 | — |
| 46 | TuneIn Radio: Music & Sports | `tunein.player` | 87 | #1350 | ran |
| 47 | Brawl Stars | `com.supercell.brawlstars` | 86 | #425 | — |
| 48 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 86 | #587 | — |
| 49 | Photoroom: AI Photo & Video | `com.photoroom.app` | 85 | #539 | — |
| 50 | Wallpapers | `com.google.android.apps.wallpaper` | 84 | #416 | — |
| 51 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 84 | #597 | — |
| 52 | Google Docs | `com.google.android.apps.docs.editors.docs` | 83 | #252 | — |
| 53 | Zomato: Food Delivery & Dining | `com.application.zomato` | 82 | #628 | — |
| 54 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 81 | #577 | — |
| 55 | Aloha Browser - Private VPN | `com.aloha.browser` | 79 | #1353 | ran |
| 56 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 57 | Uber: Rides, eats, hotels | `com.ubercab` | 77 | #346 | — |
| 58 | addy.io | `host.stjin.anonaddy` | 75 | #323 | — |
| 59 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 74 | #608 | — |
| 60 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 74 | #545 | — |
| 61 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 74 | #314 | — |
| 62 | Getcontact | `app.source.getcontact` | 73 | #634 | — |
| 63 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 73 | #538 | — |
| 64 | Google Meet | `com.google.android.apps.tachyon` | 71 | #596 | — |
| 65 | Stumble Guys | `com.kitkagames.fallbuddies` | 68 | #367 | — |
| 66 | Gallery | `com.google.android.apps.photosgo` | 67 | #235 | — |
| 67 | Xiaomi Home | `com.xiaomi.smarthome` | 67 | #380 | — |
| 68 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 66 | #481 | — |
| 69 | Google Earth | `com.google.earth` | 66 | #245 | — |
| 70 | Kagi | `com.kagi.search` | 66 | #322 | — |
| 71 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 65 | #599 | — |
| 72 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 62 | #593 | — |
| 73 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 62 | #433 | — |
| 74 | BALL x PIT | `com.devolverdigital.ballxpit` | 60 | #522 | — |
| 75 | Coursera: Grow your career | `org.coursera.android` | 60 | #176 | — |
| 76 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 60 | #629 | — |
| 77 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 59 | #285 | — |
| 78 | Steam Link | `com.valvesoftware.steamlink` | 59 | #284 | — |
| 79 | eFootBase: DB & Community | `com.wildpluto.efbase` | 57 | #592 | — |
| 80 | KMPlayer - All Video Player | `com.kmplayer` | 57 | #615 | — |
| 81 | Vinted: Shop & sell pre-loved | `fr.vinted` | 57 | #426 | ran |
| 82 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 56 | #210 | — |
| 83 | Mobolist: Phone Prices & Specs | `com.mobolist` | 56 | #586 | — |
| 84 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 56 | #142 | — |
| 85 | Amazon Kindle: Reading App | `com.amazon.kindle` | 55 | #220 | — |
| 86 | Google Tasks | `com.google.android.apps.tasks` | 55 | #243 | — |
| 87 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 55 | #591 | — |
| 88 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 55 | #635 | — |
| 89 | Evo Pop | `com.zeptolab.evopop` | 53 | #110 | — |
| 90 | Google Cloud | `com.google.android.apps.cloudconsole` | 53 | #232 | — |
| 91 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 53 | #567 | — |
| 92 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 52 | #524 | — |
| 93 | Anker soundcore | `com.oceanwing.soundcore` | 52 | #430 | — |
| 94 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 52 | #506 | — |
| 95 | Blitzer.de PRO | `de.blitzer.plus` | 51 | #465 | — |
| 96 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 51 | #342 | — |
| 97 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 49 | #386 | — |
| 98 | Calculator | `com.google.android.calculator` | 49 | #234 | — |
| 99 | Felicity Music Player (Trial) | `app.simple.felicity` | 49 | #627 | — |
| 100 | Grow Empire: Rome | `com.empire.grow.rome` | 49 | #143 | — |
| 101 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 49 | #624 | — |
| 102 | Qobuz: Music & Editorial | `com.qobuz.music` | 49 | #419 | — |
| 103 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 49 | #513 | — |
| 104 | Instant Mail - disposable mail | `com.temporary.email.pro` | 48 | #643 | — |
| 105 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 48 | #499 | — |
| 106 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 48 | #149 | — |
| 107 | Clock | `com.google.android.deskclock` | 47 | #362 | — |
| 108 | Google’s Find Hub | `com.google.android.apps.adm` | 47 | #251 | — |
| 109 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 46 | #622 | — |
| 110 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 46 | #555 | — |
| 111 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 44 | #155 | — |
| 112 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 44 | #34 | — |
| 113 | 魔法使いの夜 | `com.aniplex.mahoyo` | 44 | #293 | — |
| 114 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 43 | #529 | — |
| 115 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 43 | #589 | — |
| 116 | Radio Garden | `com.jonathanpuckey.radiogarden` | 43 | #160 | — |
| 117 | rednote | `com.xingin.xhs` | 43 | #378 | — |
| 118 | HelloTalk - Learn Languages | `com.hellotalk` | 42 | #409 | — |
| 119 | METROV Launcher | `com.tuzkituan.metrov` | 42 | #473 | — |
| 120 | Readle: Learn Languages Daily | `com.langster.languages` | 42 | #480 | — |
| 121 | Friday Night Funkin' | `me.funkin.fnf` | 41 | #559 | — |
| 122 | Indeed Job Search | `com.indeed.android.jobsearch` | 41 | #206 | — |
| 123 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 41 | #384 | — |
| 124 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 40 | #45 | — |
| 125 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 40 | #648 | — |
| 126 | Google Classroom | `com.google.android.apps.classroom` | 40 | #249 | — |
| 127 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 40 | #250 | — |
| 128 | HoYoLAB | `com.mihoyo.hoyolab` | 40 | #316 | — |
| 129 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 40 | #406 | — |
| 130 | Last.fm | `fm.last.android` | 40 | #308 | — |
| 131 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 40 | #353 | — |
| 132 | stats.fm for Spotify | `dev.netlob.spotistats` | 40 | #167 | — |
| 133 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 39 | #404 | — |
| 134 | Electrical Calculations | `it.Ettore.calcolielettrici` | 39 | #288 | — |
| 135 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 39 | #175 | — |
| 136 | Meta AI | `com.facebook.stella` | 38 | #109 | — |
| 137 | Aloha Browser (Beta) | `com.alohamobile.browser` | 37 | #453 | — |
| 138 | Electrical Cost | `it.Ettore.spesaelettrica` | 37 | #47 | — |
| 139 | RaiPlay | `it.rainet` | 37 | #459 | — |
| 140 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 141 | StoryGraph | `com.thestorygraph.thestorygraph` | 37 | #159 | — |
| 142 | RaspController | `it.Ettore.raspcontroller` | 36 | #44 | — |
| 143 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 35 | #331 | — |
| 144 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 35 | #443 | — |
| 145 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 35 | #146 | — |
| 146 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 35 | #147 | — |
| 147 | SonarFace | `it.ettoregallina.sonarface` | 35 | #42 | — |
| 148 | ArduController | `it.Ettore.arducontroller` | 34 | #43 | — |
| 149 | CARROT Weather | `com.grailr.carrotweather` | 34 | #1380 | — |
| 150 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 34 | #46 | — |
| 151 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 34 | #289 | — |
| 152 | Slice & Dice | `com.com.tann.dice` | 34 | #503 | — |
| 153 | Vice 6 Companion | `com.vice6.companion` | 34 | #298 | — |
| 154 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 33 | #492 | — |
| 155 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 33 | #122 | — |
| 156 | Redact: Delete Tweets & Posts | `dev.redact.app` | 33 | #431 | — |
| 157 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 33 | #301 | — |
| 158 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 33 | #510 | — |
| 159 | Zepp | `com.huami.watch.hmwatchmanager` | 33 | #458 | — |
| 160 | LightElf | `com.canwin.lightelf` | 32 | #40 | — |
| 161 | Moises: The Musician's AI App | `ai.moises` | 32 | #139 | — |
| 162 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 32 | #489 | — |
| 163 | Windy.app - Enhanced forecast | `co.windyapp.android` | 32 | #610 | — |
| 164 | Any.do - To do list & Calendar | `com.anydo` | 31 | #585 | — |
| 165 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 166 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 167 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 31 | #350 | — |
| 168 | Health Connect | `com.google.android.apps.healthdata` | 31 | #246 | — |
| 169 | lares 4.0 | `it.kseniasecurity.lares4` | 31 | #41 | — |
| 170 | Link to Windows | `com.microsoft.appmanager` | 31 | #125 | — |
| 171 | Microsoft Authenticator | `com.azure.authenticator` | 31 | #133 | — |
| 172 | Nintendo Switch App | `com.nintendo.znca` | 31 | #184 | — |
| 173 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 31 | #221 | — |
| 174 | Shopee Indonesia | `com.shopee.id` | 31 | #505 | — |
| 175 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 31 | #418 | — |
| 176 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 31 | #370 | — |
| 177 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 31 | #238 | — |
| 178 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 30 | #520 | — |
| 179 | Loklok：HD Movie&TV | `com.risa.umbra` | 30 | #486 | — |
| 180 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 30 | #516 | — |
| 181 | Forum, a Facebook app | `com.facebook.ember` | 29 | #317 | — |
| 182 | Google Go | `com.google.android.apps.searchlite` | 29 | #236 | — |
| 183 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 29 | #302 | — |
| 184 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 28 | #464 | — |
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
| 195 | Google Slides | `com.google.android.apps.docs.editors.slides` | 27 | #244 | — |
| 196 | Microsoft Translator | `com.microsoft.translator` | 27 | #188 | — |
| 197 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 198 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 199 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 27 | #92 | — |
| 200 | V380 Pro | `com.macrovideo.v380pro` | 27 | #488 | — |
| 201 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 26 | #469 | — |
| 202 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 26 | #511 | — |
| 203 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 26 | #414 | — |
| 204 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 26 | #501 | — |
| 205 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 26 | #14 | — |
| 206 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 26 | #229 | — |
| 207 | Widget Pro | `com.ayman.widget` | 26 | #598 | — |
| 208 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 25 | #485 | — |
| 209 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 25 | #606 | — |
| 210 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 25 | #300 | — |
| 211 | Forest: Stay Focused | `cc.forestapp` | 25 | #295 | — |
| 212 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 25 | #509 | — |
| 213 | Mango Languages Learning | `com.mango.android` | 25 | #410 | — |
| 214 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 25 | #515 | — |
| 215 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 25 | #225 | — |
| 216 | Shopee: Mua Sắm Online | `com.shopee.vn` | 25 | #303 | — |
| 217 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 24 | #401 | — |
| 218 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 24 | #470 | — |
| 219 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 24 | #260 | — |
| 220 | ITVX | `air.ITVMobilePlayer` | 24 | #640 | — |
| 221 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 24 | #447 | — |
| 222 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 24 | #307 | — |
| 223 | Samsung Members | `com.samsung.android.voc` | 24 | #228 | — |
| 224 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 23 | #434 | — |
| 225 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 23 | #383 | — |
| 226 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 23 | #309 | — |
| 227 | Plato: Fun Multiplayer Games | `com.plato.android` | 23 | #530 | — |
| 228 | Starbucks | `com.starbucks.mobilecard` | 23 | #616 | — |
| 229 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 23 | #345 | — |
| 230 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 23 | #451 | — |
| 231 | eFHUB™ 27 | `com.nova.peshub22` | 22 | #543 | — |
| 232 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 233 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 22 | #224 | — |
| 234 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 22 | #526 | — |
| 235 | mymind | `com.mymind.access` | 21 | #304 | — |
| 236 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 21 | #57 | — |
| 237 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 21 | #32 | — |
| 238 | Cookie Clicker | `org.dashnet.cookieclicker` | 20 | #572 | — |
| 239 | Google Family Link | `com.google.android.apps.kids.familylink` | 20 | #247 | — |
| 240 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 20 | #237 | — |
| 241 | Hik-Connect - for End User | `com.connect.enduser` | 20 | #36 | — |
| 242 | Homescapes | `com.playrix.homescapes` | 20 | #343 | — |
| 243 | Preply: Language lessons | `com.preply` | 20 | #212 | — |
| 244 | Too Good To Go: End Food Waste | `com.app.tgtg` | 20 | #158 | — |
| 245 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 246 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 247 | UNiDAYS: Student Coupons | `com.myunidays` | 20 | #637 | — |
| 248 | Whering:Digital Closet Stylist | `com.whering.app` | 20 | #483 | — |
| 249 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 19 | #164 | — |
| 250 | Carrion | `com.devolverdigital.carrion` | 19 | #497 | — |
| 251 | Chord ai - learn any song | `com.chordai` | 19 | #456 | — |
| 252 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 19 | #330 | — |
| 253 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 19 | #450 | — |
| 254 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 19 | #546 | — |
| 255 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 256 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 19 | #368 | — |
| 257 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 19 | #398 | — |
| 258 | Remote Gamepad | `com.remotegamepad` | 19 | #594 | — |
| 259 | Stimuler AI: English Fluency | `com.stimuler` | 19 | #478 | — |
| 260 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 18 | #84 | — |
| 261 | Falou - Fast language learning | `com.moymer.falou` | 18 | #80 | — |
| 262 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 18 | #633 | — |
| 263 | HiNative - Language Learning | `com.lang8.hinative` | 18 | #204 | — |
| 264 | italki: learn any language | `com.italki.app` | 18 | #270 | — |
| 265 | Kik — Messaging & Chat App | `kik.android` | 18 | #457 | — |
| 266 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 267 | Netto plus | `com.valuephone.vpnetto` | 18 | #373 | — |
| 268 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 269 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 18 | #518 | — |
| 270 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 17 | #332 | — |
| 271 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 272 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 17 | #258 | — |
| 273 | SHEIN-Shopping Online | `com.zzkko` | 17 | #392 | — |
| 274 | Shopee: Black Friday 2026 | `com.shopee.br` | 17 | #468 | — |
| 275 | Speak: Language Learning | `com.selabs.speak` | 17 | #78 | — |
| 276 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 17 | #99 | — |
| 277 | AlfredCamera Home Security app | `com.ivuu` | 16 | #441 | — |
| 278 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 16 | #621 | — |
| 279 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 280 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 16 | #461 | — |
| 281 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 16 | #328 | — |
| 282 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 15 | #403 | — |
| 283 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 15 | #358 | — |
| 284 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 15 | #69 | — |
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
| 318 | Taobao | `com.taobao.taobao` | 14 | #411 | — |
| 319 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 14 | #641 | — |
| 320 | Vigloo - Premier Short Dramas | `com.vigloo` | 14 | #652 | ran |
| 321 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 13 | #390 | — |
| 322 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 13 | #399 | — |
| 323 | Anonymous Chat / AnonChat | `io.anonchat` | 13 | #336 | — |
| 324 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 325 | Compress Image Size KB MB | `com.iloveimg` | 13 | #321 | — |
| 326 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 13 | #33 | — |
| 327 | Drawboard PDF | `com.drawboard.pdf` | 13 | #1367 | — |
| 328 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 329 | HeeSay: LGBTQ+ Community | `com.blued.international` | 13 | #562 | — |
| 330 | Metronome Beats | `com.andymstone.metronome` | 13 | #448 | — |
| 331 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 13 | #207 | — |
| 332 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 333 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 13 | #48 | — |
| 334 | Samsung Routines + | `com.samsung.android.app.routineplus` | 13 | #50 | — |
| 335 | Samsung Sound | `com.sec.android.av.samsungsound` | 13 | #223 | — |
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
| 347 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 12 | #71 | — |
| 348 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 349 | Kickstarter | `com.kickstarter.kickstarter` | 12 | #266 | — |
| 350 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 12 | #540 | — |
| 351 | McDonald's | `com.mcdonalds.mobileapp` | 12 | #209 | — |
| 352 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 353 | PS Remote Play | `com.playstation.remoteplay` | 12 | #182 | — |
| 354 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 12 | #180 | — |
| 355 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 12 | #333 | — |
| 356 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 12 | #230 | — |
| 357 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 12 | #55 | — |
| 358 | Sprechübung | `ai.englishcoach.intensiv` | 12 | #523 | — |
| 359 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 360 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 12 | #474 | — |
| 361 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 362 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 363 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 364 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 11 | #385 | — |
| 365 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 11 | #571 | — |
| 366 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 367 | Ethaf إتحاف | `com.ASC.Ethaaf` | 11 | #202 | — |
| 368 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 11 | #536 | — |
| 369 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 11 | #306 | — |
| 370 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 371 | K MANGA | `com.kodansha.kmanga` | 11 | #504 | — |
| 372 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 11 | #400 | — |
| 373 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 11 | #94 | ran |
| 374 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 375 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 11 | #601 | — |
| 376 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 11 | #179 | — |
| 377 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 11 | #554 | — |
| 378 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 379 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 380 | Samsung News | `com.samsung.android.app.spage` | 11 | #39 | — |
| 381 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 382 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 11 | #429 | — |
| 383 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 11 | #10 | — |
| 384 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 11 | #553 | — |
| 385 | VNeID | `com.vnid` | 11 | #294 | — |
| 386 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 10 | #186 | — |
| 387 | AT Theme Studio | `com.at.studio` | 10 | #1366 | — |
| 388 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 10 | #371 | — |
| 389 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 390 | Depop - Buy & Sell Clothes | `com.depop` | 10 | #565 | — |
| 391 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 10 | #623 | — |
| 392 | Dunk Shot | `com.ketchapp.dunkshot` | 10 | #625 | — |
| 393 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 394 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 395 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 10 | #255 | — |
| 396 | Govee Home | `com.govee.home` | 10 | #277 | — |
| 397 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 398 | MyJio: For Everything Jio | `com.jio.myjio` | 10 | #325 | — |
| 399 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 400 | Pentastic | `com.samsung.android.pentastic` | 10 | #67 | — |
| 401 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 402 | Root: Community Chat & Voice | `com.rootapp.mobile` | 10 | #422 | — |
| 403 | Shuffles by Pinterest | `com.pinterest.shuffles` | 10 | #420 | — |
| 404 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 10 | #580 | — |
| 405 | Tapas – Comics and Novels | `com.tapastic` | 10 | #83 | — |
| 406 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 10 | #578 | — |
| 407 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 10 | #498 | — |
| 408 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 10 | #87 | — |
| 409 | Tomb Raider Reloaded | `com.squareenix.oko` | 10 | #1332 | — |
| 410 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 411 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 412 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 10 | #376 | — |
| 413 | Yoga \| Down Dog | `com.downdogapp` | 10 | #618 | — |
| 414 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 415 | Al Quran Indonesia | `com.andi.alquran.id` | 9 | #477 | — |
| 416 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 417 | Audio Remote | `com.samsung.samsungband` | 9 | #60 | — |
| 418 | Capybara Go! | `com.habby.capybara` | 9 | #548 | — |
| 419 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 420 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 421 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 422 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 9 | #442 | — |
| 423 | Gemini Notebook | `com.google.android.apps.labs.language.tailwind` | 9 | #1356 | ran |
| 424 | Gumtree – Buy & Sell | `com.gumtree.android` | 9 | #216 | — |
| 425 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 426 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 9 | #263 | — |
| 427 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 9 | #642 | — |
| 428 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 9 | #91 | — |
| 429 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 430 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 431 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 432 | MusWall: Music Album Wallpaper | `com.automan.albumwallpaper` | 9 | #1328 | — |
| 433 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 9 | #334 | — |
| 434 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 9 | #344 | — |
| 435 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 436 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 437 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 9 | #70 | — |
| 438 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 9 | #73 | — |
| 439 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 9 | #63 | — |
| 440 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 441 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 442 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 443 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 444 | Samsung Tips | `com.samsung.android.app.tips` | 9 | #59 | — |
| 445 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 446 | Score! Hero | `com.firsttouchgames.story` | 9 | #665 | ran |
| 447 | Speech Recognition & Synthesis | `com.google.android.tts` | 9 | #121 | — |
| 448 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 9 | #533 | — |
| 449 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 9 | #103 | — |
| 450 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 451 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 452 | Veicolo | `it.talimac.veicolo` | 9 | #1314 | ran |
| 453 | Voidpet Garden: Mental Health | `com.voidpet` | 9 | #90 | — |
| 454 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 8 | #278 | — |
| 455 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 8 | #484 | — |
| 456 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 457 | Emochi: Chat With Character | `com.flow.mobile` | 8 | #1317 | — |
| 458 | Eventbrite App | `com.eventbrite.attendee` | 8 | #215 | — |
| 459 | Find Me Gluten Free | `com.fmgf.free` | 8 | #454 | — |
| 460 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 461 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 8 | #528 | — |
| 462 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 8 | #1083 | ran |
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
| 499 | Rain Alarm | `de.mdiener.rain.usa` | 7 | #581 | — |
| 500 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 501 | Save, earn, thrive with TOTUM | `com.totum.student` | 7 | #38 | — |
| 502 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 503 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 504 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 505 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 506 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 7 | #79 | — |
| 507 | Whicons - White Icon Pack | `com.whicons.iconpack` | 7 | #196 | — |
| 508 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 509 | Yousician: Learn & Play Guitar | `com.yousician.yousician` | 7 | #1374 | — |
| 510 | Another Page: Read to Unlock | `app.anotherpage` | 6 | #1373 | — |
| 511 | Catholic Study Bible App | `org.lighthousecatholicmedia.lcmbible` | 6 | #1368 | — |
| 512 | djay - DJ App & AI Mixer | `com.algoriddim.djay_free` | 6 | #1378 | — |
| 513 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 514 | Frameo: Share to photo frames | `net.frameo.app` | 6 | #1348 | ran |
| 515 | Fuji X Weekly — Film Recipes | `com.fujixweekly.FujiXWeekly` | 6 | #1339 | ran |
| 516 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 517 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 518 | INSMART Health | `com.lefu.insmart` | 6 | #170 | — |
| 519 | JBL Headphones | `jbl.stc.com` | 6 | #240 | — |
| 520 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 521 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 522 | Lotus Chess – Trainer | `com.lotuschess.app` | 6 | #1364 | — |
| 523 | Melolo - Short Dramas & Reels | `com.worldance.drama` | 6 | #1377 | — |
| 524 | Mob Control | `com.vincentb.MobControl` | 6 | #1382 | — |
| 525 | mObywatel | `pl.nask.mobywatel` | 6 | #1360 | ran |
| 526 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
| 527 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 6 | #437 | — |
| 528 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 529 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 530 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 531 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 532 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 533 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 534 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 6 | #423 | — |
| 535 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 6 | #6 | — |
| 536 | zeta: AI Chat, Story, Play | `com.scatterlab.messenger` | 6 | #1354 | ran |
| 537 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 538 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | ran |
| 539 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 540 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 541 | Bump - real life is happening | `co.amo.android.location` | 5 | #1362 | — |
| 542 | CapCut Pad | `com.lemon.ccpadpro` | 5 | #1381 | — |
| 543 | Carly — OBD2 car scanner | `com.iViNi.bmwhatLite` | 5 | #1379 | — |
| 544 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 545 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 546 | Friends – Raise AI Companions | `com.slay.pengu` | 5 | #1372 | — |
| 547 | Hindu Calendar - Drik Panchang | `com.drikp.core` | 5 | #1365 | — |
| 548 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 549 | Influenster | `com.influenster` | 5 | #267 | — |
| 550 | InstAddr | `air.kukulive.mailnow` | 5 | #1376 | — |
| 551 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 552 | Kea: Button Remapper | `com.techiboystudios.kea` | 5 | #1375 | — |
| 553 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 554 | Pattern Health | `health.pattern.android` | 5 | #150 | — |
| 555 | PKP INTERCITY - Kupuj bilety | `pkp.ic.eicmobile` | 5 | #1359 | ran |
| 556 | POLREGIO - bilety kolejowe | `pl.polregio` | 5 | #1358 | ran |
| 557 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 558 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 559 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 560 | SMS Organizer | `com.microsoft.android.smsorganizer` | 5 | #1371 | — |
| 561 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 5 | #201 | — |
| 562 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 563 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 564 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 565 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 566 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 567 | BitLife | `com.candywriter.bitlife` | 4 | #1338 | ran |
<!-- AI_PATCH_RANKING_END -->