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
| 1 | AdGuard VPN — private proxy | `com.adguard.vpn` | 517 | #646 | — |
| 2 | 8 Ball Pool | `com.miniclip.eightballpool` | 335 | #1351 | ran |
| 3 | Balatro | `com.playstack.balatro.android` | 292 | #570 | ran |
| 4 | FL Studio Mobile | `com.imageline.FLM` | 286 | #568 | — |
| 5 | DeepL Translate | `com.deepl.mobiletranslator` | 279 | #387 | — |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 274 | #1352 | ran |
| 7 | Geometry Dash | `com.robtopx.geometryjump` | 259 | #551 | ran |
| 8 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 243 | #274 | — |
| 9 | Signal Private Messenger | `org.thoughtcrime.securesms` | 220 | #379 | — |
| 10 | Google Translate | `com.google.android.apps.translate` | 209 | #337 | — |
| 11 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 208 | #487 | — |
| 12 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 195 | #525 | ran |
| 13 | TP-Link Tapo | `com.tplink.iot` | 189 | #620 | ran |
| 14 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 185 | #413 | — |
| 15 | Google Lens | `com.google.ar.lens` | 183 | #248 | — |
| 16 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 174 | #560 | — |
| 17 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 173 | #427 | — |
| 18 | Snapseed | `com.niksoftware.snapseed` | 172 | #299 | — |
| 19 | Temp Mail - Temporary Email | `com.tempmail` | 169 | #1349 | ran |
| 20 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 164 | #440 | ran |
| 21 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 163 | #490 | — |
| 22 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 160 | #355 | — |
| 23 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 136 | #574 | — |
| 24 | AdGuard Mail & Temp Mail | `com.adguard.email` | 133 | #613 | — |
| 25 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 129 | #402 | — |
| 26 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 126 | #439 | — |
| 27 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 124 | #631 | — |
| 28 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 122 | #241 | — |
| 29 | Notion: AI Workspace | `notion.id` | 119 | #290 | — |
| 30 | Character AI: Chat, Talk, Text | `ai.character.app` | 116 | #507 | — |
| 31 | Dead Cells | `com.playdigious.deadcells.mobile` | 113 | #435 | — |
| 32 | YouTube Studio | `com.google.android.apps.youtube.creator` | 113 | #391 | — |
| 33 | Google Assistant | `com.google.android.apps.googleassistant` | 110 | #233 | — |
| 34 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 110 | #189 | ran |
| 35 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 109 | #397 | — |
| 36 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 107 | #519 | — |
| 37 | Wallpaper Engine | `io.wallpaperengine.weclient` | 105 | #185 | ran |
| 38 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 102 | #491 | ran |
| 39 | Google Keep - Notes and lists | `com.google.android.keep` | 101 | #272 | — |
| 40 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 100 | #479 | ran |
| 41 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 98 | #495 | ran |
| 42 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 94 | #576 | — |
| 43 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 94 | #626 | — |
| 44 | Udemy - Online Courses | `com.udemy.android` | 94 | #168 | — |
| 45 | TuneIn Radio: Music & Sports | `tunein.player` | 91 | #1350 | ran |
| 46 | Ludo King® | `com.ludo.king` | 89 | #377 | — |
| 47 | Brawl Stars | `com.supercell.brawlstars` | 87 | #425 | — |
| 48 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 87 | #587 | — |
| 49 | Photoroom: AI Photo & Video | `com.photoroom.app` | 87 | #539 | — |
| 50 | Wallpapers | `com.google.android.apps.wallpaper` | 87 | #416 | — |
| 51 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 84 | #577 | — |
| 52 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 84 | #597 | — |
| 53 | Google Docs | `com.google.android.apps.docs.editors.docs` | 83 | #252 | — |
| 54 | Zomato: Food Delivery & Dining | `com.application.zomato` | 83 | #628 | — |
| 55 | Aloha Browser - Private VPN | `com.aloha.browser` | 80 | #1353 | ran |
| 56 | Uber: Rides, eats, hotels | `com.ubercab` | 79 | #346 | — |
| 57 | addy.io | `host.stjin.anonaddy` | 78 | #323 | — |
| 58 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 78 | #314 | — |
| 59 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 60 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 75 | #538 | — |
| 61 | Getcontact | `app.source.getcontact` | 74 | #634 | — |
| 62 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 74 | #608 | — |
| 63 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 74 | #545 | — |
| 64 | Google Meet | `com.google.android.apps.tachyon` | 71 | #596 | — |
| 65 | Kagi | `com.kagi.search` | 71 | #322 | — |
| 66 | Gallery | `com.google.android.apps.photosgo` | 68 | #235 | — |
| 67 | Stumble Guys | `com.kitkagames.fallbuddies` | 68 | #367 | — |
| 68 | Xiaomi Home | `com.xiaomi.smarthome` | 68 | #380 | — |
| 69 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 67 | #481 | — |
| 70 | Google Earth | `com.google.earth` | 67 | #245 | — |
| 71 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 65 | #599 | — |
| 72 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 63 | #433 | — |
| 73 | Coursera: Grow your career | `org.coursera.android` | 62 | #176 | — |
| 74 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 62 | #593 | — |
| 75 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 62 | #285 | — |
| 76 | Steam Link | `com.valvesoftware.steamlink` | 62 | #284 | — |
| 77 | BALL x PIT | `com.devolverdigital.ballxpit` | 61 | #522 | — |
| 78 | KMPlayer - All Video Player | `com.kmplayer` | 60 | #615 | — |
| 79 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 60 | #142 | — |
| 80 | Vinted: Shop & sell pre-loved | `fr.vinted` | 60 | #426 | ran |
| 81 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 60 | #629 | — |
| 82 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 57 | #210 | — |
| 83 | eFootBase: DB & Community | `com.wildpluto.efbase` | 57 | #592 | — |
| 84 | Evo Pop | `com.zeptolab.evopop` | 57 | #110 | — |
| 85 | Mobolist: Phone Prices & Specs | `com.mobolist` | 56 | #586 | — |
| 86 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 56 | #591 | — |
| 87 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 56 | #635 | — |
| 88 | Amazon Kindle: Reading App | `com.amazon.kindle` | 55 | #220 | — |
| 89 | Blitzer.de PRO | `de.blitzer.plus` | 55 | #465 | — |
| 90 | Google Tasks | `com.google.android.apps.tasks` | 55 | #243 | — |
| 91 | Google Cloud | `com.google.android.apps.cloudconsole` | 54 | #232 | — |
| 92 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 54 | #342 | — |
| 93 | Anker soundcore | `com.oceanwing.soundcore` | 53 | #430 | — |
| 94 | Grow Empire: Rome | `com.empire.grow.rome` | 53 | #143 | — |
| 95 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 53 | #567 | — |
| 96 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 52 | #524 | — |
| 97 | Felicity Music Player (Trial) | `app.simple.felicity` | 52 | #627 | — |
| 98 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 52 | #506 | — |
| 99 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 51 | #149 | — |
| 100 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 50 | #386 | — |
| 101 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 50 | #624 | — |
| 102 | Qobuz: Music & Editorial | `com.qobuz.music` | 50 | #419 | — |
| 103 | Calculator | `com.google.android.calculator` | 49 | #234 | — |
| 104 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 49 | #622 | — |
| 105 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 49 | #499 | — |
| 106 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 49 | #555 | — |
| 107 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 49 | #513 | — |
| 108 | Instant Mail - disposable mail | `com.temporary.email.pro` | 48 | #643 | — |
| 109 | Clock | `com.google.android.deskclock` | 47 | #362 | — |
| 110 | Google’s Find Hub | `com.google.android.apps.adm` | 47 | #251 | — |
| 111 | Radio Garden | `com.jonathanpuckey.radiogarden` | 47 | #160 | — |
| 112 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 46 | #34 | — |
| 113 | METROV Launcher | `com.tuzkituan.metrov` | 45 | #473 | — |
| 114 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 44 | #155 | — |
| 115 | 魔法使いの夜 | `com.aniplex.mahoyo` | 44 | #293 | — |
| 116 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 43 | #529 | — |
| 117 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 43 | #589 | — |
| 118 | Google Classroom | `com.google.android.apps.classroom` | 43 | #249 | — |
| 119 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 43 | #406 | — |
| 120 | rednote | `com.xingin.xhs` | 43 | #378 | — |
| 121 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 42 | #175 | — |
| 122 | HelloTalk - Learn Languages | `com.hellotalk` | 42 | #409 | — |
| 123 | Indeed Job Search | `com.indeed.android.jobsearch` | 42 | #206 | — |
| 124 | Last.fm | `fm.last.android` | 42 | #308 | — |
| 125 | Readle: Learn Languages Daily | `com.langster.languages` | 42 | #480 | — |
| 126 | stats.fm for Spotify | `dev.netlob.spotistats` | 42 | #167 | — |
| 127 | Friday Night Funkin' | `me.funkin.fnf` | 41 | #559 | — |
| 128 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 41 | #384 | — |
| 129 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 40 | #45 | — |
| 130 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 40 | #648 | — |
| 131 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 40 | #250 | — |
| 132 | HoYoLAB | `com.mihoyo.hoyolab` | 40 | #316 | — |
| 133 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 40 | #353 | — |
| 134 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 39 | #404 | — |
| 135 | Electrical Calculations | `it.Ettore.calcolielettrici` | 39 | #288 | — |
| 136 | Meta AI | `com.facebook.stella` | 38 | #109 | — |
| 137 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 38 | #146 | — |
| 138 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 38 | #147 | — |
| 139 | Aloha Browser (Beta) | `com.alohamobile.browser` | 37 | #453 | — |
| 140 | Electrical Cost | `it.Ettore.spesaelettrica` | 37 | #47 | — |
| 141 | RaiPlay | `it.rainet` | 37 | #459 | — |
| 142 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 143 | StoryGraph | `com.thestorygraph.thestorygraph` | 37 | #159 | — |
| 144 | Vice 6 Companion | `com.vice6.companion` | 37 | #298 | — |
| 145 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 36 | #331 | — |
| 146 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 36 | #443 | — |
| 147 | CARROT Weather | `com.grailr.carrotweather` | 36 | #1380 | — |
| 148 | RaspController | `it.Ettore.raspcontroller` | 36 | #44 | — |
| 149 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 36 | #122 | — |
| 150 | Microsoft Authenticator | `com.azure.authenticator` | 35 | #133 | — |
| 151 | SonarFace | `it.ettoregallina.sonarface` | 35 | #42 | — |
| 152 | ArduController | `it.Ettore.arducontroller` | 34 | #43 | — |
| 153 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 34 | #46 | — |
| 154 | Link to Windows | `com.microsoft.appmanager` | 34 | #125 | — |
| 155 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 34 | #289 | — |
| 156 | Slice & Dice | `com.com.tann.dice` | 34 | #503 | — |
| 157 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 33 | #492 | — |
| 158 | Moises: The Musician's AI App | `ai.moises` | 33 | #139 | — |
| 159 | Redact: Delete Tweets & Posts | `dev.redact.app` | 33 | #431 | — |
| 160 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 33 | #301 | — |
| 161 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 33 | #510 | — |
| 162 | Zepp | `com.huami.watch.hmwatchmanager` | 33 | #458 | — |
| 163 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 32 | #350 | — |
| 164 | LightElf | `com.canwin.lightelf` | 32 | #40 | — |
| 165 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 32 | #489 | — |
| 166 | Windy.app - Enhanced forecast | `co.windyapp.android` | 32 | #610 | — |
| 167 | Any.do - To do list & Calendar | `com.anydo` | 31 | #585 | — |
| 168 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 169 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 170 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 31 | #520 | — |
| 171 | Health Connect | `com.google.android.apps.healthdata` | 31 | #246 | — |
| 172 | lares 4.0 | `it.kseniasecurity.lares4` | 31 | #41 | — |
| 173 | Nintendo Switch App | `com.nintendo.znca` | 31 | #184 | — |
| 174 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 31 | #221 | — |
| 175 | Shopee Indonesia | `com.shopee.id` | 31 | #505 | — |
| 176 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 31 | #418 | — |
| 177 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 31 | #370 | — |
| 178 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 31 | #238 | — |
| 179 | Forum, a Facebook app | `com.facebook.ember` | 30 | #317 | — |
| 180 | Google Go | `com.google.android.apps.searchlite` | 30 | #236 | — |
| 181 | Loklok：HD Movie&TV | `com.risa.umbra` | 30 | #486 | — |
| 182 | Microsoft Translator | `com.microsoft.translator` | 30 | #188 | — |
| 183 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 30 | #590 | — |
| 184 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 30 | #516 | — |
| 185 | Widget Pro | `com.ayman.widget` | 30 | #598 | — |
| 186 | Expressive Island | `app.expressiveisland` | 29 | #1322 | — |
| 187 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 29 | #579 | — |
| 188 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 29 | #302 | — |
| 189 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 28 | #464 | — |
| 190 | Google Chat | `com.google.android.apps.dynamite` | 28 | #239 | — |
| 191 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 28 | #254 | — |
| 192 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 28 | #632 | — |
| 193 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 28 | #174 | ran |
| 194 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 28 | #644 | — |
| 195 | Bingers: TV & Movie Tracker | `app.bingers` | 27 | #636 | — |
| 196 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 27 | #511 | — |
| 197 | Fable: Track & Discuss Books | `co.fable.fable` | 27 | #203 | — |
| 198 | Forest: Stay Focused | `cc.forestapp` | 27 | #295 | — |
| 199 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 27 | #496 | — |
| 200 | Google Slides | `com.google.android.apps.docs.editors.slides` | 27 | #244 | — |
| 201 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 202 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 27 | #92 | — |
| 203 | V380 Pro | `com.macrovideo.v380pro` | 27 | #488 | — |
| 204 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 26 | #469 | — |
| 205 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 26 | #414 | — |
| 206 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 26 | #501 | — |
| 207 | Mango Languages Learning | `com.mango.android` | 26 | #410 | — |
| 208 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 26 | #14 | — |
| 209 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 26 | #229 | — |
| 210 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 25 | #485 | — |
| 211 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 25 | #606 | — |
| 212 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 25 | #300 | — |
| 213 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 25 | #509 | — |
| 214 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 25 | #515 | — |
| 215 | Plato: Fun Multiplayer Games | `com.plato.android` | 25 | #530 | — |
| 216 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 25 | #225 | — |
| 217 | Shopee: Mua Sắm Online | `com.shopee.vn` | 25 | #303 | — |
| 218 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 24 | #401 | — |
| 219 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 24 | #470 | — |
| 220 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 24 | #260 | — |
| 221 | ITVX | `air.ITVMobilePlayer` | 24 | #640 | — |
| 222 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 24 | #383 | — |
| 223 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 24 | #447 | — |
| 224 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 24 | #307 | — |
| 225 | Samsung Members | `com.samsung.android.voc` | 24 | #228 | — |
| 226 | Starbucks | `com.starbucks.mobilecard` | 24 | #616 | — |
| 227 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 24 | #345 | — |
| 228 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 23 | #434 | — |
| 229 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 23 | #224 | — |
| 230 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 23 | #309 | — |
| 231 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 23 | #451 | — |
| 232 | eFHUB™ 27 | `com.nova.peshub22` | 22 | #543 | — |
| 233 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 234 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 22 | #526 | — |
| 235 | Hik-Connect - for End User | `com.connect.enduser` | 21 | #36 | — |
| 236 | mymind | `com.mymind.access` | 21 | #304 | — |
| 237 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 21 | #57 | — |
| 238 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 21 | #32 | — |
| 239 | Too Good To Go: End Food Waste | `com.app.tgtg` | 21 | #158 | — |
| 240 | Cookie Clicker | `org.dashnet.cookieclicker` | 20 | #572 | — |
| 241 | Google Family Link | `com.google.android.apps.kids.familylink` | 20 | #247 | — |
| 242 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 20 | #237 | — |
| 243 | Homescapes | `com.playrix.homescapes` | 20 | #343 | — |
| 244 | Preply: Language lessons | `com.preply` | 20 | #212 | — |
| 245 | Stimuler AI: English Fluency | `com.stimuler` | 20 | #478 | — |
| 246 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 247 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 248 | UNiDAYS: Student Coupons | `com.myunidays` | 20 | #637 | — |
| 249 | Whering:Digital Closet Stylist | `com.whering.app` | 20 | #483 | — |
| 250 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 19 | #164 | — |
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
| 261 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 18 | #84 | — |
| 262 | Falou - Fast language learning | `com.moymer.falou` | 18 | #80 | — |
| 263 | HiNative - Language Learning | `com.lang8.hinative` | 18 | #204 | — |
| 264 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 18 | #187 | — |
| 265 | italki: learn any language | `com.italki.app` | 18 | #270 | — |
| 266 | Kik — Messaging & Chat App | `kik.android` | 18 | #457 | — |
| 267 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 268 | Netto plus | `com.valuephone.vpnetto` | 18 | #373 | — |
| 269 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 270 | Speak: Language Learning | `com.selabs.speak` | 18 | #78 | — |
| 271 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 18 | #518 | — |
| 272 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 17 | #332 | — |
| 273 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 17 | #258 | — |
| 274 | SHEIN-Shopping Online | `com.zzkko` | 17 | #392 | — |
| 275 | Shopee: Black Friday 2026 | `com.shopee.br` | 17 | #468 | — |
| 276 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 17 | #99 | — |
| 277 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 16 | #358 | — |
| 278 | AlfredCamera Home Security app | `com.ivuu` | 16 | #441 | — |
| 279 | Atoms - from Atomic Habits | `app.getatoms.android` | 16 | #198 | — |
| 280 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 16 | #621 | — |
| 281 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 282 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 16 | #461 | — |
| 283 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 16 | #259 | — |
| 284 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 16 | #328 | — |
| 285 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 15 | #403 | — |
| 286 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 15 | #69 | — |
| 287 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 288 | Digital Wellbeing | `com.samsung.android.wellbeing` | 15 | #65 | — |
| 289 | DuoCards - Vocabulary Builder | `com.duocards.app` | 15 | #407 | — |
| 290 | EWA: Learn Languages | `com.ewa.ewaapp` | 15 | #444 | — |
| 291 | Farm Heroes Saga | `com.king.farmheroessaga` | 15 | #417 | — |
| 292 | Friends – Raise AI Companions | `com.slay.pengu` | 15 | #1372 | — |
| 293 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 15 | #381 | — |
| 294 | Meta Horizon | `com.oculus.twilight` | 15 | #335 | — |
| 295 | Music Speed Changer | `com.smp.musicspeed` | 15 | #542 | — |
| 296 | Samsung Theme Park | `com.samsung.android.themedesigner` | 15 | #54 | — |
| 297 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 298 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 15 | #311 | — |
| 299 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 15 | #318 | — |
| 300 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 14 | #390 | — |
| 301 | Calculator | `com.miui.calculator` | 14 | #438 | — |
| 302 | Compress Image Size KB MB | `com.iloveimg` | 14 | #321 | — |
| 303 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 14 | #312 | — |
| 304 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 305 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 306 | German Dictionary for Learners | `de.verbformen.app` | 14 | #463 | — |
| 307 | Home Connect | `com.bshg.homeconnect.android.release` | 14 | #37 | — |
| 308 | JioGames: Play Cloud Games | `com.jio.jiogames` | 14 | #161 | — |
| 309 | Learn Languages with Music | `com.elasthink.lyricstraining` | 14 | #199 | — |
| 310 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 14 | #614 | — |
| 311 | McDonald's | `com.mcdonalds.mobileapp` | 14 | #209 | — |
| 312 | My Stocks Portfolio | `co.peeksoft.stocks` | 14 | #647 | — |
| 313 | Nice Catch | `com.samsung.android.app.goodcatch` | 14 | #56 | — |
| 314 | Oura | `com.ouraring.oura` | 14 | #163 | — |
| 315 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 14 | #432 | — |
| 316 | Samsung Cloud | `com.samsung.android.scloud` | 14 | #64 | — |
| 317 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 14 | #66 | — |
| 318 | Samsung NotiStar | `com.samsung.systemui.notilus` | 14 | #52 | — |
| 319 | Samsung Sound | `com.sec.android.av.samsungsound` | 14 | #223 | — |
| 320 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 321 | Speak English with Loora AI | `com.loora.app` | 14 | #347 | — |
| 322 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 14 | #583 | — |
| 323 | Taobao | `com.taobao.taobao` | 14 | #411 | — |
| 324 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 14 | #667 | ran |
| 325 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 14 | #641 | — |
| 326 | Vigloo - Premier Short Dramas | `com.vigloo` | 14 | #652 | ran |
| 327 | AMap Global | `com.autonavi.minimap` | 13 | #310 | — |
| 328 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 13 | #399 | — |
| 329 | Anonymous Chat / AnonChat | `io.anonchat` | 13 | #336 | — |
| 330 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 331 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 13 | #33 | — |
| 332 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 333 | Financial Times: Business News | `com.ft.news` | 13 | #556 | — |
| 334 | HeeSay: LGBTQ+ Community | `com.blued.international` | 13 | #562 | — |
| 335 | Metronome Beats | `com.andymstone.metronome` | 13 | #448 | — |
| 336 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 13 | #207 | — |
| 337 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 338 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 13 | #230 | — |
| 339 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 13 | #48 | — |
| 340 | Samsung Routines + | `com.samsung.android.app.routineplus` | 13 | #50 | — |
| 341 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 13 | #10 | — |
| 342 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 343 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 12 | #208 | — |
| 344 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 12 | #532 | — |
| 345 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 12 | #605 | — |
| 346 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 347 | Bubble Screen Translate | `com.niven.translator` | 12 | #393 | — |
| 348 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 12 | #53 | — |
| 349 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 350 | Display Assistant | `com.samsung.android.displayassistant` | 12 | #51 | — |
| 351 | Drawboard PDF | `com.drawboard.pdf` | 12 | #1367 | — |
| 352 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 12 | #71 | — |
| 353 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 354 | Kickstarter | `com.kickstarter.kickstarter` | 12 | #266 | — |
| 355 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 12 | #540 | — |
| 356 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 357 | PS Remote Play | `com.playstation.remoteplay` | 12 | #182 | — |
| 358 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 12 | #180 | — |
| 359 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 12 | #333 | — |
| 360 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 12 | #55 | — |
| 361 | Sprechübung | `ai.englishcoach.intensiv` | 12 | #523 | — |
| 362 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 363 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 12 | #474 | — |
| 364 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 365 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 366 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 11 | #385 | — |
| 367 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 11 | #571 | — |
| 368 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 369 | Ethaf إتحاف | `com.ASC.Ethaaf` | 11 | #202 | — |
| 370 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 11 | #536 | — |
| 371 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 11 | #306 | — |
| 372 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 373 | Gemini Notebook | `com.google.android.apps.labs.language.tailwind` | 11 | #1356 | ran |
| 374 | Gold Digger FRVR | `com.frvr.golddigger` | 11 | #1370 | — |
| 375 | K MANGA | `com.kodansha.kmanga` | 11 | #504 | — |
| 376 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 11 | #400 | — |
| 377 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 11 | #344 | — |
| 378 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 11 | #94 | ran |
| 379 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 380 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 11 | #601 | — |
| 381 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 11 | #179 | — |
| 382 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 11 | #554 | — |
| 383 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 384 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 385 | Samsung News | `com.samsung.android.app.spage` | 11 | #39 | — |
| 386 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 387 | Tapas – Comics and Novels | `com.tapastic` | 11 | #83 | — |
| 388 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 11 | #429 | — |
| 389 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 11 | #553 | — |
| 390 | VNeID | `com.vnid` | 11 | #294 | — |
| 391 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 10 | #186 | — |
| 392 | AT Theme Studio | `com.at.studio` | 10 | #1366 | — |
| 393 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 10 | #371 | — |
| 394 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 395 | Depop - Buy & Sell Clothes | `com.depop` | 10 | #565 | — |
| 396 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 10 | #623 | — |
| 397 | Dunk Shot | `com.ketchapp.dunkshot` | 10 | #625 | — |
| 398 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 399 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 400 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 10 | #255 | — |
| 401 | Govee Home | `com.govee.home` | 10 | #277 | — |
| 402 | Gumtree – Buy & Sell | `com.gumtree.android` | 10 | #216 | — |
| 403 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 10 | #319 | — |
| 404 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 405 | MyJio: For Everything Jio | `com.jio.myjio` | 10 | #325 | — |
| 406 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 407 | Pentastic | `com.samsung.android.pentastic` | 10 | #67 | — |
| 408 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 10 | #145 | — |
| 409 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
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
| 426 | Capybara Go! | `com.habby.capybara` | 9 | #548 | — |
| 427 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 428 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 429 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 430 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 9 | #442 | — |
| 431 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 9 | #612 | — |
| 432 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 9 | #263 | — |
| 433 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 9 | #642 | — |
| 434 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 9 | #91 | — |
| 435 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 436 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 437 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 438 | MusWall: Music Album Wallpaper | `com.automan.albumwallpaper` | 9 | #1328 | — |
| 439 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 9 | #334 | — |
| 440 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 441 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 442 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 9 | #70 | — |
| 443 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 9 | #73 | — |
| 444 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 9 | #63 | — |
| 445 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 446 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 447 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 448 | Samsung Tips | `com.samsung.android.app.tips` | 9 | #59 | — |
| 449 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 450 | Score! Hero | `com.firsttouchgames.story` | 9 | #665 | ran |
| 451 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 9 | #533 | — |
| 452 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 9 | #103 | — |
| 453 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 454 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 455 | Veicolo | `it.talimac.veicolo` | 9 | #1314 | ran |
| 456 | Voidpet Garden: Mental Health | `com.voidpet` | 9 | #90 | — |
| 457 | YouVersion Bible App + Audio | `com.sirma.mobile.bible.android` | 9 | #1385 | — |
| 458 | AccuRadio | `com.slipstream.accuradio` | 8 | #86 | — |
| 459 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 8 | #278 | — |
| 460 | Alta Daily: Digital AI Closet | `com.alta` | 8 | #218 | — |
| 461 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 8 | #484 | — |
| 462 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 463 | Deepstash: Smarter Every Day! | `com.deepstash` | 8 | #1363 | — |
| 464 | Emochi: Chat With Character | `com.flow.mobile` | 8 | #1317 | — |
| 465 | Eventbrite App | `com.eventbrite.attendee` | 8 | #215 | — |
| 466 | Find Me Gluten Free | `com.fmgf.free` | 8 | #454 | — |
| 467 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 468 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 8 | #528 | — |
| 469 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 8 | #1083 | ran |
| 470 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 8 | #375 | — |
| 471 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 472 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 473 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 8 | #194 | — |
| 474 | Lumosity: Brain Training Games | `com.lumoslabs.lumosity` | 8 | #1369 | — |
| 475 | Mealbird: Macro Meal Planner | `app.mealbird` | 8 | #395 | — |
| 476 | Nest | `com.nest.android` | 8 | #279 | — |
| 477 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 478 | PlayStation Family | `com.playstation.ohana.android` | 8 | #181 | — |
| 479 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 8 | #148 | — |
| 480 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 8 | #219 | — |
| 481 | Randonautica | `com.randonautica.app` | 8 | #296 | — |
| 482 | Skool | `com.skool.skoolcommunities` | 8 | #88 | — |
| 483 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 484 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 485 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 486 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 487 | djay - DJ App & AI Mixer | `com.algoriddim.djay_free` | 7 | #1378 | — |
| 488 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 489 | GoodShort - Short Dramas Hub | `com.newreading.goodreels` | 7 | #1326 | — |
| 490 | InstAddr | `air.kukulive.mailnow` | 7 | #1376 | — |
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
| 501 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 502 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 503 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 7 | #421 | — |
| 504 | Rain Alarm | `de.mdiener.rain.usa` | 7 | #581 | — |
| 505 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 506 | Save, earn, thrive with TOTUM | `com.totum.student` | 7 | #38 | — |
| 507 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 508 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 509 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 510 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 511 | TrainPal - Cheap Train Tickets | `com.pal.train` | 7 | #153 | — |
| 512 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 7 | #79 | — |
| 513 | Whicons - White Icon Pack | `com.whicons.iconpack` | 7 | #196 | — |
| 514 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 515 | Yousician: Learn & Play Guitar | `com.yousician.yousician` | 7 | #1374 | — |
| 516 | Another Page: Read to Unlock | `app.anotherpage` | 6 | #1373 | — |
| 517 | CapCut Pad | `com.lemon.ccpadpro` | 6 | #1381 | — |
| 518 | Catholic Study Bible App | `org.lighthousecatholicmedia.lcmbible` | 6 | #1368 | — |
| 519 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 520 | Frameo: Share to photo frames | `net.frameo.app` | 6 | #1348 | ran |
| 521 | Fuji X Weekly — Film Recipes | `com.fujixweekly.FujiXWeekly` | 6 | #1339 | ran |
| 522 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 523 | Google Flow | `com.google.android.apps.labs.whisk` | 6 | #1384 | — |
| 524 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 525 | Influenster | `com.influenster` | 6 | #267 | — |
| 526 | INSMART Health | `com.lefu.insmart` | 6 | #170 | — |
| 527 | JBL Headphones | `jbl.stc.com` | 6 | #240 | — |
| 528 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 529 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 530 | Lotus Chess – Trainer | `com.lotuschess.app` | 6 | #1364 | — |
| 531 | Mob Control | `com.vincentb.MobControl` | 6 | #1382 | — |
| 532 | mObywatel | `pl.nask.mobywatel` | 6 | #1360 | ran |
| 533 | NFC Tools | `com.wakdev.wdnfc` | 6 | #1383 | — |
| 534 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
| 535 | Pattern Health | `health.pattern.android` | 6 | #150 | — |
| 536 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 6 | #437 | — |
| 537 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 538 | SMS Organizer | `com.microsoft.android.smsorganizer` | 6 | #1371 | — |
| 539 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 540 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 6 | #201 | — |
| 541 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 542 | Tor Browser | `org.torproject.torbrowser` | 6 | #1386 | — |
| 543 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 544 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 545 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 6 | #423 | — |
| 546 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 6 | #6 | — |
| 547 | zeta: AI Chat, Story, Play | `com.scatterlab.messenger` | 6 | #1354 | ran |
| 548 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 6 | #213 | — |
| 549 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 550 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | ran |
| 551 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 552 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 553 | Bump - real life is happening | `co.amo.android.location` | 5 | #1362 | — |
| 554 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 555 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 556 | Hindu Calendar - Drik Panchang | `com.drikp.core` | 5 | #1365 | — |
| 557 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 558 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 559 | Kea: Button Remapper | `com.techiboystudios.kea` | 5 | #1375 | — |
| 560 | mewatch: Watch Video, Movies | `sg.mediacorp.android` | 5 | #1387 | — |
| 561 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 562 | PKP INTERCITY - Kupuj bilety | `pkp.ic.eicmobile` | 5 | #1359 | ran |
| 563 | POLREGIO - bilety kolejowe | `pl.polregio` | 5 | #1358 | ran |
| 564 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 565 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 566 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 567 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 568 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 569 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 570 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 571 | BitLife | `com.candywriter.bitlife` | 4 | #1338 | ran |
<!-- AI_PATCH_RANKING_END -->