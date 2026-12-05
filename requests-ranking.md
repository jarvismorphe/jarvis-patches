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
| 1 | Spotify | `com.spotify.music` | 639 | #566 | — |
| 2 | AdGuard VPN — private proxy | `com.adguard.vpn` | 412 | #646 | — |
| 3 | Obsidian | `md.obsidian` | 277 | #183 | — |
| 4 | 8 Ball Pool | `com.miniclip.eightballpool` | 269 | #482 | — |
| 5 | Balatro | `com.playstack.balatro.android` | 248 | #570 | ran |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 239 | #563 | ran |
| 7 | DeepL Translate | `com.deepl.mobiletranslator` | 233 | #387 | — |
| 8 | FL Studio Mobile | `com.imageline.FLM` | 230 | #568 | — |
| 9 | Geometry Dash | `com.robtopx.geometryjump` | 211 | #551 | ran |
| 10 | Steam | `com.valvesoftware.android.steam.community` | 190 | #283 | — |
| 11 | MediaFire | `com.mediafire.android` | 186 | #389 | — |
| 12 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 177 | #487 | — |
| 13 | Google Drive | `com.google.android.apps.docs` | 175 | #273 | — |
| 14 | Signal Private Messenger | `org.thoughtcrime.securesms` | 170 | #379 | — |
| 15 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 164 | #274 | — |
| 16 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 163 | #525 | ran |
| 17 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 163 | #262 | — |
| 18 | TP-Link Tapo | `com.tplink.iot` | 162 | #620 | ran |
| 19 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 157 | #413 | — |
| 20 | Google Translate | `com.google.android.apps.translate` | 149 | #337 | — |
| 21 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 145 | #427 | — |
| 22 | Temp Mail - Temporary Email | `com.tempmail` | 143 | #352 | — |
| 23 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 142 | #440 | ran |
| 24 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 140 | #560 | — |
| 25 | Truecaller | `com.truecaller` | 140 | #369 | — |
| 26 | WhatsApp | `com.whatsapp` | 134 | #500 | — |
| 27 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 133 | #490 | — |
| 28 | BitLife - Life Simulator | `com.candywriter.bitlife` | 132 | #512 | — |
| 29 | Google Lens | `com.google.ar.lens` | 130 | #248 | — |
| 30 | Blinkit: Groceries & more | `com.grofers.customerapp` | 127 | #630 | — |
| 31 | Grindr - Gay Dating & Chat | `com.grindrapp.android` | 126 | #588 | — |
| 32 | Snapseed | `com.niksoftware.snapseed` | 125 | #299 | — |
| 33 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 123 | #355 | — |
| 34 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 116 | #631 | — |
| 35 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 113 | #574 | — |
| 36 | AdGuard Mail & Temp Mail | `com.adguard.email` | 109 | #613 | — |
| 37 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 107 | #402 | — |
| 38 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 105 | #439 | — |
| 39 | Files by Google | `com.google.android.apps.nbu.files` | 105 | #360 | — |
| 40 | YouTube Studio | `com.google.android.apps.youtube.creator` | 99 | #391 | — |
| 41 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 98 | #519 | — |
| 42 | Snapchat | `com.snapchat.android` | 97 | #128 | — |
| 43 | Dead Cells | `com.playdigious.deadcells.mobile` | 95 | #435 | — |
| 44 | Notion: AI Workspace | `notion.id` | 94 | #290 | — |
| 45 | Character AI: Chat, Talk, Text | `ai.character.app` | 93 | #507 | — |
| 46 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 92 | #397 | — |
| 47 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 88 | #241 | — |
| 48 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 87 | #189 | ran |
| 49 | Google Assistant | `com.google.android.apps.googleassistant` | 86 | #233 | — |
| 50 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 86 | #626 | — |
| 51 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 83 | #491 | ran |
| 52 | Readest: EPUB & PDF Reader | `com.bilingify.readest` | 82 | #412 | ran |
| 53 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 81 | #495 | ran |
| 54 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 81 | #479 | ran |
| 55 | Wallpaper Engine | `io.wallpaperengine.weclient` | 80 | #185 | ran |
| 56 | TuneIn Radio: Music & Sports | `tunein.player` | 79 | #455 | — |
| 57 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 58 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 77 | #576 | — |
| 59 | Google Keep - Notes and lists | `com.google.android.keep` | 77 | #272 | — |
| 60 | Udemy - Online Courses | `com.udemy.android` | 77 | #168 | — |
| 61 | Zomato: Food Delivery & Dining | `com.application.zomato` | 75 | #628 | — |
| 62 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 73 | #577 | — |
| 63 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 64 | Wallpapers | `com.google.android.apps.wallpaper` | 72 | #416 | — |
| 65 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 72 | #597 | — |
| 66 | Aloha Browser - Private VPN | `com.aloha.browser` | 71 | #619 | — |
| 67 | Brawl Stars | `com.supercell.brawlstars` | 71 | #425 | — |
| 68 | Google Docs | `com.google.android.apps.docs.editors.docs` | 70 | #252 | — |
| 69 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 70 | #587 | — |
| 70 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 67 | #608 | — |
| 71 | Ludo King® | `com.ludo.king` | 67 | #377 | — |
| 72 | Photoroom: AI Photo & Video | `com.photoroom.app` | 66 | #539 | — |
| 73 | Uber: Rides, eats, hotels | `com.ubercab` | 66 | #346 | — |
| 74 | Google Meet | `com.google.android.apps.tachyon` | 63 | #596 | — |
| 75 | Netflix | `com.netflix.mediaclient` | 63 | #396 | — |
| 76 | addy.io | `host.stjin.anonaddy` | 62 | #323 | — |
| 77 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 62 | #314 | — |
| 78 | Getcontact | `app.source.getcontact` | 61 | #634 | — |
| 79 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 61 | #538 | — |
| 80 | Automatic Tag Editor | `com.fillobotto.mp3tagger` | 59 | #372 | — |
| 81 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 59 | #481 | — |
| 82 | Shopee MY: No Shipping Fee | `com.shopee.my` | 58 | #611 | — |
| 83 | TDM: Files Download Manager | `com.tdm.manager` | 58 | #582 | — |
| 84 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 57 | #599 | — |
| 85 | Stumble Guys | `com.kitkagames.fallbuddies` | 57 | #367 | — |
| 86 | Kagi | `com.kagi.search` | 56 | #322 | — |
| 87 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 88 | Google Earth | `com.google.earth` | 55 | #245 | — |
| 89 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 54 | #593 | — |
| 90 | Gallery | `com.google.android.apps.photosgo` | 54 | #235 | — |
| 91 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 54 | #514 | — |
| 92 | Xiaomi Home | `com.xiaomi.smarthome` | 54 | #380 | — |
| 93 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 54 | #629 | — |
| 94 | Mobolist: Phone Prices & Specs | `com.mobolist` | 53 | #586 | — |
| 95 | Coursera: Grow your career | `org.coursera.android` | 52 | #176 | — |
| 96 | Google Home | `com.google.android.apps.chromecast.app` | 52 | #286 | — |
| 97 | BALL x PIT | `com.devolverdigital.ballxpit` | 50 | #522 | — |
| 98 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 50 | #433 | — |
| 99 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 50 | #285 | — |
| 100 | Steam Link | `com.valvesoftware.steamlink` | 50 | #284 | — |
| 101 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 49 | #524 | — |
| 102 | Canva | `com.canva.editor` | 49 | #471 | — |
| 103 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 49 | #591 | — |
| 104 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 48 | #210 | — |
| 105 | KMPlayer - All Video Player | `com.kmplayer` | 48 | #615 | — |
| 106 | Oxford Dictionary & Thesaurus | `com.mobisystems.msdict.embedded.wireless.oxford.dictionaryofenglish` | 48 | #502 | — |
| 107 | Vinted: Shop & sell pre-loved | `fr.vinted` | 48 | #426 | ran |
| 108 | Google Tasks | `com.google.android.apps.tasks` | 47 | #243 | — |
| 109 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 47 | #635 | — |
| 110 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 46 | #506 | — |
| 111 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 112 | Anker soundcore | `com.oceanwing.soundcore` | 45 | #430 | — |
| 113 | Blitzer.de PRO | `de.blitzer.plus` | 45 | #465 | — |
| 114 | Google Cloud | `com.google.android.apps.cloudconsole` | 44 | #232 | — |
| 115 | Qobuz: Music & Editorial | `com.qobuz.music` | 44 | #419 | — |
| 116 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 43 | #386 | — |
| 117 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 43 | #567 | — |
| 118 | Amazon Kindle: Reading App | `com.amazon.kindle` | 42 | #220 | — |
| 119 | Calculator | `com.google.android.calculator` | 42 | #234 | — |
| 120 | Felicity Music Player (Trial) | `app.simple.felicity` | 42 | #627 | — |
| 121 | Evo Pop | `com.zeptolab.evopop` | 41 | #110 | — |
| 122 | Google’s Find Hub | `com.google.android.apps.adm` | 41 | #251 | — |
| 123 | Instant Mail - disposable mail | `com.temporary.email.pro` | 41 | #643 | — |
| 124 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 41 | #513 | — |
| 125 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 40 | #499 | — |
| 126 | rednote | `com.xingin.xhs` | 40 | #378 | — |
| 127 | Crunchyroll | `com.crunchyroll.crunchyroid` | 39 | #253 | — |
| 128 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 39 | #622 | — |
| 129 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 39 | #353 | — |
| 130 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 39 | #624 | — |
| 131 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 39 | #155 | — |
| 132 | 魔法使いの夜 | `com.aniplex.mahoyo` | 39 | #293 | — |
| 133 | Clock | `com.google.android.deskclock` | 38 | #362 | — |
| 134 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 38 | #342 | — |
| 135 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 38 | #555 | — |
| 136 | Aurora Store (gitlab version) | `com.aurora.store` | 37 | #68 | — |
| 137 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 37 | #589 | — |
| 138 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 37 | #250 | — |
| 139 | Grow Empire: Rome | `com.empire.grow.rome` | 37 | #143 | — |
| 140 | HoYoLAB | `com.mihoyo.hoyolab` | 37 | #316 | — |
| 141 | Locus Map Outdoor Navigation | `menion.android.locus` | 37 | #446 | — |
| 142 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 37 | #384 | — |
| 143 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 144 | The Catapult | `com.byv.TheCatapult` | 37 | #141 | — |
| 145 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 36 | #648 | — |
| 146 | Google Classroom | `com.google.android.apps.classroom` | 36 | #249 | — |
| 147 | METROV Launcher | `com.tuzkituan.metrov` | 36 | #473 | — |
| 148 | Poweramp | `com.maxmpz.audioplayer` | 36 | #28 | — |
| 149 | Brain Out®: Can you pass it? | `com.mind.quiz.brain.out` | 35 | #547 | — |
| 150 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 35 | #45 | — |
| 151 | Electrical Calculations | `it.Ettore.calcolielettrici` | 35 | #288 | — |
| 152 | Friday Night Funkin' | `me.funkin.fnf` | 35 | #559 | — |
| 153 | Readle: Learn Languages Daily | `com.langster.languages` | 35 | #480 | — |
| 154 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 34 | #529 | — |
| 155 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 34 | #404 | — |
| 156 | Electrical Cost | `it.Ettore.spesaelettrica` | 34 | #47 | — |
| 157 | Indeed Job Search | `com.indeed.android.jobsearch` | 34 | #206 | — |
| 158 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 34 | #406 | — |
| 159 | Last.fm | `fm.last.android` | 34 | #308 | — |
| 160 | stats.fm for Spotify | `dev.netlob.spotistats` | 34 | #167 | — |
| 161 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 33 | #149 | — |
| 162 | MovieBox TV | `com.community.mbox.tv` | 33 | #22 | — |
| 163 | RaspController | `it.Ettore.raspcontroller` | 33 | #44 | — |
| 164 | SonarFace | `it.ettoregallina.sonarface` | 33 | #42 | — |
| 165 | VSCO | `com.vsco.cam` | 33 | #29 | — |
| 166 | ArduController | `it.Ettore.arducontroller` | 32 | #43 | — |
| 167 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 32 | #443 | — |
| 168 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 32 | #557 | — |
| 169 | HelloTalk - Learn Languages | `com.hellotalk` | 32 | #409 | — |
| 170 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 32 | #46 | — |
| 171 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 32 | #289 | — |
| 172 | Slice & Dice | `com.com.tann.dice` | 32 | #503 | — |
| 173 | Zalo | `com.zing.zalo` | 32 | #116 | — |
| 174 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 175 | zFont 3 - Emoji & Font Changer | `com.htetznaing.zfont2` | 32 | #341 | — |
| 176 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 177 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 178 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 31 | #175 | — |
| 179 | MAPS.ME: Offline maps GPS Nav | `com.mapswithme.maps.pro` | 31 | #349 | — |
| 180 | Meta AI | `com.facebook.stella` | 31 | #109 | — |
| 181 | RaiPlay | `it.rainet` | 31 | #459 | — |
| 182 | Redact: Delete Tweets & Posts | `dev.redact.app` | 31 | #431 | — |
| 183 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 31 | #301 | — |
| 184 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 185 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 30 | #492 | — |
| 186 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 30 | #34 | — |
| 187 | Aloha Browser (Beta) | `com.alohamobile.browser` | 29 | #453 | — |
| 188 | Apple Music | `com.apple.android.music` | 29 | #135 | — |
| 189 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 29 | #331 | — |
| 190 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 29 | #350 | — |
| 191 | lares 4.0 | `it.kseniasecurity.lares4` | 29 | #41 | — |
| 192 | Simply Piano: Learn Piano Fast | `com.joytunes.simplypiano` | 29 | #173 | — |
| 193 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 29 | #370 | — |
| 194 | Any.do - To do list & Calendar | `com.anydo` | 28 | #585 | — |
| 195 | ChatGPT | `com.openai.chatgpt` | 28 | #428 | — |
| 196 | LightElf | `com.canwin.lightelf` | 28 | #40 | — |
| 197 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 28 | #122 | — |
| 198 | Shopee Indonesia | `com.shopee.id` | 28 | #505 | — |
| 199 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 28 | #418 | — |
| 200 | Airbrush: Face & Photo Editor | `com.magicv.airbrush` | 27 | #537 | — |
| 201 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 202 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 27 | #489 | — |
| 203 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 27 | #146 | — |
| 204 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 27 | #147 | — |
| 205 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 206 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 27 | #644 | — |
| 207 | Vice 6 Companion | `com.vice6.companion` | 27 | #298 | — |
| 208 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 27 | #510 | — |
| 209 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 27 | #238 | — |
| 210 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 26 | #520 | — |
| 211 | Forum, a Facebook app | `com.facebook.ember` | 26 | #317 | — |
| 212 | Google Chat | `com.google.android.apps.dynamite` | 26 | #239 | — |
| 213 | Health Connect | `com.google.android.apps.healthdata` | 26 | #246 | — |
| 214 | MemeOS Enhancer: for HyperOS | `en.hyperosdownloader` | 26 | #604 | — |
| 215 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 26 | #302 | — |
| 216 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 26 | #632 | — |
| 217 | Radio Garden | `com.jonathanpuckey.radiogarden` | 26 | #160 | — |
| 218 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 26 | #221 | — |
| 219 | StoryGraph | `com.thestorygraph.thestorygraph` | 26 | #159 | — |
| 220 | Bingers: TV & Movie Tracker | `app.bingers` | 25 | #636 | — |
| 221 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 25 | #464 | — |
| 222 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 25 | #496 | — |
| 223 | Loklok：HD Movie&TV | `com.risa.umbra` | 25 | #486 | — |
| 224 | Nintendo Switch App | `com.nintendo.znca` | 25 | #184 | — |
| 225 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 25 | #254 | — |
| 226 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 25 | #174 | ran |
| 227 | Vidio: Sports, Movies, Series | `com.vidio.android` | 25 | #527 | — |
| 228 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 24 | #469 | — |
| 229 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 24 | #606 | — |
| 230 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 231 | Google Go | `com.google.android.apps.searchlite` | 24 | #236 | — |
| 232 | Google Slides | `com.google.android.apps.docs.editors.slides` | 24 | #244 | — |
| 233 | OldRoll - Vintage Film Camera | `com.accordion.analogcam` | 24 | #602 | — |
| 234 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 24 | #515 | — |
| 235 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 24 | #516 | — |
| 236 | V380 Pro | `com.macrovideo.v380pro` | 24 | #488 | — |
| 237 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 24 | #229 | — |
| 238 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 23 | #401 | — |
| 239 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 23 | #501 | — |
| 240 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 241 | JioHotstar | `in.startv.hotstar` | 23 | #291 | — |
| 242 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 23 | #590 | — |
| 243 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 23 | #307 | — |
| 244 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 23 | #92 | — |
| 245 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 22 | #511 | — |
| 246 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 247 | Samsung Members | `com.samsung.android.voc` | 22 | #228 | — |
| 248 | Starbucks | `com.starbucks.mobilecard` | 22 | #616 | — |
| 249 | Fable: Track & Discuss Books | `co.fable.fable` | 21 | #203 | — |
| 250 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 21 | #383 | — |
| 251 | Mango Languages Learning | `com.mango.android` | 21 | #410 | — |
| 252 | Plato: Fun Multiplayer Games | `com.plato.android` | 21 | #530 | — |
| 253 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 21 | #225 | — |
| 254 | Shopee: Mua Sắm Online | `com.shopee.vn` | 21 | #303 | — |
| 255 | Zero Cleaner: clear cache | `com.redsoft.zerocleaner` | 21 | #452 | — |
| 256 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 20 | #485 | — |
| 257 | eFHUB™ 27 | `com.nova.peshub22` | 20 | #543 | — |
| 258 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 20 | #470 | — |
| 259 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 20 | #414 | — |
| 260 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 20 | #260 | — |
| 261 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 20 | #309 | — |
| 262 | Microsoft Translator | `com.microsoft.translator` | 20 | #188 | — |
| 263 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 20 | #526 | — |
| 264 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 20 | #345 | — |
| 265 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 266 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 267 | Widget Pro | `com.ayman.widget` | 20 | #598 | — |
| 268 | Google Family Link | `com.google.android.apps.kids.familylink` | 19 | #247 | — |
| 269 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 19 | #509 | — |
| 270 | Link to Windows | `com.microsoft.appmanager` | 19 | #125 | — |
| 271 | Microsoft Authenticator | `com.azure.authenticator` | 19 | #133 | — |
| 272 | mymind | `com.mymind.access` | 19 | #304 | — |
| 273 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 274 | UNiDAYS: Student Coupons | `com.myunidays` | 19 | #637 | — |
| 275 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 19 | #451 | — |
| 276 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 277 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 18 | #330 | — |
| 278 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 18 | #434 | — |
| 279 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 18 | #546 | — |
| 280 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 18 | #224 | — |
| 281 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 18 | #237 | — |
| 282 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 283 | Netto plus | `com.valuephone.vpnetto` | 18 | #373 | — |
| 284 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 285 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 286 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 18 | #398 | — |
| 287 | Preply: Language lessons | `com.preply` | 18 | #212 | — |
| 288 | Carrion | `com.devolverdigital.carrion` | 17 | #497 | — |
| 289 | Chord ai - learn any song | `com.chordai` | 17 | #456 | — |
| 290 | Cookie Clicker | `org.dashnet.cookieclicker` | 17 | #572 | — |
| 291 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 17 | #450 | — |
| 292 | Forest: Stay Focused | `cc.forestapp` | 17 | #295 | — |
| 293 | HiNative - Language Learning | `com.lang8.hinative` | 17 | #204 | — |
| 294 | Homescapes | `com.playrix.homescapes` | 17 | #343 | — |
| 295 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 296 | italki: learn any language | `com.italki.app` | 17 | #270 | — |
| 297 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 17 | #447 | — |
| 298 | Moises: The Musician's AI App | `ai.moises` | 17 | #139 | — |
| 299 | Remote Gamepad | `com.remotegamepad` | 17 | #594 | — |
| 300 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 17 | #32 | — |
| 301 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 17 | #14 | — |
| 302 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 303 | Falou - Fast language learning | `com.moymer.falou` | 16 | #80 | — |
| 304 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 16 | #332 | — |
| 305 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 16 | #57 | — |
| 306 | SHEIN-Shopping Online | `com.zzkko` | 16 | #392 | — |
| 307 | Stimuler AI: English Fluency | `com.stimuler` | 16 | #478 | — |
| 308 | Whering:Digital Closet Stylist | `com.whering.app` | 16 | #483 | — |
| 309 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 16 | #99 | — |
| 310 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 311 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 312 | Kik — Messaging & Chat App | `kik.android` | 15 | #457 | — |
| 313 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 15 | #258 | — |
| 314 | Shopee: Black Friday 2026 | `com.shopee.br` | 15 | #468 | — |
| 315 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 15 | #328 | — |
| 316 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 317 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 15 | #518 | — |
| 318 | Too Good To Go: End Food Waste | `com.app.tgtg` | 15 | #158 | — |
| 319 | AlfredCamera Home Security app | `com.ivuu` | 14 | #441 | — |
| 320 | Atoms - from Atomic Habits | `app.getatoms.android` | 14 | #198 | — |
| 321 | DuoCards - Vocabulary Builder | `com.duocards.app` | 14 | #407 | — |
| 322 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 323 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 324 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 325 | Google Messages | `com.google.android.apps.messaging` | 14 | #108 | — |
| 326 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 14 | #381 | — |
| 327 | Hik-Connect - for End User | `com.connect.enduser` | 14 | #36 | — |
| 328 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 14 | #461 | — |
| 329 | Meta Horizon | `com.oculus.twilight` | 14 | #335 | — |
| 330 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 331 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 14 | #311 | — |
| 332 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 14 | #318 | — |
| 333 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 334 | Calculator | `com.miui.calculator` | 13 | #438 | — |
| 335 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 336 | German Dictionary for Learners | `de.verbformen.app` | 13 | #463 | — |
| 337 | Grok | `ai.x.grok` | 13 | #338 | — |
| 338 | Home Connect | `com.bshg.homeconnect.android.release` | 13 | #37 | — |
| 339 | JioGames: Play Cloud Games | `com.jio.jiogames` | 13 | #161 | — |
| 340 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 13 | #614 | — |
| 341 | Music Speed Changer | `com.smp.musicspeed` | 13 | #542 | — |
| 342 | My Stocks Portfolio | `co.peeksoft.stocks` | 13 | #647 | — |
| 343 | Oura | `com.ouraring.oura` | 13 | #163 | — |
| 344 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 13 | #432 | — |
| 345 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 346 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 13 | #259 | — |
| 347 | Samsung Theme Park | `com.samsung.android.themedesigner` | 13 | #54 | — |
| 348 | SoundCloud | `com.soundcloud.android` | 13 | #111 | — |
| 349 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 13 | #583 | — |
| 350 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 351 | WEBTOON | `com.naver.linewebtoon` | 13 | #324 | — |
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
| 372 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 373 | YouTube for Android TV | `com.google.android.youtube.tv` | 12 | #130 | — |
| 374 | AMap Global | `com.autonavi.minimap` | 11 | #310 | — |
| 375 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 376 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 377 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 11 | #605 | — |
| 378 | Bubble Screen Translate | `com.niven.translator` | 11 | #393 | — |
| 379 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 380 | EWA: Learn Languages | `com.ewa.ewaapp` | 11 | #444 | — |
| 381 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 382 | HeeSay: LGBTQ+ Community | `com.blued.international` | 11 | #562 | — |
| 383 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 384 | Learn Languages with Music | `com.elasthink.lyricstraining` | 11 | #199 | — |
| 385 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 11 | #540 | — |
| 386 | Nice Catch | `com.samsung.android.app.goodcatch` | 11 | #56 | — |
| 387 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 388 | Pitch Trainer - Ear Training | `com.eartraining.pitchtrainer` | 11 | #462 | — |
| 389 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 11 | #230 | — |
| 390 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 391 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 392 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 11 | #66 | — |
| 393 | Samsung Music | `com.sec.android.app.music` | 11 | #242 | — |
| 394 | Samsung NotiStar | `com.samsung.systemui.notilus` | 11 | #52 | — |
| 395 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 396 | Speak English with Loora AI | `com.loora.app` | 11 | #347 | — |
| 397 | Speak: Language Learning | `com.selabs.speak` | 11 | #78 | — |
| 398 | Sprechübung | `ai.englishcoach.intensiv` | 11 | #523 | — |
| 399 | Vigloo - Premier Short Dramas | `com.vigloo` | 11 | #652 | — |
| 400 | Air Explorer | `com.mobile.airexplorer` | 10 | #992 | ran |
| 401 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 10 | #532 | — |
| 402 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 10 | #53 | — |
| 403 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 10 | #571 | — |
| 404 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 405 | Display Assistant | `com.samsung.android.displayassistant` | 10 | #51 | — |
| 406 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 407 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 408 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 409 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 410 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 10 | #633 | — |
| 411 | Glovo: Food & Grocery Delivery | `com.glovo` | 10 | #340 | — |
| 412 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 413 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 414 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 10 | #400 | — |
| 415 | Metronome Beats | `com.andymstone.metronome` | 10 | #448 | — |
| 416 | Minecraft | `com.mojang.minecraftpe` | 10 | #102 | — |
| 417 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 418 | Proton VPN | `ch.protonvpn.android` | 10 | #117 | — |
| 419 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 10 | #180 | — |
| 420 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 10 | #333 | — |
| 421 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 10 | #554 | — |
| 422 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 423 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 10 | #55 | — |
| 424 | Samsung Routines + | `com.samsung.android.app.routineplus` | 10 | #50 | — |
| 425 | Shadow Fight 2 | `com.nekki.shadowfight` | 10 | #97 | — |
| 426 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 10 | #474 | — |
| 427 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 428 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 10 | #553 | — |
| 429 | Waze | `com.waze` | 10 | #114 | — |
| 430 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 431 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 432 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 9 | #358 | — |
| 433 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 9 | #390 | — |
| 434 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 435 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 436 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 9 | #385 | — |
| 437 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 9 | #84 | — |
| 438 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 439 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 440 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 441 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 9 | #623 | — |
| 442 | F-Droid | `org.fdroid.fdroid` | 9 | #35 | — |
| 443 | Govee Home | `com.govee.home` | 9 | #277 | — |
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
| 464 | Suno | `com.suno.android` | 9 | #123 | — |
| 465 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 9 | #580 | — |
| 466 | Tapas – Comics and Novels | `com.tapastic` | 9 | #83 | — |
| 467 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 468 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 9 | #498 | — |
| 469 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 9 | #667 | ran |
| 470 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 9 | #429 | — |
| 471 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 472 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 473 | VNeID | `com.vnid` | 9 | #294 | — |
| 474 | Al Quran Indonesia | `com.andi.alquran.id` | 8 | #477 | — |
| 475 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 476 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 8 | #371 | — |
| 477 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 478 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 479 | Depop - Buy & Sell Clothes | `com.depop` | 8 | #565 | — |
| 480 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 8 | #442 | — |
| 481 | Dunk Shot | `com.ketchapp.dunkshot` | 8 | #625 | — |
| 482 | Ethaf إتحاف | `com.ASC.Ethaaf` | 8 | #202 | — |
| 483 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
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
| 503 | TeraBox | `com.dubox.drive` | 8 | #98 | — |
| 504 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 8 | #87 | — |
| 505 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 506 | Veicolo | `it.talimac.veicolo` | 8 | #1314 | ran |
| 507 | Voidpet Garden: Mental Health | `com.voidpet` | 8 | #90 | — |
| 508 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 8 | #376 | — |
| 509 | Yoga \| Down Dog | `com.downdogapp` | 8 | #618 | — |
| 510 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 511 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 7 | #278 | — |
| 512 | BandLab | `com.bandlab.bandlab` | 7 | #76 | — |
| 513 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 514 | Bluetooth Keyboard & Mouse | `io.appground.blek` | 7 | #134 | — |
| 515 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 516 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 517 | Deezer | `deezer.android.app` | 7 | #8 | — |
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
| 557 | Bumble | `com.bumble.app` | 6 | #25 | — |
| 558 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 559 | Expressive Island | `app.expressiveisland` | 6 | #1322 | — |
| 560 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 6 | #1083 | ran |
| 561 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 562 | Google Chrome | `com.android.chrome` | 6 | #256 | — |
| 563 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 564 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 565 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 566 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 567 | McDonald's | `com.mcdonalds.mobileapp` | 6 | #209 | — |
| 568 | NetMirror | `app.netmirror.netmirrornew` | 6 | #359 | — |
| 569 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 570 | Prime Video | `com.amazon.avod.thirdpartyclient` | 6 | #101 | — |
| 571 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 572 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 573 | Save, earn, thrive with TOTUM | `com.totum.student` | 6 | #38 | — |
| 574 | Skool | `com.skool.skoolcommunities` | 6 | #88 | — |
| 575 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 576 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 577 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 578 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 579 | UNO | `com.matteljv.uno` | 6 | #995 | ran |
| 580 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 581 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 6 | #79 | — |
| 582 | Whicons - White Icon Pack | `com.whicons.iconpack` | 6 | #196 | — |
| 583 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 584 | atvTools | `dev.vodik7.atvtools` | 5 | #1149 | ran |
| 585 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | — |
| 586 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 587 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 588 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 589 | DramaBox | `com.storymatrix.drama` | 5 | #21 | — |
| 590 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 591 | Emochi: Chat With Character | `com.flow.mobile` | 5 | #1317 | — |
| 592 | Gmail | `com.google.android.gm` | 5 | #5 | — |
| 593 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 594 | Influenster | `com.influenster` | 5 | #267 | — |
| 595 | INSMART Health | `com.lefu.insmart` | 5 | #170 | — |
| 596 | iPusnas | `mam.reader.ipusnas` | 5 | #595 | — |
| 597 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 598 | JBL Headphones | `jbl.stc.com` | 5 | #240 | — |
| 599 | MX Player Pro | `com.mxtech.videoplayer.pro` | 5 | #19 | — |
| 600 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 5 | #494 | — |
| 601 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 602 | Ninja Arashi 3 | `com.bpg.ninjaarashi3` | 5 | #18 | — |
| 603 | Northern train tickets & times | `org.northernrail.android` | 5 | #271 | — |
| 604 | Opera Browser | `com.opera.browser` | 5 | #1266 | ran |
| 605 | Pattern Health | `health.pattern.android` | 5 | #150 | — |
| 606 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 5 | #437 | — |
| 607 | Pinterest | `com.pinterest` | 5 | #758 | — |
| 608 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 609 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 610 | Score! Hero | `com.firsttouchgames.story` | 5 | #665 | — |
| 611 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 612 | SonyLIV (Android TV) | `com.sonyliv` | 5 | #118 | — |
| 613 | Speech Recognition & Synthesis | `com.google.android.tts` | 5 | #121 | — |
| 614 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 5 | #201 | — |
| 615 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 616 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 617 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 5 | #423 | — |
| 618 | VK Video | `com.vk.vkvideo` | 5 | #3 | — |
| 619 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 5 | #6 | — |
| 620 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 621 | Wink | `com.meitu.wink` | 5 | #31 | — |
| 622 | Yandex Music | `ru.yandex.music` | 5 | #16 | — |
| 623 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 624 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 625 | 1DM+ | `idm.internet.download.manager.plus` | 4 | #7 | — |
| 626 | AdGuard | `com.adguard.android` | 4 | #23 | — |
| 627 | APKMirror Installer | `com.apkmirror.helper.prod` | 4 | #140 | — |
| 628 | DramaWave | `com.dramawave.app` | 4 | #115 | — |
| 629 | Facebook Lite | `com.facebook.lite` | 4 | #4 | — |
| 630 | Google | `com.google.android.googlequicksearchbox` | 4 | #364 | — |
| 631 | Life360 | `com.life360.android.safetymapd` | 4 | #106 | — |
| 632 | LINE | `jp.naver.line.android` | 4 | #20 | — |
| 633 | MEGA | `mega.privacy.android.app` | 4 | #26 | — |
| 634 | Samsung Keyboard | `com.samsung.android.honeyboard` | 4 | #1221 | — |
| 635 | Screen Translate | `com.spaceship.screen.textcopy` | 4 | #297 | — |
| 636 | ScreenZen | `com.screenzen` | 4 | #127 | — |
| 637 | Stick War: Legacy | `com.maxgames.stickwarlegacy` | 4 | #1313 | ran |
| 638 | Tinder | `com.tinder` | 4 | #269 | — |
| 639 | TradingView | `com.tradingview.tradingviewapp` | 4 | #854 | — |
| 640 | Yanosik | `pl.neptis.yanosik.mobi.android` | 4 | #1320 | — |
| 641 | Zedge Wallpapers & Ringtones | `net.zedge.android` | 4 | #663 | — |
| 642 | All Video Downloader & Ace Player | `videoplayer.videodownloader.downloader` | 3 | #1315 | ran |
| 643 | Android Auto | `com.google.android.projection.gearhead` | 3 | #15 | — |
| 644 | Anghami | `com.anghami` | 3 | #131 | — |
| 645 | Angry Birds 2 | `com.rovio.baba` | 3 | #991 | — |
| 646 | Apple TV | `com.apple.atve.androidtv.appletv` | 3 | #1267 | — |
| 647 | CamScanner | `com.intsig.camscanner` | 3 | #100 | — |
| 648 | Chess.com | `com.chess` | 3 | #1316 | — |
| 649 | Coddy | `tech.coddy.coddyapp` | 3 | #104 | — |
| 650 | Cronometer | `com.cronometer.android.gold` | 3 | #30 | — |
| 651 | Flipkart | `com.flipkart.android` | 3 | #363 | — |
| 652 | Hinge | `co.hinge.app` | 3 | #1319 | — |
| 653 | Kick | `com.kick.mobile` | 3 | #1323 | — |
| 654 | My Talking Tom 2 | `com.outfit7.mytalkingtom2` | 3 | #1002 | ran |
| 655 | Netflix (Android TV) | `com.netflix.ninja` | 3 | #96 | — |
| 656 | Niagara Launcher | `bitpit.launcher` | 3 | #901 | — |
| 657 | Pdb | `pdb.app` | 3 | #11 | — |
| 658 | Plague Inc. | `com.miniclip.plagueinc` | 3 | #807 | — |
| 659 | Proton Pass | `proton.android.pass` | 3 | #1318 | — |
| 660 | ReadEra | `org.readera` | 3 | #119 | — |
| 661 | Samsung Notes | `com.samsung.android.app.notes` | 3 | #107 | — |
| 662 | Sensu | `com.piyush.pie` | 3 | #759 | — |
| 663 | Spotify (TV) | `com.spotify.tv.android` | 3 | #112 | — |
| 664 | Stremio Android TV | `com.stremio.one` | 3 | #105 | — |
| 665 | Video Player All Format | `video.player.videoplayer` | 3 | #1174 | — |
| 666 | YouTube VR | `com.google.android.apps.youtube.vr.oculus` | 3 | #27 | — |
<!-- AI_PATCH_RANKING_END -->