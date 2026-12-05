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
| 1 | Spotify | `com.spotify.music` | 635 | #566 | — |
| 2 | AdGuard VPN — private proxy | `com.adguard.vpn` | 410 | #646 | — |
| 3 | Obsidian | `md.obsidian` | 276 | #183 | — |
| 4 | 8 Ball Pool | `com.miniclip.eightballpool` | 267 | #482 | — |
| 5 | Balatro | `com.playstack.balatro.android` | 248 | #570 | ran |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 237 | #563 | ran |
| 7 | DeepL Translate | `com.deepl.mobiletranslator` | 231 | #387 | — |
| 8 | FL Studio Mobile | `com.imageline.FLM` | 228 | #568 | — |
| 9 | Geometry Dash | `com.robtopx.geometryjump` | 210 | #551 | ran |
| 10 | Steam | `com.valvesoftware.android.steam.community` | 187 | #283 | — |
| 11 | MediaFire | `com.mediafire.android` | 185 | #389 | — |
| 12 | Glassify: Widgets & Themes | `com.mahmoudzadah.glassifywidgets` | 179 | #600 | ran |
| 13 | Google Drive | `com.google.android.apps.docs` | 175 | #273 | — |
| 14 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 174 | #487 | — |
| 15 | Signal Private Messenger | `org.thoughtcrime.securesms` | 166 | #379 | — |
| 16 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 162 | #525 | ran |
| 17 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 162 | #262 | — |
| 18 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 161 | #274 | — |
| 19 | TP-Link Tapo | `com.tplink.iot` | 161 | #620 | ran |
| 20 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 156 | #413 | — |
| 21 | Google Translate | `com.google.android.apps.translate` | 148 | #337 | — |
| 22 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 145 | #427 | — |
| 23 | Temp Mail - Temporary Email | `com.tempmail` | 143 | #352 | — |
| 24 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 141 | #440 | ran |
| 25 | Truecaller | `com.truecaller` | 140 | #369 | — |
| 26 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 139 | #560 | — |
| 27 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 133 | #490 | — |
| 28 | WhatsApp | `com.whatsapp` | 133 | #500 | — |
| 29 | BitLife - Life Simulator | `com.candywriter.bitlife` | 131 | #512 | — |
| 30 | Google Lens | `com.google.ar.lens` | 130 | #248 | — |
| 31 | Blinkit: Groceries & more | `com.grofers.customerapp` | 127 | #630 | — |
| 32 | Grindr - Gay Dating & Chat | `com.grindrapp.android` | 126 | #588 | — |
| 33 | Snapseed | `com.niksoftware.snapseed` | 122 | #299 | — |
| 34 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 121 | #355 | — |
| 35 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 116 | #631 | — |
| 36 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 113 | #574 | — |
| 37 | AdGuard Mail & Temp Mail | `com.adguard.email` | 108 | #613 | — |
| 38 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 107 | #402 | — |
| 39 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 105 | #439 | — |
| 40 | Files by Google | `com.google.android.apps.nbu.files` | 104 | #360 | — |
| 41 | YouTube Studio | `com.google.android.apps.youtube.creator` | 99 | #391 | — |
| 42 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 97 | #519 | — |
| 43 | Snapchat | `com.snapchat.android` | 97 | #128 | — |
| 44 | Dead Cells | `com.playdigious.deadcells.mobile` | 95 | #435 | — |
| 45 | Notion: AI Workspace | `notion.id` | 94 | #290 | — |
| 46 | Character AI: Chat, Talk, Text | `ai.character.app` | 93 | #507 | — |
| 47 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 92 | #397 | — |
| 48 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 87 | #241 | — |
| 49 | Google Assistant | `com.google.android.apps.googleassistant` | 86 | #233 | — |
| 50 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 86 | #189 | ran |
| 51 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 85 | #626 | — |
| 52 | Readest: EPUB & PDF Reader | `com.bilingify.readest` | 82 | #412 | ran |
| 53 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 82 | #491 | ran |
| 54 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 81 | #479 | ran |
| 55 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 80 | #495 | ran |
| 56 | Wallpaper Engine | `io.wallpaperengine.weclient` | 80 | #185 | ran |
| 57 | TuneIn Radio: Music & Sports | `tunein.player` | 79 | #455 | — |
| 58 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 59 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 77 | #576 | — |
| 60 | Google Keep - Notes and lists | `com.google.android.keep` | 77 | #272 | — |
| 61 | Udemy - Online Courses | `com.udemy.android` | 77 | #168 | — |
| 62 | Zomato: Food Delivery & Dining | `com.application.zomato` | 75 | #628 | — |
| 63 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 64 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 72 | #577 | — |
| 65 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 72 | #597 | — |
| 66 | Aloha Browser - Private VPN | `com.aloha.browser` | 71 | #619 | — |
| 67 | Wallpapers | `com.google.android.apps.wallpaper` | 71 | #416 | — |
| 68 | Brawl Stars | `com.supercell.brawlstars` | 70 | #425 | — |
| 69 | Google Docs | `com.google.android.apps.docs.editors.docs` | 70 | #252 | — |
| 70 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 70 | #587 | — |
| 71 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 67 | #608 | — |
| 72 | Ludo King® | `com.ludo.king` | 67 | #377 | — |
| 73 | Photoroom: AI Photo & Video | `com.photoroom.app` | 66 | #539 | — |
| 74 | Uber: Rides, eats, hotels | `com.ubercab` | 66 | #346 | — |
| 75 | Google Meet | `com.google.android.apps.tachyon` | 63 | #596 | — |
| 76 | Netflix | `com.netflix.mediaclient` | 62 | #396 | — |
| 77 | addy.io | `host.stjin.anonaddy` | 61 | #323 | — |
| 78 | Getcontact | `app.source.getcontact` | 61 | #634 | — |
| 79 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 60 | #314 | — |
| 80 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 59 | #481 | — |
| 81 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 59 | #538 | — |
| 82 | Automatic Tag Editor | `com.fillobotto.mp3tagger` | 58 | #372 | — |
| 83 | Shopee MY: No Shipping Fee | `com.shopee.my` | 58 | #611 | — |
| 84 | TDM: Files Download Manager | `com.tdm.manager` | 58 | #582 | — |
| 85 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 57 | #599 | — |
| 86 | Stumble Guys | `com.kitkagames.fallbuddies` | 57 | #367 | — |
| 87 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 88 | Google Earth | `com.google.earth` | 55 | #245 | — |
| 89 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 54 | #593 | — |
| 90 | Gallery | `com.google.android.apps.photosgo` | 54 | #235 | — |
| 91 | Kagi | `com.kagi.search` | 54 | #322 | — |
| 92 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 54 | #514 | — |
| 93 | Xiaomi Home | `com.xiaomi.smarthome` | 54 | #380 | — |
| 94 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 54 | #629 | — |
| 95 | Mobolist: Phone Prices & Specs | `com.mobolist` | 53 | #586 | — |
| 96 | Coursera: Grow your career | `org.coursera.android` | 52 | #176 | — |
| 97 | Google Home | `com.google.android.apps.chromecast.app` | 51 | #286 | — |
| 98 | BALL x PIT | `com.devolverdigital.ballxpit` | 50 | #522 | — |
| 99 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 50 | #433 | — |
| 100 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 49 | #524 | — |
| 101 | Canva | `com.canva.editor` | 49 | #471 | — |
| 102 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 49 | #591 | — |
| 103 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 49 | #285 | — |
| 104 | Steam Link | `com.valvesoftware.steamlink` | 49 | #284 | — |
| 105 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 48 | #210 | — |
| 106 | Oxford Dictionary & Thesaurus | `com.mobisystems.msdict.embedded.wireless.oxford.dictionaryofenglish` | 48 | #502 | — |
| 107 | Vinted: Shop & sell pre-loved | `fr.vinted` | 48 | #426 | ran |
| 108 | Google Tasks | `com.google.android.apps.tasks` | 47 | #243 | — |
| 109 | KMPlayer - All Video Player | `com.kmplayer` | 47 | #615 | — |
| 110 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 47 | #635 | — |
| 111 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 46 | #506 | — |
| 112 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 113 | Anker soundcore | `com.oceanwing.soundcore` | 45 | #430 | — |
| 114 | Blitzer.de PRO | `de.blitzer.plus` | 44 | #465 | — |
| 115 | Google Cloud | `com.google.android.apps.cloudconsole` | 44 | #232 | — |
| 116 | Qobuz: Music & Editorial | `com.qobuz.music` | 44 | #419 | — |
| 117 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 43 | #386 | — |
| 118 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 43 | #567 | — |
| 119 | Amazon Kindle: Reading App | `com.amazon.kindle` | 42 | #220 | — |
| 120 | Calculator | `com.google.android.calculator` | 42 | #234 | — |
| 121 | Evo Pop | `com.zeptolab.evopop` | 42 | #110 | — |
| 122 | Felicity Music Player (Trial) | `app.simple.felicity` | 41 | #627 | — |
| 123 | Google’s Find Hub | `com.google.android.apps.adm` | 41 | #251 | — |
| 124 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 41 | #513 | — |
| 125 | Instant Mail - disposable mail | `com.temporary.email.pro` | 40 | #643 | — |
| 126 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 40 | #499 | — |
| 127 | rednote | `com.xingin.xhs` | 40 | #378 | — |
| 128 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 39 | #353 | — |
| 129 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 39 | #624 | — |
| 130 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 39 | #155 | — |
| 131 | 魔法使いの夜 | `com.aniplex.mahoyo` | 39 | #293 | — |
| 132 | Clock | `com.google.android.deskclock` | 38 | #362 | — |
| 133 | Crunchyroll | `com.crunchyroll.crunchyroid` | 38 | #253 | — |
| 134 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 38 | #622 | — |
| 135 | Grow Empire: Rome | `com.empire.grow.rome` | 38 | #143 | — |
| 136 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 38 | #342 | — |
| 137 | The Catapult | `com.byv.TheCatapult` | 38 | #141 | — |
| 138 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 37 | #589 | — |
| 139 | HoYoLAB | `com.mihoyo.hoyolab` | 37 | #316 | — |
| 140 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 37 | #555 | — |
| 141 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 37 | #384 | — |
| 142 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 143 | Aurora Store (gitlab version) | `com.aurora.store` | 36 | #68 | — |
| 144 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 36 | #648 | — |
| 145 | Google Classroom | `com.google.android.apps.classroom` | 36 | #249 | — |
| 146 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 36 | #250 | — |
| 147 | Locus Map Outdoor Navigation | `menion.android.locus` | 36 | #446 | — |
| 148 | Brain Out®: Can you pass it? | `com.mind.quiz.brain.out` | 35 | #547 | — |
| 149 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 35 | #45 | — |
| 150 | Electrical Calculations | `it.Ettore.calcolielettrici` | 35 | #288 | — |
| 151 | Friday Night Funkin' | `me.funkin.fnf` | 35 | #559 | — |
| 152 | METROV Launcher | `com.tuzkituan.metrov` | 35 | #473 | — |
| 153 | Poweramp | `com.maxmpz.audioplayer` | 35 | #28 | — |
| 154 | Readle: Learn Languages Daily | `com.langster.languages` | 35 | #480 | — |
| 155 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 34 | #529 | — |
| 156 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 34 | #404 | — |
| 157 | Electrical Cost | `it.Ettore.spesaelettrica` | 34 | #47 | — |
| 158 | Indeed Job Search | `com.indeed.android.jobsearch` | 34 | #206 | — |
| 159 | Last.fm | `fm.last.android` | 34 | #308 | — |
| 160 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 33 | #406 | — |
| 161 | MovieBox TV | `com.community.mbox.tv` | 33 | #22 | — |
| 162 | RaspController | `it.Ettore.raspcontroller` | 33 | #44 | — |
| 163 | SonarFace | `it.ettoregallina.sonarface` | 33 | #42 | — |
| 164 | stats.fm for Spotify | `dev.netlob.spotistats` | 33 | #167 | — |
| 165 | ArduController | `it.Ettore.arducontroller` | 32 | #43 | — |
| 166 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 32 | #443 | — |
| 167 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 32 | #557 | — |
| 168 | HelloTalk - Learn Languages | `com.hellotalk` | 32 | #409 | — |
| 169 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 32 | #46 | — |
| 170 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 32 | #149 | — |
| 171 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 32 | #289 | — |
| 172 | Slice & Dice | `com.com.tann.dice` | 32 | #503 | — |
| 173 | VSCO | `com.vsco.cam` | 32 | #29 | — |
| 174 | Zalo | `com.zing.zalo` | 32 | #116 | — |
| 175 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 176 | zFont 3 - Emoji & Font Changer | `com.htetznaing.zfont2` | 32 | #341 | — |
| 177 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 178 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 179 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 31 | #175 | — |
| 180 | MAPS.ME: Offline maps GPS Nav | `com.mapswithme.maps.pro` | 31 | #349 | — |
| 181 | Meta AI | `com.facebook.stella` | 31 | #109 | — |
| 182 | RaiPlay | `it.rainet` | 31 | #459 | — |
| 183 | Redact: Delete Tweets & Posts | `dev.redact.app` | 31 | #431 | — |
| 184 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 31 | #301 | — |
| 185 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 186 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 30 | #34 | — |
| 187 | Aloha Browser (Beta) | `com.alohamobile.browser` | 29 | #453 | — |
| 188 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 29 | #331 | — |
| 189 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 29 | #492 | — |
| 190 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 29 | #350 | — |
| 191 | lares 4.0 | `it.kseniasecurity.lares4` | 29 | #41 | — |
| 192 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 29 | #370 | — |
| 193 | Any.do - To do list & Calendar | `com.anydo` | 28 | #585 | — |
| 194 | Apple Music | `com.apple.android.music` | 28 | #135 | — |
| 195 | LightElf | `com.canwin.lightelf` | 28 | #40 | — |
| 196 | Simply Piano: Learn Piano Fast | `com.joytunes.simplypiano` | 28 | #173 | — |
| 197 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 28 | #418 | — |
| 198 | Airbrush: Face & Photo Editor | `com.magicv.airbrush` | 27 | #537 | — |
| 199 | ChatGPT | `com.openai.chatgpt` | 27 | #428 | — |
| 200 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 201 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 27 | #489 | — |
| 202 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 27 | #146 | — |
| 203 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 204 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 27 | #122 | — |
| 205 | Shopee Indonesia | `com.shopee.id` | 27 | #505 | — |
| 206 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 27 | #644 | — |
| 207 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 27 | #510 | — |
| 208 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 27 | #238 | — |
| 209 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 26 | #520 | — |
| 210 | Forum, a Facebook app | `com.facebook.ember` | 26 | #317 | — |
| 211 | Google Chat | `com.google.android.apps.dynamite` | 26 | #239 | — |
| 212 | Health Connect | `com.google.android.apps.healthdata` | 26 | #246 | — |
| 213 | MemeOS Enhancer: for HyperOS | `en.hyperosdownloader` | 26 | #604 | — |
| 214 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 26 | #147 | — |
| 215 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 26 | #302 | — |
| 216 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 26 | #632 | — |
| 217 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 26 | #221 | — |
| 218 | StoryGraph | `com.thestorygraph.thestorygraph` | 26 | #159 | — |
| 219 | Vice 6 Companion | `com.vice6.companion` | 26 | #298 | — |
| 220 | Bingers: TV & Movie Tracker | `app.bingers` | 25 | #636 | — |
| 221 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 25 | #464 | — |
| 222 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 25 | #496 | — |
| 223 | Loklok：HD Movie&TV | `com.risa.umbra` | 25 | #486 | — |
| 224 | Nintendo Switch App | `com.nintendo.znca` | 25 | #184 | — |
| 225 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 25 | #254 | — |
| 226 | Radio Garden | `com.jonathanpuckey.radiogarden` | 25 | #160 | — |
| 227 | Vidio: Sports, Movies, Series | `com.vidio.android` | 25 | #527 | — |
| 228 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 24 | #469 | — |
| 229 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 24 | #606 | — |
| 230 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 231 | Google Go | `com.google.android.apps.searchlite` | 24 | #236 | — |
| 232 | Google Slides | `com.google.android.apps.docs.editors.slides` | 24 | #244 | — |
| 233 | OldRoll - Vintage Film Camera | `com.accordion.analogcam` | 24 | #602 | — |
| 234 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 24 | #515 | — |
| 235 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 24 | #174 | ran |
| 236 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 24 | #516 | — |
| 237 | V380 Pro | `com.macrovideo.v380pro` | 24 | #488 | — |
| 238 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 24 | #229 | — |
| 239 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 23 | #401 | — |
| 240 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 23 | #501 | — |
| 241 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 242 | JioHotstar | `in.startv.hotstar` | 23 | #291 | — |
| 243 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 23 | #590 | — |
| 244 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 23 | #307 | — |
| 245 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 23 | #92 | — |
| 246 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 22 | #511 | — |
| 247 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 248 | Samsung Members | `com.samsung.android.voc` | 22 | #228 | — |
| 249 | Starbucks | `com.starbucks.mobilecard` | 22 | #616 | — |
| 250 | Fable: Track & Discuss Books | `co.fable.fable` | 21 | #203 | — |
| 251 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 21 | #383 | — |
| 252 | Mango Languages Learning | `com.mango.android` | 21 | #410 | — |
| 253 | Plato: Fun Multiplayer Games | `com.plato.android` | 21 | #530 | — |
| 254 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 21 | #225 | — |
| 255 | Shopee: Mua Sắm Online | `com.shopee.vn` | 21 | #303 | — |
| 256 | Zero Cleaner: clear cache | `com.redsoft.zerocleaner` | 21 | #452 | — |
| 257 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 20 | #485 | — |
| 258 | eFHUB™ 27 | `com.nova.peshub22` | 20 | #543 | — |
| 259 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 20 | #470 | — |
| 260 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 20 | #414 | — |
| 261 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 20 | #260 | — |
| 262 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 20 | #309 | — |
| 263 | Microsoft Translator | `com.microsoft.translator` | 20 | #188 | — |
| 264 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 20 | #526 | — |
| 265 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 20 | #345 | — |
| 266 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 267 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 268 | Widget Pro | `com.ayman.widget` | 20 | #598 | — |
| 269 | Google Family Link | `com.google.android.apps.kids.familylink` | 19 | #247 | — |
| 270 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 19 | #509 | — |
| 271 | Link to Windows | `com.microsoft.appmanager` | 19 | #125 | — |
| 272 | Microsoft Authenticator | `com.azure.authenticator` | 19 | #133 | — |
| 273 | mymind | `com.mymind.access` | 19 | #304 | — |
| 274 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 275 | UNiDAYS: Student Coupons | `com.myunidays` | 19 | #637 | — |
| 276 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 19 | #451 | — |
| 277 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 278 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 18 | #330 | — |
| 279 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 18 | #434 | — |
| 280 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 18 | #546 | — |
| 281 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 18 | #224 | — |
| 282 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 18 | #237 | — |
| 283 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 284 | Netto plus | `com.valuephone.vpnetto` | 18 | #373 | — |
| 285 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 286 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 287 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 18 | #398 | — |
| 288 | Preply: Language lessons | `com.preply` | 18 | #212 | — |
| 289 | Carrion | `com.devolverdigital.carrion` | 17 | #497 | — |
| 290 | Chord ai - learn any song | `com.chordai` | 17 | #456 | — |
| 291 | Cookie Clicker | `org.dashnet.cookieclicker` | 17 | #572 | — |
| 292 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 17 | #450 | — |
| 293 | Forest: Stay Focused | `cc.forestapp` | 17 | #295 | — |
| 294 | HiNative - Language Learning | `com.lang8.hinative` | 17 | #204 | — |
| 295 | Homescapes | `com.playrix.homescapes` | 17 | #343 | — |
| 296 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 297 | italki: learn any language | `com.italki.app` | 17 | #270 | — |
| 298 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 17 | #447 | — |
| 299 | Moises: The Musician's AI App | `ai.moises` | 17 | #139 | — |
| 300 | Remote Gamepad | `com.remotegamepad` | 17 | #594 | — |
| 301 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 17 | #32 | — |
| 302 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 17 | #14 | — |
| 303 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 304 | Falou - Fast language learning | `com.moymer.falou` | 16 | #80 | — |
| 305 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 16 | #332 | — |
| 306 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 16 | #57 | — |
| 307 | SHEIN-Shopping Online | `com.zzkko` | 16 | #392 | — |
| 308 | Stimuler AI: English Fluency | `com.stimuler` | 16 | #478 | — |
| 309 | Whering:Digital Closet Stylist | `com.whering.app` | 16 | #483 | — |
| 310 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 16 | #99 | — |
| 311 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 312 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 313 | Kik — Messaging & Chat App | `kik.android` | 15 | #457 | — |
| 314 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 15 | #258 | — |
| 315 | Shopee: Black Friday 2026 | `com.shopee.br` | 15 | #468 | — |
| 316 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 15 | #328 | — |
| 317 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 318 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 15 | #518 | — |
| 319 | Too Good To Go: End Food Waste | `com.app.tgtg` | 15 | #158 | — |
| 320 | AlfredCamera Home Security app | `com.ivuu` | 14 | #441 | — |
| 321 | Atoms - from Atomic Habits | `app.getatoms.android` | 14 | #198 | — |
| 322 | DuoCards - Vocabulary Builder | `com.duocards.app` | 14 | #407 | — |
| 323 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 324 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 325 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 326 | Google Messages | `com.google.android.apps.messaging` | 14 | #108 | — |
| 327 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 14 | #381 | — |
| 328 | Hik-Connect - for End User | `com.connect.enduser` | 14 | #36 | — |
| 329 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 14 | #461 | — |
| 330 | Meta Horizon | `com.oculus.twilight` | 14 | #335 | — |
| 331 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 332 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 14 | #311 | — |
| 333 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 14 | #318 | — |
| 334 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 335 | Calculator | `com.miui.calculator` | 13 | #438 | — |
| 336 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 337 | German Dictionary for Learners | `de.verbformen.app` | 13 | #463 | — |
| 338 | Grok | `ai.x.grok` | 13 | #338 | — |
| 339 | Home Connect | `com.bshg.homeconnect.android.release` | 13 | #37 | — |
| 340 | JioGames: Play Cloud Games | `com.jio.jiogames` | 13 | #161 | — |
| 341 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 13 | #614 | — |
| 342 | Music Speed Changer | `com.smp.musicspeed` | 13 | #542 | — |
| 343 | My Stocks Portfolio | `co.peeksoft.stocks` | 13 | #647 | — |
| 344 | Oura | `com.ouraring.oura` | 13 | #163 | — |
| 345 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 13 | #432 | — |
| 346 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 347 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 13 | #259 | — |
| 348 | Samsung Theme Park | `com.samsung.android.themedesigner` | 13 | #54 | — |
| 349 | SoundCloud | `com.soundcloud.android` | 13 | #111 | — |
| 350 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 13 | #583 | — |
| 351 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 352 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 353 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 12 | #403 | — |
| 354 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 12 | #69 | — |
| 355 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 12 | #399 | — |
| 356 | Anonymous Chat / AnonChat | `io.anonchat` | 12 | #336 | — |
| 357 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 358 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 359 | Compress Image Size KB MB | `com.iloveimg` | 12 | #321 | — |
| 360 | Digital Wellbeing | `com.samsung.android.wellbeing` | 12 | #65 | — |
| 361 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 12 | #33 | — |
| 362 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 12 | #312 | — |
| 363 | Financial Times: Business News | `com.ft.news` | 12 | #556 | — |
| 364 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 365 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 366 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 367 | Samsung Cloud | `com.samsung.android.scloud` | 12 | #64 | — |
| 368 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 12 | #48 | — |
| 369 | Samsung Sound | `com.sec.android.av.samsungsound` | 12 | #223 | — |
| 370 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 371 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 372 | WEBTOON | `com.naver.linewebtoon` | 12 | #324 | — |
| 373 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 374 | YouTube for Android TV | `com.google.android.youtube.tv` | 12 | #130 | — |
| 375 | AMap Global | `com.autonavi.minimap` | 11 | #310 | — |
| 376 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 377 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 378 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 11 | #605 | — |
| 379 | Bubble Screen Translate | `com.niven.translator` | 11 | #393 | — |
| 380 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 381 | EWA: Learn Languages | `com.ewa.ewaapp` | 11 | #444 | — |
| 382 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 383 | HeeSay: LGBTQ+ Community | `com.blued.international` | 11 | #562 | — |
| 384 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 385 | Learn Languages with Music | `com.elasthink.lyricstraining` | 11 | #199 | — |
| 386 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 11 | #540 | — |
| 387 | Nice Catch | `com.samsung.android.app.goodcatch` | 11 | #56 | — |
| 388 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 389 | Pitch Trainer - Ear Training | `com.eartraining.pitchtrainer` | 11 | #462 | — |
| 390 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 11 | #230 | — |
| 391 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 392 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 393 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 11 | #66 | — |
| 394 | Samsung Music | `com.sec.android.app.music` | 11 | #242 | — |
| 395 | Samsung NotiStar | `com.samsung.systemui.notilus` | 11 | #52 | — |
| 396 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 397 | Speak English with Loora AI | `com.loora.app` | 11 | #347 | — |
| 398 | Speak: Language Learning | `com.selabs.speak` | 11 | #78 | — |
| 399 | Sprechübung | `ai.englishcoach.intensiv` | 11 | #523 | — |
| 400 | Vigloo - Premier Short Dramas | `com.vigloo` | 11 | #652 | — |
| 401 | Air Explorer | `com.mobile.airexplorer` | 10 | #992 | ran |
| 402 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 10 | #532 | — |
| 403 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 10 | #53 | — |
| 404 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 10 | #571 | — |
| 405 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 406 | Display Assistant | `com.samsung.android.displayassistant` | 10 | #51 | — |
| 407 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 408 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 409 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 410 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 411 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 10 | #633 | — |
| 412 | Glovo: Food & Grocery Delivery | `com.glovo` | 10 | #340 | — |
| 413 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 414 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 415 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 10 | #400 | — |
| 416 | Metronome Beats | `com.andymstone.metronome` | 10 | #448 | — |
| 417 | Minecraft | `com.mojang.minecraftpe` | 10 | #102 | — |
| 418 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 419 | Proton VPN | `ch.protonvpn.android` | 10 | #117 | — |
| 420 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 10 | #180 | — |
| 421 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 10 | #333 | — |
| 422 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 10 | #554 | — |
| 423 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 424 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 10 | #55 | — |
| 425 | Samsung Routines + | `com.samsung.android.app.routineplus` | 10 | #50 | — |
| 426 | Shadow Fight 2 | `com.nekki.shadowfight` | 10 | #97 | — |
| 427 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 10 | #474 | — |
| 428 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 429 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 10 | #553 | — |
| 430 | Waze | `com.waze` | 10 | #114 | — |
| 431 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 432 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 433 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 9 | #358 | — |
| 434 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 9 | #390 | — |
| 435 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 436 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 437 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 9 | #385 | — |
| 438 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 9 | #84 | — |
| 439 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 440 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 441 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 442 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 9 | #623 | — |
| 443 | F-Droid | `org.fdroid.fdroid` | 9 | #35 | — |
| 444 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 445 | HBO Max | `com.wbd.hbomax` | 9 | #126 | — |
| 446 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 9 | #71 | — |
| 447 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 448 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 449 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 450 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | ran |
| 451 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 452 | PaperKnife Plus - PDF Editor | `paperknife.plus` | 9 | #75 | — |
| 453 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 454 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 9 | #601 | — |
| 455 | PS Remote Play | `com.playstation.remoteplay` | 9 | #182 | — |
| 456 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 9 | #179 | — |
| 457 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 458 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 459 | Root: Community Chat & Voice | `com.rootapp.mobile` | 9 | #422 | — |
| 460 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 461 | Samsung News | `com.samsung.android.app.spage` | 9 | #39 | — |
| 462 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 463 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 464 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 9 | #580 | — |
| 465 | Tapas – Comics and Novels | `com.tapastic` | 9 | #83 | — |
| 466 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 467 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 9 | #498 | — |
| 468 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 9 | #667 | ran |
| 469 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 9 | #429 | — |
| 470 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 471 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 472 | VNeID | `com.vnid` | 9 | #294 | — |
| 473 | Al Quran Indonesia | `com.andi.alquran.id` | 8 | #477 | — |
| 474 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 475 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 8 | #371 | — |
| 476 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 477 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 478 | Depop - Buy & Sell Clothes | `com.depop` | 8 | #565 | — |
| 479 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 8 | #442 | — |
| 480 | Dunk Shot | `com.ketchapp.dunkshot` | 8 | #625 | — |
| 481 | Ethaf إتحاف | `com.ASC.Ethaaf` | 8 | #202 | — |
| 482 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 483 | Govee Home | `com.govee.home` | 8 | #277 | — |
| 484 | Gumtree – Buy & Sell | `com.gumtree.android` | 8 | #216 | — |
| 485 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 486 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 487 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 488 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 8 | #91 | — |
| 489 | Mapy.com | `cz.seznam.mapy` | 8 | #287 | — |
| 490 | MovieBox | `com.community.oneroom` | 8 | #564 | — |
| 491 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 8 | #334 | — |
| 492 | MyJio: For Everything Jio | `com.jio.myjio` | 8 | #325 | — |
| 493 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 8 | #344 | — |
| 494 | Nest | `com.nest.android` | 8 | #279 | — |
| 495 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 496 | Pentastic | `com.samsung.android.pentastic` | 8 | #67 | — |
| 497 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 498 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 8 | #73 | — |
| 499 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 8 | #63 | — |
| 500 | Samsung Tips | `com.samsung.android.app.tips` | 8 | #59 | — |
| 501 | Shuffles by Pinterest | `com.pinterest.shuffles` | 8 | #420 | — |
| 502 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 503 | Suno | `com.suno.android` | 8 | #123 | — |
| 504 | TeraBox | `com.dubox.drive` | 8 | #98 | — |
| 505 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 8 | #87 | — |
| 506 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 507 | Veicolo | `it.talimac.veicolo` | 8 | #1314 | ran |
| 508 | Voidpet Garden: Mental Health | `com.voidpet` | 8 | #90 | — |
| 509 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 8 | #376 | — |
| 510 | Yoga \| Down Dog | `com.downdogapp` | 8 | #618 | — |
| 511 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 512 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 7 | #278 | — |
| 513 | BandLab | `com.bandlab.bandlab` | 7 | #76 | — |
| 514 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 515 | Bluetooth Keyboard & Mouse | `io.appground.blek` | 7 | #134 | — |
| 516 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 517 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 518 | Disney+ | `com.disney.disneyplus` | 7 | #120 | — |
| 519 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 520 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 521 | Find Me Gluten Free | `com.fmgf.free` | 7 | #454 | — |
| 522 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 7 | #528 | — |
| 523 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 524 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 7 | #255 | — |
| 525 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 7 | #263 | — |
| 526 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | — |
| 527 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 7 | #642 | — |
| 528 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 529 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 530 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 531 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 7 | #194 | — |
| 532 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 533 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 534 | Masterstrap | `com.masterstrap.app` | 7 | #666 | — |
| 535 | Mealbird: Macro Meal Planner | `app.mealbird` | 7 | #395 | — |
| 536 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 537 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 538 | PlayStation Family | `com.playstation.ohana.android` | 7 | #181 | — |
| 539 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 540 | PrinterShare | `com.dynamixsoftware.printershare` | 7 | #136 | — |
| 541 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 7 | #219 | — |
| 542 | Randonautica | `com.randonautica.app` | 7 | #296 | — |
| 543 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 544 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 545 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 546 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 547 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 548 | Telegram | `org.telegram.messenger` | 7 | #113 | — |
| 549 | TIDAL | `com.aspiro.tidal` | 7 | #9 | — |
| 550 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 7 | #103 | — |
| 551 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 7 | #10 | — |
| 552 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 553 | YouTube TV | `com.google.android.apps.youtube.unplugged` | 7 | #129 | — |
| 554 | ZEE5 (Android TV) | `com.graymatrix.did` | 7 | #95 | — |
| 555 | AccuRadio | `com.slipstream.accuradio` | 6 | #86 | — |
| 556 | Alta Daily: Digital AI Closet | `com.alta` | 6 | #218 | — |
| 557 | Deezer | `deezer.android.app` | 6 | #8 | — |
| 558 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 559 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 6 | #1083 | ran |
| 560 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 561 | Google Chrome | `com.android.chrome` | 6 | #256 | — |
| 562 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 563 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 564 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 565 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 566 | McDonald's | `com.mcdonalds.mobileapp` | 6 | #209 | — |
| 567 | NetMirror | `app.netmirror.netmirrornew` | 6 | #359 | — |
| 568 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 569 | Prime Video | `com.amazon.avod.thirdpartyclient` | 6 | #101 | — |
| 570 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 571 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 572 | Save, earn, thrive with TOTUM | `com.totum.student` | 6 | #38 | — |
| 573 | Skool | `com.skool.skoolcommunities` | 6 | #88 | — |
| 574 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 575 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 576 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 577 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 578 | UNO | `com.matteljv.uno` | 6 | #995 | ran |
| 579 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 580 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 6 | #79 | — |
| 581 | Whicons - White Icon Pack | `com.whicons.iconpack` | 6 | #196 | — |
| 582 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 583 | atvTools | `dev.vodik7.atvtools` | 5 | #1149 | ran |
| 584 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | — |
| 585 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 586 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 587 | Bumble | `com.bumble.app` | 5 | #25 | — |
| 588 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 589 | DramaBox | `com.storymatrix.drama` | 5 | #21 | — |
| 590 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 591 | Emochi: Chat With Character | `com.flow.mobile` | 5 | #1317 | — |
| 592 | Expressive Island | `app.expressiveisland` | 5 | #1322 | — |
| 593 | Gmail | `com.google.android.gm` | 5 | #5 | — |
| 594 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 595 | Influenster | `com.influenster` | 5 | #267 | — |
| 596 | INSMART Health | `com.lefu.insmart` | 5 | #170 | — |
| 597 | iPusnas | `mam.reader.ipusnas` | 5 | #595 | — |
| 598 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 599 | JBL Headphones | `jbl.stc.com` | 5 | #240 | — |
| 600 | MX Player Pro | `com.mxtech.videoplayer.pro` | 5 | #19 | — |
| 601 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 5 | #494 | — |
| 602 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 603 | Ninja Arashi 3 | `com.bpg.ninjaarashi3` | 5 | #18 | — |
| 604 | Northern train tickets & times | `org.northernrail.android` | 5 | #271 | — |
| 605 | Opera Browser | `com.opera.browser` | 5 | #1266 | ran |
| 606 | Pattern Health | `health.pattern.android` | 5 | #150 | — |
| 607 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 5 | #437 | — |
| 608 | Pinterest | `com.pinterest` | 5 | #758 | — |
| 609 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 610 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 611 | Score! Hero | `com.firsttouchgames.story` | 5 | #665 | — |
| 612 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 613 | SonyLIV (Android TV) | `com.sonyliv` | 5 | #118 | — |
| 614 | Speech Recognition & Synthesis | `com.google.android.tts` | 5 | #121 | — |
| 615 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 5 | #201 | — |
| 616 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 617 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 618 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 5 | #423 | — |
| 619 | VK Video | `com.vk.vkvideo` | 5 | #3 | — |
| 620 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 5 | #6 | — |
| 621 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 622 | Wink | `com.meitu.wink` | 5 | #31 | — |
| 623 | Yandex Music | `ru.yandex.music` | 5 | #16 | — |
| 624 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 625 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 626 | 1DM+ | `idm.internet.download.manager.plus` | 4 | #7 | — |
| 627 | AdGuard | `com.adguard.android` | 4 | #23 | — |
| 628 | APKMirror Installer | `com.apkmirror.helper.prod` | 4 | #140 | — |
| 629 | DramaWave | `com.dramawave.app` | 4 | #115 | — |
| 630 | Facebook Lite | `com.facebook.lite` | 4 | #4 | — |
| 631 | Google | `com.google.android.googlequicksearchbox` | 4 | #364 | — |
| 632 | Life360 | `com.life360.android.safetymapd` | 4 | #106 | — |
| 633 | LINE | `jp.naver.line.android` | 4 | #20 | — |
| 634 | MEGA | `mega.privacy.android.app` | 4 | #26 | — |
| 635 | Samsung Keyboard | `com.samsung.android.honeyboard` | 4 | #1221 | — |
| 636 | Screen Translate | `com.spaceship.screen.textcopy` | 4 | #297 | — |
| 637 | ScreenZen | `com.screenzen` | 4 | #127 | — |
| 638 | Stick War: Legacy | `com.maxgames.stickwarlegacy` | 4 | #1313 | ran |
| 639 | Tinder | `com.tinder` | 4 | #269 | — |
| 640 | TradingView | `com.tradingview.tradingviewapp` | 4 | #854 | — |
| 641 | All Video Downloader & Ace Player | `videoplayer.videodownloader.downloader` | 3 | #1315 | ran |
| 642 | Android Auto | `com.google.android.projection.gearhead` | 3 | #15 | — |
| 643 | Anghami | `com.anghami` | 3 | #131 | — |
| 644 | Angry Birds 2 | `com.rovio.baba` | 3 | #991 | — |
| 645 | Apple TV | `com.apple.atve.androidtv.appletv` | 3 | #1267 | — |
| 646 | CamScanner | `com.intsig.camscanner` | 3 | #100 | — |
| 647 | Chess.com | `com.chess` | 3 | #1316 | — |
| 648 | Coddy | `tech.coddy.coddyapp` | 3 | #104 | — |
| 649 | Cronometer | `com.cronometer.android.gold` | 3 | #30 | — |
| 650 | Flipkart | `com.flipkart.android` | 3 | #363 | — |
| 651 | Hinge | `co.hinge.app` | 3 | #1319 | — |
| 652 | My Talking Tom 2 | `com.outfit7.mytalkingtom2` | 3 | #1002 | ran |
| 653 | Netflix (Android TV) | `com.netflix.ninja` | 3 | #96 | — |
| 654 | Niagara Launcher | `bitpit.launcher` | 3 | #901 | — |
| 655 | Pdb | `pdb.app` | 3 | #11 | — |
| 656 | Plague Inc. | `com.miniclip.plagueinc` | 3 | #807 | — |
| 657 | Proton Pass | `proton.android.pass` | 3 | #1318 | — |
| 658 | ReadEra | `org.readera` | 3 | #119 | — |
| 659 | Samsung Notes | `com.samsung.android.app.notes` | 3 | #107 | — |
| 660 | Sensu | `com.piyush.pie` | 3 | #759 | — |
| 661 | Spotify (TV) | `com.spotify.tv.android` | 3 | #112 | — |
| 662 | Stremio Android TV | `com.stremio.one` | 3 | #105 | — |
| 663 | Video Player All Format | `video.player.videoplayer` | 3 | #1174 | — |
| 664 | Yanosik | `pl.neptis.yanosik.mobi.android` | 3 | #1320 | — |
| 665 | YouTube VR | `com.google.android.apps.youtube.vr.oculus` | 3 | #27 | — |
| 666 | Zedge Wallpapers & Ringtones | `net.zedge.android` | 3 | #663 | — |
<!-- AI_PATCH_RANKING_END -->