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
| 1 | AdGuard VPN — private proxy | `com.adguard.vpn` | 534 | #646 | — |
| 2 | 8 Ball Pool | `com.miniclip.eightballpool` | 338 | #1351 | ran |
| 3 | FL Studio Mobile | `com.imageline.FLM` | 297 | #568 | — |
| 4 | Balatro | `com.playstack.balatro.android` | 295 | #570 | ran |
| 5 | DeepL Translate | `com.deepl.mobiletranslator` | 283 | #387 | — |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 279 | #1352 | ran |
| 7 | Geometry Dash | `com.robtopx.geometryjump` | 263 | #551 | ran |
| 8 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 247 | #274 | — |
| 9 | Signal Private Messenger | `org.thoughtcrime.securesms` | 226 | #379 | — |
| 10 | Google Translate | `com.google.android.apps.translate` | 215 | #337 | — |
| 11 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 213 | #487 | — |
| 12 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 200 | #525 | ran |
| 13 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 194 | #413 | — |
| 14 | TP-Link Tapo | `com.tplink.iot` | 192 | #620 | ran |
| 15 | Google Lens | `com.google.ar.lens` | 187 | #248 | — |
| 16 | Snapseed | `com.niksoftware.snapseed` | 179 | #299 | — |
| 17 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 177 | #560 | — |
| 18 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 175 | #427 | — |
| 19 | Temp Mail - Temporary Email | `com.tempmail` | 175 | #1349 | ran |
| 20 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 167 | #440 | ran |
| 21 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 165 | #355 | — |
| 22 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 164 | #490 | — |
| 23 | AdGuard Mail & Temp Mail | `com.adguard.email` | 140 | #613 | — |
| 24 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 137 | #574 | — |
| 25 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 130 | #402 | — |
| 26 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 129 | #439 | — |
| 27 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 126 | #241 | — |
| 28 | Notion: AI Workspace | `notion.id` | 126 | #290 | — |
| 29 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 124 | #631 | — |
| 30 | Character AI: Chat, Talk, Text | `ai.character.app` | 120 | #507 | — |
| 31 | YouTube Studio | `com.google.android.apps.youtube.creator` | 116 | #391 | — |
| 32 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 115 | #397 | — |
| 33 | Google Assistant | `com.google.android.apps.googleassistant` | 115 | #233 | — |
| 34 | Dead Cells | `com.playdigious.deadcells.mobile` | 114 | #435 | — |
| 35 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 112 | #189 | ran |
| 36 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 108 | #519 | — |
| 37 | Wallpaper Engine | `io.wallpaperengine.weclient` | 108 | #185 | ran |
| 38 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 107 | #491 | ran |
| 39 | Google Keep - Notes and lists | `com.google.android.keep` | 104 | #272 | — |
| 40 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 101 | #495 | ran |
| 41 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 101 | #479 | ran |
| 42 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 97 | #576 | — |
| 43 | TuneIn Radio: Music & Sports | `tunein.player` | 96 | #1350 | ran |
| 44 | Udemy - Online Courses | `com.udemy.android` | 96 | #168 | — |
| 45 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 94 | #626 | — |
| 46 | Photoroom: AI Photo & Video | `com.photoroom.app` | 92 | #539 | — |
| 47 | Brawl Stars | `com.supercell.brawlstars` | 90 | #425 | — |
| 48 | Ludo King® | `com.ludo.king` | 90 | #377 | — |
| 49 | Wallpapers | `com.google.android.apps.wallpaper` | 90 | #416 | — |
| 50 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 87 | #587 | — |
| 51 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 87 | #577 | — |
| 52 | Google Docs | `com.google.android.apps.docs.editors.docs` | 86 | #252 | — |
| 53 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 84 | #597 | — |
| 54 | Zomato: Food Delivery & Dining | `com.application.zomato` | 84 | #628 | — |
| 55 | addy.io | `host.stjin.anonaddy` | 83 | #323 | — |
| 56 | Aloha Browser - Private VPN | `com.aloha.browser` | 82 | #1353 | ran |
| 57 | Uber: Rides, eats, hotels | `com.ubercab` | 81 | #346 | — |
| 58 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 81 | #314 | — |
| 59 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 79 | #538 | — |
| 60 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 61 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 76 | #608 | — |
| 62 | Getcontact | `app.source.getcontact` | 75 | #634 | — |
| 63 | Kagi | `com.kagi.search` | 74 | #322 | — |
| 64 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 74 | #545 | — |
| 65 | Google Meet | `com.google.android.apps.tachyon` | 72 | #596 | — |
| 66 | Gallery | `com.google.android.apps.photosgo` | 70 | #235 | — |
| 67 | Google Earth | `com.google.earth` | 69 | #245 | — |
| 68 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 69 | #599 | — |
| 69 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 68 | #481 | — |
| 70 | Stumble Guys | `com.kitkagames.fallbuddies` | 68 | #367 | — |
| 71 | Xiaomi Home | `com.xiaomi.smarthome` | 68 | #380 | — |
| 72 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 64 | #285 | — |
| 73 | Steam Link | `com.valvesoftware.steamlink` | 64 | #284 | — |
| 74 | Coursera: Grow your career | `org.coursera.android` | 63 | #176 | — |
| 75 | KMPlayer - All Video Player | `com.kmplayer` | 63 | #615 | — |
| 76 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 63 | #433 | — |
| 77 | BALL x PIT | `com.devolverdigital.ballxpit` | 62 | #522 | — |
| 78 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 62 | #593 | — |
| 79 | Vinted: Shop & sell pre-loved | `fr.vinted` | 62 | #426 | ran |
| 80 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 62 | #629 | — |
| 81 | Amazon Kindle: Reading App | `com.amazon.kindle` | 58 | #220 | — |
| 82 | Blitzer.de PRO | `de.blitzer.plus` | 58 | #465 | — |
| 83 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 58 | #210 | — |
| 84 | eFootBase: DB & Community | `com.wildpluto.efbase` | 57 | #592 | — |
| 85 | Evo Pop | `com.zeptolab.evopop` | 57 | #110 | — |
| 86 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 57 | #342 | — |
| 87 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 57 | #591 | — |
| 88 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 57 | #635 | — |
| 89 | Google Tasks | `com.google.android.apps.tasks` | 56 | #243 | — |
| 90 | Mobolist: Phone Prices & Specs | `com.mobolist` | 56 | #586 | — |
| 91 | Felicity Music Player (Trial) | `app.simple.felicity` | 55 | #627 | — |
| 92 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 55 | #149 | — |
| 93 | Google Cloud | `com.google.android.apps.cloudconsole` | 54 | #232 | — |
| 94 | Grow Empire: Rome | `com.empire.grow.rome` | 54 | #143 | — |
| 95 | Anker soundcore | `com.oceanwing.soundcore` | 53 | #430 | — |
| 96 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 53 | #567 | — |
| 97 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 52 | #524 | — |
| 98 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 52 | #506 | — |
| 99 | Calculator | `com.google.android.calculator` | 51 | #234 | — |
| 100 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 51 | #622 | — |
| 101 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 51 | #555 | — |
| 102 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 51 | #624 | — |
| 103 | Qobuz: Music & Editorial | `com.qobuz.music` | 51 | #419 | — |
| 104 | Radio Garden | `com.jonathanpuckey.radiogarden` | 51 | #160 | — |
| 105 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 50 | #386 | — |
| 106 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 50 | #34 | — |
| 107 | Instant Mail - disposable mail | `com.temporary.email.pro` | 49 | #643 | — |
| 108 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 49 | #499 | — |
| 109 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 49 | #513 | — |
| 110 | Clock | `com.google.android.deskclock` | 47 | #362 | — |
| 111 | Google’s Find Hub | `com.google.android.apps.adm` | 47 | #251 | — |
| 112 | METROV Launcher | `com.tuzkituan.metrov` | 47 | #473 | — |
| 113 | Last.fm | `fm.last.android` | 46 | #308 | — |
| 114 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 45 | #406 | — |
| 115 | Readle: Learn Languages Daily | `com.langster.languages` | 45 | #480 | — |
| 116 | rednote | `com.xingin.xhs` | 45 | #378 | — |
| 117 | 魔法使いの夜 | `com.aniplex.mahoyo` | 45 | #293 | — |
| 118 | Google Classroom | `com.google.android.apps.classroom` | 44 | #249 | — |
| 119 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 44 | #155 | — |
| 120 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 43 | #529 | — |
| 121 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 43 | #589 | — |
| 122 | Indeed Job Search | `com.indeed.android.jobsearch` | 43 | #206 | — |
| 123 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 42 | #175 | — |
| 124 | Friday Night Funkin' | `me.funkin.fnf` | 42 | #559 | — |
| 125 | HelloTalk - Learn Languages | `com.hellotalk` | 42 | #409 | — |
| 126 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 42 | #384 | — |
| 127 | stats.fm for Spotify | `dev.netlob.spotistats` | 42 | #167 | — |
| 128 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 41 | #648 | — |
| 129 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 41 | #250 | — |
| 130 | RaiPlay | `it.rainet` | 41 | #459 | — |
| 131 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 40 | #45 | — |
| 132 | HoYoLAB | `com.mihoyo.hoyolab` | 40 | #316 | — |
| 133 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 40 | #353 | — |
| 134 | StoryGraph | `com.thestorygraph.thestorygraph` | 40 | #159 | — |
| 135 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 39 | #443 | — |
| 136 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 39 | #404 | — |
| 137 | Electrical Calculations | `it.Ettore.calcolielettrici` | 39 | #288 | — |
| 138 | Meta AI | `com.facebook.stella` | 39 | #109 | — |
| 139 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 39 | #146 | — |
| 140 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 39 | #147 | — |
| 141 | Vice 6 Companion | `com.vice6.companion` | 39 | #298 | — |
| 142 | CARROT Weather | `com.grailr.carrotweather` | 38 | #1380 | — |
| 143 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 38 | #122 | — |
| 144 | Aloha Browser (Beta) | `com.alohamobile.browser` | 37 | #453 | — |
| 145 | Electrical Cost | `it.Ettore.spesaelettrica` | 37 | #47 | — |
| 146 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 147 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 36 | #331 | — |
| 148 | Link to Windows | `com.microsoft.appmanager` | 36 | #125 | — |
| 149 | Microsoft Authenticator | `com.azure.authenticator` | 36 | #133 | — |
| 150 | RaspController | `it.Ettore.raspcontroller` | 36 | #44 | — |
| 151 | SonarFace | `it.ettoregallina.sonarface` | 35 | #42 | — |
| 152 | ArduController | `it.Ettore.arducontroller` | 34 | #43 | — |
| 153 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 34 | #46 | — |
| 154 | Moises: The Musician's AI App | `ai.moises` | 34 | #139 | — |
| 155 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 34 | #289 | — |
| 156 | Slice & Dice | `com.com.tann.dice` | 34 | #503 | — |
| 157 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 33 | #492 | — |
| 158 | Redact: Delete Tweets & Posts | `dev.redact.app` | 33 | #431 | — |
| 159 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 33 | #301 | — |
| 160 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 33 | #418 | — |
| 161 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 33 | #510 | — |
| 162 | Zepp | `com.huami.watch.hmwatchmanager` | 33 | #458 | — |
| 163 | Any.do - To do list & Calendar | `com.anydo` | 32 | #585 | — |
| 164 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 32 | #520 | — |
| 165 | Expressive Island | `app.expressiveisland` | 32 | #1322 | — |
| 166 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 32 | #350 | — |
| 167 | LightElf | `com.canwin.lightelf` | 32 | #40 | — |
| 168 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 32 | #489 | — |
| 169 | Nintendo Switch App | `com.nintendo.znca` | 32 | #184 | — |
| 170 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 32 | #221 | — |
| 171 | Widget Pro | `com.ayman.widget` | 32 | #598 | — |
| 172 | Windy.app - Enhanced forecast | `co.windyapp.android` | 32 | #610 | — |
| 173 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 32 | #238 | — |
| 174 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 175 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 176 | Google Go | `com.google.android.apps.searchlite` | 31 | #236 | — |
| 177 | Health Connect | `com.google.android.apps.healthdata` | 31 | #246 | — |
| 178 | lares 4.0 | `it.kseniasecurity.lares4` | 31 | #41 | — |
| 179 | Loklok：HD Movie&TV | `com.risa.umbra` | 31 | #486 | — |
| 180 | Microsoft Translator | `com.microsoft.translator` | 31 | #188 | — |
| 181 | Shopee Indonesia | `com.shopee.id` | 31 | #505 | — |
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
| 192 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 28 | #496 | — |
| 193 | Google Chat | `com.google.android.apps.dynamite` | 28 | #239 | — |
| 194 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 28 | #254 | — |
| 195 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 28 | #632 | — |
| 196 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 28 | #644 | — |
| 197 | Bingers: TV & Movie Tracker | `app.bingers` | 27 | #636 | — |
| 198 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 27 | #511 | — |
| 199 | Forest: Stay Focused | `cc.forestapp` | 27 | #295 | — |
| 200 | Google Slides | `com.google.android.apps.docs.editors.slides` | 27 | #244 | — |
| 201 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 202 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 27 | #92 | — |
| 203 | V380 Pro | `com.macrovideo.v380pro` | 27 | #488 | — |
| 204 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 26 | #469 | — |
| 205 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 26 | #470 | — |
| 206 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 26 | #414 | — |
| 207 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 26 | #501 | — |
| 208 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 26 | #14 | — |
| 209 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 26 | #229 | — |
| 210 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 25 | #485 | — |
| 211 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 25 | #606 | — |
| 212 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 25 | #300 | — |
| 213 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 25 | #383 | — |
| 214 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 25 | #509 | — |
| 215 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 25 | #447 | — |
| 216 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 25 | #515 | — |
| 217 | Plato: Fun Multiplayer Games | `com.plato.android` | 25 | #530 | — |
| 218 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 25 | #225 | — |
| 219 | Shopee: Mua Sắm Online | `com.shopee.vn` | 25 | #303 | — |
| 220 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 24 | #401 | — |
| 221 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 24 | #260 | — |
| 222 | ITVX | `air.ITVMobilePlayer` | 24 | #640 | — |
| 223 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 24 | #307 | — |
| 224 | Samsung Members | `com.samsung.android.voc` | 24 | #228 | — |
| 225 | Starbucks | `com.starbucks.mobilecard` | 24 | #616 | — |
| 226 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 23 | #434 | — |
| 227 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 23 | #224 | — |
| 228 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 23 | #309 | — |
| 229 | Too Good To Go: End Food Waste | `com.app.tgtg` | 23 | #158 | — |
| 230 | Whering:Digital Closet Stylist | `com.whering.app` | 23 | #483 | — |
| 231 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 23 | #451 | — |
| 232 | eFHUB™ 27 | `com.nova.peshub22` | 22 | #543 | — |
| 233 | Falou - Fast language learning | `com.moymer.falou` | 22 | #80 | — |
| 234 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 235 | Hik-Connect - for End User | `com.connect.enduser` | 22 | #36 | — |
| 236 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 22 | #526 | — |
| 237 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 22 | #57 | — |
| 238 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 22 | #32 | — |
| 239 | Google Family Link | `com.google.android.apps.kids.familylink` | 21 | #247 | — |
| 240 | mymind | `com.mymind.access` | 21 | #304 | — |
| 241 | Twilio Authy Authenticator | `com.authy.authy` | 21 | #214 | — |
| 242 | UNiDAYS: Student Coupons | `com.myunidays` | 21 | #637 | — |
| 243 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 20 | #84 | — |
| 244 | Cookie Clicker | `org.dashnet.cookieclicker` | 20 | #572 | — |
| 245 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 20 | #237 | — |
| 246 | Homescapes | `com.playrix.homescapes` | 20 | #343 | — |
| 247 | Preply: Language lessons | `com.preply` | 20 | #212 | — |
| 248 | Stimuler AI: English Fluency | `com.stimuler` | 20 | #478 | — |
| 249 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 250 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 19 | #164 | — |
| 251 | Carrion | `com.devolverdigital.carrion` | 19 | #497 | — |
| 252 | Chord ai - learn any song | `com.chordai` | 19 | #456 | — |
| 253 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 19 | #330 | — |
| 254 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 19 | #450 | — |
| 255 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 19 | #546 | — |
| 256 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 19 | #633 | — |
| 257 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 19 | #187 | — |
| 258 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 259 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 19 | #368 | — |
| 260 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 19 | #398 | — |
| 261 | Remote Gamepad | `com.remotegamepad` | 19 | #594 | — |
| 262 | Speak: Language Learning | `com.selabs.speak` | 19 | #78 | — |
| 263 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 19 | #667 | ran |
| 264 | HiNative - Language Learning | `com.lang8.hinative` | 18 | #204 | — |
| 265 | italki: learn any language | `com.italki.app` | 18 | #270 | — |
| 266 | Kik — Messaging & Chat App | `kik.android` | 18 | #457 | — |
| 267 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 268 | McDonald's | `com.mcdonalds.mobileapp` | 18 | #209 | — |
| 269 | Netto plus | `com.valuephone.vpnetto` | 18 | #373 | — |
| 270 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 271 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 18 | #258 | — |
| 272 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 18 | #518 | — |
| 273 | Daily Mail: Breaking News | `com.dailymail.online` | 17 | #561 | — |
| 274 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 17 | #332 | — |
| 275 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 17 | #259 | — |
| 276 | SHEIN-Shopping Online | `com.zzkko` | 17 | #392 | — |
| 277 | Shopee: Black Friday 2026 | `com.shopee.br` | 17 | #468 | — |
| 278 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 17 | #99 | — |
| 279 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 16 | #358 | — |
| 280 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 16 | #69 | — |
| 281 | AlfredCamera Home Security app | `com.ivuu` | 16 | #441 | — |
| 282 | Atoms - from Atomic Habits | `app.getatoms.android` | 16 | #198 | — |
| 283 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 16 | #621 | — |
| 284 | Digital Wellbeing | `com.samsung.android.wellbeing` | 16 | #65 | — |
| 285 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 16 | #461 | — |
| 286 | Music Speed Changer | `com.smp.musicspeed` | 16 | #542 | — |
| 287 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 16 | #328 | — |
| 288 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 16 | #583 | — |
| 289 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 15 | #403 | — |
| 290 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 291 | DuoCards - Vocabulary Builder | `com.duocards.app` | 15 | #407 | — |
| 292 | EWA: Learn Languages | `com.ewa.ewaapp` | 15 | #444 | — |
| 293 | Farm Heroes Saga | `com.king.farmheroessaga` | 15 | #417 | — |
| 294 | Friends – Raise AI Companions | `com.slay.pengu` | 15 | #1372 | — |
| 295 | Gemini Notebook | `com.google.android.apps.labs.language.tailwind` | 15 | #1356 | ran |
| 296 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 15 | #381 | — |
| 297 | Meta Horizon | `com.oculus.twilight` | 15 | #335 | — |
| 298 | Samsung Theme Park | `com.samsung.android.themedesigner` | 15 | #54 | — |
| 299 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 300 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 15 | #311 | — |
| 301 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 15 | #10 | — |
| 302 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 15 | #318 | — |
| 303 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 14 | #390 | — |
| 304 | AMap Global | `com.autonavi.minimap` | 14 | #310 | — |
| 305 | Anonymous Chat / AnonChat | `io.anonchat` | 14 | #336 | — |
| 306 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 14 | #292 | — |
| 307 | Calculator | `com.miui.calculator` | 14 | #438 | — |
| 308 | Compress Image Size KB MB | `com.iloveimg` | 14 | #321 | — |
| 309 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 14 | #312 | — |
| 310 | Financial Times: Business News | `com.ft.news` | 14 | #556 | — |
| 311 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 312 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 313 | German Dictionary for Learners | `de.verbformen.app` | 14 | #463 | — |
| 314 | Home Connect | `com.bshg.homeconnect.android.release` | 14 | #37 | — |
| 315 | JioGames: Play Cloud Games | `com.jio.jiogames` | 14 | #161 | — |
| 316 | Learn Languages with Music | `com.elasthink.lyricstraining` | 14 | #199 | — |
| 317 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 14 | #614 | — |
| 318 | My Stocks Portfolio | `co.peeksoft.stocks` | 14 | #647 | — |
| 319 | Nice Catch | `com.samsung.android.app.goodcatch` | 14 | #56 | — |
| 320 | Oura | `com.ouraring.oura` | 14 | #163 | — |
| 321 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 14 | #432 | — |
| 322 | Samsung Cloud | `com.samsung.android.scloud` | 14 | #64 | — |
| 323 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 14 | #66 | — |
| 324 | Samsung NotiStar | `com.samsung.systemui.notilus` | 14 | #52 | — |
| 325 | Samsung Sound | `com.sec.android.av.samsungsound` | 14 | #223 | — |
| 326 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 327 | Speak English with Loora AI | `com.loora.app` | 14 | #347 | — |
| 328 | Taobao | `com.taobao.taobao` | 14 | #411 | — |
| 329 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 14 | #641 | — |
| 330 | Vigloo - Premier Short Dramas | `com.vigloo` | 14 | #652 | ran |
| 331 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 13 | #399 | — |
| 332 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 13 | #33 | — |
| 333 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 334 | HeeSay: LGBTQ+ Community | `com.blued.international` | 13 | #562 | — |
| 335 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 13 | #71 | — |
| 336 | Metronome Beats | `com.andymstone.metronome` | 13 | #448 | — |
| 337 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 13 | #207 | — |
| 338 | PS Remote Play | `com.playstation.remoteplay` | 13 | #182 | — |
| 339 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 340 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 13 | #230 | — |
| 341 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 13 | #48 | — |
| 342 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 13 | #55 | — |
| 343 | Samsung Routines + | `com.samsung.android.app.routineplus` | 13 | #50 | — |
| 344 | Tapas – Comics and Novels | `com.tapastic` | 13 | #83 | — |
| 345 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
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
| 360 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 361 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 12 | #180 | — |
| 362 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 12 | #333 | — |
| 363 | Sprechübung | `ai.englishcoach.intensiv` | 12 | #523 | — |
| 364 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 365 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 12 | #474 | — |
| 366 | Tor Browser | `org.torproject.torbrowser` | 12 | #1386 | — |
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
| 378 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 11 | #475 | — |
| 379 | K MANGA | `com.kodansha.kmanga` | 11 | #504 | — |
| 380 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 11 | #400 | — |
| 381 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 11 | #344 | — |
| 382 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 11 | #94 | ran |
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
| 394 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 10 | #186 | — |
| 395 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 10 | #371 | — |
| 396 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 397 | Depop - Buy & Sell Clothes | `com.depop` | 10 | #565 | — |
| 398 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 10 | #623 | — |
| 399 | Dunk Shot | `com.ketchapp.dunkshot` | 10 | #625 | — |
| 400 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 401 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 402 | Govee Home | `com.govee.home` | 10 | #277 | — |
| 403 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 10 | #319 | — |
| 404 | InstAddr | `air.kukulive.mailnow` | 10 | #1376 | — |
| 405 | Mullvad VPN | `net.mullvad.mullvadvpn` | 10 | #1388 | — |
| 406 | MyJio: For Everything Jio | `com.jio.myjio` | 10 | #325 | — |
| 407 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 408 | Pentastic | `com.samsung.android.pentastic` | 10 | #67 | — |
| 409 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 10 | #145 | — |
| 410 | Root: Community Chat & Voice | `com.rootapp.mobile` | 10 | #422 | — |
| 411 | Shuffles by Pinterest | `com.pinterest.shuffles` | 10 | #420 | — |
| 412 | Speech Recognition & Synthesis | `com.google.android.tts` | 10 | #121 | — |
| 413 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 10 | #580 | — |
| 414 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 10 | #578 | — |
| 415 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 10 | #498 | — |
| 416 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 10 | #87 | — |
| 417 | Tomb Raider Reloaded | `com.squareenix.oko` | 10 | #1332 | — |
| 418 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 419 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 420 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 10 | #376 | — |
| 421 | Yoga \| Down Dog | `com.downdogapp` | 10 | #618 | — |
| 422 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 423 | Al Quran Indonesia | `com.andi.alquran.id` | 9 | #477 | — |
| 424 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 425 | Audio Remote | `com.samsung.samsungband` | 9 | #60 | — |
| 426 | BritBox: Home of British TV | `com.britbox.us` | 9 | #85 | — |
| 427 | CapCut Pad | `com.lemon.ccpadpro` | 9 | #1381 | — |
| 428 | Capybara Go! | `com.habby.capybara` | 9 | #548 | — |
| 429 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 430 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 431 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 432 | Deepstash: Smarter Every Day! | `com.deepstash` | 9 | #1363 | — |
| 433 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 9 | #442 | — |
| 434 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 9 | #1083 | ran |
| 435 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 9 | #612 | — |
| 436 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 9 | #263 | — |
| 437 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 9 | #642 | — |
| 438 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 9 | #91 | — |
| 439 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 440 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 441 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 442 | MusWall: Music Album Wallpaper | `com.automan.albumwallpaper` | 9 | #1328 | — |
| 443 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 9 | #334 | — |
| 444 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 445 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 446 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 9 | #70 | — |
| 447 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 9 | #73 | — |
| 448 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 9 | #63 | — |
| 449 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 450 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 451 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 452 | Samsung Tips | `com.samsung.android.app.tips` | 9 | #59 | — |
| 453 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 454 | Score! Hero | `com.firsttouchgames.story` | 9 | #665 | ran |
| 455 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 9 | #533 | — |
| 456 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 9 | #103 | — |
| 457 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 458 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 459 | Veicolo | `it.talimac.veicolo` | 9 | #1314 | ran |
| 460 | Voidpet Garden: Mental Health | `com.voidpet` | 9 | #90 | — |
| 461 | YouVersion Bible App + Audio | `com.sirma.mobile.bible.android` | 9 | #1385 | — |
| 462 | AccuRadio | `com.slipstream.accuradio` | 8 | #86 | — |
| 463 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 8 | #278 | — |
| 464 | Alta Daily: Digital AI Closet | `com.alta` | 8 | #218 | — |
| 465 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 8 | #484 | — |
| 466 | DraStic | `com.dsemu.drastic` | 8 | #74 | — |
| 467 | Eventbrite App | `com.eventbrite.attendee` | 8 | #215 | — |
| 468 | Find Me Gluten Free | `com.fmgf.free` | 8 | #454 | — |
| 469 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 470 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 8 | #528 | — |
| 471 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 8 | #375 | — |
| 472 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 473 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 474 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 8 | #194 | — |
| 475 | Lumosity: Brain Training Games | `com.lumoslabs.lumosity` | 8 | #1369 | — |
| 476 | Mealbird: Macro Meal Planner | `app.mealbird` | 8 | #395 | — |
| 477 | Nest | `com.nest.android` | 8 | #279 | — |
| 478 | NFC Tools | `com.wakdev.wdnfc` | 8 | #1383 | — |
| 479 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 480 | PlayStation Family | `com.playstation.ohana.android` | 8 | #181 | — |
| 481 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 8 | #148 | — |
| 482 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 8 | #219 | — |
| 483 | Randonautica | `com.randonautica.app` | 8 | #296 | — |
| 484 | Skool | `com.skool.skoolcommunities` | 8 | #88 | — |
| 485 | Spoke Route Planner | `com.underwood.route_optimiser` | 8 | #584 | — |
| 486 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 487 | zeta: AI Chat, Story, Play | `com.scatterlab.messenger` | 8 | #1354 | ran |
| 488 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 489 | Alright Messages | `dev.goodwy.messages` | 7 | #1392 | — |
| 490 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 491 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 492 | djay - DJ App & AI Mixer | `com.algoriddim.djay_free` | 7 | #1378 | — |
| 493 | GoodShort - Short Dramas Hub | `com.newreading.goodreels` | 7 | #1326 | — |
| 494 | Google Flow | `com.google.android.apps.labs.whisk` | 7 | #1384 | — |
| 495 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | ran |
| 496 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 497 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 498 | Krakio: Daily Trivia Dive | `com.krillion.app` | 7 | #424 | — |
| 499 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 500 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 501 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 502 | Masterstrap | `com.masterstrap.app` | 7 | #666 | ran |
| 503 | Melolo - Short Dramas & Reels | `com.worldance.drama` | 7 | #1377 | — |
| 504 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 7 | #494 | — |
| 505 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 506 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 507 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 7 | #421 | — |
| 508 | Rain Alarm | `de.mdiener.rain.usa` | 7 | #581 | — |
| 509 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 510 | Save, earn, thrive with TOTUM | `com.totum.student` | 7 | #38 | — |
| 511 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 512 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 513 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 7 | #201 | — |
| 514 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 515 | Tor VPN Beta | `org.torproject.vpn` | 7 | #1389 | — |
| 516 | TrainPal - Cheap Train Tickets | `com.pal.train` | 7 | #153 | — |
| 517 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 7 | #79 | — |
| 518 | Whicons - White Icon Pack | `com.whicons.iconpack` | 7 | #196 | — |
| 519 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 520 | Yousician: Learn & Play Guitar | `com.yousician.yousician` | 7 | #1374 | — |
| 521 | Alright Calendar | `dev.goodwy.calendar` | 6 | #1393 | — |
| 522 | Alright Contacts | `dev.goodwy.contacts` | 6 | #1391 | — |
| 523 | Alright Files | `dev.goodwy.filemanager` | 6 | #1394 | — |
| 524 | Another Page: Read to Unlock | `app.anotherpage` | 6 | #1373 | — |
| 525 | Catholic Study Bible App | `org.lighthousecatholicmedia.lcmbible` | 6 | #1368 | — |
| 526 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 527 | Frameo: Share to photo frames | `net.frameo.app` | 6 | #1348 | ran |
| 528 | Fuji X Weekly — Film Recipes | `com.fujixweekly.FujiXWeekly` | 6 | #1339 | ran |
| 529 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 530 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 531 | Hindu Calendar - Drik Panchang | `com.drikp.core` | 6 | #1365 | — |
| 532 | Influenster | `com.influenster` | 6 | #267 | — |
| 533 | INSMART Health | `com.lefu.insmart` | 6 | #170 | — |
| 534 | JBL Headphones | `jbl.stc.com` | 6 | #240 | — |
| 535 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 536 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 537 | Lotus Chess – Trainer | `com.lotuschess.app` | 6 | #1364 | — |
| 538 | Mob Control | `com.vincentb.MobControl` | 6 | #1382 | — |
| 539 | mObywatel | `pl.nask.mobywatel` | 6 | #1360 | ran |
| 540 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
| 541 | Pattern Health | `health.pattern.android` | 6 | #150 | — |
| 542 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 6 | #437 | — |
| 543 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 6 | #152 | — |
| 544 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 545 | SMS Organizer | `com.microsoft.android.smsorganizer` | 6 | #1371 | — |
| 546 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 547 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 548 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 549 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 550 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 6 | #423 | — |
| 551 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 6 | #6 | — |
| 552 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 6 | #213 | — |
| 553 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 554 | Alright Calculator | `dev.goodwy.math` | 5 | #1395 | — |
| 555 | Alright Phone | `dev.goodwy.phone` | 5 | #1390 | — |
| 556 | Alright Voice Recorder | `dev.goodwy.voicerecorder` | 5 | #1396 | — |
| 557 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | ran |
| 558 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 559 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 560 | Bump - real life is happening | `co.amo.android.location` | 5 | #1362 | — |
| 561 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 562 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 563 | Giant Boulder of Death | `com.pikpok.gbod` | 5 | #1397 | — |
| 564 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 565 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 566 | Kea: Button Remapper | `com.techiboystudios.kea` | 5 | #1375 | — |
| 567 | mewatch: Watch Video, Movies | `sg.mediacorp.android` | 5 | #1387 | — |
| 568 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 569 | PKP INTERCITY - Kupuj bilety | `pkp.ic.eicmobile` | 5 | #1359 | ran |
| 570 | POLREGIO - bilety kolejowe | `pl.polregio` | 5 | #1358 | ran |
| 571 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 572 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 573 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 574 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 575 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 576 | BitLife | `com.candywriter.bitlife` | 4 | #1338 | ran |
<!-- AI_PATCH_RANKING_END -->