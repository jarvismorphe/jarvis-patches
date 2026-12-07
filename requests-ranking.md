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
| 1 | AdGuard VPN — private proxy | `com.adguard.vpn` | 456 | #646 | — |
| 2 | 8 Ball Pool | `com.miniclip.eightballpool` | 284 | #1351 | ran |
| 3 | Balatro | `com.playstack.balatro.android` | 265 | #570 | ran |
| 4 | FL Studio Mobile | `com.imageline.FLM` | 257 | #568 | — |
| 5 | DeepL Translate | `com.deepl.mobiletranslator` | 254 | #387 | — |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 245 | #1352 | ran |
| 7 | Geometry Dash | `com.robtopx.geometryjump` | 232 | #551 | ran |
| 8 | Steam | `com.valvesoftware.android.steam.community` | 213 | #283 | — |
| 9 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 195 | #274 | — |
| 10 | Google Drive | `com.google.android.apps.docs` | 194 | #273 | — |
| 11 | Signal Private Messenger | `org.thoughtcrime.securesms` | 194 | #379 | — |
| 12 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 193 | #487 | — |
| 13 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 185 | #262 | — |
| 14 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 177 | #525 | ran |
| 15 | TP-Link Tapo | `com.tplink.iot` | 176 | #620 | ran |
| 16 | Google Translate | `com.google.android.apps.translate` | 173 | #337 | — |
| 17 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 167 | #413 | — |
| 18 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 159 | #427 | — |
| 19 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 156 | #560 | — |
| 20 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 152 | #440 | ran |
| 21 | Google Lens | `com.google.ar.lens` | 148 | #248 | — |
| 22 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 146 | #490 | — |
| 23 | Temp Mail - Temporary Email | `com.tempmail` | 144 | #1349 | ran |
| 24 | Snapseed | `com.niksoftware.snapseed` | 142 | #299 | — |
| 25 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 134 | #355 | — |
| 26 | Blinkit: Groceries & more | `com.grofers.customerapp` | 129 | #630 | — |
| 27 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 125 | #574 | — |
| 28 | Files by Google | `com.google.android.apps.nbu.files` | 120 | #360 | — |
| 29 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 119 | #631 | — |
| 30 | AdGuard Mail & Temp Mail | `com.adguard.email` | 118 | #613 | — |
| 31 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 113 | #439 | — |
| 32 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 111 | #402 | — |
| 33 | YouTube Studio | `com.google.android.apps.youtube.creator` | 106 | #391 | — |
| 34 | Notion: AI Workspace | `notion.id` | 103 | #290 | — |
| 35 | Character AI: Chat, Talk, Text | `ai.character.app` | 102 | #507 | — |
| 36 | Dead Cells | `com.playdigious.deadcells.mobile` | 102 | #435 | — |
| 37 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 101 | #397 | — |
| 38 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 101 | #241 | — |
| 39 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 101 | #519 | — |
| 40 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 96 | #189 | ran |
| 41 | Google Assistant | `com.google.android.apps.googleassistant` | 93 | #233 | — |
| 42 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 90 | #491 | ran |
| 43 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 89 | #626 | — |
| 44 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 89 | #495 | ran |
| 45 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 89 | #479 | ran |
| 46 | Wallpaper Engine | `io.wallpaperengine.weclient` | 88 | #185 | ran |
| 47 | Google Keep - Notes and lists | `com.google.android.keep` | 86 | #272 | — |
| 48 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 83 | #576 | — |
| 49 | Udemy - Online Courses | `com.udemy.android` | 83 | #168 | — |
| 50 | TuneIn Radio: Music & Sports | `tunein.player` | 80 | #1350 | ran |
| 51 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 79 | #587 | — |
| 52 | Wallpapers | `com.google.android.apps.wallpaper` | 78 | #416 | — |
| 53 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 78 | #597 | — |
| 54 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 55 | Brawl Stars | `com.supercell.brawlstars` | 77 | #425 | — |
| 56 | Google Docs | `com.google.android.apps.docs.editors.docs` | 77 | #252 | — |
| 57 | Zomato: Food Delivery & Dining | `com.application.zomato` | 77 | #628 | — |
| 58 | Ludo King® | `com.ludo.king` | 76 | #377 | — |
| 59 | Photoroom: AI Photo & Video | `com.photoroom.app` | 76 | #539 | — |
| 60 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 75 | #577 | — |
| 61 | Aloha Browser - Private VPN | `com.aloha.browser` | 73 | #1353 | ran |
| 62 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 63 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 71 | #608 | — |
| 64 | Uber: Rides, eats, hotels | `com.ubercab` | 70 | #346 | — |
| 65 | addy.io | `host.stjin.anonaddy` | 68 | #323 | — |
| 66 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 67 | #538 | — |
| 67 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 67 | #314 | — |
| 68 | Getcontact | `app.source.getcontact` | 66 | #634 | — |
| 69 | Google Meet | `com.google.android.apps.tachyon` | 66 | #596 | — |
| 70 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 65 | #481 | — |
| 71 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 63 | #599 | — |
| 72 | Kagi | `com.kagi.search` | 62 | #322 | — |
| 73 | Stumble Guys | `com.kitkagames.fallbuddies` | 62 | #367 | — |
| 74 | Shopee MY: No Shipping Fee | `com.shopee.my` | 61 | #611 | — |
| 75 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 60 | #593 | — |
| 76 | Gallery | `com.google.android.apps.photosgo` | 60 | #235 | — |
| 77 | Xiaomi Home | `com.xiaomi.smarthome` | 60 | #380 | — |
| 78 | Google Earth | `com.google.earth` | 59 | #245 | — |
| 79 | BALL x PIT | `com.devolverdigital.ballxpit` | 57 | #522 | — |
| 80 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 57 | #629 | — |
| 81 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 56 | #433 | — |
| 82 | Coursera: Grow your career | `org.coursera.android` | 55 | #176 | — |
| 83 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 84 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 55 | #514 | — |
| 85 | Mobolist: Phone Prices & Specs | `com.mobolist` | 54 | #586 | — |
| 86 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 54 | #285 | — |
| 87 | Steam Link | `com.valvesoftware.steamlink` | 54 | #284 | — |
| 88 | Google Tasks | `com.google.android.apps.tasks` | 52 | #243 | — |
| 89 | Vinted: Shop & sell pre-loved | `fr.vinted` | 52 | #426 | ran |
| 90 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 51 | #210 | — |
| 91 | KMPlayer - All Video Player | `com.kmplayer` | 51 | #615 | — |
| 92 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 50 | #524 | — |
| 93 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 50 | #506 | — |
| 94 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 50 | #591 | — |
| 95 | Google Cloud | `com.google.android.apps.cloudconsole` | 49 | #232 | — |
| 96 | Anker soundcore | `com.oceanwing.soundcore` | 48 | #430 | — |
| 97 | Blitzer.de PRO | `de.blitzer.plus` | 48 | #465 | — |
| 98 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 48 | #513 | — |
| 99 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 48 | #635 | — |
| 100 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 47 | #499 | — |
| 101 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 47 | #567 | — |
| 102 | Amazon Kindle: Reading App | `com.amazon.kindle` | 46 | #220 | — |
| 103 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 104 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 45 | #386 | — |
| 105 | Felicity Music Player (Trial) | `app.simple.felicity` | 45 | #627 | — |
| 106 | Google’s Find Hub | `com.google.android.apps.adm` | 45 | #251 | — |
| 107 | Instant Mail - disposable mail | `com.temporary.email.pro` | 45 | #643 | — |
| 108 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 45 | #342 | — |
| 109 | Qobuz: Music & Editorial | `com.qobuz.music` | 45 | #419 | — |
| 110 | Calculator | `com.google.android.calculator` | 43 | #234 | — |
| 111 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 43 | #555 | — |
| 112 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 43 | #624 | — |
| 113 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 42 | #622 | — |
| 114 | Readle: Learn Languages Daily | `com.langster.languages` | 42 | #480 | — |
| 115 | rednote | `com.xingin.xhs` | 42 | #378 | — |
| 116 | Evo Pop | `com.zeptolab.evopop` | 41 | #110 | — |
| 117 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 41 | #149 | — |
| 118 | 魔法使いの夜 | `com.aniplex.mahoyo` | 41 | #293 | — |
| 119 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 40 | #589 | — |
| 120 | Clock | `com.google.android.deskclock` | 40 | #362 | — |
| 121 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 40 | #353 | — |
| 122 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 40 | #155 | — |
| 123 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 39 | #45 | — |
| 124 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 39 | #250 | — |
| 125 | Last.fm | `fm.last.android` | 39 | #308 | — |
| 126 | METROV Launcher | `com.tuzkituan.metrov` | 39 | #473 | — |
| 127 | Google Classroom | `com.google.android.apps.classroom` | 38 | #249 | — |
| 128 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 38 | #384 | — |
| 129 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 37 | #529 | — |
| 130 | Electrical Calculations | `it.Ettore.calcolielettrici` | 37 | #288 | — |
| 131 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 37 | #648 | — |
| 132 | Friday Night Funkin' | `me.funkin.fnf` | 37 | #559 | — |
| 133 | Grow Empire: Rome | `com.empire.grow.rome` | 37 | #143 | — |
| 134 | HoYoLAB | `com.mihoyo.hoyolab` | 37 | #316 | — |
| 135 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 37 | #406 | — |
| 136 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 137 | Electrical Cost | `it.Ettore.spesaelettrica` | 36 | #47 | — |
| 138 | HelloTalk - Learn Languages | `com.hellotalk` | 36 | #409 | — |
| 139 | Indeed Job Search | `com.indeed.android.jobsearch` | 36 | #206 | — |
| 140 | stats.fm for Spotify | `dev.netlob.spotistats` | 36 | #167 | — |
| 141 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 35 | #443 | — |
| 142 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 35 | #404 | — |
| 143 | Meta AI | `com.facebook.stella` | 35 | #109 | — |
| 144 | RaiPlay | `it.rainet` | 35 | #459 | — |
| 145 | RaspController | `it.Ettore.raspcontroller` | 35 | #44 | — |
| 146 | SonarFace | `it.ettoregallina.sonarface` | 35 | #42 | — |
| 147 | StoryGraph | `com.thestorygraph.thestorygraph` | 35 | #159 | — |
| 148 | ArduController | `it.Ettore.arducontroller` | 34 | #43 | — |
| 149 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 34 | #46 | — |
| 150 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 34 | #289 | — |
| 151 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 34 | #34 | — |
| 152 | Aloha Browser (Beta) | `com.alohamobile.browser` | 33 | #453 | — |
| 153 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 33 | #492 | — |
| 154 | Radio Garden | `com.jonathanpuckey.radiogarden` | 33 | #160 | — |
| 155 | Slice & Dice | `com.com.tann.dice` | 33 | #503 | — |
| 156 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 33 | #510 | — |
| 157 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 32 | #557 | — |
| 158 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 32 | #175 | — |
| 159 | Redact: Delete Tweets & Posts | `dev.redact.app` | 32 | #431 | — |
| 160 | Simply Piano: Learn Piano Fast | `com.joytunes.simplypiano` | 32 | #173 | — |
| 161 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 32 | #301 | — |
| 162 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 163 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 164 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 31 | #331 | — |
| 165 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 166 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 31 | #350 | — |
| 167 | lares 4.0 | `it.kseniasecurity.lares4` | 31 | #41 | — |
| 168 | MAPS.ME: Offline maps GPS Nav | `com.mapswithme.maps.pro` | 31 | #349 | — |
| 169 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 31 | #146 | — |
| 170 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 31 | #147 | — |
| 171 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 172 | Any.do - To do list & Calendar | `com.anydo` | 30 | #585 | — |
| 173 | LightElf | `com.canwin.lightelf` | 30 | #40 | — |
| 174 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 30 | #418 | — |
| 175 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 30 | #370 | — |
| 176 | Vice 6 Companion | `com.vice6.companion` | 30 | #298 | — |
| 177 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 29 | #122 | — |
| 178 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 28 | #489 | — |
| 179 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 28 | #302 | — |
| 180 | Shopee Indonesia | `com.shopee.id` | 28 | #505 | — |
| 181 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 28 | #516 | — |
| 182 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 28 | #238 | — |
| 183 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 27 | #520 | — |
| 184 | Fable: Track & Discuss Books | `co.fable.fable` | 27 | #203 | — |
| 185 | Forum, a Facebook app | `com.facebook.ember` | 27 | #317 | — |
| 186 | Health Connect | `com.google.android.apps.healthdata` | 27 | #246 | — |
| 187 | Loklok：HD Movie&TV | `com.risa.umbra` | 27 | #486 | — |
| 188 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 189 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 190 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 27 | #632 | — |
| 191 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 27 | #221 | — |
| 192 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 27 | #644 | — |
| 193 | Bingers: TV & Movie Tracker | `app.bingers` | 26 | #636 | — |
| 194 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 26 | #496 | — |
| 195 | Google Chat | `com.google.android.apps.dynamite` | 26 | #239 | — |
| 196 | Google Go | `com.google.android.apps.searchlite` | 26 | #236 | — |
| 197 | Link to Windows | `com.microsoft.appmanager` | 26 | #125 | — |
| 198 | Microsoft Authenticator | `com.azure.authenticator` | 26 | #133 | — |
| 199 | Nintendo Switch App | `com.nintendo.znca` | 26 | #184 | — |
| 200 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 26 | #254 | — |
| 201 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 26 | #92 | — |
| 202 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 25 | #469 | — |
| 203 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 25 | #464 | — |
| 204 | Google Slides | `com.google.android.apps.docs.editors.slides` | 25 | #244 | — |
| 205 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 25 | #174 | ran |
| 206 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 24 | #606 | — |
| 207 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 208 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 24 | #501 | — |
| 209 | Mango Languages Learning | `com.mango.android` | 24 | #410 | — |
| 210 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 24 | #590 | — |
| 211 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 24 | #515 | — |
| 212 | V380 Pro | `com.macrovideo.v380pro` | 24 | #488 | — |
| 213 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 24 | #229 | — |
| 214 | Widget Pro | `com.ayman.widget` | 24 | #598 | — |
| 215 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 23 | #485 | — |
| 216 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 23 | #511 | — |
| 217 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 23 | #401 | — |
| 218 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 219 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 23 | #509 | — |
| 220 | Microsoft Translator | `com.microsoft.translator` | 23 | #188 | — |
| 221 | Moises: The Musician's AI App | `ai.moises` | 23 | #139 | — |
| 222 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 23 | #307 | — |
| 223 | Starbucks | `com.starbucks.mobilecard` | 23 | #616 | — |
| 224 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 22 | #470 | — |
| 225 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 22 | #414 | — |
| 226 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 227 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 22 | #383 | — |
| 228 | Plato: Fun Multiplayer Games | `com.plato.android` | 22 | #530 | — |
| 229 | Samsung Members | `com.samsung.android.voc` | 22 | #228 | — |
| 230 | Shopee: Mua Sắm Online | `com.shopee.vn` | 22 | #303 | — |
| 231 | eFHUB™ 27 | `com.nova.peshub22` | 21 | #543 | — |
| 232 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 21 | #260 | — |
| 233 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 21 | #526 | — |
| 234 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 21 | #225 | — |
| 235 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 20 | #434 | — |
| 236 | Forest: Stay Focused | `cc.forestapp` | 20 | #295 | — |
| 237 | Google Family Link | `com.google.android.apps.kids.familylink` | 20 | #247 | — |
| 238 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 20 | #237 | — |
| 239 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 20 | #447 | — |
| 240 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 20 | #309 | — |
| 241 | mymind | `com.mymind.access` | 20 | #304 | — |
| 242 | Preply: Language lessons | `com.preply` | 20 | #212 | — |
| 243 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 20 | #345 | — |
| 244 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 245 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 246 | UNiDAYS: Student Coupons | `com.myunidays` | 20 | #637 | — |
| 247 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 20 | #451 | — |
| 248 | Chord ai - learn any song | `com.chordai` | 19 | #456 | — |
| 249 | Expressive Island | `app.expressiveisland` | 19 | #1322 | — |
| 250 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 19 | #224 | — |
| 251 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 252 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 19 | #57 | — |
| 253 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 19 | #32 | — |
| 254 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 19 | #14 | — |
| 255 | Whering:Digital Closet Stylist | `com.whering.app` | 19 | #483 | — |
| 256 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 257 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 18 | #330 | — |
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
| 270 | Cookie Clicker | `org.dashnet.cookieclicker` | 17 | #572 | — |
| 271 | Hik-Connect - for End User | `com.connect.enduser` | 17 | #36 | — |
| 272 | HiNative - Language Learning | `com.lang8.hinative` | 17 | #204 | — |
| 273 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 274 | SHEIN-Shopping Online | `com.zzkko` | 17 | #392 | — |
| 275 | Too Good To Go: End Food Waste | `com.app.tgtg` | 17 | #158 | — |
| 276 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 277 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 16 | #332 | — |
| 278 | Kik — Messaging & Chat App | `kik.android` | 16 | #457 | — |
| 279 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 16 | #258 | — |
| 280 | Shopee: Black Friday 2026 | `com.shopee.br` | 16 | #468 | — |
| 281 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 16 | #328 | — |
| 282 | Stimuler AI: English Fluency | `com.stimuler` | 16 | #478 | — |
| 283 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 16 | #99 | — |
| 284 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 285 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 286 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 15 | #381 | — |
| 287 | Music Speed Changer | `com.smp.musicspeed` | 15 | #542 | — |
| 288 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 289 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 15 | #518 | — |
| 290 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 14 | #69 | — |
| 291 | AlfredCamera Home Security app | `com.ivuu` | 14 | #441 | — |
| 292 | Atoms - from Atomic Habits | `app.getatoms.android` | 14 | #198 | — |
| 293 | Calculator | `com.miui.calculator` | 14 | #438 | — |
| 294 | Digital Wellbeing | `com.samsung.android.wellbeing` | 14 | #65 | — |
| 295 | DuoCards - Vocabulary Builder | `com.duocards.app` | 14 | #407 | — |
| 296 | EWA: Learn Languages | `com.ewa.ewaapp` | 14 | #444 | — |
| 297 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 298 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 299 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 300 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 14 | #633 | — |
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
| 312 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 13 | #403 | — |
| 313 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 13 | #399 | — |
| 314 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 315 | Compress Image Size KB MB | `com.iloveimg` | 13 | #321 | — |
| 316 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 317 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 13 | #312 | — |
| 318 | Home Connect | `com.bshg.homeconnect.android.release` | 13 | #37 | — |
| 319 | JioGames: Play Cloud Games | `com.jio.jiogames` | 13 | #161 | — |
| 320 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 13 | #614 | — |
| 321 | Nice Catch | `com.samsung.android.app.goodcatch` | 13 | #56 | — |
| 322 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 13 | #432 | — |
| 323 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 324 | Samsung Cloud | `com.samsung.android.scloud` | 13 | #64 | — |
| 325 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 13 | #66 | — |
| 326 | Samsung Sound | `com.sec.android.av.samsungsound` | 13 | #223 | — |
| 327 | Samsung Theme Park | `com.samsung.android.themedesigner` | 13 | #54 | — |
| 328 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 329 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 330 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 12 | #358 | — |
| 331 | AMap Global | `com.autonavi.minimap` | 12 | #310 | — |
| 332 | Anonymous Chat / AnonChat | `io.anonchat` | 12 | #336 | — |
| 333 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 12 | #605 | — |
| 334 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 335 | Bubble Screen Translate | `com.niven.translator` | 12 | #393 | — |
| 336 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 12 | #84 | — |
| 337 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 338 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 12 | #33 | — |
| 339 | Financial Times: Business News | `com.ft.news` | 12 | #556 | — |
| 340 | HeeSay: LGBTQ+ Community | `com.blued.international` | 12 | #562 | — |
| 341 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 342 | Learn Languages with Music | `com.elasthink.lyricstraining` | 12 | #199 | — |
| 343 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 12 | #540 | — |
| 344 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 345 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 346 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 12 | #48 | — |
| 347 | Samsung NotiStar | `com.samsung.systemui.notilus` | 12 | #52 | — |
| 348 | Speak English with Loora AI | `com.loora.app` | 12 | #347 | — |
| 349 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 350 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 351 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 12 | #667 | ran |
| 352 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 353 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 11 | #390 | — |
| 354 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 355 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 356 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 11 | #532 | — |
| 357 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 11 | #385 | — |
| 358 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 11 | #53 | — |
| 359 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 360 | Display Assistant | `com.samsung.android.displayassistant` | 11 | #51 | — |
| 361 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 362 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 363 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 11 | #400 | — |
| 364 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 365 | Pitch Trainer - Ear Training | `com.eartraining.pitchtrainer` | 11 | #462 | — |
| 366 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 11 | #601 | — |
| 367 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 11 | #230 | — |
| 368 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 369 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 11 | #55 | — |
| 370 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 371 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 372 | Sprechübung | `ai.englishcoach.intensiv` | 11 | #523 | — |
| 373 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 11 | #474 | — |
| 374 | Vigloo - Premier Short Dramas | `com.vigloo` | 11 | #652 | ran |
| 375 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 11 | #553 | — |
| 376 | VNeID | `com.vnid` | 11 | #294 | — |
| 377 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 10 | #571 | — |
| 378 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 379 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 10 | #623 | — |
| 380 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 381 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 382 | Ethaf إتحاف | `com.ASC.Ethaaf` | 10 | #202 | — |
| 383 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 384 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 385 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 386 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 387 | McDonald's | `com.mcdonalds.mobileapp` | 10 | #209 | — |
| 388 | Metronome Beats | `com.andymstone.metronome` | 10 | #448 | — |
| 389 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 390 | Pentastic | `com.samsung.android.pentastic` | 10 | #67 | — |
| 391 | PS Remote Play | `com.playstation.remoteplay` | 10 | #182 | — |
| 392 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 10 | #180 | — |
| 393 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 10 | #333 | — |
| 394 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 10 | #554 | — |
| 395 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 396 | Samsung News | `com.samsung.android.app.spage` | 10 | #39 | — |
| 397 | Samsung Routines + | `com.samsung.android.app.routineplus` | 10 | #50 | — |
| 398 | Tapas – Comics and Novels | `com.tapastic` | 10 | #83 | — |
| 399 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 10 | #498 | — |
| 400 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 401 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 10 | #10 | — |
| 402 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 403 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 404 | Al Quran Indonesia | `com.andi.alquran.id` | 9 | #477 | — |
| 405 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 406 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 407 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 9 | #371 | — |
| 408 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 409 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 410 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 411 | Depop - Buy & Sell Clothes | `com.depop` | 9 | #565 | — |
| 412 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 9 | #442 | — |
| 413 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 9 | #255 | — |
| 414 | Govee Home | `com.govee.home` | 9 | #277 | — |
| 415 | Gumtree – Buy & Sell | `com.gumtree.android` | 9 | #216 | — |
| 416 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 417 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 9 | #71 | — |
| 418 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 9 | #91 | — |
| 419 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 420 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 421 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 422 | MyJio: For Everything Jio | `com.jio.myjio` | 9 | #325 | — |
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
| 439 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 9 | #429 | — |
| 440 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 441 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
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
| 452 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 453 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 454 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 455 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 8 | #263 | — |
| 456 | Mealbird: Macro Meal Planner | `app.mealbird` | 8 | #395 | — |
| 457 | MusWall: Music Album Wallpaper | `com.automan.albumwallpaper` | 8 | #1328 | — |
| 458 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 8 | #334 | — |
| 459 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 8 | #344 | — |
| 460 | Nest | `com.nest.android` | 8 | #279 | — |
| 461 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 462 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 463 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 8 | #73 | — |
| 464 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 8 | #219 | — |
| 465 | Randonautica | `com.randonautica.app` | 8 | #296 | — |
| 466 | Speech Recognition & Synthesis | `com.google.android.tts` | 8 | #121 | — |
| 467 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 468 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 469 | Veicolo | `it.talimac.veicolo` | 8 | #1314 | ran |
| 470 | Voidpet Garden: Mental Health | `com.voidpet` | 8 | #90 | — |
| 471 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 472 | AccuRadio | `com.slipstream.accuradio` | 7 | #86 | — |
| 473 | Alta Daily: Digital AI Closet | `com.alta` | 7 | #218 | — |
| 474 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 475 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 476 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 477 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 478 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 479 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 7 | #1083 | ran |
| 480 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 481 | Gemini Notebook | `com.google.android.apps.labs.language.tailwind` | 7 | #1356 | ran |
| 482 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | ran |
| 483 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 7 | #642 | — |
| 484 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 485 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 486 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 487 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 7 | #194 | — |
| 488 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 489 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 490 | Masterstrap | `com.masterstrap.app` | 7 | #666 | ran |
| 491 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 492 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 493 | PlayStation Family | `com.playstation.ohana.android` | 7 | #181 | — |
| 494 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 495 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 496 | Save, earn, thrive with TOTUM | `com.totum.student` | 7 | #38 | — |
| 497 | Score! Hero | `com.firsttouchgames.story` | 7 | #665 | ran |
| 498 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 499 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 500 | Skool | `com.skool.skoolcommunities` | 7 | #88 | — |
| 501 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 502 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 503 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 7 | #103 | — |
| 504 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 7 | #79 | — |
| 505 | Whicons - White Icon Pack | `com.whicons.iconpack` | 7 | #196 | — |
| 506 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 507 | Elevate - Brain Training Games | `com.wonder` | 6 | #1342 | ran |
| 508 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 509 | Emochi: Chat With Character | `com.flow.mobile` | 6 | #1317 | — |
| 510 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 511 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 512 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 513 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 514 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 515 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 6 | #494 | — |
| 516 | Ninja Arashi 3 | `com.bpg.ninjaarashi3` | 6 | #18 | — |
| 517 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
| 518 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 6 | #437 | — |
| 519 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 520 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 521 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 522 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 523 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 524 | Tomb Raider Reloaded | `com.squareenix.oko` | 6 | #1332 | — |
| 525 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 526 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 527 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 528 | zeta: AI Chat, Story, Play | `com.scatterlab.messenger` | 6 | #1354 | ran |
| 529 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 530 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | ran |
| 531 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 532 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 533 | Bump - real life is happening | `co.amo.android.location` | 5 | #1362 | — |
| 534 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 535 | Deepstash: Smarter Every Day! | `com.deepstash` | 5 | #1363 | — |
| 536 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 537 | Frameo: Share to photo frames | `net.frameo.app` | 5 | #1348 | ran |
| 538 | Fuji X Weekly — Film Recipes | `com.fujixweekly.FujiXWeekly` | 5 | #1339 | ran |
| 539 | GoodShort - Short Dramas Hub | `com.newreading.goodreels` | 5 | #1326 | — |
| 540 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 541 | Influenster | `com.influenster` | 5 | #267 | — |
| 542 | INSMART Health | `com.lefu.insmart` | 5 | #170 | — |
| 543 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 544 | JBL Headphones | `jbl.stc.com` | 5 | #240 | — |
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
| 562 | Sensu | `com.piyush.pie` | 3 | #759 | ran |
| 563 | VKontakte | `com.vkontakte.android` | 3 | #1327 | — |
<!-- AI_PATCH_RANKING_END -->