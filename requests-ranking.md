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
| 1 | AdGuard VPN — private proxy | `com.adguard.vpn` | 511 | #646 | — |
| 2 | 8 Ball Pool | `com.miniclip.eightballpool` | 327 | #1351 | ran |
| 3 | Balatro | `com.playstack.balatro.android` | 291 | #570 | ran |
| 4 | FL Studio Mobile | `com.imageline.FLM` | 282 | #568 | — |
| 5 | DeepL Translate | `com.deepl.mobiletranslator` | 275 | #387 | — |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 273 | #1352 | ran |
| 7 | Geometry Dash | `com.robtopx.geometryjump` | 254 | #551 | ran |
| 8 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 233 | #274 | — |
| 9 | Signal Private Messenger | `org.thoughtcrime.securesms` | 214 | #379 | — |
| 10 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 206 | #487 | — |
| 11 | Google Translate | `com.google.android.apps.translate` | 206 | #337 | — |
| 12 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 191 | #525 | ran |
| 13 | TP-Link Tapo | `com.tplink.iot` | 188 | #620 | ran |
| 14 | Google Lens | `com.google.ar.lens` | 181 | #248 | — |
| 15 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 181 | #413 | — |
| 16 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 172 | #427 | — |
| 17 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 170 | #560 | — |
| 18 | Snapseed | `com.niksoftware.snapseed` | 168 | #299 | — |
| 19 | Temp Mail - Temporary Email | `com.tempmail` | 164 | #1349 | ran |
| 20 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 163 | #440 | ran |
| 21 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 161 | #490 | — |
| 22 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 155 | #355 | — |
| 23 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 134 | #574 | — |
| 24 | AdGuard Mail & Temp Mail | `com.adguard.email` | 131 | #613 | — |
| 25 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 125 | #402 | — |
| 26 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 124 | #439 | — |
| 27 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 124 | #631 | — |
| 28 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 121 | #241 | — |
| 29 | Notion: AI Workspace | `notion.id` | 116 | #290 | — |
| 30 | Character AI: Chat, Talk, Text | `ai.character.app` | 113 | #507 | — |
| 31 | YouTube Studio | `com.google.android.apps.youtube.creator` | 113 | #391 | — |
| 32 | Dead Cells | `com.playdigious.deadcells.mobile` | 111 | #435 | — |
| 33 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 109 | #397 | — |
| 34 | Google Assistant | `com.google.android.apps.googleassistant` | 107 | #233 | — |
| 35 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 107 | #519 | — |
| 36 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 107 | #189 | ran |
| 37 | Wallpaper Engine | `io.wallpaperengine.weclient` | 104 | #185 | ran |
| 38 | Google Keep - Notes and lists | `com.google.android.keep` | 100 | #272 | — |
| 39 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 99 | #491 | ran |
| 40 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 98 | #479 | ran |
| 41 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 96 | #495 | ran |
| 42 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 94 | #576 | — |
| 43 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 94 | #626 | — |
| 44 | Udemy - Online Courses | `com.udemy.android` | 91 | #168 | — |
| 45 | TuneIn Radio: Music & Sports | `tunein.player` | 89 | #1350 | ran |
| 46 | Ludo King® | `com.ludo.king` | 88 | #377 | — |
| 47 | Brawl Stars | `com.supercell.brawlstars` | 87 | #425 | — |
| 48 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 86 | #587 | — |
| 49 | Wallpapers | `com.google.android.apps.wallpaper` | 86 | #416 | — |
| 50 | Photoroom: AI Photo & Video | `com.photoroom.app` | 85 | #539 | — |
| 51 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 84 | #597 | — |
| 52 | Google Docs | `com.google.android.apps.docs.editors.docs` | 83 | #252 | — |
| 53 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 83 | #577 | — |
| 54 | Zomato: Food Delivery & Dining | `com.application.zomato` | 83 | #628 | — |
| 55 | Aloha Browser - Private VPN | `com.aloha.browser` | 80 | #1353 | ran |
| 56 | Uber: Rides, eats, hotels | `com.ubercab` | 78 | #346 | — |
| 57 | addy.io | `host.stjin.anonaddy` | 77 | #323 | — |
| 58 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 59 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 76 | #314 | — |
| 60 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 74 | #608 | — |
| 61 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 74 | #538 | — |
| 62 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 74 | #545 | — |
| 63 | Getcontact | `app.source.getcontact` | 73 | #634 | — |
| 64 | Google Meet | `com.google.android.apps.tachyon` | 71 | #596 | — |
| 65 | Gallery | `com.google.android.apps.photosgo` | 68 | #235 | — |
| 66 | Kagi | `com.kagi.search` | 68 | #322 | — |
| 67 | Stumble Guys | `com.kitkagames.fallbuddies` | 68 | #367 | — |
| 68 | Xiaomi Home | `com.xiaomi.smarthome` | 68 | #380 | — |
| 69 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 66 | #481 | — |
| 70 | Google Earth | `com.google.earth` | 66 | #245 | — |
| 71 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 65 | #599 | — |
| 72 | Coursera: Grow your career | `org.coursera.android` | 62 | #176 | — |
| 73 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 62 | #593 | — |
| 74 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 62 | #433 | — |
| 75 | BALL x PIT | `com.devolverdigital.ballxpit` | 61 | #522 | — |
| 76 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 61 | #285 | — |
| 77 | Steam Link | `com.valvesoftware.steamlink` | 61 | #284 | — |
| 78 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 60 | #629 | — |
| 79 | KMPlayer - All Video Player | `com.kmplayer` | 59 | #615 | — |
| 80 | Vinted: Shop & sell pre-loved | `fr.vinted` | 58 | #426 | ran |
| 81 | eFootBase: DB & Community | `com.wildpluto.efbase` | 57 | #592 | — |
| 82 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 56 | #210 | — |
| 83 | Mobolist: Phone Prices & Specs | `com.mobolist` | 56 | #586 | — |
| 84 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 56 | #142 | — |
| 85 | Amazon Kindle: Reading App | `com.amazon.kindle` | 55 | #220 | — |
| 86 | Google Tasks | `com.google.android.apps.tasks` | 55 | #243 | — |
| 87 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 55 | #591 | — |
| 88 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 55 | #635 | — |
| 89 | Blitzer.de PRO | `de.blitzer.plus` | 54 | #465 | — |
| 90 | Google Cloud | `com.google.android.apps.cloudconsole` | 54 | #232 | — |
| 91 | Evo Pop | `com.zeptolab.evopop` | 53 | #110 | — |
| 92 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 53 | #567 | — |
| 93 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 52 | #524 | — |
| 94 | Anker soundcore | `com.oceanwing.soundcore` | 52 | #430 | — |
| 95 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 52 | #342 | — |
| 96 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 52 | #506 | — |
| 97 | Felicity Music Player (Trial) | `app.simple.felicity` | 51 | #627 | — |
| 98 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 50 | #149 | — |
| 99 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 50 | #624 | — |
| 100 | Qobuz: Music & Editorial | `com.qobuz.music` | 50 | #419 | — |
| 101 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 49 | #386 | — |
| 102 | Calculator | `com.google.android.calculator` | 49 | #234 | — |
| 103 | Grow Empire: Rome | `com.empire.grow.rome` | 49 | #143 | — |
| 104 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 49 | #513 | — |
| 105 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 48 | #622 | — |
| 106 | Instant Mail - disposable mail | `com.temporary.email.pro` | 48 | #643 | — |
| 107 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 48 | #499 | — |
| 108 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 48 | #555 | — |
| 109 | Clock | `com.google.android.deskclock` | 47 | #362 | — |
| 110 | Google’s Find Hub | `com.google.android.apps.adm` | 47 | #251 | — |
| 111 | Radio Garden | `com.jonathanpuckey.radiogarden` | 45 | #160 | — |
| 112 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 45 | #34 | — |
| 113 | METROV Launcher | `com.tuzkituan.metrov` | 44 | #473 | — |
| 114 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 44 | #155 | — |
| 115 | 魔法使いの夜 | `com.aniplex.mahoyo` | 44 | #293 | — |
| 116 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 43 | #529 | — |
| 117 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 43 | #589 | — |
| 118 | rednote | `com.xingin.xhs` | 43 | #378 | — |
| 119 | HelloTalk - Learn Languages | `com.hellotalk` | 42 | #409 | — |
| 120 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 42 | #406 | — |
| 121 | Readle: Learn Languages Daily | `com.langster.languages` | 42 | #480 | — |
| 122 | Friday Night Funkin' | `me.funkin.fnf` | 41 | #559 | — |
| 123 | Google Classroom | `com.google.android.apps.classroom` | 41 | #249 | — |
| 124 | Indeed Job Search | `com.indeed.android.jobsearch` | 41 | #206 | — |
| 125 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 41 | #384 | — |
| 126 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 40 | #45 | — |
| 127 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 40 | #648 | — |
| 128 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 40 | #250 | — |
| 129 | HoYoLAB | `com.mihoyo.hoyolab` | 40 | #316 | — |
| 130 | Last.fm | `fm.last.android` | 40 | #308 | — |
| 131 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 40 | #353 | — |
| 132 | stats.fm for Spotify | `dev.netlob.spotistats` | 40 | #167 | — |
| 133 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 39 | #404 | — |
| 134 | Electrical Calculations | `it.Ettore.calcolielettrici` | 39 | #288 | — |
| 135 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 39 | #175 | — |
| 136 | Meta AI | `com.facebook.stella` | 38 | #109 | — |
| 137 | Aloha Browser (Beta) | `com.alohamobile.browser` | 37 | #453 | — |
| 138 | Electrical Cost | `it.Ettore.spesaelettrica` | 37 | #47 | — |
| 139 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 37 | #146 | — |
| 140 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 37 | #147 | — |
| 141 | RaiPlay | `it.rainet` | 37 | #459 | — |
| 142 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 143 | StoryGraph | `com.thestorygraph.thestorygraph` | 37 | #159 | — |
| 144 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 36 | #331 | — |
| 145 | CARROT Weather | `com.grailr.carrotweather` | 36 | #1380 | — |
| 146 | RaspController | `it.Ettore.raspcontroller` | 36 | #44 | — |
| 147 | Vice 6 Companion | `com.vice6.companion` | 36 | #298 | — |
| 148 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 35 | #443 | — |
| 149 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 35 | #122 | — |
| 150 | SonarFace | `it.ettoregallina.sonarface` | 35 | #42 | — |
| 151 | ArduController | `it.Ettore.arducontroller` | 34 | #43 | — |
| 152 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 34 | #46 | — |
| 153 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 34 | #289 | — |
| 154 | Slice & Dice | `com.com.tann.dice` | 34 | #503 | — |
| 155 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 33 | #492 | — |
| 156 | Redact: Delete Tweets & Posts | `dev.redact.app` | 33 | #431 | — |
| 157 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 33 | #301 | — |
| 158 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 33 | #510 | — |
| 159 | Zepp | `com.huami.watch.hmwatchmanager` | 33 | #458 | — |
| 160 | LightElf | `com.canwin.lightelf` | 32 | #40 | — |
| 161 | Link to Windows | `com.microsoft.appmanager` | 32 | #125 | — |
| 162 | Microsoft Authenticator | `com.azure.authenticator` | 32 | #133 | — |
| 163 | Moises: The Musician's AI App | `ai.moises` | 32 | #139 | — |
| 164 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 32 | #489 | — |
| 165 | Windy.app - Enhanced forecast | `co.windyapp.android` | 32 | #610 | — |
| 166 | Any.do - To do list & Calendar | `com.anydo` | 31 | #585 | — |
| 167 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 168 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 169 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 31 | #350 | — |
| 170 | Health Connect | `com.google.android.apps.healthdata` | 31 | #246 | — |
| 171 | lares 4.0 | `it.kseniasecurity.lares4` | 31 | #41 | — |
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
| 183 | Microsoft Translator | `com.microsoft.translator` | 29 | #188 | — |
| 184 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 29 | #302 | — |
| 185 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 28 | #464 | — |
| 186 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 28 | #590 | — |
| 187 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 28 | #254 | — |
| 188 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 28 | #579 | — |
| 189 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 28 | #632 | — |
| 190 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 28 | #174 | ran |
| 191 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 28 | #644 | — |
| 192 | Widget Pro | `com.ayman.widget` | 28 | #598 | — |
| 193 | Bingers: TV & Movie Tracker | `app.bingers` | 27 | #636 | — |
| 194 | Expressive Island | `app.expressiveisland` | 27 | #1322 | — |
| 195 | Fable: Track & Discuss Books | `co.fable.fable` | 27 | #203 | — |
| 196 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 27 | #496 | — |
| 197 | Google Chat | `com.google.android.apps.dynamite` | 27 | #239 | — |
| 198 | Google Slides | `com.google.android.apps.docs.editors.slides` | 27 | #244 | — |
| 199 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 200 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 27 | #92 | — |
| 201 | V380 Pro | `com.macrovideo.v380pro` | 27 | #488 | — |
| 202 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 26 | #469 | — |
| 203 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 26 | #511 | — |
| 204 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 26 | #414 | — |
| 205 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 26 | #501 | — |
| 206 | Mango Languages Learning | `com.mango.android` | 26 | #410 | — |
| 207 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 26 | #14 | — |
| 208 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 26 | #229 | — |
| 209 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 25 | #485 | — |
| 210 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 25 | #606 | — |
| 211 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 25 | #300 | — |
| 212 | Forest: Stay Focused | `cc.forestapp` | 25 | #295 | — |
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
| 226 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 23 | #434 | — |
| 227 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 23 | #309 | — |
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
| 269 | Speak: Language Learning | `com.selabs.speak` | 18 | #78 | — |
| 270 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 18 | #518 | — |
| 271 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 17 | #332 | — |
| 272 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 273 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 17 | #258 | — |
| 274 | SHEIN-Shopping Online | `com.zzkko` | 17 | #392 | — |
| 275 | Shopee: Black Friday 2026 | `com.shopee.br` | 17 | #468 | — |
| 276 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 17 | #99 | — |
| 277 | AlfredCamera Home Security app | `com.ivuu` | 16 | #441 | — |
| 278 | Atoms - from Atomic Habits | `app.getatoms.android` | 16 | #198 | — |
| 279 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 16 | #621 | — |
| 280 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 281 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 16 | #461 | — |
| 282 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 16 | #328 | — |
| 283 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 15 | #403 | — |
| 284 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 15 | #358 | — |
| 285 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 15 | #69 | — |
| 286 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 287 | Digital Wellbeing | `com.samsung.android.wellbeing` | 15 | #65 | — |
| 288 | DuoCards - Vocabulary Builder | `com.duocards.app` | 15 | #407 | — |
| 289 | EWA: Learn Languages | `com.ewa.ewaapp` | 15 | #444 | — |
| 290 | Farm Heroes Saga | `com.king.farmheroessaga` | 15 | #417 | — |
| 291 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 15 | #381 | — |
| 292 | Meta Horizon | `com.oculus.twilight` | 15 | #335 | — |
| 293 | Music Speed Changer | `com.smp.musicspeed` | 15 | #542 | — |
| 294 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 15 | #259 | — |
| 295 | Samsung Theme Park | `com.samsung.android.themedesigner` | 15 | #54 | — |
| 296 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 297 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 15 | #311 | — |
| 298 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 15 | #318 | — |
| 299 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 14 | #390 | — |
| 300 | Calculator | `com.miui.calculator` | 14 | #438 | — |
| 301 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 14 | #312 | — |
| 302 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 303 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 304 | German Dictionary for Learners | `de.verbformen.app` | 14 | #463 | — |
| 305 | Home Connect | `com.bshg.homeconnect.android.release` | 14 | #37 | — |
| 306 | JioGames: Play Cloud Games | `com.jio.jiogames` | 14 | #161 | — |
| 307 | Learn Languages with Music | `com.elasthink.lyricstraining` | 14 | #199 | — |
| 308 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 14 | #614 | — |
| 309 | My Stocks Portfolio | `co.peeksoft.stocks` | 14 | #647 | — |
| 310 | Nice Catch | `com.samsung.android.app.goodcatch` | 14 | #56 | — |
| 311 | Oura | `com.ouraring.oura` | 14 | #163 | — |
| 312 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 14 | #432 | — |
| 313 | Samsung Cloud | `com.samsung.android.scloud` | 14 | #64 | — |
| 314 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 14 | #66 | — |
| 315 | Samsung NotiStar | `com.samsung.systemui.notilus` | 14 | #52 | — |
| 316 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 317 | Speak English with Loora AI | `com.loora.app` | 14 | #347 | — |
| 318 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 14 | #583 | — |
| 319 | Taobao | `com.taobao.taobao` | 14 | #411 | — |
| 320 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 14 | #641 | — |
| 321 | Vigloo - Premier Short Dramas | `com.vigloo` | 14 | #652 | ran |
| 322 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 13 | #399 | — |
| 323 | Anonymous Chat / AnonChat | `io.anonchat` | 13 | #336 | — |
| 324 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 325 | Compress Image Size KB MB | `com.iloveimg` | 13 | #321 | — |
| 326 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 13 | #33 | — |
| 327 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 328 | HeeSay: LGBTQ+ Community | `com.blued.international` | 13 | #562 | — |
| 329 | Metronome Beats | `com.andymstone.metronome` | 13 | #448 | — |
| 330 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 13 | #207 | — |
| 331 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 332 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 13 | #230 | — |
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
| 346 | Drawboard PDF | `com.drawboard.pdf` | 12 | #1367 | — |
| 347 | Financial Times: Business News | `com.ft.news` | 12 | #556 | — |
| 348 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 12 | #71 | — |
| 349 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 350 | Kickstarter | `com.kickstarter.kickstarter` | 12 | #266 | — |
| 351 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 12 | #540 | — |
| 352 | McDonald's | `com.mcdonalds.mobileapp` | 12 | #209 | — |
| 353 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 354 | PS Remote Play | `com.playstation.remoteplay` | 12 | #182 | — |
| 355 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 12 | #180 | — |
| 356 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 12 | #333 | — |
| 357 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 12 | #55 | — |
| 358 | Sprechübung | `ai.englishcoach.intensiv` | 12 | #523 | — |
| 359 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 360 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 12 | #474 | — |
| 361 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 12 | #10 | — |
| 362 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 363 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 364 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 365 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 11 | #385 | — |
| 366 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 11 | #571 | — |
| 367 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 368 | Ethaf إتحاف | `com.ASC.Ethaaf` | 11 | #202 | — |
| 369 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 11 | #536 | — |
| 370 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 11 | #306 | — |
| 371 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 372 | K MANGA | `com.kodansha.kmanga` | 11 | #504 | — |
| 373 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 11 | #400 | — |
| 374 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 11 | #94 | ran |
| 375 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 376 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 11 | #601 | — |
| 377 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 11 | #179 | — |
| 378 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 11 | #554 | — |
| 379 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 380 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 381 | Samsung News | `com.samsung.android.app.spage` | 11 | #39 | — |
| 382 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 383 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 11 | #429 | — |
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
| 397 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 10 | #319 | — |
| 398 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 399 | MyJio: For Everything Jio | `com.jio.myjio` | 10 | #325 | — |
| 400 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 10 | #344 | — |
| 401 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 402 | Pentastic | `com.samsung.android.pentastic` | 10 | #67 | — |
| 403 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 10 | #145 | — |
| 404 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 405 | Root: Community Chat & Voice | `com.rootapp.mobile` | 10 | #422 | — |
| 406 | Shuffles by Pinterest | `com.pinterest.shuffles` | 10 | #420 | — |
| 407 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 10 | #580 | — |
| 408 | Tapas – Comics and Novels | `com.tapastic` | 10 | #83 | — |
| 409 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 10 | #578 | — |
| 410 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 10 | #498 | — |
| 411 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 10 | #87 | — |
| 412 | Tomb Raider Reloaded | `com.squareenix.oko` | 10 | #1332 | — |
| 413 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 414 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 415 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 10 | #376 | — |
| 416 | Yoga \| Down Dog | `com.downdogapp` | 10 | #618 | — |
| 417 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 418 | Al Quran Indonesia | `com.andi.alquran.id` | 9 | #477 | — |
| 419 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 420 | Audio Remote | `com.samsung.samsungband` | 9 | #60 | — |
| 421 | Capybara Go! | `com.habby.capybara` | 9 | #548 | — |
| 422 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 423 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 424 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 425 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 9 | #442 | — |
| 426 | Gemini Notebook | `com.google.android.apps.labs.language.tailwind` | 9 | #1356 | ran |
| 427 | Gumtree – Buy & Sell | `com.gumtree.android` | 9 | #216 | — |
| 428 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 9 | #263 | — |
| 429 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 9 | #642 | — |
| 430 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 9 | #91 | — |
| 431 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 432 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 433 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 434 | MusWall: Music Album Wallpaper | `com.automan.albumwallpaper` | 9 | #1328 | — |
| 435 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 9 | #334 | — |
| 436 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 437 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 438 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 9 | #70 | — |
| 439 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 9 | #73 | — |
| 440 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 9 | #63 | — |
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
| 455 | Alta Daily: Digital AI Closet | `com.alta` | 8 | #218 | — |
| 456 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 8 | #484 | — |
| 457 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 458 | Deepstash: Smarter Every Day! | `com.deepstash` | 8 | #1363 | — |
| 459 | Emochi: Chat With Character | `com.flow.mobile` | 8 | #1317 | — |
| 460 | Eventbrite App | `com.eventbrite.attendee` | 8 | #215 | — |
| 461 | Find Me Gluten Free | `com.fmgf.free` | 8 | #454 | — |
| 462 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 463 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 8 | #528 | — |
| 464 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 8 | #1083 | ran |
| 465 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 8 | #375 | — |
| 466 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 467 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 468 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 469 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 8 | #194 | — |
| 470 | Lumosity: Brain Training Games | `com.lumoslabs.lumosity` | 8 | #1369 | — |
| 471 | Mealbird: Macro Meal Planner | `app.mealbird` | 8 | #395 | — |
| 472 | Nest | `com.nest.android` | 8 | #279 | — |
| 473 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 474 | PlayStation Family | `com.playstation.ohana.android` | 8 | #181 | — |
| 475 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 8 | #219 | — |
| 476 | Randonautica | `com.randonautica.app` | 8 | #296 | — |
| 477 | Skool | `com.skool.skoolcommunities` | 8 | #88 | — |
| 478 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 479 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 480 | AccuRadio | `com.slipstream.accuradio` | 7 | #86 | — |
| 481 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 482 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 483 | djay - DJ App & AI Mixer | `com.algoriddim.djay_free` | 7 | #1378 | — |
| 484 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 485 | Gold Digger FRVR | `com.frvr.golddigger` | 7 | #1370 | — |
| 486 | GoodShort - Short Dramas Hub | `com.newreading.goodreels` | 7 | #1326 | — |
| 487 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | ran |
| 488 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 489 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 490 | Krakio: Daily Trivia Dive | `com.krillion.app` | 7 | #424 | — |
| 491 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 492 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 493 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 494 | Masterstrap | `com.masterstrap.app` | 7 | #666 | ran |
| 495 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 7 | #494 | — |
| 496 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 497 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 498 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 7 | #421 | — |
| 499 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 500 | Rain Alarm | `de.mdiener.rain.usa` | 7 | #581 | — |
| 501 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 502 | Save, earn, thrive with TOTUM | `com.totum.student` | 7 | #38 | — |
| 503 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 504 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 505 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 506 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 507 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 7 | #79 | — |
| 508 | Whicons - White Icon Pack | `com.whicons.iconpack` | 7 | #196 | — |
| 509 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 510 | Yousician: Learn & Play Guitar | `com.yousician.yousician` | 7 | #1374 | — |
| 511 | Another Page: Read to Unlock | `app.anotherpage` | 6 | #1373 | — |
| 512 | Catholic Study Bible App | `org.lighthousecatholicmedia.lcmbible` | 6 | #1368 | — |
| 513 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 514 | Frameo: Share to photo frames | `net.frameo.app` | 6 | #1348 | ran |
| 515 | Fuji X Weekly — Film Recipes | `com.fujixweekly.FujiXWeekly` | 6 | #1339 | ran |
| 516 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 517 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 518 | Influenster | `com.influenster` | 6 | #267 | — |
| 519 | INSMART Health | `com.lefu.insmart` | 6 | #170 | — |
| 520 | InstAddr | `air.kukulive.mailnow` | 6 | #1376 | — |
| 521 | JBL Headphones | `jbl.stc.com` | 6 | #240 | — |
| 522 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 523 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 524 | Lotus Chess – Trainer | `com.lotuschess.app` | 6 | #1364 | — |
| 525 | Melolo - Short Dramas & Reels | `com.worldance.drama` | 6 | #1377 | — |
| 526 | Mob Control | `com.vincentb.MobControl` | 6 | #1382 | — |
| 527 | mObywatel | `pl.nask.mobywatel` | 6 | #1360 | ran |
| 528 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
| 529 | Pattern Health | `health.pattern.android` | 6 | #150 | — |
| 530 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 6 | #437 | — |
| 531 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 532 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 533 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 6 | #201 | — |
| 534 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 535 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 536 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 537 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 538 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 6 | #423 | — |
| 539 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 6 | #6 | — |
| 540 | zeta: AI Chat, Story, Play | `com.scatterlab.messenger` | 6 | #1354 | ran |
| 541 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 6 | #213 | — |
| 542 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 543 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | ran |
| 544 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 545 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 546 | Bump - real life is happening | `co.amo.android.location` | 5 | #1362 | — |
| 547 | CapCut Pad | `com.lemon.ccpadpro` | 5 | #1381 | — |
| 548 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 549 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 550 | Friends – Raise AI Companions | `com.slay.pengu` | 5 | #1372 | — |
| 551 | Google Flow | `com.google.android.apps.labs.whisk` | 5 | #1384 | — |
| 552 | Hindu Calendar - Drik Panchang | `com.drikp.core` | 5 | #1365 | — |
| 553 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 554 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 555 | Kea: Button Remapper | `com.techiboystudios.kea` | 5 | #1375 | — |
| 556 | NFC Tools | `com.wakdev.wdnfc` | 5 | #1383 | — |
| 557 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 558 | PKP INTERCITY - Kupuj bilety | `pkp.ic.eicmobile` | 5 | #1359 | ran |
| 559 | POLREGIO - bilety kolejowe | `pl.polregio` | 5 | #1358 | ran |
| 560 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 561 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 562 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 563 | SMS Organizer | `com.microsoft.android.smsorganizer` | 5 | #1371 | — |
| 564 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 565 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 566 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 567 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 568 | BitLife | `com.candywriter.bitlife` | 4 | #1338 | ran |
<!-- AI_PATCH_RANKING_END -->