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
| 1 | AdGuard VPN — private proxy | `com.adguard.vpn` | 525 | #646 | — |
| 2 | 8 Ball Pool | `com.miniclip.eightballpool` | 336 | #1351 | ran |
| 3 | FL Studio Mobile | `com.imageline.FLM` | 294 | #568 | — |
| 4 | Balatro | `com.playstack.balatro.android` | 292 | #570 | ran |
| 5 | DeepL Translate | `com.deepl.mobiletranslator` | 281 | #387 | — |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 275 | #1352 | ran |
| 7 | Geometry Dash | `com.robtopx.geometryjump` | 261 | #551 | ran |
| 8 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 246 | #274 | — |
| 9 | Signal Private Messenger | `org.thoughtcrime.securesms` | 222 | #379 | — |
| 10 | Google Translate | `com.google.android.apps.translate` | 212 | #337 | — |
| 11 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 210 | #487 | — |
| 12 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 198 | #525 | ran |
| 13 | TP-Link Tapo | `com.tplink.iot` | 191 | #620 | ran |
| 14 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 189 | #413 | — |
| 15 | Google Lens | `com.google.ar.lens` | 185 | #248 | — |
| 16 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 177 | #560 | — |
| 17 | Snapseed | `com.niksoftware.snapseed` | 175 | #299 | — |
| 18 | Temp Mail - Temporary Email | `com.tempmail` | 174 | #1349 | ran |
| 19 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 173 | #427 | — |
| 20 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 165 | #440 | ran |
| 21 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 164 | #355 | — |
| 22 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 164 | #490 | — |
| 23 | AdGuard Mail & Temp Mail | `com.adguard.email` | 137 | #613 | — |
| 24 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 136 | #574 | — |
| 25 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 129 | #402 | — |
| 26 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 127 | #439 | — |
| 27 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 124 | #241 | — |
| 28 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 124 | #631 | — |
| 29 | Notion: AI Workspace | `notion.id` | 122 | #290 | — |
| 30 | Character AI: Chat, Talk, Text | `ai.character.app` | 118 | #507 | — |
| 31 | YouTube Studio | `com.google.android.apps.youtube.creator` | 115 | #391 | — |
| 32 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 113 | #397 | — |
| 33 | Dead Cells | `com.playdigious.deadcells.mobile` | 113 | #435 | — |
| 34 | Google Assistant | `com.google.android.apps.googleassistant` | 113 | #233 | — |
| 35 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 111 | #189 | ran |
| 36 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 108 | #519 | — |
| 37 | Wallpaper Engine | `io.wallpaperengine.weclient` | 107 | #185 | ran |
| 38 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 105 | #491 | ran |
| 39 | Google Keep - Notes and lists | `com.google.android.keep` | 103 | #272 | — |
| 40 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 101 | #495 | ran |
| 41 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 100 | #479 | ran |
| 42 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 96 | #576 | — |
| 43 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 94 | #626 | — |
| 44 | Udemy - Online Courses | `com.udemy.android` | 94 | #168 | — |
| 45 | TuneIn Radio: Music & Sports | `tunein.player` | 92 | #1350 | ran |
| 46 | Brawl Stars | `com.supercell.brawlstars` | 89 | #425 | — |
| 47 | Ludo King® | `com.ludo.king` | 89 | #377 | — |
| 48 | Wallpapers | `com.google.android.apps.wallpaper` | 89 | #416 | — |
| 49 | Photoroom: AI Photo & Video | `com.photoroom.app` | 88 | #539 | — |
| 50 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 87 | #587 | — |
| 51 | Google Docs | `com.google.android.apps.docs.editors.docs` | 86 | #252 | — |
| 52 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 85 | #577 | — |
| 53 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 84 | #597 | — |
| 54 | Zomato: Food Delivery & Dining | `com.application.zomato` | 83 | #628 | — |
| 55 | Aloha Browser - Private VPN | `com.aloha.browser` | 82 | #1353 | ran |
| 56 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 81 | #314 | — |
| 57 | Uber: Rides, eats, hotels | `com.ubercab` | 80 | #346 | — |
| 58 | addy.io | `host.stjin.anonaddy` | 79 | #323 | — |
| 59 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 60 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 77 | #538 | — |
| 61 | Getcontact | `app.source.getcontact` | 75 | #634 | — |
| 62 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 75 | #608 | — |
| 63 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 74 | #545 | — |
| 64 | Kagi | `com.kagi.search` | 73 | #322 | — |
| 65 | Google Meet | `com.google.android.apps.tachyon` | 72 | #596 | — |
| 66 | Gallery | `com.google.android.apps.photosgo` | 70 | #235 | — |
| 67 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 68 | #481 | — |
| 68 | Google Earth | `com.google.earth` | 68 | #245 | — |
| 69 | Stumble Guys | `com.kitkagames.fallbuddies` | 68 | #367 | — |
| 70 | Xiaomi Home | `com.xiaomi.smarthome` | 68 | #380 | — |
| 71 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 66 | #599 | — |
| 72 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 63 | #433 | — |
| 73 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 63 | #285 | — |
| 74 | Steam Link | `com.valvesoftware.steamlink` | 63 | #284 | — |
| 75 | BALL x PIT | `com.devolverdigital.ballxpit` | 62 | #522 | — |
| 76 | Coursera: Grow your career | `org.coursera.android` | 62 | #176 | — |
| 77 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 62 | #593 | — |
| 78 | KMPlayer - All Video Player | `com.kmplayer` | 62 | #615 | — |
| 79 | Vinted: Shop & sell pre-loved | `fr.vinted` | 61 | #426 | ran |
| 80 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 61 | #629 | — |
| 81 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 58 | #210 | — |
| 82 | Amazon Kindle: Reading App | `com.amazon.kindle` | 57 | #220 | — |
| 83 | Blitzer.de PRO | `de.blitzer.plus` | 57 | #465 | — |
| 84 | eFootBase: DB & Community | `com.wildpluto.efbase` | 57 | #592 | — |
| 85 | Evo Pop | `com.zeptolab.evopop` | 57 | #110 | — |
| 86 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 57 | #635 | — |
| 87 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 56 | #342 | — |
| 88 | Mobolist: Phone Prices & Specs | `com.mobolist` | 56 | #586 | — |
| 89 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 56 | #591 | — |
| 90 | Google Tasks | `com.google.android.apps.tasks` | 55 | #243 | — |
| 91 | Felicity Music Player (Trial) | `app.simple.felicity` | 54 | #627 | — |
| 92 | Google Cloud | `com.google.android.apps.cloudconsole` | 54 | #232 | — |
| 93 | Anker soundcore | `com.oceanwing.soundcore` | 53 | #430 | — |
| 94 | Grow Empire: Rome | `com.empire.grow.rome` | 53 | #143 | — |
| 95 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 53 | #149 | — |
| 96 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 53 | #567 | — |
| 97 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 52 | #524 | — |
| 98 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 52 | #506 | — |
| 99 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 51 | #624 | — |
| 100 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 50 | #386 | — |
| 101 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 50 | #622 | — |
| 102 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 50 | #555 | — |
| 103 | Qobuz: Music & Editorial | `com.qobuz.music` | 50 | #419 | — |
| 104 | Calculator | `com.google.android.calculator` | 49 | #234 | — |
| 105 | Instant Mail - disposable mail | `com.temporary.email.pro` | 49 | #643 | — |
| 106 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 49 | #499 | — |
| 107 | Radio Garden | `com.jonathanpuckey.radiogarden` | 49 | #160 | — |
| 108 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 49 | #513 | — |
| 109 | Clock | `com.google.android.deskclock` | 47 | #362 | — |
| 110 | Google’s Find Hub | `com.google.android.apps.adm` | 47 | #251 | — |
| 111 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 47 | #34 | — |
| 112 | METROV Launcher | `com.tuzkituan.metrov` | 46 | #473 | — |
| 113 | Google Classroom | `com.google.android.apps.classroom` | 44 | #249 | — |
| 114 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 44 | #406 | — |
| 115 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 44 | #155 | — |
| 116 | 魔法使いの夜 | `com.aniplex.mahoyo` | 44 | #293 | — |
| 117 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 43 | #529 | — |
| 118 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 43 | #589 | — |
| 119 | Indeed Job Search | `com.indeed.android.jobsearch` | 43 | #206 | — |
| 120 | Last.fm | `fm.last.android` | 43 | #308 | — |
| 121 | rednote | `com.xingin.xhs` | 43 | #378 | — |
| 122 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 42 | #175 | — |
| 123 | Friday Night Funkin' | `me.funkin.fnf` | 42 | #559 | — |
| 124 | HelloTalk - Learn Languages | `com.hellotalk` | 42 | #409 | — |
| 125 | Readle: Learn Languages Daily | `com.langster.languages` | 42 | #480 | — |
| 126 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 42 | #384 | — |
| 127 | stats.fm for Spotify | `dev.netlob.spotistats` | 42 | #167 | — |
| 128 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 41 | #648 | — |
| 129 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 40 | #45 | — |
| 130 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 40 | #250 | — |
| 131 | HoYoLAB | `com.mihoyo.hoyolab` | 40 | #316 | — |
| 132 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 40 | #353 | — |
| 133 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 39 | #404 | — |
| 134 | Electrical Calculations | `it.Ettore.calcolielettrici` | 39 | #288 | — |
| 135 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 39 | #146 | — |
| 136 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 39 | #147 | — |
| 137 | CARROT Weather | `com.grailr.carrotweather` | 38 | #1380 | — |
| 138 | Meta AI | `com.facebook.stella` | 38 | #109 | — |
| 139 | RaiPlay | `it.rainet` | 38 | #459 | — |
| 140 | Vice 6 Companion | `com.vice6.companion` | 38 | #298 | — |
| 141 | Aloha Browser (Beta) | `com.alohamobile.browser` | 37 | #453 | — |
| 142 | Electrical Cost | `it.Ettore.spesaelettrica` | 37 | #47 | — |
| 143 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 37 | #122 | — |
| 144 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 145 | StoryGraph | `com.thestorygraph.thestorygraph` | 37 | #159 | — |
| 146 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 36 | #331 | — |
| 147 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 36 | #443 | — |
| 148 | RaspController | `it.Ettore.raspcontroller` | 36 | #44 | — |
| 149 | Link to Windows | `com.microsoft.appmanager` | 35 | #125 | — |
| 150 | Microsoft Authenticator | `com.azure.authenticator` | 35 | #133 | — |
| 151 | SonarFace | `it.ettoregallina.sonarface` | 35 | #42 | — |
| 152 | ArduController | `it.Ettore.arducontroller` | 34 | #43 | — |
| 153 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 34 | #46 | — |
| 154 | Moises: The Musician's AI App | `ai.moises` | 34 | #139 | — |
| 155 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 34 | #289 | — |
| 156 | Slice & Dice | `com.com.tann.dice` | 34 | #503 | — |
| 157 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 33 | #492 | — |
| 158 | Redact: Delete Tweets & Posts | `dev.redact.app` | 33 | #431 | — |
| 159 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 33 | #301 | — |
| 160 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 33 | #510 | — |
| 161 | Zepp | `com.huami.watch.hmwatchmanager` | 33 | #458 | — |
| 162 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 32 | #520 | — |
| 163 | Expressive Island | `app.expressiveisland` | 32 | #1322 | — |
| 164 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 32 | #350 | — |
| 165 | LightElf | `com.canwin.lightelf` | 32 | #40 | — |
| 166 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 32 | #489 | — |
| 167 | Windy.app - Enhanced forecast | `co.windyapp.android` | 32 | #610 | — |
| 168 | Any.do - To do list & Calendar | `com.anydo` | 31 | #585 | — |
| 169 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 170 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 171 | Health Connect | `com.google.android.apps.healthdata` | 31 | #246 | — |
| 172 | lares 4.0 | `it.kseniasecurity.lares4` | 31 | #41 | — |
| 173 | Loklok：HD Movie&TV | `com.risa.umbra` | 31 | #486 | — |
| 174 | Microsoft Translator | `com.microsoft.translator` | 31 | #188 | — |
| 175 | Nintendo Switch App | `com.nintendo.znca` | 31 | #184 | — |
| 176 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 31 | #221 | — |
| 177 | Shopee Indonesia | `com.shopee.id` | 31 | #505 | — |
| 178 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 31 | #418 | — |
| 179 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 31 | #370 | — |
| 180 | Widget Pro | `com.ayman.widget` | 31 | #598 | — |
| 181 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 31 | #238 | — |
| 182 | Forum, a Facebook app | `com.facebook.ember` | 30 | #317 | — |
| 183 | Google Go | `com.google.android.apps.searchlite` | 30 | #236 | — |
| 184 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 30 | #590 | — |
| 185 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 30 | #516 | — |
| 186 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 29 | #579 | — |
| 187 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 29 | #302 | — |
| 188 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 28 | #464 | — |
| 189 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 28 | #496 | — |
| 190 | Google Chat | `com.google.android.apps.dynamite` | 28 | #239 | — |
| 191 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 28 | #254 | — |
| 192 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 28 | #632 | — |
| 193 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 28 | #174 | ran |
| 194 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 28 | #644 | — |
| 195 | Bingers: TV & Movie Tracker | `app.bingers` | 27 | #636 | — |
| 196 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 27 | #511 | — |
| 197 | Fable: Track & Discuss Books | `co.fable.fable` | 27 | #203 | — |
| 198 | Forest: Stay Focused | `cc.forestapp` | 27 | #295 | — |
| 199 | Google Slides | `com.google.android.apps.docs.editors.slides` | 27 | #244 | — |
| 200 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 201 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 27 | #92 | — |
| 202 | V380 Pro | `com.macrovideo.v380pro` | 27 | #488 | — |
| 203 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 26 | #469 | — |
| 204 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 26 | #414 | — |
| 205 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 26 | #501 | — |
| 206 | Mango Languages Learning | `com.mango.android` | 26 | #410 | — |
| 207 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 26 | #14 | — |
| 208 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 26 | #229 | — |
| 209 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 25 | #485 | — |
| 210 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 25 | #606 | — |
| 211 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 25 | #300 | — |
| 212 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 25 | #470 | — |
| 213 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 25 | #509 | — |
| 214 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 25 | #515 | — |
| 215 | Plato: Fun Multiplayer Games | `com.plato.android` | 25 | #530 | — |
| 216 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 25 | #225 | — |
| 217 | Shopee: Mua Sắm Online | `com.shopee.vn` | 25 | #303 | — |
| 218 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 24 | #401 | — |
| 219 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 24 | #260 | — |
| 220 | ITVX | `air.ITVMobilePlayer` | 24 | #640 | — |
| 221 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 24 | #383 | — |
| 222 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 24 | #447 | — |
| 223 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 24 | #307 | — |
| 224 | Samsung Members | `com.samsung.android.voc` | 24 | #228 | — |
| 225 | Starbucks | `com.starbucks.mobilecard` | 24 | #616 | — |
| 226 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 24 | #345 | — |
| 227 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 23 | #434 | — |
| 228 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 23 | #224 | — |
| 229 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 23 | #309 | — |
| 230 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 23 | #451 | — |
| 231 | eFHUB™ 27 | `com.nova.peshub22` | 22 | #543 | — |
| 232 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 233 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 22 | #526 | — |
| 234 | Google Family Link | `com.google.android.apps.kids.familylink` | 21 | #247 | — |
| 235 | Hik-Connect - for End User | `com.connect.enduser` | 21 | #36 | — |
| 236 | mymind | `com.mymind.access` | 21 | #304 | — |
| 237 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 21 | #57 | — |
| 238 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 21 | #32 | — |
| 239 | Too Good To Go: End Food Waste | `com.app.tgtg` | 21 | #158 | — |
| 240 | UNiDAYS: Student Coupons | `com.myunidays` | 21 | #637 | — |
| 241 | Cookie Clicker | `org.dashnet.cookieclicker` | 20 | #572 | — |
| 242 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 20 | #237 | — |
| 243 | Homescapes | `com.playrix.homescapes` | 20 | #343 | — |
| 244 | Preply: Language lessons | `com.preply` | 20 | #212 | — |
| 245 | Stimuler AI: English Fluency | `com.stimuler` | 20 | #478 | — |
| 246 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 247 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 248 | Whering:Digital Closet Stylist | `com.whering.app` | 20 | #483 | — |
| 249 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 19 | #164 | — |
| 250 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 19 | #84 | — |
| 251 | Carrion | `com.devolverdigital.carrion` | 19 | #497 | — |
| 252 | Chord ai - learn any song | `com.chordai` | 19 | #456 | — |
| 253 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 19 | #330 | — |
| 254 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 19 | #450 | — |
| 255 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 19 | #546 | — |
| 256 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 19 | #633 | — |
| 257 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 258 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 19 | #368 | — |
| 259 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 19 | #398 | — |
| 260 | Remote Gamepad | `com.remotegamepad` | 19 | #594 | — |
| 261 | Falou - Fast language learning | `com.moymer.falou` | 18 | #80 | — |
| 262 | HiNative - Language Learning | `com.lang8.hinative` | 18 | #204 | — |
| 263 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 18 | #187 | — |
| 264 | italki: learn any language | `com.italki.app` | 18 | #270 | — |
| 265 | Kik — Messaging & Chat App | `kik.android` | 18 | #457 | — |
| 266 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 267 | Netto plus | `com.valuephone.vpnetto` | 18 | #373 | — |
| 268 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 269 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 18 | #258 | — |
| 270 | Speak: Language Learning | `com.selabs.speak` | 18 | #78 | — |
| 271 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 18 | #518 | — |
| 272 | Daily Mail: Breaking News | `com.dailymail.online` | 17 | #561 | — |
| 273 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 17 | #332 | — |
| 274 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 17 | #259 | — |
| 275 | SHEIN-Shopping Online | `com.zzkko` | 17 | #392 | — |
| 276 | Shopee: Black Friday 2026 | `com.shopee.br` | 17 | #468 | — |
| 277 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 17 | #99 | — |
| 278 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 16 | #358 | — |
| 279 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 16 | #69 | — |
| 280 | AlfredCamera Home Security app | `com.ivuu` | 16 | #441 | — |
| 281 | Atoms - from Atomic Habits | `app.getatoms.android` | 16 | #198 | — |
| 282 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 16 | #621 | — |
| 283 | Digital Wellbeing | `com.samsung.android.wellbeing` | 16 | #65 | — |
| 284 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 16 | #461 | — |
| 285 | McDonald's | `com.mcdonalds.mobileapp` | 16 | #209 | — |
| 286 | Music Speed Changer | `com.smp.musicspeed` | 16 | #542 | — |
| 287 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 16 | #328 | — |
| 288 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 15 | #403 | — |
| 289 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 290 | DuoCards - Vocabulary Builder | `com.duocards.app` | 15 | #407 | — |
| 291 | EWA: Learn Languages | `com.ewa.ewaapp` | 15 | #444 | — |
| 292 | Farm Heroes Saga | `com.king.farmheroessaga` | 15 | #417 | — |
| 293 | Friends – Raise AI Companions | `com.slay.pengu` | 15 | #1372 | — |
| 294 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 15 | #381 | — |
| 295 | Meta Horizon | `com.oculus.twilight` | 15 | #335 | — |
| 296 | Samsung Theme Park | `com.samsung.android.themedesigner` | 15 | #54 | — |
| 297 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 298 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 15 | #311 | — |
| 299 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 15 | #667 | ran |
| 300 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 15 | #318 | — |
| 301 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 14 | #390 | — |
| 302 | Calculator | `com.miui.calculator` | 14 | #438 | — |
| 303 | Compress Image Size KB MB | `com.iloveimg` | 14 | #321 | — |
| 304 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 14 | #312 | — |
| 305 | Financial Times: Business News | `com.ft.news` | 14 | #556 | — |
| 306 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 307 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 308 | German Dictionary for Learners | `de.verbformen.app` | 14 | #463 | — |
| 309 | Home Connect | `com.bshg.homeconnect.android.release` | 14 | #37 | — |
| 310 | JioGames: Play Cloud Games | `com.jio.jiogames` | 14 | #161 | — |
| 311 | Learn Languages with Music | `com.elasthink.lyricstraining` | 14 | #199 | — |
| 312 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 14 | #614 | — |
| 313 | My Stocks Portfolio | `co.peeksoft.stocks` | 14 | #647 | — |
| 314 | Nice Catch | `com.samsung.android.app.goodcatch` | 14 | #56 | — |
| 315 | Oura | `com.ouraring.oura` | 14 | #163 | — |
| 316 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 14 | #432 | — |
| 317 | Samsung Cloud | `com.samsung.android.scloud` | 14 | #64 | — |
| 318 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 14 | #66 | — |
| 319 | Samsung NotiStar | `com.samsung.systemui.notilus` | 14 | #52 | — |
| 320 | Samsung Sound | `com.sec.android.av.samsungsound` | 14 | #223 | — |
| 321 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 322 | Speak English with Loora AI | `com.loora.app` | 14 | #347 | — |
| 323 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 14 | #583 | — |
| 324 | Taobao | `com.taobao.taobao` | 14 | #411 | — |
| 325 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 14 | #641 | — |
| 326 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 14 | #10 | — |
| 327 | Vigloo - Premier Short Dramas | `com.vigloo` | 14 | #652 | ran |
| 328 | AMap Global | `com.autonavi.minimap` | 13 | #310 | — |
| 329 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 13 | #399 | — |
| 330 | Anonymous Chat / AnonChat | `io.anonchat` | 13 | #336 | — |
| 331 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 332 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 13 | #33 | — |
| 333 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 334 | HeeSay: LGBTQ+ Community | `com.blued.international` | 13 | #562 | — |
| 335 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 13 | #71 | — |
| 336 | Metronome Beats | `com.andymstone.metronome` | 13 | #448 | — |
| 337 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 13 | #207 | — |
| 338 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 339 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 13 | #230 | — |
| 340 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 13 | #48 | — |
| 341 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 13 | #55 | — |
| 342 | Samsung Routines + | `com.samsung.android.app.routineplus` | 13 | #50 | — |
| 343 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 344 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 12 | #208 | — |
| 345 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 12 | #532 | — |
| 346 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 12 | #605 | — |
| 347 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 348 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 12 | #385 | — |
| 349 | Bubble Screen Translate | `com.niven.translator` | 12 | #393 | — |
| 350 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 12 | #53 | — |
| 351 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 352 | Display Assistant | `com.samsung.android.displayassistant` | 12 | #51 | — |
| 353 | Drawboard PDF | `com.drawboard.pdf` | 12 | #1367 | — |
| 354 | Gemini Notebook | `com.google.android.apps.labs.language.tailwind` | 12 | #1356 | ran |
| 355 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 356 | Kickstarter | `com.kickstarter.kickstarter` | 12 | #266 | — |
| 357 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 12 | #540 | — |
| 358 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 359 | PS Remote Play | `com.playstation.remoteplay` | 12 | #182 | — |
| 360 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 12 | #180 | — |
| 361 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 12 | #333 | — |
| 362 | Sprechübung | `ai.englishcoach.intensiv` | 12 | #523 | — |
| 363 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 364 | Tapas – Comics and Novels | `com.tapastic` | 12 | #83 | — |
| 365 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 12 | #474 | — |
| 366 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 367 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 368 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 11 | #571 | — |
| 369 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 370 | Ethaf إتحاف | `com.ASC.Ethaaf` | 11 | #202 | — |
| 371 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 11 | #536 | — |
| 372 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 11 | #306 | — |
| 373 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 374 | Gold Digger FRVR | `com.frvr.golddigger` | 11 | #1370 | — |
| 375 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 11 | #255 | — |
| 376 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 11 | #475 | — |
| 377 | K MANGA | `com.kodansha.kmanga` | 11 | #504 | — |
| 378 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 11 | #400 | — |
| 379 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 11 | #344 | — |
| 380 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 11 | #94 | ran |
| 381 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 382 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 11 | #601 | — |
| 383 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 11 | #179 | — |
| 384 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 11 | #554 | — |
| 385 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 386 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 387 | Samsung News | `com.samsung.android.app.spage` | 11 | #39 | — |
| 388 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 389 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 11 | #429 | — |
| 390 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 11 | #553 | — |
| 391 | VNeID | `com.vnid` | 11 | #294 | — |
| 392 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 10 | #186 | — |
| 393 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 10 | #371 | — |
| 394 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 395 | Depop - Buy & Sell Clothes | `com.depop` | 10 | #565 | — |
| 396 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 10 | #623 | — |
| 397 | Dunk Shot | `com.ketchapp.dunkshot` | 10 | #625 | — |
| 398 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 399 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 400 | Govee Home | `com.govee.home` | 10 | #277 | — |
| 401 | Gumtree – Buy & Sell | `com.gumtree.android` | 10 | #216 | — |
| 402 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 10 | #319 | — |
| 403 | MyJio: For Everything Jio | `com.jio.myjio` | 10 | #325 | — |
| 404 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 405 | Pentastic | `com.samsung.android.pentastic` | 10 | #67 | — |
| 406 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 10 | #145 | — |
| 407 | Root: Community Chat & Voice | `com.rootapp.mobile` | 10 | #422 | — |
| 408 | Shuffles by Pinterest | `com.pinterest.shuffles` | 10 | #420 | — |
| 409 | Speech Recognition & Synthesis | `com.google.android.tts` | 10 | #121 | — |
| 410 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 10 | #580 | — |
| 411 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 10 | #578 | — |
| 412 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 10 | #498 | — |
| 413 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 10 | #87 | — |
| 414 | Tomb Raider Reloaded | `com.squareenix.oko` | 10 | #1332 | — |
| 415 | Tor Browser | `org.torproject.torbrowser` | 10 | #1386 | — |
| 416 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 417 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 418 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 10 | #376 | — |
| 419 | Yoga \| Down Dog | `com.downdogapp` | 10 | #618 | — |
| 420 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 421 | Al Quran Indonesia | `com.andi.alquran.id` | 9 | #477 | — |
| 422 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 423 | Audio Remote | `com.samsung.samsungband` | 9 | #60 | — |
| 424 | Capybara Go! | `com.habby.capybara` | 9 | #548 | — |
| 425 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 426 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 427 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 428 | Deepstash: Smarter Every Day! | `com.deepstash` | 9 | #1363 | — |
| 429 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 9 | #442 | — |
| 430 | Emochi: Chat With Character | `com.flow.mobile` | 9 | #1317 | — |
| 431 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 9 | #1083 | ran |
| 432 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 9 | #612 | — |
| 433 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 9 | #263 | — |
| 434 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 9 | #642 | — |
| 435 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 9 | #91 | — |
| 436 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 437 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 438 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 439 | MusWall: Music Album Wallpaper | `com.automan.albumwallpaper` | 9 | #1328 | — |
| 440 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 9 | #334 | — |
| 441 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 442 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 443 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 9 | #70 | — |
| 444 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 9 | #73 | — |
| 445 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 9 | #63 | — |
| 446 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 447 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 448 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 449 | Samsung Tips | `com.samsung.android.app.tips` | 9 | #59 | — |
| 450 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 451 | Score! Hero | `com.firsttouchgames.story` | 9 | #665 | ran |
| 452 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 9 | #533 | — |
| 453 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 9 | #103 | — |
| 454 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 455 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 456 | Veicolo | `it.talimac.veicolo` | 9 | #1314 | ran |
| 457 | Voidpet Garden: Mental Health | `com.voidpet` | 9 | #90 | — |
| 458 | YouVersion Bible App + Audio | `com.sirma.mobile.bible.android` | 9 | #1385 | — |
| 459 | AccuRadio | `com.slipstream.accuradio` | 8 | #86 | — |
| 460 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 8 | #278 | — |
| 461 | Alta Daily: Digital AI Closet | `com.alta` | 8 | #218 | — |
| 462 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 8 | #484 | — |
| 463 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 464 | CapCut Pad | `com.lemon.ccpadpro` | 8 | #1381 | — |
| 465 | DraStic | `com.dsemu.drastic` | 8 | #74 | — |
| 466 | Eventbrite App | `com.eventbrite.attendee` | 8 | #215 | — |
| 467 | Find Me Gluten Free | `com.fmgf.free` | 8 | #454 | — |
| 468 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 469 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 8 | #528 | — |
| 470 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 8 | #375 | — |
| 471 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 472 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 473 | InstAddr | `air.kukulive.mailnow` | 8 | #1376 | — |
| 474 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 8 | #194 | — |
| 475 | Lumosity: Brain Training Games | `com.lumoslabs.lumosity` | 8 | #1369 | — |
| 476 | Mealbird: Macro Meal Planner | `app.mealbird` | 8 | #395 | — |
| 477 | Nest | `com.nest.android` | 8 | #279 | — |
| 478 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 479 | PlayStation Family | `com.playstation.ohana.android` | 8 | #181 | — |
| 480 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 8 | #148 | — |
| 481 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 8 | #219 | — |
| 482 | Randonautica | `com.randonautica.app` | 8 | #296 | — |
| 483 | Skool | `com.skool.skoolcommunities` | 8 | #88 | — |
| 484 | Spoke Route Planner | `com.underwood.route_optimiser` | 8 | #584 | — |
| 485 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 486 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 487 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 488 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 489 | djay - DJ App & AI Mixer | `com.algoriddim.djay_free` | 7 | #1378 | — |
| 490 | GoodShort - Short Dramas Hub | `com.newreading.goodreels` | 7 | #1326 | — |
| 491 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | ran |
| 492 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 493 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 494 | Krakio: Daily Trivia Dive | `com.krillion.app` | 7 | #424 | — |
| 495 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 496 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 497 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 498 | Masterstrap | `com.masterstrap.app` | 7 | #666 | ran |
| 499 | Melolo - Short Dramas & Reels | `com.worldance.drama` | 7 | #1377 | — |
| 500 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 7 | #494 | — |
| 501 | NFC Tools | `com.wakdev.wdnfc` | 7 | #1383 | — |
| 502 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 503 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 504 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 7 | #421 | — |
| 505 | Rain Alarm | `de.mdiener.rain.usa` | 7 | #581 | — |
| 506 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 507 | Save, earn, thrive with TOTUM | `com.totum.student` | 7 | #38 | — |
| 508 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 509 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 510 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 7 | #201 | — |
| 511 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 512 | TrainPal - Cheap Train Tickets | `com.pal.train` | 7 | #153 | — |
| 513 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 7 | #79 | — |
| 514 | Whicons - White Icon Pack | `com.whicons.iconpack` | 7 | #196 | — |
| 515 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 516 | Yousician: Learn & Play Guitar | `com.yousician.yousician` | 7 | #1374 | — |
| 517 | zeta: AI Chat, Story, Play | `com.scatterlab.messenger` | 7 | #1354 | ran |
| 518 | Another Page: Read to Unlock | `app.anotherpage` | 6 | #1373 | — |
| 519 | Catholic Study Bible App | `org.lighthousecatholicmedia.lcmbible` | 6 | #1368 | — |
| 520 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 521 | Frameo: Share to photo frames | `net.frameo.app` | 6 | #1348 | ran |
| 522 | Fuji X Weekly — Film Recipes | `com.fujixweekly.FujiXWeekly` | 6 | #1339 | ran |
| 523 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 524 | Google Flow | `com.google.android.apps.labs.whisk` | 6 | #1384 | — |
| 525 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 526 | Hindu Calendar - Drik Panchang | `com.drikp.core` | 6 | #1365 | — |
| 527 | Influenster | `com.influenster` | 6 | #267 | — |
| 528 | INSMART Health | `com.lefu.insmart` | 6 | #170 | — |
| 529 | JBL Headphones | `jbl.stc.com` | 6 | #240 | — |
| 530 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 531 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 532 | Lotus Chess – Trainer | `com.lotuschess.app` | 6 | #1364 | — |
| 533 | Mob Control | `com.vincentb.MobControl` | 6 | #1382 | — |
| 534 | mObywatel | `pl.nask.mobywatel` | 6 | #1360 | ran |
| 535 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
| 536 | Pattern Health | `health.pattern.android` | 6 | #150 | — |
| 537 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 6 | #437 | — |
| 538 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 6 | #152 | — |
| 539 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 540 | SMS Organizer | `com.microsoft.android.smsorganizer` | 6 | #1371 | — |
| 541 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 542 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 543 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 544 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 545 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 6 | #423 | — |
| 546 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 6 | #6 | — |
| 547 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 6 | #213 | — |
| 548 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 549 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | ran |
| 550 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 551 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 552 | Bump - real life is happening | `co.amo.android.location` | 5 | #1362 | — |
| 553 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 554 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 555 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 556 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 557 | Kea: Button Remapper | `com.techiboystudios.kea` | 5 | #1375 | — |
| 558 | mewatch: Watch Video, Movies | `sg.mediacorp.android` | 5 | #1387 | — |
| 559 | Mullvad VPN | `net.mullvad.mullvadvpn` | 5 | #1388 | — |
| 560 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 561 | PKP INTERCITY - Kupuj bilety | `pkp.ic.eicmobile` | 5 | #1359 | ran |
| 562 | POLREGIO - bilety kolejowe | `pl.polregio` | 5 | #1358 | ran |
| 563 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 564 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 565 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 566 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 567 | Tor VPN Beta | `org.torproject.vpn` | 5 | #1389 | — |
| 568 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 569 | BitLife | `com.candywriter.bitlife` | 4 | #1338 | ran |
<!-- AI_PATCH_RANKING_END -->