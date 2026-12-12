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
| 1 | AdGuard VPN — private proxy | `com.adguard.vpn` | 538 | #646 | — |
| 2 | 8 Ball Pool | `com.miniclip.eightballpool` | 340 | #1351 | ran |
| 3 | FL Studio Mobile | `com.imageline.FLM` | 300 | #568 | — |
| 4 | Balatro | `com.playstack.balatro.android` | 296 | #570 | ran |
| 5 | DeepL Translate | `com.deepl.mobiletranslator` | 284 | #387 | — |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 280 | #1352 | ran |
| 7 | Geometry Dash | `com.robtopx.geometryjump` | 264 | #551 | ran |
| 8 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 249 | #274 | — |
| 9 | Signal Private Messenger | `org.thoughtcrime.securesms` | 229 | #379 | — |
| 10 | Google Translate | `com.google.android.apps.translate` | 217 | #337 | — |
| 11 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 215 | #487 | — |
| 12 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 201 | #525 | ran |
| 13 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 195 | #413 | — |
| 14 | TP-Link Tapo | `com.tplink.iot` | 194 | #620 | ran |
| 15 | Google Lens | `com.google.ar.lens` | 187 | #248 | — |
| 16 | Snapseed | `com.niksoftware.snapseed` | 181 | #299 | — |
| 17 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 177 | #560 | — |
| 18 | Temp Mail - Temporary Email | `com.tempmail` | 176 | #1349 | ran |
| 19 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 175 | #427 | — |
| 20 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 169 | #440 | ran |
| 21 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 167 | #355 | — |
| 22 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 165 | #490 | — |
| 23 | AdGuard Mail & Temp Mail | `com.adguard.email` | 142 | #613 | — |
| 24 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 138 | #574 | — |
| 25 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 130 | #439 | — |
| 26 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 130 | #402 | — |
| 27 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 126 | #241 | — |
| 28 | Notion: AI Workspace | `notion.id` | 126 | #290 | — |
| 29 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 124 | #631 | — |
| 30 | Character AI: Chat, Talk, Text | `ai.character.app` | 121 | #507 | — |
| 31 | YouTube Studio | `com.google.android.apps.youtube.creator` | 117 | #391 | — |
| 32 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 115 | #397 | — |
| 33 | Google Assistant | `com.google.android.apps.googleassistant` | 115 | #233 | — |
| 34 | Dead Cells | `com.playdigious.deadcells.mobile` | 114 | #435 | — |
| 35 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 112 | #189 | ran |
| 36 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 109 | #519 | — |
| 37 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 109 | #491 | ran |
| 38 | Wallpaper Engine | `io.wallpaperengine.weclient` | 109 | #185 | ran |
| 39 | Google Keep - Notes and lists | `com.google.android.keep` | 105 | #272 | — |
| 40 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 102 | #495 | ran |
| 41 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 101 | #479 | ran |
| 42 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 97 | #576 | — |
| 43 | TuneIn Radio: Music & Sports | `tunein.player` | 97 | #1350 | ran |
| 44 | Udemy - Online Courses | `com.udemy.android` | 96 | #168 | — |
| 45 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 94 | #626 | — |
| 46 | Photoroom: AI Photo & Video | `com.photoroom.app` | 93 | #539 | — |
| 47 | Ludo King® | `com.ludo.king` | 91 | #377 | — |
| 48 | Wallpapers | `com.google.android.apps.wallpaper` | 91 | #416 | — |
| 49 | Brawl Stars | `com.supercell.brawlstars` | 90 | #425 | — |
| 50 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 88 | #577 | — |
| 51 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 87 | #587 | — |
| 52 | Google Docs | `com.google.android.apps.docs.editors.docs` | 86 | #252 | — |
| 53 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 85 | #314 | — |
| 54 | addy.io | `host.stjin.anonaddy` | 84 | #323 | — |
| 55 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 84 | #597 | — |
| 56 | Zomato: Food Delivery & Dining | `com.application.zomato` | 84 | #628 | — |
| 57 | Aloha Browser - Private VPN | `com.aloha.browser` | 82 | #1353 | ran |
| 58 | Uber: Rides, eats, hotels | `com.ubercab` | 82 | #346 | — |
| 59 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 79 | #538 | — |
| 60 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 61 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 76 | #608 | — |
| 62 | Getcontact | `app.source.getcontact` | 75 | #634 | — |
| 63 | Kagi | `com.kagi.search` | 75 | #322 | — |
| 64 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 74 | #545 | — |
| 65 | Google Meet | `com.google.android.apps.tachyon` | 72 | #596 | — |
| 66 | Gallery | `com.google.android.apps.photosgo` | 70 | #235 | — |
| 67 | Google Earth | `com.google.earth` | 69 | #245 | — |
| 68 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 69 | #599 | — |
| 69 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 68 | #481 | — |
| 70 | Stumble Guys | `com.kitkagames.fallbuddies` | 68 | #367 | — |
| 71 | Xiaomi Home | `com.xiaomi.smarthome` | 68 | #380 | — |
| 72 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 66 | #285 | — |
| 73 | Steam Link | `com.valvesoftware.steamlink` | 66 | #284 | — |
| 74 | KMPlayer - All Video Player | `com.kmplayer` | 64 | #615 | — |
| 75 | Coursera: Grow your career | `org.coursera.android` | 63 | #176 | — |
| 76 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 63 | #433 | — |
| 77 | BALL x PIT | `com.devolverdigital.ballxpit` | 62 | #522 | — |
| 78 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 62 | #593 | — |
| 79 | Vinted: Shop & sell pre-loved | `fr.vinted` | 62 | #426 | ran |
| 80 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 62 | #629 | — |
| 81 | Blitzer.de PRO | `de.blitzer.plus` | 59 | #465 | — |
| 82 | Amazon Kindle: Reading App | `com.amazon.kindle` | 58 | #220 | — |
| 83 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 58 | #210 | — |
| 84 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 58 | #342 | — |
| 85 | eFootBase: DB & Community | `com.wildpluto.efbase` | 57 | #592 | — |
| 86 | Evo Pop | `com.zeptolab.evopop` | 57 | #110 | — |
| 87 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 57 | #591 | — |
| 88 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 57 | #635 | — |
| 89 | Felicity Music Player (Trial) | `app.simple.felicity` | 56 | #627 | — |
| 90 | Google Tasks | `com.google.android.apps.tasks` | 56 | #243 | — |
| 91 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 56 | #149 | — |
| 92 | Mobolist: Phone Prices & Specs | `com.mobolist` | 56 | #586 | — |
| 93 | Anker soundcore | `com.oceanwing.soundcore` | 54 | #430 | — |
| 94 | Google Cloud | `com.google.android.apps.cloudconsole` | 54 | #232 | — |
| 95 | Grow Empire: Rome | `com.empire.grow.rome` | 54 | #143 | — |
| 96 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 53 | #506 | — |
| 97 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 53 | #567 | — |
| 98 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 52 | #524 | — |
| 99 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 52 | #622 | — |
| 100 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 52 | #555 | — |
| 101 | Radio Garden | `com.jonathanpuckey.radiogarden` | 52 | #160 | — |
| 102 | Calculator | `com.google.android.calculator` | 51 | #234 | — |
| 103 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 51 | #624 | — |
| 104 | Qobuz: Music & Editorial | `com.qobuz.music` | 51 | #419 | — |
| 105 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 51 | #34 | — |
| 106 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 50 | #386 | — |
| 107 | Instant Mail - disposable mail | `com.temporary.email.pro` | 49 | #643 | — |
| 108 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 49 | #499 | — |
| 109 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 49 | #513 | — |
| 110 | Google’s Find Hub | `com.google.android.apps.adm` | 48 | #251 | — |
| 111 | Clock | `com.google.android.deskclock` | 47 | #362 | — |
| 112 | METROV Launcher | `com.tuzkituan.metrov` | 47 | #473 | — |
| 113 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 46 | #406 | — |
| 114 | Last.fm | `fm.last.android` | 46 | #308 | — |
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
| 135 | Vice 6 Companion | `com.vice6.companion` | 40 | #298 | — |
| 136 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 39 | #443 | — |
| 137 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 39 | #404 | — |
| 138 | Electrical Calculations | `it.Ettore.calcolielettrici` | 39 | #288 | — |
| 139 | Meta AI | `com.facebook.stella` | 39 | #109 | — |
| 140 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 39 | #146 | — |
| 141 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 39 | #147 | — |
| 142 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 39 | #122 | — |
| 143 | CARROT Weather | `com.grailr.carrotweather` | 38 | #1380 | — |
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
| 161 | Widget Pro | `com.ayman.widget` | 33 | #598 | — |
| 162 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 33 | #510 | — |
| 163 | Zepp | `com.huami.watch.hmwatchmanager` | 33 | #458 | — |
| 164 | Any.do - To do list & Calendar | `com.anydo` | 32 | #585 | — |
| 165 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 32 | #445 | — |
| 166 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 32 | #520 | — |
| 167 | Expressive Island | `app.expressiveisland` | 32 | #1322 | — |
| 168 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 32 | #350 | — |
| 169 | LightElf | `com.canwin.lightelf` | 32 | #40 | — |
| 170 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 32 | #489 | — |
| 171 | Nintendo Switch App | `com.nintendo.znca` | 32 | #184 | — |
| 172 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 32 | #221 | — |
| 173 | Windy.app - Enhanced forecast | `co.windyapp.android` | 32 | #610 | — |
| 174 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 32 | #238 | — |
| 175 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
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
| 192 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 29 | #644 | — |
| 193 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 28 | #496 | — |
| 194 | Google Chat | `com.google.android.apps.dynamite` | 28 | #239 | — |
| 195 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 28 | #254 | — |
| 196 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 28 | #632 | — |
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
| 273 | AlfredCamera Home Security app | `com.ivuu` | 17 | #441 | — |
| 274 | Daily Mail: Breaking News | `com.dailymail.online` | 17 | #561 | — |
| 275 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 17 | #332 | — |
| 276 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 17 | #259 | — |
| 277 | SHEIN-Shopping Online | `com.zzkko` | 17 | #392 | — |
| 278 | Shopee: Black Friday 2026 | `com.shopee.br` | 17 | #468 | — |
| 279 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 17 | #99 | — |
| 280 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 16 | #358 | — |
| 281 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 16 | #69 | — |
| 282 | Atoms - from Atomic Habits | `app.getatoms.android` | 16 | #198 | — |
| 283 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 16 | #621 | — |
| 284 | Digital Wellbeing | `com.samsung.android.wellbeing` | 16 | #65 | — |
| 285 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 16 | #461 | — |
| 286 | Music Speed Changer | `com.smp.musicspeed` | 16 | #542 | — |
| 287 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 16 | #328 | — |
| 288 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 16 | #583 | — |
| 289 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 16 | #10 | — |
| 290 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 15 | #403 | — |
| 291 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 292 | DuoCards - Vocabulary Builder | `com.duocards.app` | 15 | #407 | — |
| 293 | EWA: Learn Languages | `com.ewa.ewaapp` | 15 | #444 | — |
| 294 | Farm Heroes Saga | `com.king.farmheroessaga` | 15 | #417 | — |
| 295 | Friends – Raise AI Companions | `com.slay.pengu` | 15 | #1372 | — |
| 296 | Gemini Notebook | `com.google.android.apps.labs.language.tailwind` | 15 | #1356 | ran |
| 297 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 15 | #381 | — |
| 298 | Meta Horizon | `com.oculus.twilight` | 15 | #335 | — |
| 299 | Samsung Theme Park | `com.samsung.android.themedesigner` | 15 | #54 | — |
| 300 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 301 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 15 | #311 | — |
| 302 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 15 | #318 | — |
| 303 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 14 | #390 | — |
| 304 | AMap Global | `com.autonavi.minimap` | 14 | #310 | — |
| 305 | Anonymous Chat / AnonChat | `io.anonchat` | 14 | #336 | — |
| 306 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 14 | #292 | — |
| 307 | Calculator | `com.miui.calculator` | 14 | #438 | — |
| 308 | Compress Image Size KB MB | `com.iloveimg` | 14 | #321 | — |
| 309 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 14 | #33 | — |
| 310 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 14 | #312 | — |
| 311 | Financial Times: Business News | `com.ft.news` | 14 | #556 | — |
| 312 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 313 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 314 | German Dictionary for Learners | `de.verbformen.app` | 14 | #463 | — |
| 315 | Home Connect | `com.bshg.homeconnect.android.release` | 14 | #37 | — |
| 316 | JioGames: Play Cloud Games | `com.jio.jiogames` | 14 | #161 | — |
| 317 | Learn Languages with Music | `com.elasthink.lyricstraining` | 14 | #199 | — |
| 318 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 14 | #614 | — |
| 319 | My Stocks Portfolio | `co.peeksoft.stocks` | 14 | #647 | — |
| 320 | Nice Catch | `com.samsung.android.app.goodcatch` | 14 | #56 | — |
| 321 | Oura | `com.ouraring.oura` | 14 | #163 | — |
| 322 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 14 | #432 | — |
| 323 | Samsung Cloud | `com.samsung.android.scloud` | 14 | #64 | — |
| 324 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 14 | #66 | — |
| 325 | Samsung NotiStar | `com.samsung.systemui.notilus` | 14 | #52 | — |
| 326 | Samsung Sound | `com.sec.android.av.samsungsound` | 14 | #223 | — |
| 327 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 328 | Speak English with Loora AI | `com.loora.app` | 14 | #347 | — |
| 329 | Taobao | `com.taobao.taobao` | 14 | #411 | — |
| 330 | Tapas – Comics and Novels | `com.tapastic` | 14 | #83 | — |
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
| 341 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 342 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 13 | #230 | — |
| 343 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 13 | #48 | — |
| 344 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 13 | #55 | — |
| 345 | Samsung Routines + | `com.samsung.android.app.routineplus` | 13 | #50 | — |
| 346 | Tor Browser | `org.torproject.torbrowser` | 13 | #1386 | — |
| 347 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 12 | #208 | — |
| 348 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 12 | #532 | — |
| 349 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 12 | #605 | — |
| 350 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 351 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 12 | #385 | — |
| 352 | Bubble Screen Translate | `com.niven.translator` | 12 | #393 | — |
| 353 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 12 | #53 | — |
| 354 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 355 | Display Assistant | `com.samsung.android.displayassistant` | 12 | #51 | — |
| 356 | Drawboard PDF | `com.drawboard.pdf` | 12 | #1367 | — |
| 357 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 12 | #255 | — |
| 358 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 359 | Kickstarter | `com.kickstarter.kickstarter` | 12 | #266 | — |
| 360 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 12 | #540 | — |
| 361 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 362 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 12 | #94 | ran |
| 363 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 12 | #180 | — |
| 364 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 12 | #333 | — |
| 365 | Sprechübung | `ai.englishcoach.intensiv` | 12 | #523 | — |
| 366 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 367 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 12 | #474 | — |
| 368 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 369 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 370 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 11 | #571 | — |
| 371 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 372 | Emochi: Chat With Character | `com.flow.mobile` | 11 | #1317 | — |
| 373 | Ethaf إتحاف | `com.ASC.Ethaaf` | 11 | #202 | — |
| 374 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 11 | #536 | — |
| 375 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 11 | #306 | — |
| 376 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 377 | Gold Digger FRVR | `com.frvr.golddigger` | 11 | #1370 | — |
| 378 | Gumtree – Buy & Sell | `com.gumtree.android` | 11 | #216 | — |
| 379 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 11 | #475 | — |
| 380 | K MANGA | `com.kodansha.kmanga` | 11 | #504 | — |
| 381 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 11 | #400 | — |
| 382 | Mullvad VPN | `net.mullvad.mullvadvpn` | 11 | #1388 | — |
| 383 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 11 | #344 | — |
| 384 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 385 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 11 | #601 | — |
| 386 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 11 | #179 | — |
| 387 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 11 | #554 | — |
| 388 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 389 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 390 | Samsung News | `com.samsung.android.app.spage` | 11 | #39 | — |
| 391 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 392 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 11 | #429 | — |
| 393 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 11 | #553 | — |
| 394 | VNeID | `com.vnid` | 11 | #294 | — |
| 395 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 10 | #186 | — |
| 396 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 10 | #371 | — |
| 397 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 398 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 10 | #550 | — |
| 399 | Depop - Buy & Sell Clothes | `com.depop` | 10 | #565 | — |
| 400 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 10 | #623 | — |
| 401 | Dunk Shot | `com.ketchapp.dunkshot` | 10 | #625 | — |
| 402 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 403 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 404 | Govee Home | `com.govee.home` | 10 | #277 | — |
| 405 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 10 | #319 | — |
| 406 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 10 | #612 | — |
| 407 | InstAddr | `air.kukulive.mailnow` | 10 | #1376 | — |
| 408 | MyJio: For Everything Jio | `com.jio.myjio` | 10 | #325 | — |
| 409 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 410 | Pentastic | `com.samsung.android.pentastic` | 10 | #67 | — |
| 411 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 10 | #145 | — |
| 412 | Root: Community Chat & Voice | `com.rootapp.mobile` | 10 | #422 | — |
| 413 | Shuffles by Pinterest | `com.pinterest.shuffles` | 10 | #420 | — |
| 414 | Speech Recognition & Synthesis | `com.google.android.tts` | 10 | #121 | — |
| 415 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 10 | #580 | — |
| 416 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 10 | #578 | — |
| 417 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 10 | #498 | — |
| 418 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 10 | #87 | — |
| 419 | Tomb Raider Reloaded | `com.squareenix.oko` | 10 | #1332 | — |
| 420 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 421 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 422 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 10 | #376 | — |
| 423 | Yoga \| Down Dog | `com.downdogapp` | 10 | #618 | — |
| 424 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 425 | Al Quran Indonesia | `com.andi.alquran.id` | 9 | #477 | — |
| 426 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 427 | Audio Remote | `com.samsung.samsungband` | 9 | #60 | — |
| 428 | BritBox: Home of British TV | `com.britbox.us` | 9 | #85 | — |
| 429 | CapCut Pad | `com.lemon.ccpadpro` | 9 | #1381 | — |
| 430 | Capybara Go! | `com.habby.capybara` | 9 | #548 | — |
| 431 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 432 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 433 | Deepstash: Smarter Every Day! | `com.deepstash` | 9 | #1363 | — |
| 434 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 9 | #442 | — |
| 435 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 9 | #1083 | ran |
| 436 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 9 | #263 | — |
| 437 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 9 | #642 | — |
| 438 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 9 | #91 | — |
| 439 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 440 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 441 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 442 | MusWall: Music Album Wallpaper | `com.automan.albumwallpaper` | 9 | #1328 | — |
| 443 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 9 | #334 | — |
| 444 | NFC Tools | `com.wakdev.wdnfc` | 9 | #1383 | — |
| 445 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 446 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 447 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 9 | #70 | — |
| 448 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 9 | #73 | — |
| 449 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 9 | #63 | — |
| 450 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 451 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 452 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 453 | Samsung Tips | `com.samsung.android.app.tips` | 9 | #59 | — |
| 454 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 455 | Score! Hero | `com.firsttouchgames.story` | 9 | #665 | ran |
| 456 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 9 | #533 | — |
| 457 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 9 | #103 | — |
| 458 | Tor VPN Beta | `org.torproject.vpn` | 9 | #1389 | — |
| 459 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 460 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 461 | Veicolo | `it.talimac.veicolo` | 9 | #1314 | ran |
| 462 | Voidpet Garden: Mental Health | `com.voidpet` | 9 | #90 | — |
| 463 | YouVersion Bible App + Audio | `com.sirma.mobile.bible.android` | 9 | #1385 | — |
| 464 | AccuRadio | `com.slipstream.accuradio` | 8 | #86 | — |
| 465 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 8 | #278 | — |
| 466 | Alright Messages | `dev.goodwy.messages` | 8 | #1392 | — |
| 467 | Alta Daily: Digital AI Closet | `com.alta` | 8 | #218 | — |
| 468 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 8 | #484 | — |
| 469 | DraStic | `com.dsemu.drastic` | 8 | #74 | — |
| 470 | Eventbrite App | `com.eventbrite.attendee` | 8 | #215 | — |
| 471 | Find Me Gluten Free | `com.fmgf.free` | 8 | #454 | — |
| 472 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 473 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 8 | #528 | — |
| 474 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 8 | #375 | — |
| 475 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 476 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 477 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 8 | #194 | — |
| 478 | Lumosity: Brain Training Games | `com.lumoslabs.lumosity` | 8 | #1369 | — |
| 479 | Mealbird: Macro Meal Planner | `app.mealbird` | 8 | #395 | — |
| 480 | Nest | `com.nest.android` | 8 | #279 | — |
| 481 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 482 | PlayStation Family | `com.playstation.ohana.android` | 8 | #181 | — |
| 483 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 8 | #148 | — |
| 484 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 8 | #219 | — |
| 485 | Randonautica | `com.randonautica.app` | 8 | #296 | — |
| 486 | Skool | `com.skool.skoolcommunities` | 8 | #88 | — |
| 487 | Spoke Route Planner | `com.underwood.route_optimiser` | 8 | #584 | — |
| 488 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 489 | zeta: AI Chat, Story, Play | `com.scatterlab.messenger` | 8 | #1354 | ran |
| 490 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 491 | Alright Calendar | `dev.goodwy.calendar` | 7 | #1393 | — |
| 492 | Alright Contacts | `dev.goodwy.contacts` | 7 | #1391 | — |
| 493 | Alright Files | `dev.goodwy.filemanager` | 7 | #1394 | — |
| 494 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 495 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 496 | djay - DJ App & AI Mixer | `com.algoriddim.djay_free` | 7 | #1378 | — |
| 497 | GoodShort - Short Dramas Hub | `com.newreading.goodreels` | 7 | #1326 | — |
| 498 | Google Flow | `com.google.android.apps.labs.whisk` | 7 | #1384 | — |
| 499 | JBL Headphones | `jbl.stc.com` | 7 | #240 | — |
| 500 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | ran |
| 501 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 502 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 503 | Krakio: Daily Trivia Dive | `com.krillion.app` | 7 | #424 | — |
| 504 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 505 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 506 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 507 | Masterstrap | `com.masterstrap.app` | 7 | #666 | ran |
| 508 | Melolo - Short Dramas & Reels | `com.worldance.drama` | 7 | #1377 | — |
| 509 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 7 | #494 | — |
| 510 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 511 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 512 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 7 | #421 | — |
| 513 | Rain Alarm | `de.mdiener.rain.usa` | 7 | #581 | — |
| 514 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 515 | Save, earn, thrive with TOTUM | `com.totum.student` | 7 | #38 | — |
| 516 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 517 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 518 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 7 | #201 | — |
| 519 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 520 | TrainPal - Cheap Train Tickets | `com.pal.train` | 7 | #153 | — |
| 521 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 7 | #79 | — |
| 522 | Whicons - White Icon Pack | `com.whicons.iconpack` | 7 | #196 | — |
| 523 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 524 | Yousician: Learn & Play Guitar | `com.yousician.yousician` | 7 | #1374 | — |
| 525 | Alright Calculator | `dev.goodwy.math` | 6 | #1395 | — |
| 526 | Alright Voice Recorder | `dev.goodwy.voicerecorder` | 6 | #1396 | — |
| 527 | Another Page: Read to Unlock | `app.anotherpage` | 6 | #1373 | — |
| 528 | Catholic Study Bible App | `org.lighthousecatholicmedia.lcmbible` | 6 | #1368 | — |
| 529 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 530 | Frameo: Share to photo frames | `net.frameo.app` | 6 | #1348 | ran |
| 531 | Fuji X Weekly — Film Recipes | `com.fujixweekly.FujiXWeekly` | 6 | #1339 | ran |
| 532 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 533 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 534 | Hindu Calendar - Drik Panchang | `com.drikp.core` | 6 | #1365 | — |
| 535 | Influenster | `com.influenster` | 6 | #267 | — |
| 536 | INSMART Health | `com.lefu.insmart` | 6 | #170 | — |
| 537 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 538 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 539 | Lotus Chess – Trainer | `com.lotuschess.app` | 6 | #1364 | — |
| 540 | Mob Control | `com.vincentb.MobControl` | 6 | #1382 | — |
| 541 | mObywatel | `pl.nask.mobywatel` | 6 | #1360 | ran |
| 542 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
| 543 | Pattern Health | `health.pattern.android` | 6 | #150 | — |
| 544 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 6 | #437 | — |
| 545 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 6 | #152 | — |
| 546 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 547 | SMS Organizer | `com.microsoft.android.smsorganizer` | 6 | #1371 | — |
| 548 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 549 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 550 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 551 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 552 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 6 | #423 | — |
| 553 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 6 | #6 | — |
| 554 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 6 | #213 | — |
| 555 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 556 | Alright Phone | `dev.goodwy.phone` | 5 | #1390 | — |
| 557 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | ran |
| 558 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 559 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 560 | Bump - real life is happening | `co.amo.android.location` | 5 | #1362 | — |
| 561 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 562 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 563 | FAST Speed Test | `com.netflix.Speedtest` | 5 | #1399 | — |
| 564 | Giant Boulder of Death | `com.pikpok.gbod` | 5 | #1397 | — |
| 565 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 566 | InviZible Pro: Tor & Firewall | `pan.alexander.tordnscrypt.gp` | 5 | #1398 | — |
| 567 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 568 | Kea: Button Remapper | `com.techiboystudios.kea` | 5 | #1375 | — |
| 569 | mewatch: Watch Video, Movies | `sg.mediacorp.android` | 5 | #1387 | — |
| 570 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 571 | PKP INTERCITY - Kupuj bilety | `pkp.ic.eicmobile` | 5 | #1359 | ran |
| 572 | POLREGIO - bilety kolejowe | `pl.polregio` | 5 | #1358 | ran |
| 573 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 574 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 575 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 576 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 577 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 578 | BitLife | `com.candywriter.bitlife` | 4 | #1338 | ran |
<!-- AI_PATCH_RANKING_END -->