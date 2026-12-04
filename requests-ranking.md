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
| 1 | AdGuard VPN — private proxy | `com.adguard.vpn` | 395 | #646 | — |
| 2 | Spotify | `com.spotify.music` | 313 | #1082 | — |
| 3 | 8 Ball Pool | `com.miniclip.eightballpool` | 258 | #482 | — |
| 4 | Obsidian | `md.obsidian` | 255 | #183 | — |
| 5 | Balatro | `com.playstack.balatro.android` | 241 | #570 | — |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 228 | #563 | ran |
| 7 | DeepL Translate | `com.deepl.mobiletranslator` | 222 | #387 | — |
| 8 | FL Studio Mobile | `com.imageline.FLM` | 221 | #568 | — |
| 9 | Geometry Dash | `com.robtopx.geometryjump` | 202 | #551 | — |
| 10 | Instagram Lite | `com.instagram.lite` | 194 | #436 | — |
| 11 | MediaFire | `com.mediafire.android` | 181 | #389 | — |
| 12 | Steam | `com.valvesoftware.android.steam.community` | 179 | #283 | — |
| 13 | Glassify: Widgets & Themes | `com.mahmoudzadah.glassifywidgets` | 168 | #600 | ran |
| 14 | Google Drive | `com.google.android.apps.docs` | 167 | #273 | — |
| 15 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 164 | #487 | — |
| 16 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 157 | #525 | — |
| 17 | TP-Link Tapo | `com.tplink.iot` | 156 | #620 | — |
| 18 | Signal Private Messenger | `org.thoughtcrime.securesms` | 155 | #379 | — |
| 19 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 153 | #274 | — |
| 20 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 152 | #413 | — |
| 21 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 148 | #262 | — |
| 22 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 140 | #427 | — |
| 23 | Temp Mail - Temporary Email | `com.tempmail` | 139 | #352 | — |
| 24 | Google Translate | `com.google.android.apps.translate` | 138 | #337 | — |
| 25 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 136 | #560 | — |
| 26 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 133 | #440 | — |
| 27 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 131 | #490 | — |
| 28 | BitLife - Life Simulator | `com.candywriter.bitlife` | 129 | #512 | — |
| 29 | Blinkit: Groceries & more | `com.grofers.customerapp` | 126 | #630 | — |
| 30 | Google Lens | `com.google.ar.lens` | 124 | #248 | — |
| 31 | Grindr - Gay Dating & Chat | `com.grindrapp.android` | 121 | #588 | — |
| 32 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 119 | #355 | — |
| 33 | Snapseed | `com.niksoftware.snapseed` | 115 | #299 | — |
| 34 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 115 | #631 | — |
| 35 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 113 | #574 | — |
| 36 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 105 | #402 | — |
| 37 | AdGuard Mail & Temp Mail | `com.adguard.email` | 101 | #613 | — |
| 38 | Files by Google | `com.google.android.apps.nbu.files` | 101 | #360 | — |
| 39 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 100 | #439 | — |
| 40 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 95 | #519 | — |
| 41 | YouTube Studio | `com.google.android.apps.youtube.creator` | 95 | #391 | — |
| 42 | Dead Cells | `com.playdigious.deadcells.mobile` | 94 | #435 | — |
| 43 | Character AI: Chat, Talk, Text | `ai.character.app` | 90 | #507 | — |
| 44 | Notion: AI Workspace | `notion.id` | 90 | #290 | — |
| 45 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 89 | #397 | — |
| 46 | Google Assistant | `com.google.android.apps.googleassistant` | 84 | #233 | — |
| 47 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 84 | #626 | — |
| 48 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 83 | #241 | — |
| 49 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 80 | #189 | — |
| 50 | Readest: EPUB & PDF Reader | `com.bilingify.readest` | 79 | #412 | — |
| 51 | Wallpaper Engine | `io.wallpaperengine.weclient` | 79 | #185 | — |
| 52 | TuneIn Radio: Music & Sports | `tunein.player` | 78 | #455 | — |
| 53 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 78 | #491 | ran |
| 54 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 78 | #479 | — |
| 55 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 56 | Google Keep - Notes and lists | `com.google.android.keep` | 76 | #272 | — |
| 57 | Udemy - Online Courses | `com.udemy.android` | 76 | #168 | — |
| 58 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 75 | #576 | — |
| 59 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 75 | #495 | ran |
| 60 | Zomato: Food Delivery & Dining | `com.application.zomato` | 74 | #628 | — |
| 61 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 62 | WhatsApp | `com.whatsapp` | 72 | #1080 | — |
| 63 | Aloha Browser - Private VPN | `com.aloha.browser` | 70 | #619 | — |
| 64 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 70 | #587 | — |
| 65 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 70 | #577 | — |
| 66 | Google Docs | `com.google.android.apps.docs.editors.docs` | 69 | #252 | — |
| 67 | Brawl Stars | `com.supercell.brawlstars` | 68 | #425 | — |
| 68 | Wallpapers | `com.google.android.apps.wallpaper` | 68 | #416 | — |
| 69 | Ludo King® | `com.ludo.king` | 66 | #377 | — |
| 70 | Uber: Rides, eats, hotels | `com.ubercab` | 66 | #346 | — |
| 71 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 66 | #597 | — |
| 72 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 65 | #608 | — |
| 73 | Photoroom: AI Photo & Video | `com.photoroom.app` | 64 | #539 | — |
| 74 | Google Meet | `com.google.android.apps.tachyon` | 63 | #596 | — |
| 75 | Getcontact | `app.source.getcontact` | 60 | #634 | — |
| 76 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 59 | #481 | — |
| 77 | addy.io | `host.stjin.anonaddy` | 57 | #323 | — |
| 78 | Shopee MY: No Shipping Fee | `com.shopee.my` | 57 | #611 | — |
| 79 | TDM: Files Download Manager | `com.tdm.manager` | 57 | #582 | — |
| 80 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 56 | #538 | — |
| 81 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 56 | #599 | — |
| 82 | Stumble Guys | `com.kitkagames.fallbuddies` | 56 | #367 | — |
| 83 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 56 | #314 | — |
| 84 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 85 | Automatic Tag Editor | `com.fillobotto.mp3tagger` | 54 | #372 | — |
| 86 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 54 | #593 | — |
| 87 | Google Earth | `com.google.earth` | 54 | #245 | — |
| 88 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 54 | #629 | — |
| 89 | Gallery | `com.google.android.apps.photosgo` | 53 | #235 | — |
| 90 | Mobolist: Phone Prices & Specs | `com.mobolist` | 53 | #586 | — |
| 91 | Xiaomi Home | `com.xiaomi.smarthome` | 53 | #380 | — |
| 92 | Coursera: Grow your career | `org.coursera.android` | 52 | #176 | — |
| 93 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 52 | #514 | — |
| 94 | BALL x PIT | `com.devolverdigital.ballxpit` | 50 | #522 | — |
| 95 | Kagi | `com.kagi.search` | 50 | #322 | — |
| 96 | Google Home | `com.google.android.apps.chromecast.app` | 49 | #286 | — |
| 97 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 48 | #524 | — |
| 98 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 48 | #433 | — |
| 99 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 48 | #591 | — |
| 100 | Netflix | `com.netflix.mediaclient` | 47 | #1078 | — |
| 101 | Oxford Dictionary & Thesaurus | `com.mobisystems.msdict.embedded.wireless.oxford.dictionaryofenglish` | 47 | #502 | — |
| 102 | Vinted: Shop & sell pre-loved | `fr.vinted` | 47 | #426 | ran |
| 103 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 46 | #210 | — |
| 104 | Google Tasks | `com.google.android.apps.tasks` | 46 | #243 | — |
| 105 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 106 | Anker soundcore | `com.oceanwing.soundcore` | 45 | #430 | — |
| 107 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 45 | #506 | — |
| 108 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 45 | #285 | — |
| 109 | Steam Link | `com.valvesoftware.steamlink` | 45 | #284 | — |
| 110 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 45 | #635 | — |
| 111 | KMPlayer - All Video Player | `com.kmplayer` | 44 | #615 | — |
| 112 | Google Cloud | `com.google.android.apps.cloudconsole` | 43 | #232 | — |
| 113 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 42 | #386 | — |
| 114 | Evo Pop | `com.zeptolab.evopop` | 42 | #110 | — |
| 115 | Qobuz: Music & Editorial | `com.qobuz.music` | 42 | #419 | — |
| 116 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 42 | #567 | — |
| 117 | Amazon Kindle: Reading App | `com.amazon.kindle` | 41 | #220 | — |
| 118 | Blitzer.de PRO | `de.blitzer.plus` | 41 | #465 | — |
| 119 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 41 | #513 | — |
| 120 | Calculator | `com.google.android.calculator` | 40 | #234 | — |
| 121 | Google’s Find Hub | `com.google.android.apps.adm` | 40 | #251 | — |
| 122 | Instant Mail - disposable mail | `com.temporary.email.pro` | 40 | #643 | — |
| 123 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 39 | #499 | — |
| 124 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 39 | #353 | — |
| 125 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 39 | #624 | — |
| 126 | rednote | `com.xingin.xhs` | 39 | #378 | — |
| 127 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 39 | #155 | — |
| 128 | 魔法使いの夜 | `com.aniplex.mahoyo` | 39 | #293 | — |
| 129 | Grow Empire: Rome | `com.empire.grow.rome` | 38 | #143 | — |
| 130 | The Catapult | `com.byv.TheCatapult` | 38 | #141 | — |
| 131 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 132 | Clock | `com.google.android.deskclock` | 36 | #362 | — |
| 133 | Felicity Music Player (Trial) | `app.simple.felicity` | 36 | #627 | — |
| 134 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 36 | #250 | — |
| 135 | HoYoLAB | `com.mihoyo.hoyolab` | 36 | #316 | — |
| 136 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 36 | #342 | — |
| 137 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 36 | #384 | — |
| 138 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 35 | #589 | — |
| 139 | Friday Night Funkin' | `me.funkin.fnf` | 35 | #559 | — |
| 140 | MovieBox | `com.community.oneroom` | 35 | #1081 | — |
| 141 | Readle: Learn Languages Daily | `com.langster.languages` | 35 | #480 | — |
| 142 | Tap To Translate Screen | `com.tap_to_translate.snap_translate` | 35 | #365 | — |
| 143 | Brain Out®: Can you pass it? | `com.mind.quiz.brain.out` | 34 | #547 | — |
| 144 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 34 | #404 | — |
| 145 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 34 | #648 | — |
| 146 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 34 | #622 | — |
| 147 | Google Classroom | `com.google.android.apps.classroom` | 34 | #249 | — |
| 148 | Last.fm | `fm.last.android` | 34 | #308 | — |
| 149 | Indeed Job Search | `com.indeed.android.jobsearch` | 33 | #206 | — |
| 150 | Locus Map Outdoor Navigation | `menion.android.locus` | 33 | #446 | — |
| 151 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 33 | #555 | — |
| 152 | stats.fm for Spotify | `dev.netlob.spotistats` | 33 | #167 | — |
| 153 | Aurora Store (gitlab version) | `com.aurora.store` | 32 | #68 | — |
| 154 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 32 | #443 | — |
| 155 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 32 | #557 | — |
| 156 | Slice & Dice | `com.com.tann.dice` | 32 | #503 | — |
| 157 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 158 | zFont 3 - Emoji & Font Changer | `com.htetznaing.zfont2` | 32 | #341 | — |
| 159 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 160 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 161 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 31 | #175 | — |
| 162 | HelloTalk - Learn Languages | `com.hellotalk` | 31 | #409 | — |
| 163 | MAPS.ME: Offline maps GPS Nav | `com.mapswithme.maps.pro` | 31 | #349 | — |
| 164 | RaiPlay | `it.rainet` | 31 | #459 | — |
| 165 | Redact: Delete Tweets & Posts | `dev.redact.app` | 31 | #431 | — |
| 166 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 31 | #301 | — |
| 167 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 168 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 30 | #529 | — |
| 169 | com.pandavpn.androidproxy | `com.pandavpn.androidproxy` | 30 | #17 | — |
| 170 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 30 | #406 | — |
| 171 | METROV Launcher | `com.tuzkituan.metrov` | 30 | #473 | — |
| 172 | Aloha Browser (Beta) | `com.alohamobile.browser` | 29 | #453 | — |
| 173 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 29 | #492 | — |
| 174 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 29 | #350 | — |
| 175 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 29 | #149 | — |
| 176 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 29 | #370 | — |
| 177 | Any.do - To do list & Calendar | `com.anydo` | 28 | #585 | — |
| 178 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 28 | #331 | — |
| 179 | Meta AI | `com.facebook.stella` | 28 | #109 | — |
| 180 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 28 | #418 | — |
| 181 | Truecaller | `com.truecaller` | 28 | #1077 | — |
| 182 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 183 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 184 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 27 | #510 | — |
| 185 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 27 | #238 | — |
| 186 | Airbrush: Face & Photo Editor | `com.magicv.airbrush` | 26 | #537 | — |
| 187 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 26 | #520 | — |
| 188 | Google Chat | `com.google.android.apps.dynamite` | 26 | #239 | — |
| 189 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 26 | #489 | — |
| 190 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 26 | #302 | — |
| 191 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 26 | #632 | — |
| 192 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 26 | #221 | — |
| 193 | Simply Piano: Learn Piano Fast | `com.joytunes.simplypiano` | 26 | #173 | — |
| 194 | StoryGraph | `com.thestorygraph.thestorygraph` | 26 | #159 | — |
| 195 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 26 | #34 | — |
| 196 | Bingers: TV & Movie Tracker | `app.bingers` | 25 | #636 | — |
| 197 | ChatGPT | `com.openai.chatgpt` | 25 | #428 | — |
| 198 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 25 | #464 | — |
| 199 | Forum, a Facebook app | `com.facebook.ember` | 25 | #317 | — |
| 200 | Health Connect | `com.google.android.apps.healthdata` | 25 | #246 | — |
| 201 | MemeOS Enhancer: for HyperOS | `en.hyperosdownloader` | 25 | #604 | — |
| 202 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 25 | #146 | — |
| 203 | Nintendo Switch App | `com.nintendo.znca` | 25 | #184 | — |
| 204 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 25 | #644 | — |
| 205 | Vidio: Sports, Movies, Series | `com.vidio.android` | 25 | #527 | — |
| 206 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 24 | #469 | — |
| 207 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 208 | Google Go | `com.google.android.apps.searchlite` | 24 | #236 | — |
| 209 | Google Slides | `com.google.android.apps.docs.editors.slides` | 24 | #244 | — |
| 210 | Loklok：HD Movie&TV | `com.risa.umbra` | 24 | #486 | — |
| 211 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 24 | #147 | — |
| 212 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 24 | #515 | — |
| 213 | Shopee Indonesia | `com.shopee.id` | 24 | #505 | — |
| 214 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 24 | #174 | — |
| 215 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 24 | #516 | — |
| 216 | Vice 6 Companion | `com.vice6.companion` | 24 | #298 | — |
| 217 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 23 | #606 | — |
| 218 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 23 | #501 | — |
| 219 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 220 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 23 | #254 | — |
| 221 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 23 | #122 | — |
| 222 | V380 Pro | `com.macrovideo.v380pro` | 23 | #488 | — |
| 223 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 22 | #511 | — |
| 224 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 22 | #401 | — |
| 225 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 226 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 22 | #496 | — |
| 227 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 22 | #590 | — |
| 228 | OldRoll - Vintage Film Camera | `com.accordion.analogcam` | 22 | #602 | — |
| 229 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 22 | #307 | — |
| 230 | Snapchat | `com.snapchat.android` | 22 | #1067 | — |
| 231 | Starbucks | `com.starbucks.mobilecard` | 22 | #616 | — |
| 232 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 22 | #229 | — |
| 233 | Fable: Track & Discuss Books | `co.fable.fable` | 21 | #203 | — |
| 234 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 21 | #383 | — |
| 235 | Mango Languages Learning | `com.mango.android` | 21 | #410 | — |
| 236 | Plato: Fun Multiplayer Games | `com.plato.android` | 21 | #530 | — |
| 237 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 21 | #92 | — |
| 238 | Shopee: Mua Sắm Online | `com.shopee.vn` | 21 | #303 | — |
| 239 | Zero Cleaner: clear cache | `com.redsoft.zerocleaner` | 21 | #452 | — |
| 240 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 20 | #485 | — |
| 241 | eFHUB™ 27 | `com.nova.peshub22` | 20 | #543 | — |
| 242 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 20 | #470 | — |
| 243 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 20 | #414 | — |
| 244 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 20 | #309 | — |
| 245 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 20 | #526 | — |
| 246 | Samsung Members | `com.samsung.android.voc` | 20 | #228 | — |
| 247 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 248 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 249 | Microsoft Translator | `com.microsoft.translator` | 19 | #188 | — |
| 250 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 251 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 19 | #225 | — |
| 252 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 19 | #345 | — |
| 253 | UNiDAYS: Student Coupons | `com.myunidays` | 19 | #637 | — |
| 254 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 19 | #451 | — |
| 255 | Widget Pro | `com.ayman.widget` | 19 | #598 | — |
| 256 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 257 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 18 | #330 | — |
| 258 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 18 | #546 | — |
| 259 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 18 | #260 | — |
| 260 | Google Family Link | `com.google.android.apps.kids.familylink` | 18 | #247 | — |
| 261 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 18 | #237 | — |
| 262 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 263 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 18 | #509 | — |
| 264 | Link to Windows | `com.microsoft.appmanager` | 18 | #125 | — |
| 265 | Microsoft Authenticator | `com.azure.authenticator` | 18 | #133 | — |
| 266 | mymind | `com.mymind.access` | 18 | #304 | — |
| 267 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 268 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 269 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 18 | #398 | — |
| 270 | Preply: Language lessons | `com.preply` | 18 | #212 | — |
| 271 | Chord ai - learn any song | `com.chordai` | 17 | #456 | — |
| 272 | Cookie Clicker | `org.dashnet.cookieclicker` | 17 | #572 | — |
| 273 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 17 | #450 | — |
| 274 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 17 | #434 | — |
| 275 | HiNative - Language Learning | `com.lang8.hinative` | 17 | #204 | — |
| 276 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 277 | italki: learn any language | `com.italki.app` | 17 | #270 | — |
| 278 | Radio Garden | `com.jonathanpuckey.radiogarden` | 17 | #160 | — |
| 279 | Remote Gamepad | `com.remotegamepad` | 17 | #594 | — |
| 280 | Carrion | `com.devolverdigital.carrion` | 16 | #497 | — |
| 281 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 282 | Falou - Fast language learning | `com.moymer.falou` | 16 | #80 | — |
| 283 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 16 | #224 | — |
| 284 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 16 | #332 | — |
| 285 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 16 | #447 | — |
| 286 | Moises: The Musician's AI App | `ai.moises` | 16 | #139 | — |
| 287 | Netto plus | `com.valuephone.vpnetto` | 16 | #373 | — |
| 288 | SHEIN-Shopping Online | `com.zzkko` | 16 | #392 | — |
| 289 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 16 | #32 | — |
| 290 | Stimuler AI: English Fluency | `com.stimuler` | 16 | #478 | — |
| 291 | Whering:Digital Closet Stylist | `com.whering.app` | 16 | #483 | — |
| 292 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 16 | #99 | — |
| 293 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 294 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 295 | Forest: Stay Focused | `cc.forestapp` | 15 | #295 | — |
| 296 | Homescapes | `com.playrix.homescapes` | 15 | #343 | — |
| 297 | Kik — Messaging & Chat App | `kik.android` | 15 | #457 | — |
| 298 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 15 | #57 | — |
| 299 | Shopee: Black Friday 2026 | `com.shopee.br` | 15 | #468 | — |
| 300 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 15 | #328 | — |
| 301 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 302 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 15 | #518 | — |
| 303 | AlfredCamera Home Security app | `com.ivuu` | 14 | #441 | — |
| 304 | Atoms - from Atomic Habits | `app.getatoms.android` | 14 | #198 | — |
| 305 | Crunchyroll | `com.crunchyroll.crunchyroid` | 14 | #1072 | — |
| 306 | DuoCards - Vocabulary Builder | `com.duocards.app` | 14 | #407 | — |
| 307 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 308 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 309 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 310 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 14 | #381 | — |
| 311 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 14 | #258 | — |
| 312 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 313 | Too Good To Go: End Food Waste | `com.app.tgtg` | 14 | #158 | — |
| 314 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 14 | #318 | — |
| 315 | Calculator | `com.miui.calculator` | 13 | #438 | — |
| 316 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 317 | German Dictionary for Learners | `de.verbformen.app` | 13 | #463 | — |
| 318 | Hik-Connect - for End User | `com.connect.enduser` | 13 | #36 | — |
| 319 | Home Connect | `com.bshg.homeconnect.android.release` | 13 | #37 | — |
| 320 | JioGames: Play Cloud Games | `com.jio.jiogames` | 13 | #161 | — |
| 321 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 13 | #461 | — |
| 322 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 13 | #614 | — |
| 323 | Meta Horizon | `com.oculus.twilight` | 13 | #335 | — |
| 324 | Music Speed Changer | `com.smp.musicspeed` | 13 | #542 | — |
| 325 | My Stocks Portfolio | `co.peeksoft.stocks` | 13 | #647 | — |
| 326 | Oura | `com.ouraring.oura` | 13 | #163 | — |
| 327 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 13 | #432 | — |
| 328 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 13 | #311 | — |
| 329 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 330 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 331 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 12 | #403 | — |
| 332 | Anonymous Chat / AnonChat | `io.anonchat` | 12 | #336 | — |
| 333 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 334 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 12 | #292 | — |
| 335 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 336 | Compress Image Size KB MB | `com.iloveimg` | 12 | #321 | — |
| 337 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 338 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 339 | Resplash - Wallpapers | `com.b_lam.resplash` | 12 | #415 | — |
| 340 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 12 | #259 | — |
| 341 | Samsung Sound | `com.sec.android.av.samsungsound` | 12 | #223 | — |
| 342 | Samsung Theme Park | `com.samsung.android.themedesigner` | 12 | #54 | — |
| 343 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 12 | #583 | — |
| 344 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 345 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 346 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 12 | #14 | — |
| 347 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 348 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 11 | #399 | — |
| 349 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 350 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 351 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 11 | #605 | — |
| 352 | Canva | `com.canva.editor` | 11 | #1079 | — |
| 353 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 354 | Digital Wellbeing | `com.samsung.android.wellbeing` | 11 | #65 | — |
| 355 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 11 | #33 | — |
| 356 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 11 | #312 | — |
| 357 | EWA: Learn Languages | `com.ewa.ewaapp` | 11 | #444 | — |
| 358 | Financial Times: Business News | `com.ft.news` | 11 | #556 | — |
| 359 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 360 | HeeSay: LGBTQ+ Community | `com.blued.international` | 11 | #562 | — |
| 361 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 362 | Learn Languages with Music | `com.elasthink.lyricstraining` | 11 | #199 | — |
| 363 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 11 | #540 | — |
| 364 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 11 | #517 | — |
| 365 | Pitch Trainer - Ear Training | `com.eartraining.pitchtrainer` | 11 | #462 | — |
| 366 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 11 | #230 | — |
| 367 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 368 | Samsung Cloud | `com.samsung.android.scloud` | 11 | #64 | — |
| 369 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 370 | Speak English with Loora AI | `com.loora.app` | 11 | #347 | — |
| 371 | Speak: Language Learning | `com.selabs.speak` | 11 | #78 | — |
| 372 | Sprechübung | `ai.englishcoach.intensiv` | 11 | #523 | — |
| 373 | Vigloo - Premier Short Dramas | `com.vigloo` | 11 | #652 | — |
| 374 | YouTube for Android TV | `com.google.android.youtube.tv` | 11 | #1069 | — |
| 375 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 10 | #69 | — |
| 376 | Air Explorer | `com.mobile.airexplorer` | 10 | #992 | — |
| 377 | AMap Global | `com.autonavi.minimap` | 10 | #310 | — |
| 378 | Apple Music | `com.apple.android.music` | 10 | #1070 | — |
| 379 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 10 | #532 | — |
| 380 | Bubble Screen Translate | `com.niven.translator` | 10 | #393 | — |
| 381 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 10 | #571 | — |
| 382 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 383 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 10 | #45 | — |
| 384 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 385 | Electrical Calculations | `it.Ettore.calcolielettrici` | 10 | #288 | — |
| 386 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 387 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 388 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 389 | Glovo: Food & Grocery Delivery | `com.glovo` | 10 | #340 | — |
| 390 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 391 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 10 | #400 | — |
| 392 | Metronome Beats | `com.andymstone.metronome` | 10 | #448 | — |
| 393 | Nice Catch | `com.samsung.android.app.goodcatch` | 10 | #56 | — |
| 394 | Node Motion | `com.shallwaystudio.nodemotion` | 10 | #449 | — |
| 395 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 396 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 10 | #333 | — |
| 397 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 10 | #554 | — |
| 398 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 399 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 10 | #48 | — |
| 400 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 10 | #66 | — |
| 401 | Samsung NotiStar | `com.samsung.systemui.notilus` | 10 | #52 | — |
| 402 | Tinder | `com.tinder` | 10 | #1073 | — |
| 403 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 404 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 10 | #553 | — |
| 405 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | — |
| 406 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 407 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 9 | #390 | — |
| 408 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 409 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 410 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 9 | #385 | — |
| 411 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 9 | #84 | — |
| 412 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 413 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 414 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 415 | Display Assistant | `com.samsung.android.displayassistant` | 9 | #51 | — |
| 416 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 9 | #633 | — |
| 417 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 418 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 9 | #71 | — |
| 419 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 9 | #475 | — |
| 420 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 421 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 422 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 423 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | ran |
| 424 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 425 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 426 | Proton VPN | `ch.protonvpn.android` | 9 | #117 | — |
| 427 | PS Remote Play | `com.playstation.remoteplay` | 9 | #182 | — |
| 428 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 9 | #180 | — |
| 429 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 9 | #179 | — |
| 430 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 431 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 432 | Root: Community Chat & Voice | `com.rootapp.mobile` | 9 | #422 | — |
| 433 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 9 | #55 | — |
| 434 | Samsung Food: Meal Planner | `com.foodient.whisk` | 9 | #354 | — |
| 435 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 436 | Samsung Routines + | `com.samsung.android.app.routineplus` | 9 | #50 | — |
| 437 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 438 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 439 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 9 | #580 | — |
| 440 | Tapas – Comics and Novels | `com.tapastic` | 9 | #83 | — |
| 441 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 442 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 9 | #498 | — |
| 443 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 9 | #474 | — |
| 444 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 9 | #429 | — |
| 445 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 446 | VNeID | `com.vnid` | 9 | #294 | — |
| 447 | Waze | `com.waze` | 9 | #114 | — |
| 448 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 8 | #358 | — |
| 449 | Al Quran Indonesia | `com.andi.alquran.id` | 8 | #477 | — |
| 450 | ArduController | `it.Ettore.arducontroller` | 8 | #43 | — |
| 451 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 452 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 8 | #371 | — |
| 453 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 454 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 8 | #53 | — |
| 455 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 456 | Depop - Buy & Sell Clothes | `com.depop` | 8 | #565 | — |
| 457 | Disney+ | `com.disney.disneyplus` | 8 | #1064 | — |
| 458 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 8 | #442 | — |
| 459 | Dunk Shot | `com.ketchapp.dunkshot` | 8 | #625 | — |
| 460 | Electrical Cost | `it.Ettore.spesaelettrica` | 8 | #47 | — |
| 461 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 462 | Govee Home | `com.govee.home` | 8 | #277 | — |
| 463 | Gumtree – Buy & Sell | `com.gumtree.android` | 8 | #216 | — |
| 464 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 465 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 466 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 467 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 8 | #91 | — |
| 468 | Mapy.com | `cz.seznam.mapy` | 8 | #287 | — |
| 469 | MyJio: For Everything Jio | `com.jio.myjio` | 8 | #325 | — |
| 470 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 8 | #344 | — |
| 471 | Nest | `com.nest.android` | 8 | #279 | — |
| 472 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 473 | PaperKnife Plus - PDF Editor | `paperknife.plus` | 8 | #75 | — |
| 474 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 8 | #289 | — |
| 475 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 476 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 8 | #73 | — |
| 477 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 8 | #601 | — |
| 478 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 8 | #63 | — |
| 479 | RaspController | `it.Ettore.raspcontroller` | 8 | #44 | — |
| 480 | Samsung News | `com.samsung.android.app.spage` | 8 | #39 | — |
| 481 | Shuffles by Pinterest | `com.pinterest.shuffles` | 8 | #420 | — |
| 482 | SonarFace | `it.ettoregallina.sonarface` | 8 | #42 | — |
| 483 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 484 | TeraBox | `com.dubox.drive` | 8 | #98 | — |
| 485 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 8 | #87 | — |
| 486 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 487 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 8 | #667 | — |
| 488 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 8 | #124 | — |
| 489 | Voidpet Garden: Mental Health | `com.voidpet` | 8 | #90 | — |
| 490 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 8 | #376 | — |
| 491 | Yoga \| Down Dog | `com.downdogapp` | 8 | #618 | — |
| 492 | Zalo | `com.zing.zalo` | 8 | #1062 | — |
| 493 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 494 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 7 | #278 | — |
| 495 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 496 | Bluetooth Keyboard & Mouse | `io.appground.blek` | 7 | #134 | — |
| 497 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 498 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 7 | #623 | — |
| 499 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 500 | Ethaf إتحاف | `com.ASC.Ethaaf` | 7 | #202 | — |
| 501 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 502 | F-Droid | `org.fdroid.fdroid` | 7 | #35 | — |
| 503 | Find Me Gluten Free | `com.fmgf.free` | 7 | #454 | — |
| 504 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 7 | #528 | — |
| 505 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 506 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 7 | #255 | — |
| 507 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 7 | #263 | — |
| 508 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | — |
| 509 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 7 | #642 | — |
| 510 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 511 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 512 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 513 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 7 | #194 | — |
| 514 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 7 | #46 | — |
| 515 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 516 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 517 | Masterstrap | `com.masterstrap.app` | 7 | #666 | — |
| 518 | Mealbird: Macro Meal Planner | `app.mealbird` | 7 | #395 | — |
| 519 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 7 | #334 | — |
| 520 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 521 | Pentastic | `com.samsung.android.pentastic` | 7 | #67 | — |
| 522 | PlayStation Family | `com.playstation.ohana.android` | 7 | #181 | — |
| 523 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 524 | Prime Video | `com.amazon.avod.thirdpartyclient` | 7 | #1054 | — |
| 525 | PrinterShare | `com.dynamixsoftware.printershare` | 7 | #136 | — |
| 526 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 7 | #219 | — |
| 527 | Randonautica | `com.randonautica.app` | 7 | #296 | — |
| 528 | Samsung Tips | `com.samsung.android.app.tips` | 7 | #59 | — |
| 529 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 530 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 531 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 532 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 533 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 7 | #103 | — |
| 534 | WEBTOON | `com.naver.linewebtoon` | 7 | #1075 | — |
| 535 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 536 | AccuRadio | `com.slipstream.accuradio` | 6 | #86 | — |
| 537 | Alta Daily: Digital AI Closet | `com.alta` | 6 | #218 | — |
| 538 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 6 | #82 | — |
| 539 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 540 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 541 | Google Chrome | `com.android.chrome` | 6 | #256 | — |
| 542 | Grok | `ai.x.grok` | 6 | #1076 | — |
| 543 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 544 | HBO Max | `com.wbd.hbomax` | 6 | #1066 | — |
| 545 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 546 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 547 | lares 4.0 | `it.kseniasecurity.lares4` | 6 | #41 | — |
| 548 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 549 | LightElf | `com.canwin.lightelf` | 6 | #40 | — |
| 550 | McDonald's | `com.mcdonalds.mobileapp` | 6 | #209 | — |
| 551 | NetMirror | `app.netmirror.netmirrornew` | 6 | #359 | — |
| 552 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 6 | #81 | — |
| 553 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 554 | Poweramp | `com.maxmpz.audioplayer` | 6 | #1065 | — |
| 555 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 556 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 557 | Samsung Kids | `com.sec.android.app.kidshome` | 6 | #49 | — |
| 558 | Skool | `com.skool.skoolcommunities` | 6 | #88 | — |
| 559 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 560 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 561 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 562 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 563 | Whicons - White Icon Pack | `com.whicons.iconpack` | 6 | #196 | — |
| 564 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 565 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | — |
| 566 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 567 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 568 | Bumble | `com.bumble.app` | 5 | #25 | — |
| 569 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 570 | F-Droid Basic | `org.fdroid.basic` | 5 | #809 | — |
| 571 | Google Messages | `com.google.android.apps.messaging` | 5 | #1057 | — |
| 572 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 573 | Influenster | `com.influenster` | 5 | #267 | — |
| 574 | INSMART Health | `com.lefu.insmart` | 5 | #170 | — |
| 575 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 576 | JBL Headphones | `jbl.stc.com` | 5 | #240 | — |
| 577 | JioHotstar | `in.startv.hotstar` | 5 | #1074 | — |
| 578 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 5 | #494 | — |
| 579 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 580 | Ninja Arashi 3 | `com.bpg.ninjaarashi3` | 5 | #18 | — |
| 581 | Northern train tickets & times | `org.northernrail.android` | 5 | #271 | — |
| 582 | Pattern Health | `health.pattern.android` | 5 | #150 | — |
| 583 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 5 | #437 | — |
| 584 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 585 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 586 | Samsung Music | `com.sec.android.app.music` | 5 | #1071 | — |
| 587 | Save, earn, thrive with TOTUM | `com.totum.student` | 5 | #38 | — |
| 588 | Score! Hero | `com.firsttouchgames.story` | 5 | #665 | — |
| 589 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 590 | SoundCloud | `com.soundcloud.android` | 5 | #1059 | — |
| 591 | Speech Recognition & Synthesis | `com.google.android.tts` | 5 | #121 | — |
| 592 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 5 | #201 | — |
| 593 | Telegram | `org.telegram.messenger` | 5 | #1060 | — |
| 594 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 595 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 596 | The Hindu: India & World News | `com.mobstac.thehindu` | 5 | #351 | — |
| 597 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 5 | #10 | — |
| 598 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 5 | #423 | — |
| 599 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 5 | #6 | — |
| 600 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 5 | #79 | — |
| 601 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 602 | Wink | `com.meitu.wink` | 5 | #31 | — |
| 603 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 604 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 605 | AdGuard | `com.adguard.android` | 4 | #23 | — |
| 606 | APKMirror Installer | `com.apkmirror.helper.prod` | 4 | #140 | — |
| 607 | DramaBox | `com.storymatrix.drama` | 4 | #1049 | — |
| 608 | Google | `com.google.android.googlequicksearchbox` | 4 | #364 | — |
| 609 | iPusnas | `mam.reader.ipusnas` | 4 | #595 | — |
| 610 | LINE | `jp.naver.line.android` | 4 | #20 | — |
| 611 | MEGA | `mega.privacy.android.app` | 4 | #26 | — |
| 612 | MovieBox TV | `com.community.mbox.tv` | 4 | #1042 | — |
| 613 | Pinterest | `com.pinterest` | 4 | #1041 | — |
| 614 | Screen Translate | `com.spaceship.screen.textcopy` | 4 | #297 | — |
| 615 | ScreenZen | `com.screenzen` | 4 | #127 | — |
| 616 | TIDAL | `com.aspiro.tidal` | 4 | #1046 | — |
| 617 | TradingView | `com.tradingview.tradingviewapp` | 4 | #854 | — |
| 618 | VK Video | `com.vk.vkvideo` | 4 | #3 | — |
| 619 | YouTube TV | `com.google.android.apps.youtube.unplugged` | 4 | #1068 | — |
| 620 | ZEE5 (Android TV) | `com.graymatrix.did` | 4 | #1052 | — |
| 621 | 1DM+ | `idm.internet.download.manager.plus` | 3 | #7 | — |
| 622 | Android Auto | `com.google.android.projection.gearhead` | 3 | #15 | — |
| 623 | Anghami | `com.anghami` | 3 | #131 | — |
| 624 | Angry Birds 2 | `com.rovio.baba` | 3 | #991 | — |
| 625 | atvTools | `dev.vodik7.atvtools` | 3 | #1058 | — |
| 626 | BandLab | `com.bandlab.bandlab` | 3 | #1051 | — |
| 627 | CamScanner | `com.intsig.camscanner` | 3 | #100 | — |
| 628 | Coddy | `tech.coddy.coddyapp` | 3 | #104 | — |
| 629 | Cronometer | `com.cronometer.android.gold` | 3 | #30 | — |
| 630 | Deezer | `deezer.android.app` | 3 | #1045 | — |
| 631 | DramaWave | `com.dramawave.app` | 3 | #1061 | — |
| 632 | Facebook Lite | `com.facebook.lite` | 3 | #1043 | — |
| 633 | Flipkart | `com.flipkart.android` | 3 | #363 | — |
| 634 | Gmail | `com.google.android.gm` | 3 | #1044 | — |
| 635 | Life360 | `com.life360.android.safetymapd` | 3 | #106 | — |
| 636 | Minecraft | `com.mojang.minecraftpe` | 3 | #1055 | — |
| 637 | MX Player Pro | `com.mxtech.videoplayer.pro` | 3 | #19 | — |
| 638 | My Talking Tom 2 | `com.outfit7.mytalkingtom2` | 3 | #1047 | — |
| 639 | Netflix (Android TV) | `com.netflix.ninja` | 3 | #1053 | — |
| 640 | Niagara Launcher | `bitpit.launcher` | 3 | #901 | — |
| 641 | Pdb | `pdb.app` | 3 | #11 | — |
| 642 | Plague Inc. | `com.miniclip.plagueinc` | 3 | #807 | — |
| 643 | ReadEra | `org.readera` | 3 | #119 | — |
| 644 | Samsung Notes | `com.samsung.android.app.notes` | 3 | #107 | — |
| 645 | Sensu | `com.piyush.pie` | 3 | #759 | — |
| 646 | Shadow Fight 2 | `com.nekki.shadowfight` | 3 | #1039 | — |
| 647 | SonyLIV (Android TV) | `com.sonyliv` | 3 | #1063 | — |
| 648 | Spotify (TV) | `com.spotify.tv.android` | 3 | #112 | — |
| 649 | Stremio Android TV | `com.stremio.one` | 3 | #1056 | — |
| 650 | Suno | `com.suno.android` | 3 | #1038 | — |
| 651 | UNO | `com.matteljv.uno` | 3 | #1040 | — |
| 652 | VSCO | `com.vsco.cam` | 3 | #1050 | — |
| 653 | Yandex Music | `ru.yandex.music` | 3 | #1048 | — |
| 654 | YouTube VR | `com.google.android.apps.youtube.vr.oculus` | 3 | #27 | — |
| 655 | Zedge Wallpapers & Ringtones | `net.zedge.android` | 3 | #663 | — |
<!-- AI_PATCH_RANKING_END -->