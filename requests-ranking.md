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
| 1 | AdGuard VPN — private proxy | `com.adguard.vpn` | 464 | #646 | — |
| 2 | 8 Ball Pool | `com.miniclip.eightballpool` | 289 | #1351 | ran |
| 3 | Balatro | `com.playstack.balatro.android` | 272 | #570 | ran |
| 4 | FL Studio Mobile | `com.imageline.FLM` | 261 | #568 | — |
| 5 | DeepL Translate | `com.deepl.mobiletranslator` | 257 | #387 | — |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 251 | #1352 | ran |
| 7 | Geometry Dash | `com.robtopx.geometryjump` | 236 | #551 | ran |
| 8 | Steam | `com.valvesoftware.android.steam.community` | 217 | #283 | — |
| 9 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 204 | #274 | — |
| 10 | Google Drive | `com.google.android.apps.docs` | 198 | #273 | — |
| 11 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 196 | #487 | — |
| 12 | Signal Private Messenger | `org.thoughtcrime.securesms` | 195 | #379 | — |
| 13 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 187 | #262 | — |
| 14 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 179 | #525 | ran |
| 15 | Google Translate | `com.google.android.apps.translate` | 178 | #337 | — |
| 16 | TP-Link Tapo | `com.tplink.iot` | 178 | #620 | ran |
| 17 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 168 | #413 | — |
| 18 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 163 | #427 | — |
| 19 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 159 | #560 | — |
| 20 | Google Lens | `com.google.ar.lens` | 152 | #248 | — |
| 21 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 152 | #440 | ran |
| 22 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 150 | #490 | — |
| 23 | Snapseed | `com.niksoftware.snapseed` | 147 | #299 | — |
| 24 | Temp Mail - Temporary Email | `com.tempmail` | 147 | #1349 | ran |
| 25 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 137 | #355 | — |
| 26 | Blinkit: Groceries & more | `com.grofers.customerapp` | 130 | #630 | — |
| 27 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 128 | #574 | — |
| 28 | AdGuard Mail & Temp Mail | `com.adguard.email` | 122 | #613 | — |
| 29 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 120 | #631 | — |
| 30 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 114 | #402 | — |
| 31 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 113 | #439 | — |
| 32 | YouTube Studio | `com.google.android.apps.youtube.creator` | 107 | #391 | — |
| 33 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 105 | #241 | — |
| 34 | Notion: AI Workspace | `notion.id` | 105 | #290 | — |
| 35 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 104 | #397 | — |
| 36 | Dead Cells | `com.playdigious.deadcells.mobile` | 104 | #435 | — |
| 37 | Character AI: Chat, Talk, Text | `ai.character.app` | 102 | #507 | — |
| 38 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 101 | #519 | — |
| 39 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 99 | #189 | ran |
| 40 | Google Assistant | `com.google.android.apps.googleassistant` | 95 | #233 | — |
| 41 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 92 | #479 | ran |
| 42 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 91 | #626 | — |
| 43 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 91 | #491 | ran |
| 44 | Google Keep - Notes and lists | `com.google.android.keep` | 89 | #272 | — |
| 45 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 89 | #495 | ran |
| 46 | Wallpaper Engine | `io.wallpaperengine.weclient` | 88 | #185 | ran |
| 47 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 84 | #576 | — |
| 48 | Udemy - Online Courses | `com.udemy.android` | 84 | #168 | — |
| 49 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 82 | #587 | — |
| 50 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 81 | #597 | — |
| 51 | TuneIn Radio: Music & Sports | `tunein.player` | 80 | #1350 | ran |
| 52 | Brawl Stars | `com.supercell.brawlstars` | 78 | #425 | — |
| 53 | Ludo King® | `com.ludo.king` | 78 | #377 | — |
| 54 | Photoroom: AI Photo & Video | `com.photoroom.app` | 78 | #539 | — |
| 55 | Wallpapers | `com.google.android.apps.wallpaper` | 78 | #416 | — |
| 56 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 57 | Google Docs | `com.google.android.apps.docs.editors.docs` | 77 | #252 | — |
| 58 | Zomato: Food Delivery & Dining | `com.application.zomato` | 77 | #628 | — |
| 59 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 75 | #577 | — |
| 60 | Aloha Browser - Private VPN | `com.aloha.browser` | 73 | #1353 | ran |
| 61 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 62 | Uber: Rides, eats, hotels | `com.ubercab` | 73 | #346 | — |
| 63 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 72 | #608 | — |
| 64 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 70 | #314 | — |
| 65 | addy.io | `host.stjin.anonaddy` | 69 | #323 | — |
| 66 | Getcontact | `app.source.getcontact` | 67 | #634 | — |
| 67 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 67 | #538 | — |
| 68 | Google Meet | `com.google.android.apps.tachyon` | 66 | #596 | — |
| 69 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 65 | #481 | — |
| 70 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 64 | #599 | — |
| 71 | Google Earth | `com.google.earth` | 62 | #245 | — |
| 72 | Kagi | `com.kagi.search` | 62 | #322 | — |
| 73 | Stumble Guys | `com.kitkagames.fallbuddies` | 62 | #367 | — |
| 74 | Gallery | `com.google.android.apps.photosgo` | 61 | #235 | — |
| 75 | Shopee MY: No Shipping Fee | `com.shopee.my` | 61 | #611 | — |
| 76 | Xiaomi Home | `com.xiaomi.smarthome` | 61 | #380 | — |
| 77 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 60 | #593 | — |
| 78 | BALL x PIT | `com.devolverdigital.ballxpit` | 59 | #522 | — |
| 79 | Coursera: Grow your career | `org.coursera.android` | 57 | #176 | — |
| 80 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 57 | #629 | — |
| 81 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 56 | #433 | — |
| 82 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 83 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 55 | #514 | — |
| 84 | Mobolist: Phone Prices & Specs | `com.mobolist` | 54 | #586 | — |
| 85 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 54 | #285 | — |
| 86 | Steam Link | `com.valvesoftware.steamlink` | 54 | #284 | — |
| 87 | Vinted: Shop & sell pre-loved | `fr.vinted` | 53 | #426 | ran |
| 88 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 52 | #210 | — |
| 89 | Google Tasks | `com.google.android.apps.tasks` | 52 | #243 | — |
| 90 | KMPlayer - All Video Player | `com.kmplayer` | 52 | #615 | — |
| 91 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 51 | #591 | — |
| 92 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 50 | #524 | — |
| 93 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 50 | #506 | — |
| 94 | Google Cloud | `com.google.android.apps.cloudconsole` | 49 | #232 | — |
| 95 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 49 | #567 | — |
| 96 | Amazon Kindle: Reading App | `com.amazon.kindle` | 48 | #220 | — |
| 97 | Anker soundcore | `com.oceanwing.soundcore` | 48 | #430 | — |
| 98 | Blitzer.de PRO | `de.blitzer.plus` | 48 | #465 | — |
| 99 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 48 | #513 | — |
| 100 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 48 | #635 | — |
| 101 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 47 | #499 | — |
| 102 | Instant Mail - disposable mail | `com.temporary.email.pro` | 46 | #643 | — |
| 103 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 46 | #342 | — |
| 104 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 105 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 45 | #386 | — |
| 106 | Felicity Music Player (Trial) | `app.simple.felicity` | 45 | #627 | — |
| 107 | Google’s Find Hub | `com.google.android.apps.adm` | 45 | #251 | — |
| 108 | Qobuz: Music & Editorial | `com.qobuz.music` | 45 | #419 | — |
| 109 | Calculator | `com.google.android.calculator` | 43 | #234 | — |
| 110 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 43 | #555 | — |
| 111 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 43 | #624 | — |
| 112 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 42 | #622 | — |
| 113 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 42 | #149 | — |
| 114 | Readle: Learn Languages Daily | `com.langster.languages` | 42 | #480 | — |
| 115 | rednote | `com.xingin.xhs` | 42 | #378 | — |
| 116 | Evo Pop | `com.zeptolab.evopop` | 41 | #110 | — |
| 117 | 魔法使いの夜 | `com.aniplex.mahoyo` | 41 | #293 | — |
| 118 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 40 | #529 | — |
| 119 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 40 | #589 | — |
| 120 | Clock | `com.google.android.deskclock` | 40 | #362 | — |
| 121 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 40 | #353 | — |
| 122 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 40 | #155 | — |
| 123 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 39 | #45 | — |
| 124 | Google Classroom | `com.google.android.apps.classroom` | 39 | #249 | — |
| 125 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 39 | #250 | — |
| 126 | HelloTalk - Learn Languages | `com.hellotalk` | 39 | #409 | — |
| 127 | Last.fm | `fm.last.android` | 39 | #308 | — |
| 128 | METROV Launcher | `com.tuzkituan.metrov` | 39 | #473 | — |
| 129 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 39 | #384 | — |
| 130 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 39 | #34 | — |
| 131 | Electrical Calculations | `it.Ettore.calcolielettrici` | 37 | #288 | — |
| 132 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 37 | #648 | — |
| 133 | Friday Night Funkin' | `me.funkin.fnf` | 37 | #559 | — |
| 134 | Grow Empire: Rome | `com.empire.grow.rome` | 37 | #143 | — |
| 135 | HoYoLAB | `com.mihoyo.hoyolab` | 37 | #316 | — |
| 136 | Indeed Job Search | `com.indeed.android.jobsearch` | 37 | #206 | — |
| 137 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 37 | #406 | — |
| 138 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 139 | Electrical Cost | `it.Ettore.spesaelettrica` | 36 | #47 | — |
| 140 | RaiPlay | `it.rainet` | 36 | #459 | — |
| 141 | stats.fm for Spotify | `dev.netlob.spotistats` | 36 | #167 | — |
| 142 | StoryGraph | `com.thestorygraph.thestorygraph` | 36 | #159 | — |
| 143 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 35 | #443 | — |
| 144 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 35 | #404 | — |
| 145 | Meta AI | `com.facebook.stella` | 35 | #109 | — |
| 146 | RaspController | `it.Ettore.raspcontroller` | 35 | #44 | — |
| 147 | SonarFace | `it.ettoregallina.sonarface` | 35 | #42 | — |
| 148 | ArduController | `it.Ettore.arducontroller` | 34 | #43 | — |
| 149 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 34 | #46 | — |
| 150 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 34 | #289 | — |
| 151 | Aloha Browser (Beta) | `com.alohamobile.browser` | 33 | #453 | — |
| 152 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 33 | #492 | — |
| 153 | Radio Garden | `com.jonathanpuckey.radiogarden` | 33 | #160 | — |
| 154 | Slice & Dice | `com.com.tann.dice` | 33 | #503 | — |
| 155 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 33 | #510 | — |
| 156 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 32 | #557 | — |
| 157 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 32 | #175 | — |
| 158 | Redact: Delete Tweets & Posts | `dev.redact.app` | 32 | #431 | — |
| 159 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 32 | #301 | — |
| 160 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 161 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 162 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 31 | #331 | — |
| 163 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 164 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 31 | #350 | — |
| 165 | lares 4.0 | `it.kseniasecurity.lares4` | 31 | #41 | — |
| 166 | MAPS.ME: Offline maps GPS Nav | `com.mapswithme.maps.pro` | 31 | #349 | — |
| 167 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 31 | #146 | — |
| 168 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 31 | #147 | — |
| 169 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 31 | #418 | — |
| 170 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 171 | Any.do - To do list & Calendar | `com.anydo` | 30 | #585 | — |
| 172 | LightElf | `com.canwin.lightelf` | 30 | #40 | — |
| 173 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 30 | #489 | — |
| 174 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 30 | #370 | — |
| 175 | Vice 6 Companion | `com.vice6.companion` | 30 | #298 | — |
| 176 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 29 | #122 | — |
| 177 | Forum, a Facebook app | `com.facebook.ember` | 28 | #317 | — |
| 178 | Loklok：HD Movie&TV | `com.risa.umbra` | 28 | #486 | — |
| 179 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 28 | #302 | — |
| 180 | Shopee Indonesia | `com.shopee.id` | 28 | #505 | — |
| 181 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 28 | #516 | — |
| 182 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 28 | #238 | — |
| 183 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 27 | #520 | — |
| 184 | Fable: Track & Discuss Books | `co.fable.fable` | 27 | #203 | — |
| 185 | Health Connect | `com.google.android.apps.healthdata` | 27 | #246 | — |
| 186 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 187 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 188 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 27 | #632 | — |
| 189 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 27 | #221 | — |
| 190 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 27 | #644 | — |
| 191 | Bingers: TV & Movie Tracker | `app.bingers` | 26 | #636 | — |
| 192 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 26 | #464 | — |
| 193 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 26 | #496 | — |
| 194 | Google Chat | `com.google.android.apps.dynamite` | 26 | #239 | — |
| 195 | Google Go | `com.google.android.apps.searchlite` | 26 | #236 | — |
| 196 | Link to Windows | `com.microsoft.appmanager` | 26 | #125 | — |
| 197 | Microsoft Authenticator | `com.azure.authenticator` | 26 | #133 | — |
| 198 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 26 | #590 | — |
| 199 | Nintendo Switch App | `com.nintendo.znca` | 26 | #184 | — |
| 200 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 26 | #254 | — |
| 201 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 26 | #92 | — |
| 202 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 25 | #469 | — |
| 203 | Google Slides | `com.google.android.apps.docs.editors.slides` | 25 | #244 | — |
| 204 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 25 | #174 | ran |
| 205 | V380 Pro | `com.macrovideo.v380pro` | 25 | #488 | — |
| 206 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 24 | #511 | — |
| 207 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 24 | #606 | — |
| 208 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 209 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 24 | #501 | — |
| 210 | Mango Languages Learning | `com.mango.android` | 24 | #410 | — |
| 211 | Moises: The Musician's AI App | `ai.moises` | 24 | #139 | — |
| 212 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 24 | #515 | — |
| 213 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 24 | #229 | — |
| 214 | Widget Pro | `com.ayman.widget` | 24 | #598 | — |
| 215 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 23 | #485 | — |
| 216 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 23 | #401 | — |
| 217 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 23 | #414 | — |
| 218 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 219 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 23 | #509 | — |
| 220 | Microsoft Translator | `com.microsoft.translator` | 23 | #188 | — |
| 221 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 23 | #307 | — |
| 222 | Shopee: Mua Sắm Online | `com.shopee.vn` | 23 | #303 | — |
| 223 | Starbucks | `com.starbucks.mobilecard` | 23 | #616 | — |
| 224 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 22 | #470 | — |
| 225 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 226 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 22 | #260 | — |
| 227 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 22 | #383 | — |
| 228 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 22 | #447 | — |
| 229 | Plato: Fun Multiplayer Games | `com.plato.android` | 22 | #530 | — |
| 230 | Samsung Members | `com.samsung.android.voc` | 22 | #228 | — |
| 231 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 22 | #225 | — |
| 232 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 22 | #14 | — |
| 233 | eFHUB™ 27 | `com.nova.peshub22` | 21 | #543 | — |
| 234 | Expressive Island | `app.expressiveisland` | 21 | #1322 | — |
| 235 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 21 | #309 | — |
| 236 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 21 | #526 | — |
| 237 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 21 | #345 | — |
| 238 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 21 | #451 | — |
| 239 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 20 | #434 | — |
| 240 | Forest: Stay Focused | `cc.forestapp` | 20 | #295 | — |
| 241 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 20 | #224 | — |
| 242 | Google Family Link | `com.google.android.apps.kids.familylink` | 20 | #247 | — |
| 243 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 20 | #237 | — |
| 244 | mymind | `com.mymind.access` | 20 | #304 | — |
| 245 | Preply: Language lessons | `com.preply` | 20 | #212 | — |
| 246 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 247 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 248 | UNiDAYS: Student Coupons | `com.myunidays` | 20 | #637 | — |
| 249 | Chord ai - learn any song | `com.chordai` | 19 | #456 | — |
| 250 | Hik-Connect - for End User | `com.connect.enduser` | 19 | #36 | — |
| 251 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 252 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 19 | #57 | — |
| 253 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 19 | #32 | — |
| 254 | Whering:Digital Closet Stylist | `com.whering.app` | 19 | #483 | — |
| 255 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 256 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 18 | #330 | — |
| 257 | Cookie Clicker | `org.dashnet.cookieclicker` | 18 | #572 | — |
| 258 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 18 | #450 | — |
| 259 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 18 | #546 | — |
| 260 | Falou - Fast language learning | `com.moymer.falou` | 18 | #80 | — |
| 261 | Homescapes | `com.playrix.homescapes` | 18 | #343 | — |
| 262 | italki: learn any language | `com.italki.app` | 18 | #270 | — |
| 263 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 264 | Netto plus | `com.valuephone.vpnetto` | 18 | #373 | — |
| 265 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 266 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 267 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 18 | #398 | — |
| 268 | Remote Gamepad | `com.remotegamepad` | 18 | #594 | — |
| 269 | Carrion | `com.devolverdigital.carrion` | 17 | #497 | — |
| 270 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 17 | #332 | — |
| 271 | HiNative - Language Learning | `com.lang8.hinative` | 17 | #204 | — |
| 272 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 273 | SHEIN-Shopping Online | `com.zzkko` | 17 | #392 | — |
| 274 | Stimuler AI: English Fluency | `com.stimuler` | 17 | #478 | — |
| 275 | Too Good To Go: End Food Waste | `com.app.tgtg` | 17 | #158 | — |
| 276 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 277 | Kik — Messaging & Chat App | `kik.android` | 16 | #457 | — |
| 278 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 16 | #258 | — |
| 279 | Shopee: Black Friday 2026 | `com.shopee.br` | 16 | #468 | — |
| 280 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 16 | #328 | — |
| 281 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 16 | #99 | — |
| 282 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 283 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 284 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 15 | #633 | — |
| 285 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 15 | #381 | — |
| 286 | Music Speed Changer | `com.smp.musicspeed` | 15 | #542 | — |
| 287 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 288 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 15 | #518 | — |
| 289 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 14 | #403 | — |
| 290 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 14 | #69 | — |
| 291 | AlfredCamera Home Security app | `com.ivuu` | 14 | #441 | — |
| 292 | Atoms - from Atomic Habits | `app.getatoms.android` | 14 | #198 | — |
| 293 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 14 | #84 | — |
| 294 | Calculator | `com.miui.calculator` | 14 | #438 | — |
| 295 | Digital Wellbeing | `com.samsung.android.wellbeing` | 14 | #65 | — |
| 296 | DuoCards - Vocabulary Builder | `com.duocards.app` | 14 | #407 | — |
| 297 | EWA: Learn Languages | `com.ewa.ewaapp` | 14 | #444 | — |
| 298 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 299 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 300 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 301 | German Dictionary for Learners | `de.verbformen.app` | 14 | #463 | — |
| 302 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 14 | #461 | — |
| 303 | Meta Horizon | `com.oculus.twilight` | 14 | #335 | — |
| 304 | My Stocks Portfolio | `co.peeksoft.stocks` | 14 | #647 | — |
| 305 | Oura | `com.ouraring.oura` | 14 | #163 | — |
| 306 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 14 | #259 | — |
| 307 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 308 | Speak: Language Learning | `com.selabs.speak` | 14 | #78 | — |
| 309 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 14 | #583 | — |
| 310 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 14 | #311 | — |
| 311 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 14 | #318 | — |
| 312 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 13 | #399 | — |
| 313 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 314 | Compress Image Size KB MB | `com.iloveimg` | 13 | #321 | — |
| 315 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 316 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 13 | #312 | — |
| 317 | Home Connect | `com.bshg.homeconnect.android.release` | 13 | #37 | — |
| 318 | JioGames: Play Cloud Games | `com.jio.jiogames` | 13 | #161 | — |
| 319 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 13 | #614 | — |
| 320 | Nice Catch | `com.samsung.android.app.goodcatch` | 13 | #56 | — |
| 321 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 13 | #432 | — |
| 322 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 323 | Samsung Cloud | `com.samsung.android.scloud` | 13 | #64 | — |
| 324 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 13 | #66 | — |
| 325 | Samsung Sound | `com.sec.android.av.samsungsound` | 13 | #223 | — |
| 326 | Samsung Theme Park | `com.samsung.android.themedesigner` | 13 | #54 | — |
| 327 | Speak English with Loora AI | `com.loora.app` | 13 | #347 | — |
| 328 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 13 | #667 | ran |
| 329 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 330 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 331 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 12 | #358 | — |
| 332 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 12 | #390 | — |
| 333 | AMap Global | `com.autonavi.minimap` | 12 | #310 | — |
| 334 | Anonymous Chat / AnonChat | `io.anonchat` | 12 | #336 | — |
| 335 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 12 | #605 | — |
| 336 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 337 | Bubble Screen Translate | `com.niven.translator` | 12 | #393 | — |
| 338 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 339 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 12 | #33 | — |
| 340 | Financial Times: Business News | `com.ft.news` | 12 | #556 | — |
| 341 | HeeSay: LGBTQ+ Community | `com.blued.international` | 12 | #562 | — |
| 342 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 343 | Learn Languages with Music | `com.elasthink.lyricstraining` | 12 | #199 | — |
| 344 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 12 | #540 | — |
| 345 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 346 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 347 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 12 | #48 | — |
| 348 | Samsung NotiStar | `com.samsung.systemui.notilus` | 12 | #52 | — |
| 349 | Sprechübung | `ai.englishcoach.intensiv` | 12 | #523 | — |
| 350 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 351 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 352 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 353 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 354 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 355 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 11 | #532 | — |
| 356 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 11 | #385 | — |
| 357 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 11 | #53 | — |
| 358 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 11 | #571 | — |
| 359 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 360 | Display Assistant | `com.samsung.android.displayassistant` | 11 | #51 | — |
| 361 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 362 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 363 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 11 | #400 | — |
| 364 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 365 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 11 | #601 | — |
| 366 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 11 | #554 | — |
| 367 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 11 | #230 | — |
| 368 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 369 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 11 | #55 | — |
| 370 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 371 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 372 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 11 | #474 | — |
| 373 | Vigloo - Premier Short Dramas | `com.vigloo` | 11 | #652 | ran |
| 374 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 11 | #553 | — |
| 375 | VNeID | `com.vnid` | 11 | #294 | — |
| 376 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 377 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 10 | #623 | — |
| 378 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 379 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 380 | Ethaf إتحاف | `com.ASC.Ethaaf` | 10 | #202 | — |
| 381 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 382 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 383 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 384 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 385 | McDonald's | `com.mcdonalds.mobileapp` | 10 | #209 | — |
| 386 | Metronome Beats | `com.andymstone.metronome` | 10 | #448 | — |
| 387 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 388 | Pentastic | `com.samsung.android.pentastic` | 10 | #67 | — |
| 389 | PS Remote Play | `com.playstation.remoteplay` | 10 | #182 | — |
| 390 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 10 | #180 | — |
| 391 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 10 | #333 | — |
| 392 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 393 | Samsung News | `com.samsung.android.app.spage` | 10 | #39 | — |
| 394 | Samsung Routines + | `com.samsung.android.app.routineplus` | 10 | #50 | — |
| 395 | Tapas – Comics and Novels | `com.tapastic` | 10 | #83 | — |
| 396 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 10 | #498 | — |
| 397 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 398 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 10 | #429 | — |
| 399 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 10 | #10 | — |
| 400 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 401 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 402 | Al Quran Indonesia | `com.andi.alquran.id` | 9 | #477 | — |
| 403 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 404 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 405 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 9 | #371 | — |
| 406 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 407 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 408 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 409 | Depop - Buy & Sell Clothes | `com.depop` | 9 | #565 | — |
| 410 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 9 | #442 | — |
| 411 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 9 | #255 | — |
| 412 | Govee Home | `com.govee.home` | 9 | #277 | — |
| 413 | Gumtree – Buy & Sell | `com.gumtree.android` | 9 | #216 | — |
| 414 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 415 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 9 | #71 | — |
| 416 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 9 | #91 | — |
| 417 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 418 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 419 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 420 | MusWall: Music Album Wallpaper | `com.automan.albumwallpaper` | 9 | #1328 | — |
| 421 | MyJio: For Everything Jio | `com.jio.myjio` | 9 | #325 | — |
| 422 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 9 | #344 | — |
| 423 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | ran |
| 424 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 425 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 426 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 9 | #179 | — |
| 427 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 9 | #63 | — |
| 428 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 429 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 430 | Root: Community Chat & Voice | `com.rootapp.mobile` | 9 | #422 | — |
| 431 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 432 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 433 | Samsung Tips | `com.samsung.android.app.tips` | 9 | #59 | — |
| 434 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 435 | Shuffles by Pinterest | `com.pinterest.shuffles` | 9 | #420 | — |
| 436 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 9 | #580 | — |
| 437 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 438 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 9 | #87 | — |
| 439 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 440 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 441 | Veicolo | `it.talimac.veicolo` | 9 | #1314 | ran |
| 442 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 9 | #376 | — |
| 443 | Yoga \| Down Dog | `com.downdogapp` | 9 | #618 | — |
| 444 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 8 | #278 | — |
| 445 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 446 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 447 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 448 | Dunk Shot | `com.ketchapp.dunkshot` | 8 | #625 | — |
| 449 | Find Me Gluten Free | `com.fmgf.free` | 8 | #454 | — |
| 450 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 451 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 8 | #528 | — |
| 452 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 8 | #1083 | ran |
| 453 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 454 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 455 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 456 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 8 | #263 | — |
| 457 | Mealbird: Macro Meal Planner | `app.mealbird` | 8 | #395 | — |
| 458 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 8 | #334 | — |
| 459 | Nest | `com.nest.android` | 8 | #279 | — |
| 460 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 461 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 462 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 8 | #73 | — |
| 463 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 8 | #219 | — |
| 464 | Randonautica | `com.randonautica.app` | 8 | #296 | — |
| 465 | Speech Recognition & Synthesis | `com.google.android.tts` | 8 | #121 | — |
| 466 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 467 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 468 | Tomb Raider Reloaded | `com.squareenix.oko` | 8 | #1332 | — |
| 469 | Voidpet Garden: Mental Health | `com.voidpet` | 8 | #90 | — |
| 470 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 471 | AccuRadio | `com.slipstream.accuradio` | 7 | #86 | — |
| 472 | Alta Daily: Digital AI Closet | `com.alta` | 7 | #218 | — |
| 473 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 474 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 475 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 476 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 477 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 478 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 479 | Gemini Notebook | `com.google.android.apps.labs.language.tailwind` | 7 | #1356 | ran |
| 480 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | ran |
| 481 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 7 | #642 | — |
| 482 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 483 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 484 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 485 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 7 | #194 | — |
| 486 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 487 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 488 | Masterstrap | `com.masterstrap.app` | 7 | #666 | ran |
| 489 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 490 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 491 | PlayStation Family | `com.playstation.ohana.android` | 7 | #181 | — |
| 492 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 493 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 494 | Save, earn, thrive with TOTUM | `com.totum.student` | 7 | #38 | — |
| 495 | Score! Hero | `com.firsttouchgames.story` | 7 | #665 | ran |
| 496 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 497 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 498 | Skool | `com.skool.skoolcommunities` | 7 | #88 | — |
| 499 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 500 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 501 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 7 | #103 | — |
| 502 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 7 | #79 | — |
| 503 | Whicons - White Icon Pack | `com.whicons.iconpack` | 7 | #196 | — |
| 504 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 505 | Deepstash: Smarter Every Day! | `com.deepstash` | 6 | #1363 | — |
| 506 | Elevate - Brain Training Games | `com.wonder` | 6 | #1342 | ran |
| 507 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 508 | Emochi: Chat With Character | `com.flow.mobile` | 6 | #1317 | — |
| 509 | Fuji X Weekly — Film Recipes | `com.fujixweekly.FujiXWeekly` | 6 | #1339 | ran |
| 510 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 511 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 512 | INSMART Health | `com.lefu.insmart` | 6 | #170 | — |
| 513 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 514 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 515 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 516 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 6 | #494 | — |
| 517 | Ninja Arashi 3 | `com.bpg.ninjaarashi3` | 6 | #18 | — |
| 518 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
| 519 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 6 | #437 | — |
| 520 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 521 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 522 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 523 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 524 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 525 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 526 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 527 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 528 | zeta: AI Chat, Story, Play | `com.scatterlab.messenger` | 6 | #1354 | ran |
| 529 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 530 | AT Theme Studio | `com.at.studio` | 5 | #1366 | — |
| 531 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | ran |
| 532 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 533 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 534 | Bump - real life is happening | `co.amo.android.location` | 5 | #1362 | — |
| 535 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 536 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 537 | Frameo: Share to photo frames | `net.frameo.app` | 5 | #1348 | ran |
| 538 | GoodShort - Short Dramas Hub | `com.newreading.goodreels` | 5 | #1326 | — |
| 539 | Hindu Calendar - Drik Panchang | `com.drikp.core` | 5 | #1365 | — |
| 540 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 541 | Influenster | `com.influenster` | 5 | #267 | — |
| 542 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 543 | JBL Headphones | `jbl.stc.com` | 5 | #240 | — |
| 544 | Lotus Chess – Trainer | `com.lotuschess.app` | 5 | #1364 | — |
| 545 | mObywatel | `pl.nask.mobywatel` | 5 | #1360 | ran |
| 546 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 547 | Pattern Health | `health.pattern.android` | 5 | #150 | — |
| 548 | PKP INTERCITY - Kupuj bilety | `pkp.ic.eicmobile` | 5 | #1359 | ran |
| 549 | POLREGIO - bilety kolejowe | `pl.polregio` | 5 | #1358 | ran |
| 550 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 551 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 552 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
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