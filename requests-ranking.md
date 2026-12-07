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
| 1 | AdGuard VPN — private proxy | `com.adguard.vpn` | 455 | #646 | — |
| 2 | 8 Ball Pool | `com.miniclip.eightballpool` | 284 | #1351 | ran |
| 3 | Balatro | `com.playstack.balatro.android` | 264 | #570 | ran |
| 4 | FL Studio Mobile | `com.imageline.FLM` | 256 | #568 | — |
| 5 | DeepL Translate | `com.deepl.mobiletranslator` | 253 | #387 | — |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 245 | #1352 | ran |
| 7 | Geometry Dash | `com.robtopx.geometryjump` | 231 | #551 | ran |
| 8 | Steam | `com.valvesoftware.android.steam.community` | 213 | #283 | — |
| 9 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 194 | #274 | — |
| 10 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 193 | #487 | — |
| 11 | Google Drive | `com.google.android.apps.docs` | 193 | #273 | — |
| 12 | Signal Private Messenger | `org.thoughtcrime.securesms` | 192 | #379 | — |
| 13 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 183 | #262 | — |
| 14 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 176 | #525 | ran |
| 15 | TP-Link Tapo | `com.tplink.iot` | 176 | #620 | ran |
| 16 | Google Translate | `com.google.android.apps.translate` | 171 | #337 | — |
| 17 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 166 | #413 | — |
| 18 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 159 | #427 | — |
| 19 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 156 | #560 | — |
| 20 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 152 | #440 | ran |
| 21 | Google Lens | `com.google.ar.lens` | 147 | #248 | — |
| 22 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 145 | #490 | — |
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
| 40 | Readest: EPUB & PDF Reader | `com.bilingify.readest` | 96 | #412 | ran |
| 41 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 96 | #189 | ran |
| 42 | Google Assistant | `com.google.android.apps.googleassistant` | 93 | #233 | — |
| 43 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 90 | #491 | ran |
| 44 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 89 | #626 | — |
| 45 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 89 | #495 | ran |
| 46 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 89 | #479 | ran |
| 47 | Wallpaper Engine | `io.wallpaperengine.weclient` | 88 | #185 | ran |
| 48 | Google Keep - Notes and lists | `com.google.android.keep` | 86 | #272 | — |
| 49 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 83 | #576 | — |
| 50 | Udemy - Online Courses | `com.udemy.android` | 83 | #168 | — |
| 51 | TuneIn Radio: Music & Sports | `tunein.player` | 80 | #1350 | ran |
| 52 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 79 | #587 | — |
| 53 | Wallpapers | `com.google.android.apps.wallpaper` | 78 | #416 | — |
| 54 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 55 | Brawl Stars | `com.supercell.brawlstars` | 77 | #425 | — |
| 56 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 77 | #597 | — |
| 57 | Zomato: Food Delivery & Dining | `com.application.zomato` | 77 | #628 | — |
| 58 | Google Docs | `com.google.android.apps.docs.editors.docs` | 76 | #252 | — |
| 59 | Ludo King® | `com.ludo.king` | 76 | #377 | — |
| 60 | Photoroom: AI Photo & Video | `com.photoroom.app` | 76 | #539 | — |
| 61 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 75 | #577 | — |
| 62 | Aloha Browser - Private VPN | `com.aloha.browser` | 73 | #1353 | ran |
| 63 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 64 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 71 | #608 | — |
| 65 | Uber: Rides, eats, hotels | `com.ubercab` | 70 | #346 | — |
| 66 | addy.io | `host.stjin.anonaddy` | 68 | #323 | — |
| 67 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 67 | #538 | — |
| 68 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 67 | #314 | — |
| 69 | Getcontact | `app.source.getcontact` | 66 | #634 | — |
| 70 | Google Meet | `com.google.android.apps.tachyon` | 66 | #596 | — |
| 71 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 65 | #481 | — |
| 72 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 63 | #599 | — |
| 73 | Kagi | `com.kagi.search` | 62 | #322 | — |
| 74 | Stumble Guys | `com.kitkagames.fallbuddies` | 62 | #367 | — |
| 75 | Shopee MY: No Shipping Fee | `com.shopee.my` | 61 | #611 | — |
| 76 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 60 | #593 | — |
| 77 | Gallery | `com.google.android.apps.photosgo` | 60 | #235 | — |
| 78 | Xiaomi Home | `com.xiaomi.smarthome` | 60 | #380 | — |
| 79 | Google Earth | `com.google.earth` | 59 | #245 | — |
| 80 | BALL x PIT | `com.devolverdigital.ballxpit` | 57 | #522 | — |
| 81 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 57 | #629 | — |
| 82 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 56 | #433 | — |
| 83 | Coursera: Grow your career | `org.coursera.android` | 55 | #176 | — |
| 84 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 85 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 55 | #514 | — |
| 86 | Mobolist: Phone Prices & Specs | `com.mobolist` | 54 | #586 | — |
| 87 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 54 | #285 | — |
| 88 | Steam Link | `com.valvesoftware.steamlink` | 54 | #284 | — |
| 89 | Google Tasks | `com.google.android.apps.tasks` | 52 | #243 | — |
| 90 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 51 | #210 | — |
| 91 | KMPlayer - All Video Player | `com.kmplayer` | 51 | #615 | — |
| 92 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 50 | #524 | — |
| 93 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 50 | #506 | — |
| 94 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 50 | #591 | — |
| 95 | Vinted: Shop & sell pre-loved | `fr.vinted` | 50 | #426 | ran |
| 96 | Google Cloud | `com.google.android.apps.cloudconsole` | 49 | #232 | — |
| 97 | Anker soundcore | `com.oceanwing.soundcore` | 48 | #430 | — |
| 98 | Blitzer.de PRO | `de.blitzer.plus` | 48 | #465 | — |
| 99 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 48 | #513 | — |
| 100 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 48 | #635 | — |
| 101 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 47 | #499 | — |
| 102 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 47 | #567 | — |
| 103 | Amazon Kindle: Reading App | `com.amazon.kindle` | 46 | #220 | — |
| 104 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 105 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 45 | #386 | — |
| 106 | Felicity Music Player (Trial) | `app.simple.felicity` | 45 | #627 | — |
| 107 | Google’s Find Hub | `com.google.android.apps.adm` | 45 | #251 | — |
| 108 | Instant Mail - disposable mail | `com.temporary.email.pro` | 45 | #643 | — |
| 109 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 45 | #342 | — |
| 110 | Qobuz: Music & Editorial | `com.qobuz.music` | 45 | #419 | — |
| 111 | Aurora Store (gitlab version) | `com.aurora.store` | 44 | #68 | — |
| 112 | Calculator | `com.google.android.calculator` | 43 | #234 | — |
| 113 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 43 | #555 | — |
| 114 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 43 | #624 | — |
| 115 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 42 | #622 | — |
| 116 | Readle: Learn Languages Daily | `com.langster.languages` | 42 | #480 | — |
| 117 | rednote | `com.xingin.xhs` | 42 | #378 | — |
| 118 | Evo Pop | `com.zeptolab.evopop` | 41 | #110 | — |
| 119 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 41 | #149 | — |
| 120 | 魔法使いの夜 | `com.aniplex.mahoyo` | 41 | #293 | — |
| 121 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 40 | #589 | — |
| 122 | Clock | `com.google.android.deskclock` | 40 | #362 | — |
| 123 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 40 | #353 | — |
| 124 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 40 | #155 | — |
| 125 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 39 | #45 | — |
| 126 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 39 | #250 | — |
| 127 | Last.fm | `fm.last.android` | 39 | #308 | — |
| 128 | METROV Launcher | `com.tuzkituan.metrov` | 39 | #473 | — |
| 129 | Google Classroom | `com.google.android.apps.classroom` | 38 | #249 | — |
| 130 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 38 | #384 | — |
| 131 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 37 | #529 | — |
| 132 | Electrical Calculations | `it.Ettore.calcolielettrici` | 37 | #288 | — |
| 133 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 37 | #648 | — |
| 134 | Friday Night Funkin' | `me.funkin.fnf` | 37 | #559 | — |
| 135 | Grow Empire: Rome | `com.empire.grow.rome` | 37 | #143 | — |
| 136 | HoYoLAB | `com.mihoyo.hoyolab` | 37 | #316 | — |
| 137 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 37 | #406 | — |
| 138 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 139 | The Catapult | `com.byv.TheCatapult` | 37 | #141 | — |
| 140 | Electrical Cost | `it.Ettore.spesaelettrica` | 36 | #47 | — |
| 141 | Indeed Job Search | `com.indeed.android.jobsearch` | 36 | #206 | — |
| 142 | stats.fm for Spotify | `dev.netlob.spotistats` | 36 | #167 | — |
| 143 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 35 | #443 | — |
| 144 | Brain Out®: Can you pass it? | `com.mind.quiz.brain.out` | 35 | #547 | — |
| 145 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 35 | #404 | — |
| 146 | HelloTalk - Learn Languages | `com.hellotalk` | 35 | #409 | — |
| 147 | Meta AI | `com.facebook.stella` | 35 | #109 | — |
| 148 | RaiPlay | `it.rainet` | 35 | #459 | — |
| 149 | RaspController | `it.Ettore.raspcontroller` | 35 | #44 | — |
| 150 | SonarFace | `it.ettoregallina.sonarface` | 35 | #42 | — |
| 151 | StoryGraph | `com.thestorygraph.thestorygraph` | 35 | #159 | — |
| 152 | zFont 3 - Emoji & Font Changer | `com.htetznaing.zfont2` | 35 | #341 | — |
| 153 | ArduController | `it.Ettore.arducontroller` | 34 | #43 | — |
| 154 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 34 | #46 | — |
| 155 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 34 | #289 | — |
| 156 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 34 | #34 | — |
| 157 | Aloha Browser (Beta) | `com.alohamobile.browser` | 33 | #453 | — |
| 158 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 33 | #492 | — |
| 159 | Slice & Dice | `com.com.tann.dice` | 33 | #503 | — |
| 160 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 33 | #510 | — |
| 161 | Airbrush: Face & Photo Editor | `com.magicv.airbrush` | 32 | #537 | — |
| 162 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 32 | #557 | — |
| 163 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 32 | #175 | — |
| 164 | Radio Garden | `com.jonathanpuckey.radiogarden` | 32 | #160 | — |
| 165 | Redact: Delete Tweets & Posts | `dev.redact.app` | 32 | #431 | — |
| 166 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 32 | #301 | — |
| 167 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 168 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 169 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 31 | #331 | — |
| 170 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 171 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 31 | #350 | — |
| 172 | lares 4.0 | `it.kseniasecurity.lares4` | 31 | #41 | — |
| 173 | MAPS.ME: Offline maps GPS Nav | `com.mapswithme.maps.pro` | 31 | #349 | — |
| 174 | Simply Piano: Learn Piano Fast | `com.joytunes.simplypiano` | 31 | #173 | — |
| 175 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 176 | Any.do - To do list & Calendar | `com.anydo` | 30 | #585 | — |
| 177 | LightElf | `com.canwin.lightelf` | 30 | #40 | — |
| 178 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 30 | #146 | — |
| 179 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 30 | #147 | — |
| 180 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 30 | #418 | — |
| 181 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 30 | #370 | — |
| 182 | Vice 6 Companion | `com.vice6.companion` | 30 | #298 | — |
| 183 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 29 | #122 | — |
| 184 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 28 | #302 | — |
| 185 | Shopee Indonesia | `com.shopee.id` | 28 | #505 | — |
| 186 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 28 | #516 | — |
| 187 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 28 | #238 | — |
| 188 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 27 | #520 | — |
| 189 | Fable: Track & Discuss Books | `co.fable.fable` | 27 | #203 | — |
| 190 | Forum, a Facebook app | `com.facebook.ember` | 27 | #317 | — |
| 191 | Health Connect | `com.google.android.apps.healthdata` | 27 | #246 | — |
| 192 | Loklok：HD Movie&TV | `com.risa.umbra` | 27 | #486 | — |
| 193 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 194 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 27 | #489 | — |
| 195 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 196 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 27 | #632 | — |
| 197 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 27 | #221 | — |
| 198 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 27 | #644 | — |
| 199 | Bingers: TV & Movie Tracker | `app.bingers` | 26 | #636 | — |
| 200 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 26 | #496 | — |
| 201 | Google Chat | `com.google.android.apps.dynamite` | 26 | #239 | — |
| 202 | Google Go | `com.google.android.apps.searchlite` | 26 | #236 | — |
| 203 | Link to Windows | `com.microsoft.appmanager` | 26 | #125 | — |
| 204 | Microsoft Authenticator | `com.azure.authenticator` | 26 | #133 | — |
| 205 | Nintendo Switch App | `com.nintendo.znca` | 26 | #184 | — |
| 206 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 26 | #254 | — |
| 207 | OldRoll - Vintage Film Camera | `com.accordion.analogcam` | 26 | #602 | — |
| 208 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 26 | #92 | — |
| 209 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 25 | #469 | — |
| 210 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 25 | #464 | — |
| 211 | Google Slides | `com.google.android.apps.docs.editors.slides` | 25 | #244 | — |
| 212 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 25 | #174 | ran |
| 213 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 24 | #606 | — |
| 214 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 215 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 24 | #501 | — |
| 216 | Mango Languages Learning | `com.mango.android` | 24 | #410 | — |
| 217 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 24 | #590 | — |
| 218 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 24 | #515 | — |
| 219 | V380 Pro | `com.macrovideo.v380pro` | 24 | #488 | — |
| 220 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 24 | #229 | — |
| 221 | Widget Pro | `com.ayman.widget` | 24 | #598 | — |
| 222 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 23 | #485 | — |
| 223 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 23 | #511 | — |
| 224 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 23 | #401 | — |
| 225 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 226 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 23 | #509 | — |
| 227 | Microsoft Translator | `com.microsoft.translator` | 23 | #188 | — |
| 228 | Moises: The Musician's AI App | `ai.moises` | 23 | #139 | — |
| 229 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 23 | #307 | — |
| 230 | Starbucks | `com.starbucks.mobilecard` | 23 | #616 | — |
| 231 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 22 | #470 | — |
| 232 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 22 | #414 | — |
| 233 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 234 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 22 | #383 | — |
| 235 | Plato: Fun Multiplayer Games | `com.plato.android` | 22 | #530 | — |
| 236 | Samsung Members | `com.samsung.android.voc` | 22 | #228 | — |
| 237 | Shopee: Mua Sắm Online | `com.shopee.vn` | 22 | #303 | — |
| 238 | eFHUB™ 27 | `com.nova.peshub22` | 21 | #543 | — |
| 239 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 21 | #260 | — |
| 240 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 21 | #526 | — |
| 241 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 21 | #225 | — |
| 242 | Zero Cleaner: clear cache | `com.redsoft.zerocleaner` | 21 | #452 | — |
| 243 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 20 | #434 | — |
| 244 | Forest: Stay Focused | `cc.forestapp` | 20 | #295 | — |
| 245 | Google Family Link | `com.google.android.apps.kids.familylink` | 20 | #247 | — |
| 246 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 20 | #237 | — |
| 247 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 20 | #447 | — |
| 248 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 20 | #309 | — |
| 249 | mymind | `com.mymind.access` | 20 | #304 | — |
| 250 | Preply: Language lessons | `com.preply` | 20 | #212 | — |
| 251 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 20 | #345 | — |
| 252 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 253 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 254 | UNiDAYS: Student Coupons | `com.myunidays` | 20 | #637 | — |
| 255 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 20 | #451 | — |
| 256 | Chord ai - learn any song | `com.chordai` | 19 | #456 | — |
| 257 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 19 | #224 | — |
| 258 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 259 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 19 | #57 | — |
| 260 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 19 | #32 | — |
| 261 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 19 | #14 | — |
| 262 | Whering:Digital Closet Stylist | `com.whering.app` | 19 | #483 | — |
| 263 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 264 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 18 | #330 | — |
| 265 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 18 | #450 | — |
| 266 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 18 | #546 | — |
| 267 | Expressive Island | `app.expressiveisland` | 18 | #1322 | — |
| 268 | Falou - Fast language learning | `com.moymer.falou` | 18 | #80 | — |
| 269 | Homescapes | `com.playrix.homescapes` | 18 | #343 | — |
| 270 | italki: learn any language | `com.italki.app` | 18 | #270 | — |
| 271 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 272 | Netto plus | `com.valuephone.vpnetto` | 18 | #373 | — |
| 273 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 274 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 275 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 18 | #398 | — |
| 276 | Remote Gamepad | `com.remotegamepad` | 18 | #594 | — |
| 277 | Carrion | `com.devolverdigital.carrion` | 17 | #497 | — |
| 278 | Cookie Clicker | `org.dashnet.cookieclicker` | 17 | #572 | — |
| 279 | Hik-Connect - for End User | `com.connect.enduser` | 17 | #36 | — |
| 280 | HiNative - Language Learning | `com.lang8.hinative` | 17 | #204 | — |
| 281 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 282 | SHEIN-Shopping Online | `com.zzkko` | 17 | #392 | — |
| 283 | Too Good To Go: End Food Waste | `com.app.tgtg` | 17 | #158 | — |
| 284 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 285 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 16 | #332 | — |
| 286 | Kik — Messaging & Chat App | `kik.android` | 16 | #457 | — |
| 287 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 16 | #258 | — |
| 288 | Shopee: Black Friday 2026 | `com.shopee.br` | 16 | #468 | — |
| 289 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 16 | #328 | — |
| 290 | Stimuler AI: English Fluency | `com.stimuler` | 16 | #478 | — |
| 291 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 16 | #99 | — |
| 292 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 293 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 294 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 15 | #381 | — |
| 295 | Music Speed Changer | `com.smp.musicspeed` | 15 | #542 | — |
| 296 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 297 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 15 | #518 | — |
| 298 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 14 | #69 | — |
| 299 | AlfredCamera Home Security app | `com.ivuu` | 14 | #441 | — |
| 300 | Atoms - from Atomic Habits | `app.getatoms.android` | 14 | #198 | — |
| 301 | Calculator | `com.miui.calculator` | 14 | #438 | — |
| 302 | Digital Wellbeing | `com.samsung.android.wellbeing` | 14 | #65 | — |
| 303 | DuoCards - Vocabulary Builder | `com.duocards.app` | 14 | #407 | — |
| 304 | EWA: Learn Languages | `com.ewa.ewaapp` | 14 | #444 | — |
| 305 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 306 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 307 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 308 | German Dictionary for Learners | `de.verbformen.app` | 14 | #463 | — |
| 309 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 14 | #461 | — |
| 310 | Meta Horizon | `com.oculus.twilight` | 14 | #335 | — |
| 311 | My Stocks Portfolio | `co.peeksoft.stocks` | 14 | #647 | — |
| 312 | Oura | `com.ouraring.oura` | 14 | #163 | — |
| 313 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 14 | #259 | — |
| 314 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 315 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 14 | #311 | — |
| 316 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 14 | #318 | — |
| 317 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 13 | #403 | — |
| 318 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 13 | #399 | — |
| 319 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 320 | Compress Image Size KB MB | `com.iloveimg` | 13 | #321 | — |
| 321 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 322 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 13 | #312 | — |
| 323 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 13 | #633 | — |
| 324 | Home Connect | `com.bshg.homeconnect.android.release` | 13 | #37 | — |
| 325 | JioGames: Play Cloud Games | `com.jio.jiogames` | 13 | #161 | — |
| 326 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 13 | #614 | — |
| 327 | Nice Catch | `com.samsung.android.app.goodcatch` | 13 | #56 | — |
| 328 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 13 | #432 | — |
| 329 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 330 | Samsung Cloud | `com.samsung.android.scloud` | 13 | #64 | — |
| 331 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 13 | #66 | — |
| 332 | Samsung Sound | `com.sec.android.av.samsungsound` | 13 | #223 | — |
| 333 | Samsung Theme Park | `com.samsung.android.themedesigner` | 13 | #54 | — |
| 334 | Speak: Language Learning | `com.selabs.speak` | 13 | #78 | — |
| 335 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 13 | #583 | — |
| 336 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 337 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 338 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 12 | #358 | — |
| 339 | AMap Global | `com.autonavi.minimap` | 12 | #310 | — |
| 340 | Anonymous Chat / AnonChat | `io.anonchat` | 12 | #336 | — |
| 341 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 12 | #605 | — |
| 342 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 343 | Bubble Screen Translate | `com.niven.translator` | 12 | #393 | — |
| 344 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 12 | #84 | — |
| 345 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 346 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 12 | #33 | — |
| 347 | Financial Times: Business News | `com.ft.news` | 12 | #556 | — |
| 348 | HeeSay: LGBTQ+ Community | `com.blued.international` | 12 | #562 | — |
| 349 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 350 | Learn Languages with Music | `com.elasthink.lyricstraining` | 12 | #199 | — |
| 351 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 12 | #540 | — |
| 352 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 353 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 354 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 12 | #48 | — |
| 355 | Samsung NotiStar | `com.samsung.systemui.notilus` | 12 | #52 | — |
| 356 | Speak English with Loora AI | `com.loora.app` | 12 | #347 | — |
| 357 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 358 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 359 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 12 | #667 | ran |
| 360 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 361 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 11 | #390 | — |
| 362 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 363 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 364 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 11 | #532 | — |
| 365 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 11 | #385 | — |
| 366 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 11 | #53 | — |
| 367 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 368 | Display Assistant | `com.samsung.android.displayassistant` | 11 | #51 | — |
| 369 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 370 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 371 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 11 | #400 | — |
| 372 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 373 | Pitch Trainer - Ear Training | `com.eartraining.pitchtrainer` | 11 | #462 | — |
| 374 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 11 | #601 | — |
| 375 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 11 | #230 | — |
| 376 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 377 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 11 | #55 | — |
| 378 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 379 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 380 | Sprechübung | `ai.englishcoach.intensiv` | 11 | #523 | — |
| 381 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 11 | #474 | — |
| 382 | Vigloo - Premier Short Dramas | `com.vigloo` | 11 | #652 | ran |
| 383 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 11 | #553 | — |
| 384 | VNeID | `com.vnid` | 11 | #294 | — |
| 385 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 10 | #571 | — |
| 386 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 387 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 10 | #623 | — |
| 388 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 389 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 390 | Ethaf إتحاف | `com.ASC.Ethaaf` | 10 | #202 | — |
| 391 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 392 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 393 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 394 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 395 | Metronome Beats | `com.andymstone.metronome` | 10 | #448 | — |
| 396 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 397 | Pentastic | `com.samsung.android.pentastic` | 10 | #67 | — |
| 398 | PS Remote Play | `com.playstation.remoteplay` | 10 | #182 | — |
| 399 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 10 | #180 | — |
| 400 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 10 | #333 | — |
| 401 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 10 | #554 | — |
| 402 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 403 | Samsung News | `com.samsung.android.app.spage` | 10 | #39 | — |
| 404 | Samsung Routines + | `com.samsung.android.app.routineplus` | 10 | #50 | — |
| 405 | Tapas – Comics and Novels | `com.tapastic` | 10 | #83 | — |
| 406 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 10 | #498 | — |
| 407 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 408 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 409 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 410 | Al Quran Indonesia | `com.andi.alquran.id` | 9 | #477 | — |
| 411 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 412 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 413 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 9 | #371 | — |
| 414 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 415 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 416 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 417 | Depop - Buy & Sell Clothes | `com.depop` | 9 | #565 | — |
| 418 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 9 | #442 | — |
| 419 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 9 | #255 | — |
| 420 | Govee Home | `com.govee.home` | 9 | #277 | — |
| 421 | Gumtree – Buy & Sell | `com.gumtree.android` | 9 | #216 | — |
| 422 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 423 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 9 | #71 | — |
| 424 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 9 | #91 | — |
| 425 | McDonald's | `com.mcdonalds.mobileapp` | 9 | #209 | — |
| 426 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 427 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 428 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 429 | MyJio: For Everything Jio | `com.jio.myjio` | 9 | #325 | — |
| 430 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | ran |
| 431 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 432 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 433 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 9 | #179 | — |
| 434 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 9 | #63 | — |
| 435 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 436 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 437 | Root: Community Chat & Voice | `com.rootapp.mobile` | 9 | #422 | — |
| 438 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 439 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 440 | Samsung Tips | `com.samsung.android.app.tips` | 9 | #59 | — |
| 441 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 442 | Shuffles by Pinterest | `com.pinterest.shuffles` | 9 | #420 | — |
| 443 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 9 | #580 | — |
| 444 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 445 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 9 | #87 | — |
| 446 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 9 | #429 | — |
| 447 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 448 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 449 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 9 | #10 | — |
| 450 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 9 | #376 | — |
| 451 | Yoga \| Down Dog | `com.downdogapp` | 9 | #618 | — |
| 452 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 8 | #278 | — |
| 453 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 454 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 455 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 456 | Dunk Shot | `com.ketchapp.dunkshot` | 8 | #625 | — |
| 457 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 458 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 459 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 460 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 461 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 8 | #263 | — |
| 462 | MusWall: Music Album Wallpaper | `com.automan.albumwallpaper` | 8 | #1328 | — |
| 463 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 8 | #334 | — |
| 464 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 8 | #344 | — |
| 465 | Nest | `com.nest.android` | 8 | #279 | — |
| 466 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 467 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 468 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 8 | #73 | — |
| 469 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 8 | #219 | — |
| 470 | Randonautica | `com.randonautica.app` | 8 | #296 | — |
| 471 | Speech Recognition & Synthesis | `com.google.android.tts` | 8 | #121 | — |
| 472 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 473 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 474 | Veicolo | `it.talimac.veicolo` | 8 | #1314 | ran |
| 475 | Voidpet Garden: Mental Health | `com.voidpet` | 8 | #90 | — |
| 476 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 477 | AccuRadio | `com.slipstream.accuradio` | 7 | #86 | — |
| 478 | Alta Daily: Digital AI Closet | `com.alta` | 7 | #218 | — |
| 479 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 480 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 481 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 482 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 483 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 484 | Find Me Gluten Free | `com.fmgf.free` | 7 | #454 | — |
| 485 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 7 | #528 | — |
| 486 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 7 | #1083 | ran |
| 487 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 488 | Gemini Notebook | `com.google.android.apps.labs.language.tailwind` | 7 | #1356 | ran |
| 489 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | ran |
| 490 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 7 | #642 | — |
| 491 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 492 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 493 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 494 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 7 | #194 | — |
| 495 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 496 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 497 | Masterstrap | `com.masterstrap.app` | 7 | #666 | ran |
| 498 | Mealbird: Macro Meal Planner | `app.mealbird` | 7 | #395 | — |
| 499 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 500 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 501 | PlayStation Family | `com.playstation.ohana.android` | 7 | #181 | — |
| 502 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 503 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 504 | Save, earn, thrive with TOTUM | `com.totum.student` | 7 | #38 | — |
| 505 | Score! Hero | `com.firsttouchgames.story` | 7 | #665 | ran |
| 506 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 507 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 508 | Skool | `com.skool.skoolcommunities` | 7 | #88 | — |
| 509 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 510 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 511 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 7 | #103 | — |
| 512 | Whicons - White Icon Pack | `com.whicons.iconpack` | 7 | #196 | — |
| 513 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 514 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 515 | Emochi: Chat With Character | `com.flow.mobile` | 6 | #1317 | — |
| 516 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 517 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 518 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 519 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 520 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 521 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 6 | #494 | — |
| 522 | Ninja Arashi 3 | `com.bpg.ninjaarashi3` | 6 | #18 | — |
| 523 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
| 524 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 6 | #437 | — |
| 525 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 526 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 527 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 528 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 529 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 530 | Tomb Raider Reloaded | `com.squareenix.oko` | 6 | #1332 | — |
| 531 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 532 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 533 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 534 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 6 | #79 | — |
| 535 | zeta: AI Chat, Story, Play | `com.scatterlab.messenger` | 6 | #1354 | ran |
| 536 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 537 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | ran |
| 538 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 539 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 540 | Bump - real life is happening | `co.amo.android.location` | 5 | #1362 | — |
| 541 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 542 | Deepstash: Smarter Every Day! | `com.deepstash` | 5 | #1363 | — |
| 543 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 544 | Elevate - Brain Training Games | `com.wonder` | 5 | #1342 | — |
| 545 | Frameo: Share to photo frames | `net.frameo.app` | 5 | #1348 | — |
| 546 | Fuji X Weekly — Film Recipes | `com.fujixweekly.FujiXWeekly` | 5 | #1339 | ran |
| 547 | GoodShort - Short Dramas Hub | `com.newreading.goodreels` | 5 | #1326 | — |
| 548 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 549 | Influenster | `com.influenster` | 5 | #267 | — |
| 550 | INSMART Health | `com.lefu.insmart` | 5 | #170 | — |
| 551 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 552 | JBL Headphones | `jbl.stc.com` | 5 | #240 | — |
| 553 | mObywatel | `pl.nask.mobywatel` | 5 | #1360 | ran |
| 554 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 555 | Pattern Health | `health.pattern.android` | 5 | #150 | — |
| 556 | PKP INTERCITY - Kupuj bilety | `pkp.ic.eicmobile` | 5 | #1359 | ran |
| 557 | POLREGIO - bilety kolejowe | `pl.polregio` | 5 | #1358 | ran |
| 558 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 559 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 560 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 561 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 5 | #201 | — |
| 562 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 563 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 564 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 5 | #423 | — |
| 565 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 5 | #6 | — |
| 566 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 567 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 568 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 569 | BitLife | `com.candywriter.bitlife` | 4 | #1338 | ran |
| 570 | Sensu | `com.piyush.pie` | 3 | #759 | ran |
| 571 | VKontakte | `com.vkontakte.android` | 3 | #1327 | — |
<!-- AI_PATCH_RANKING_END -->