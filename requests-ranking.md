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
| 1 | AdGuard VPN — private proxy | `com.adguard.vpn` | 396 | #646 | — |
| 2 | Spotify | `com.spotify.music` | 316 | #1312 | — |
| 3 | Obsidian | `md.obsidian` | 264 | #183 | — |
| 4 | 8 Ball Pool | `com.miniclip.eightballpool` | 261 | #482 | — |
| 5 | Balatro | `com.playstack.balatro.android` | 243 | #570 | ran |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 230 | #563 | ran |
| 7 | DeepL Translate | `com.deepl.mobiletranslator` | 224 | #387 | — |
| 8 | FL Studio Mobile | `com.imageline.FLM` | 223 | #568 | — |
| 9 | Geometry Dash | `com.robtopx.geometryjump` | 205 | #551 | ran |
| 10 | Instagram Lite | `com.instagram.lite` | 194 | #436 | — |
| 11 | MediaFire | `com.mediafire.android` | 184 | #389 | — |
| 12 | Steam | `com.valvesoftware.android.steam.community` | 183 | #283 | — |
| 13 | Glassify: Widgets & Themes | `com.mahmoudzadah.glassifywidgets` | 170 | #600 | ran |
| 14 | Google Drive | `com.google.android.apps.docs` | 170 | #273 | — |
| 15 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 165 | #487 | — |
| 16 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 159 | #525 | ran |
| 17 | Signal Private Messenger | `org.thoughtcrime.securesms` | 159 | #379 | — |
| 18 | TP-Link Tapo | `com.tplink.iot` | 158 | #620 | ran |
| 19 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 156 | #274 | — |
| 20 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 154 | #262 | — |
| 21 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 152 | #413 | — |
| 22 | Google Translate | `com.google.android.apps.translate` | 144 | #337 | — |
| 23 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 143 | #427 | — |
| 24 | Temp Mail - Temporary Email | `com.tempmail` | 140 | #352 | — |
| 25 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 138 | #560 | — |
| 26 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 137 | #440 | ran |
| 27 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 131 | #490 | — |
| 28 | BitLife - Life Simulator | `com.candywriter.bitlife` | 129 | #512 | — |
| 29 | Google Lens | `com.google.ar.lens` | 128 | #248 | — |
| 30 | Blinkit: Groceries & more | `com.grofers.customerapp` | 126 | #630 | — |
| 31 | Grindr - Gay Dating & Chat | `com.grindrapp.android` | 123 | #588 | — |
| 32 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 119 | #355 | — |
| 33 | Snapseed | `com.niksoftware.snapseed` | 118 | #299 | — |
| 34 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 115 | #631 | — |
| 35 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 112 | #574 | — |
| 36 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 106 | #402 | — |
| 37 | Files by Google | `com.google.android.apps.nbu.files` | 103 | #360 | — |
| 38 | AdGuard Mail & Temp Mail | `com.adguard.email` | 101 | #613 | — |
| 39 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 101 | #439 | — |
| 40 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 96 | #519 | — |
| 41 | YouTube Studio | `com.google.android.apps.youtube.creator` | 96 | #391 | — |
| 42 | Dead Cells | `com.playdigious.deadcells.mobile` | 94 | #435 | — |
| 43 | Character AI: Chat, Talk, Text | `ai.character.app` | 93 | #507 | — |
| 44 | Notion: AI Workspace | `notion.id` | 92 | #290 | — |
| 45 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 90 | #397 | — |
| 46 | Google Assistant | `com.google.android.apps.googleassistant` | 85 | #233 | — |
| 47 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 85 | #241 | — |
| 48 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 84 | #626 | — |
| 49 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 82 | #189 | ran |
| 50 | Readest: EPUB & PDF Reader | `com.bilingify.readest` | 79 | #412 | ran |
| 51 | Wallpaper Engine | `io.wallpaperengine.weclient` | 79 | #185 | ran |
| 52 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 79 | #479 | ran |
| 53 | TuneIn Radio: Music & Sports | `tunein.player` | 78 | #455 | — |
| 54 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 78 | #491 | ran |
| 55 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 56 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 76 | #576 | — |
| 57 | Google Keep - Notes and lists | `com.google.android.keep` | 76 | #272 | — |
| 58 | Udemy - Online Courses | `com.udemy.android` | 76 | #168 | — |
| 59 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 76 | #495 | ran |
| 60 | Zomato: Food Delivery & Dining | `com.application.zomato` | 74 | #628 | — |
| 61 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 62 | WhatsApp | `com.whatsapp` | 73 | #1310 | — |
| 63 | Aloha Browser - Private VPN | `com.aloha.browser` | 70 | #619 | — |
| 64 | Google Docs | `com.google.android.apps.docs.editors.docs` | 70 | #252 | — |
| 65 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 70 | #587 | — |
| 66 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 70 | #577 | — |
| 67 | Brawl Stars | `com.supercell.brawlstars` | 69 | #425 | — |
| 68 | Wallpapers | `com.google.android.apps.wallpaper` | 68 | #416 | — |
| 69 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 67 | #597 | — |
| 70 | Ludo King® | `com.ludo.king` | 66 | #377 | — |
| 71 | Photoroom: AI Photo & Video | `com.photoroom.app` | 66 | #539 | — |
| 72 | Uber: Rides, eats, hotels | `com.ubercab` | 66 | #346 | — |
| 73 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 65 | #608 | — |
| 74 | Google Meet | `com.google.android.apps.tachyon` | 63 | #596 | — |
| 75 | Getcontact | `app.source.getcontact` | 60 | #634 | — |
| 76 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 59 | #481 | — |
| 77 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 58 | #314 | — |
| 78 | addy.io | `host.stjin.anonaddy` | 57 | #323 | — |
| 79 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 57 | #538 | — |
| 80 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 57 | #599 | — |
| 81 | Shopee MY: No Shipping Fee | `com.shopee.my` | 57 | #611 | — |
| 82 | TDM: Files Download Manager | `com.tdm.manager` | 57 | #582 | — |
| 83 | Stumble Guys | `com.kitkagames.fallbuddies` | 56 | #367 | — |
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
| 94 | Kagi | `com.kagi.search` | 51 | #322 | — |
| 95 | BALL x PIT | `com.devolverdigital.ballxpit` | 50 | #522 | — |
| 96 | Google Home | `com.google.android.apps.chromecast.app` | 50 | #286 | — |
| 97 | Netflix | `com.netflix.mediaclient` | 49 | #1308 | — |
| 98 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 49 | #591 | — |
| 99 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 48 | #524 | — |
| 100 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 48 | #210 | — |
| 101 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 48 | #433 | — |
| 102 | Oxford Dictionary & Thesaurus | `com.mobisystems.msdict.embedded.wireless.oxford.dictionaryofenglish` | 47 | #502 | — |
| 103 | Vinted: Shop & sell pre-loved | `fr.vinted` | 47 | #426 | ran |
| 104 | Google Tasks | `com.google.android.apps.tasks` | 46 | #243 | — |
| 105 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 46 | #506 | — |
| 106 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 46 | #285 | — |
| 107 | Steam Link | `com.valvesoftware.steamlink` | 46 | #284 | — |
| 108 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 109 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 46 | #635 | — |
| 110 | Anker soundcore | `com.oceanwing.soundcore` | 45 | #430 | — |
| 111 | KMPlayer - All Video Player | `com.kmplayer` | 44 | #615 | — |
| 112 | Qobuz: Music & Editorial | `com.qobuz.music` | 44 | #419 | — |
| 113 | Google Cloud | `com.google.android.apps.cloudconsole` | 43 | #232 | — |
| 114 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 43 | #567 | — |
| 115 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 42 | #386 | — |
| 116 | Evo Pop | `com.zeptolab.evopop` | 42 | #110 | — |
| 117 | Amazon Kindle: Reading App | `com.amazon.kindle` | 41 | #220 | — |
| 118 | Blitzer.de PRO | `de.blitzer.plus` | 41 | #465 | — |
| 119 | Calculator | `com.google.android.calculator` | 41 | #234 | — |
| 120 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 41 | #513 | — |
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
| 131 | Clock | `com.google.android.deskclock` | 37 | #362 | — |
| 132 | HoYoLAB | `com.mihoyo.hoyolab` | 37 | #316 | — |
| 133 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 37 | #384 | — |
| 134 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 135 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 36 | #589 | — |
| 136 | Felicity Music Player (Trial) | `app.simple.felicity` | 36 | #627 | — |
| 137 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 36 | #250 | — |
| 138 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 36 | #342 | — |
| 139 | Friday Night Funkin' | `me.funkin.fnf` | 35 | #559 | — |
| 140 | Google Classroom | `com.google.android.apps.classroom` | 35 | #249 | — |
| 141 | MovieBox | `com.community.oneroom` | 35 | #1311 | — |
| 142 | Readle: Learn Languages Daily | `com.langster.languages` | 35 | #480 | — |
| 143 | Tap To Translate Screen | `com.tap_to_translate.snap_translate` | 35 | #365 | — |
| 144 | Brain Out®: Can you pass it? | `com.mind.quiz.brain.out` | 34 | #547 | — |
| 145 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 34 | #404 | — |
| 146 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 34 | #648 | — |
| 147 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 34 | #622 | — |
| 148 | Indeed Job Search | `com.indeed.android.jobsearch` | 34 | #206 | — |
| 149 | Last.fm | `fm.last.android` | 34 | #308 | — |
| 150 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 34 | #555 | — |
| 151 | Locus Map Outdoor Navigation | `menion.android.locus` | 33 | #446 | — |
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
| 164 | METROV Launcher | `com.tuzkituan.metrov` | 31 | #473 | — |
| 165 | RaiPlay | `it.rainet` | 31 | #459 | — |
| 166 | Redact: Delete Tweets & Posts | `dev.redact.app` | 31 | #431 | — |
| 167 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 31 | #301 | — |
| 168 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 169 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 30 | #529 | — |
| 170 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 30 | #406 | — |
| 171 | Aloha Browser (Beta) | `com.alohamobile.browser` | 29 | #453 | — |
| 172 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 29 | #492 | — |
| 173 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 29 | #350 | — |
| 174 | Meta AI | `com.facebook.stella` | 29 | #109 | — |
| 175 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 29 | #149 | — |
| 176 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 29 | #370 | — |
| 177 | Any.do - To do list & Calendar | `com.anydo` | 28 | #585 | — |
| 178 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 28 | #331 | — |
| 179 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 28 | #418 | — |
| 180 | Truecaller | `com.truecaller` | 28 | #1307 | — |
| 181 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 28 | #34 | — |
| 182 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 183 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 27 | #489 | — |
| 184 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 185 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 27 | #510 | — |
| 186 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 27 | #238 | — |
| 187 | Airbrush: Face & Photo Editor | `com.magicv.airbrush` | 26 | #537 | — |
| 188 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 26 | #520 | — |
| 189 | Google Chat | `com.google.android.apps.dynamite` | 26 | #239 | — |
| 190 | MemeOS Enhancer: for HyperOS | `en.hyperosdownloader` | 26 | #604 | — |
| 191 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 26 | #146 | — |
| 192 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 26 | #302 | — |
| 193 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 26 | #632 | — |
| 194 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 26 | #221 | — |
| 195 | Simply Piano: Learn Piano Fast | `com.joytunes.simplypiano` | 26 | #173 | — |
| 196 | StoryGraph | `com.thestorygraph.thestorygraph` | 26 | #159 | — |
| 197 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 26 | #644 | — |
| 198 | Bingers: TV & Movie Tracker | `app.bingers` | 25 | #636 | — |
| 199 | ChatGPT | `com.openai.chatgpt` | 25 | #428 | — |
| 200 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 25 | #464 | — |
| 201 | Forum, a Facebook app | `com.facebook.ember` | 25 | #317 | — |
| 202 | Health Connect | `com.google.android.apps.healthdata` | 25 | #246 | — |
| 203 | Nintendo Switch App | `com.nintendo.znca` | 25 | #184 | — |
| 204 | Vidio: Sports, Movies, Series | `com.vidio.android` | 25 | #527 | — |
| 205 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 24 | #469 | — |
| 206 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 207 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 24 | #496 | — |
| 208 | Google Go | `com.google.android.apps.searchlite` | 24 | #236 | — |
| 209 | Google Slides | `com.google.android.apps.docs.editors.slides` | 24 | #244 | — |
| 210 | Loklok：HD Movie&TV | `com.risa.umbra` | 24 | #486 | — |
| 211 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 24 | #147 | — |
| 212 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 24 | #515 | — |
| 213 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 24 | #122 | — |
| 214 | Shopee Indonesia | `com.shopee.id` | 24 | #505 | — |
| 215 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 24 | #174 | ran |
| 216 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 24 | #516 | — |
| 217 | Vice 6 Companion | `com.vice6.companion` | 24 | #298 | — |
| 218 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 23 | #401 | — |
| 219 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 23 | #606 | — |
| 220 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 23 | #501 | — |
| 221 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 222 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 23 | #590 | — |
| 223 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 23 | #254 | — |
| 224 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 23 | #307 | — |
| 225 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 23 | #92 | — |
| 226 | V380 Pro | `com.macrovideo.v380pro` | 23 | #488 | — |
| 227 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 22 | #511 | — |
| 228 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 229 | OldRoll - Vintage Film Camera | `com.accordion.analogcam` | 22 | #602 | — |
| 230 | Snapchat | `com.snapchat.android` | 22 | #1297 | — |
| 231 | Starbucks | `com.starbucks.mobilecard` | 22 | #616 | — |
| 232 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 22 | #229 | — |
| 233 | Fable: Track & Discuss Books | `co.fable.fable` | 21 | #203 | — |
| 234 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 21 | #383 | — |
| 235 | Mango Languages Learning | `com.mango.android` | 21 | #410 | — |
| 236 | Plato: Fun Multiplayer Games | `com.plato.android` | 21 | #530 | — |
| 237 | Shopee: Mua Sắm Online | `com.shopee.vn` | 21 | #303 | — |
| 238 | Zero Cleaner: clear cache | `com.redsoft.zerocleaner` | 21 | #452 | — |
| 239 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 20 | #485 | — |
| 240 | eFHUB™ 27 | `com.nova.peshub22` | 20 | #543 | — |
| 241 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 20 | #470 | — |
| 242 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 20 | #414 | — |
| 243 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 20 | #309 | — |
| 244 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 20 | #526 | — |
| 245 | Radio Garden | `com.jonathanpuckey.radiogarden` | 20 | #160 | — |
| 246 | Samsung Members | `com.samsung.android.voc` | 20 | #228 | — |
| 247 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 248 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 249 | Google Family Link | `com.google.android.apps.kids.familylink` | 19 | #247 | — |
| 250 | Link to Windows | `com.microsoft.appmanager` | 19 | #125 | — |
| 251 | Microsoft Translator | `com.microsoft.translator` | 19 | #188 | — |
| 252 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 253 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 19 | #225 | — |
| 254 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 19 | #345 | — |
| 255 | UNiDAYS: Student Coupons | `com.myunidays` | 19 | #637 | — |
| 256 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 19 | #451 | — |
| 257 | Widget Pro | `com.ayman.widget` | 19 | #598 | — |
| 258 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 259 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 18 | #330 | — |
| 260 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 18 | #546 | — |
| 261 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 18 | #260 | — |
| 262 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 18 | #237 | — |
| 263 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 264 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 18 | #509 | — |
| 265 | Microsoft Authenticator | `com.azure.authenticator` | 18 | #133 | — |
| 266 | mymind | `com.mymind.access` | 18 | #304 | — |
| 267 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 268 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 269 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 18 | #398 | — |
| 270 | Preply: Language lessons | `com.preply` | 18 | #212 | — |
| 271 | Carrion | `com.devolverdigital.carrion` | 17 | #497 | — |
| 272 | Chord ai - learn any song | `com.chordai` | 17 | #456 | — |
| 273 | Cookie Clicker | `org.dashnet.cookieclicker` | 17 | #572 | — |
| 274 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 17 | #450 | — |
| 275 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 17 | #434 | — |
| 276 | HiNative - Language Learning | `com.lang8.hinative` | 17 | #204 | — |
| 277 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 278 | italki: learn any language | `com.italki.app` | 17 | #270 | — |
| 279 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 17 | #447 | — |
| 280 | Remote Gamepad | `com.remotegamepad` | 17 | #594 | — |
| 281 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 282 | Falou - Fast language learning | `com.moymer.falou` | 16 | #80 | — |
| 283 | Forest: Stay Focused | `cc.forestapp` | 16 | #295 | — |
| 284 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 16 | #224 | — |
| 285 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 16 | #332 | — |
| 286 | Homescapes | `com.playrix.homescapes` | 16 | #343 | — |
| 287 | Moises: The Musician's AI App | `ai.moises` | 16 | #139 | — |
| 288 | Netto plus | `com.valuephone.vpnetto` | 16 | #373 | — |
| 289 | SHEIN-Shopping Online | `com.zzkko` | 16 | #392 | — |
| 290 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 16 | #32 | — |
| 291 | Stimuler AI: English Fluency | `com.stimuler` | 16 | #478 | — |
| 292 | Whering:Digital Closet Stylist | `com.whering.app` | 16 | #483 | — |
| 293 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 16 | #99 | — |
| 294 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 295 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 296 | Crunchyroll | `com.crunchyroll.crunchyroid` | 15 | #1302 | — |
| 297 | Kik — Messaging & Chat App | `kik.android` | 15 | #457 | — |
| 298 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 15 | #57 | — |
| 299 | Shopee: Black Friday 2026 | `com.shopee.br` | 15 | #468 | — |
| 300 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 15 | #328 | — |
| 301 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 302 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 15 | #518 | — |
| 303 | Too Good To Go: End Food Waste | `com.app.tgtg` | 15 | #158 | — |
| 304 | AlfredCamera Home Security app | `com.ivuu` | 14 | #441 | — |
| 305 | Atoms - from Atomic Habits | `app.getatoms.android` | 14 | #198 | — |
| 306 | DuoCards - Vocabulary Builder | `com.duocards.app` | 14 | #407 | — |
| 307 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 308 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 309 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 310 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 14 | #381 | — |
| 311 | Hik-Connect - for End User | `com.connect.enduser` | 14 | #36 | — |
| 312 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 14 | #258 | — |
| 313 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 314 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 14 | #311 | — |
| 315 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 14 | #318 | — |
| 316 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 317 | Calculator | `com.miui.calculator` | 13 | #438 | — |
| 318 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 319 | German Dictionary for Learners | `de.verbformen.app` | 13 | #463 | — |
| 320 | Home Connect | `com.bshg.homeconnect.android.release` | 13 | #37 | — |
| 321 | JioGames: Play Cloud Games | `com.jio.jiogames` | 13 | #161 | — |
| 322 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 13 | #461 | — |
| 323 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 13 | #614 | — |
| 324 | Meta Horizon | `com.oculus.twilight` | 13 | #335 | — |
| 325 | Music Speed Changer | `com.smp.musicspeed` | 13 | #542 | — |
| 326 | My Stocks Portfolio | `co.peeksoft.stocks` | 13 | #647 | — |
| 327 | Oura | `com.ouraring.oura` | 13 | #163 | — |
| 328 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 13 | #432 | — |
| 329 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 13 | #583 | — |
| 330 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 331 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 13 | #14 | — |
| 332 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 333 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 12 | #403 | — |
| 334 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 12 | #399 | — |
| 335 | Anonymous Chat / AnonChat | `io.anonchat` | 12 | #336 | — |
| 336 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 337 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 338 | Compress Image Size KB MB | `com.iloveimg` | 12 | #321 | — |
| 339 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 12 | #312 | — |
| 340 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 341 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 342 | Resplash - Wallpapers | `com.b_lam.resplash` | 12 | #415 | — |
| 343 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 12 | #259 | — |
| 344 | Samsung Sound | `com.sec.android.av.samsungsound` | 12 | #223 | — |
| 345 | Samsung Theme Park | `com.samsung.android.themedesigner` | 12 | #54 | — |
| 346 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 347 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 348 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 349 | AMap Global | `com.autonavi.minimap` | 11 | #310 | — |
| 350 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 351 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 352 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 11 | #605 | — |
| 353 | Canva | `com.canva.editor` | 11 | #1309 | — |
| 354 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 355 | Digital Wellbeing | `com.samsung.android.wellbeing` | 11 | #65 | — |
| 356 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 11 | #33 | — |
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
| 374 | YouTube for Android TV | `com.google.android.youtube.tv` | 11 | #1299 | — |
| 375 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 10 | #69 | — |
| 376 | Air Explorer | `com.mobile.airexplorer` | 10 | #992 | — |
| 377 | Apple Music | `com.apple.android.music` | 10 | #1300 | — |
| 378 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 10 | #532 | — |
| 379 | Bubble Screen Translate | `com.niven.translator` | 10 | #393 | — |
| 380 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 10 | #571 | — |
| 381 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 382 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 10 | #45 | — |
| 383 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 384 | Electrical Calculations | `it.Ettore.calcolielettrici` | 10 | #288 | — |
| 385 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 386 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 387 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 388 | Glovo: Food & Grocery Delivery | `com.glovo` | 10 | #340 | — |
| 389 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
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
| 400 | Samsung Food: Meal Planner | `com.foodient.whisk` | 10 | #354 | — |
| 401 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 10 | #66 | — |
| 402 | Samsung NotiStar | `com.samsung.systemui.notilus` | 10 | #52 | — |
| 403 | Tinder | `com.tinder` | 10 | #1303 | — |
| 404 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 405 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 10 | #553 | — |
| 406 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | — |
| 407 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 408 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 9 | #390 | — |
| 409 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 410 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 411 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 9 | #385 | — |
| 412 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 9 | #84 | — |
| 413 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 414 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 415 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 416 | Disney+ | `com.disney.disneyplus` | 9 | #1294 | — |
| 417 | Display Assistant | `com.samsung.android.displayassistant` | 9 | #51 | — |
| 418 | Electrical Cost | `it.Ettore.spesaelettrica` | 9 | #47 | — |
| 419 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 9 | #633 | — |
| 420 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 421 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 9 | #71 | — |
| 422 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 423 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 424 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 425 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | ran |
| 426 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 427 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 428 | Proton VPN | `ch.protonvpn.android` | 9 | #117 | — |
| 429 | PS Remote Play | `com.playstation.remoteplay` | 9 | #182 | — |
| 430 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 9 | #180 | — |
| 431 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 9 | #179 | — |
| 432 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 433 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 434 | Root: Community Chat & Voice | `com.rootapp.mobile` | 9 | #422 | — |
| 435 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 9 | #55 | — |
| 436 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 437 | Samsung Routines + | `com.samsung.android.app.routineplus` | 9 | #50 | — |
| 438 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 439 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 440 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 9 | #580 | — |
| 441 | Tapas – Comics and Novels | `com.tapastic` | 9 | #83 | — |
| 442 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 443 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 9 | #498 | — |
| 444 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 9 | #474 | — |
| 445 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 9 | #667 | — |
| 446 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 9 | #429 | — |
| 447 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 448 | VNeID | `com.vnid` | 9 | #294 | — |
| 449 | Waze | `com.waze` | 9 | #114 | — |
| 450 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 8 | #358 | — |
| 451 | Al Quran Indonesia | `com.andi.alquran.id` | 8 | #477 | — |
| 452 | ArduController | `it.Ettore.arducontroller` | 8 | #43 | — |
| 453 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 454 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 8 | #371 | — |
| 455 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 456 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 8 | #53 | — |
| 457 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 458 | Depop - Buy & Sell Clothes | `com.depop` | 8 | #565 | — |
| 459 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 8 | #623 | — |
| 460 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 8 | #442 | — |
| 461 | Dunk Shot | `com.ketchapp.dunkshot` | 8 | #625 | — |
| 462 | Ethaf إتحاف | `com.ASC.Ethaaf` | 8 | #202 | — |
| 463 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 464 | Govee Home | `com.govee.home` | 8 | #277 | — |
| 465 | Gumtree – Buy & Sell | `com.gumtree.android` | 8 | #216 | — |
| 466 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 467 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 468 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 469 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 8 | #91 | — |
| 470 | Mapy.com | `cz.seznam.mapy` | 8 | #287 | — |
| 471 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 8 | #334 | — |
| 472 | MyJio: For Everything Jio | `com.jio.myjio` | 8 | #325 | — |
| 473 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 8 | #344 | — |
| 474 | Nest | `com.nest.android` | 8 | #279 | — |
| 475 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 476 | PaperKnife Plus - PDF Editor | `paperknife.plus` | 8 | #75 | — |
| 477 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 8 | #289 | — |
| 478 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 479 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 8 | #73 | — |
| 480 | Prime Video | `com.amazon.avod.thirdpartyclient` | 8 | #1284 | — |
| 481 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 8 | #601 | — |
| 482 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 8 | #63 | — |
| 483 | RaspController | `it.Ettore.raspcontroller` | 8 | #44 | — |
| 484 | Samsung News | `com.samsung.android.app.spage` | 8 | #39 | — |
| 485 | Shuffles by Pinterest | `com.pinterest.shuffles` | 8 | #420 | — |
| 486 | SonarFace | `it.ettoregallina.sonarface` | 8 | #42 | — |
| 487 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 488 | TeraBox | `com.dubox.drive` | 8 | #98 | — |
| 489 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 8 | #87 | — |
| 490 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 491 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 8 | #124 | — |
| 492 | Voidpet Garden: Mental Health | `com.voidpet` | 8 | #90 | — |
| 493 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 8 | #376 | — |
| 494 | Yoga \| Down Dog | `com.downdogapp` | 8 | #618 | — |
| 495 | Zalo | `com.zing.zalo` | 8 | #1292 | — |
| 496 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 497 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 7 | #278 | — |
| 498 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 499 | Bluetooth Keyboard & Mouse | `io.appground.blek` | 7 | #134 | — |
| 500 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 501 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 502 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 503 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 504 | F-Droid | `org.fdroid.fdroid` | 7 | #35 | — |
| 505 | Find Me Gluten Free | `com.fmgf.free` | 7 | #454 | — |
| 506 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 7 | #528 | — |
| 507 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 508 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 7 | #255 | — |
| 509 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 7 | #263 | — |
| 510 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | — |
| 511 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 7 | #642 | — |
| 512 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 513 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 514 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 515 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 7 | #194 | — |
| 516 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 7 | #46 | — |
| 517 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 518 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 519 | Masterstrap | `com.masterstrap.app` | 7 | #666 | — |
| 520 | Mealbird: Macro Meal Planner | `app.mealbird` | 7 | #395 | — |
| 521 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 522 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 523 | Pentastic | `com.samsung.android.pentastic` | 7 | #67 | — |
| 524 | PlayStation Family | `com.playstation.ohana.android` | 7 | #181 | — |
| 525 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 526 | PrinterShare | `com.dynamixsoftware.printershare` | 7 | #136 | — |
| 527 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 7 | #219 | — |
| 528 | Randonautica | `com.randonautica.app` | 7 | #296 | — |
| 529 | Samsung Tips | `com.samsung.android.app.tips` | 7 | #59 | — |
| 530 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 531 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 532 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 533 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 534 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 7 | #103 | — |
| 535 | WEBTOON | `com.naver.linewebtoon` | 7 | #1305 | — |
| 536 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 537 | AccuRadio | `com.slipstream.accuradio` | 6 | #86 | — |
| 538 | Alta Daily: Digital AI Closet | `com.alta` | 6 | #218 | — |
| 539 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 540 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 6 | #1083 | — |
| 541 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 542 | Google Chrome | `com.android.chrome` | 6 | #256 | — |
| 543 | Grok | `ai.x.grok` | 6 | #1306 | — |
| 544 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 545 | HBO Max | `com.wbd.hbomax` | 6 | #1296 | — |
| 546 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 547 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 548 | lares 4.0 | `it.kseniasecurity.lares4` | 6 | #41 | — |
| 549 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 550 | LightElf | `com.canwin.lightelf` | 6 | #40 | — |
| 551 | McDonald's | `com.mcdonalds.mobileapp` | 6 | #209 | — |
| 552 | NetMirror | `app.netmirror.netmirrornew` | 6 | #359 | — |
| 553 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 554 | Poweramp | `com.maxmpz.audioplayer` | 6 | #1295 | — |
| 555 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 556 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 557 | Samsung Kids | `com.sec.android.app.kidshome` | 6 | #49 | — |
| 558 | Save, earn, thrive with TOTUM | `com.totum.student` | 6 | #38 | — |
| 559 | Skool | `com.skool.skoolcommunities` | 6 | #88 | — |
| 560 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 561 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 562 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 563 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 564 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 6 | #79 | — |
| 565 | Whicons - White Icon Pack | `com.whicons.iconpack` | 6 | #196 | — |
| 566 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 567 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | — |
| 568 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 569 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 570 | Bumble | `com.bumble.app` | 5 | #25 | — |
| 571 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 572 | F-Droid Basic | `org.fdroid.basic` | 5 | #809 | — |
| 573 | Google Messages | `com.google.android.apps.messaging` | 5 | #1287 | — |
| 574 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 575 | Influenster | `com.influenster` | 5 | #267 | — |
| 576 | INSMART Health | `com.lefu.insmart` | 5 | #170 | — |
| 577 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 578 | JBL Headphones | `jbl.stc.com` | 5 | #240 | — |
| 579 | JioHotstar | `in.startv.hotstar` | 5 | #1304 | — |
| 580 | MovieBox TV | `com.community.mbox.tv` | 5 | #1273 | — |
| 581 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 5 | #494 | — |
| 582 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 583 | Ninja Arashi 3 | `com.bpg.ninjaarashi3` | 5 | #18 | — |
| 584 | Northern train tickets & times | `org.northernrail.android` | 5 | #271 | — |
| 585 | Pattern Health | `health.pattern.android` | 5 | #150 | — |
| 586 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 5 | #437 | — |
| 587 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 588 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 589 | Samsung Music | `com.sec.android.app.music` | 5 | #1301 | — |
| 590 | Score! Hero | `com.firsttouchgames.story` | 5 | #665 | — |
| 591 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 592 | SoundCloud | `com.soundcloud.android` | 5 | #1289 | — |
| 593 | Speech Recognition & Synthesis | `com.google.android.tts` | 5 | #121 | — |
| 594 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 5 | #201 | — |
| 595 | Telegram | `org.telegram.messenger` | 5 | #1290 | — |
| 596 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 597 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 598 | The Hindu: India & World News | `com.mobstac.thehindu` | 5 | #351 | — |
| 599 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 5 | #10 | — |
| 600 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 5 | #423 | — |
| 601 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 5 | #6 | — |
| 602 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 603 | Wink | `com.meitu.wink` | 5 | #31 | — |
| 604 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 605 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 606 | AdGuard | `com.adguard.android` | 4 | #23 | — |
| 607 | APKMirror Installer | `com.apkmirror.helper.prod` | 4 | #140 | — |
| 608 | DramaBox | `com.storymatrix.drama` | 4 | #1281 | — |
| 609 | Google | `com.google.android.googlequicksearchbox` | 4 | #364 | — |
| 610 | iPusnas | `mam.reader.ipusnas` | 4 | #595 | — |
| 611 | LINE | `jp.naver.line.android` | 4 | #20 | — |
| 612 | MEGA | `mega.privacy.android.app` | 4 | #26 | — |
| 613 | Pinterest | `com.pinterest` | 4 | #1272 | — |
| 614 | Screen Translate | `com.spaceship.screen.textcopy` | 4 | #297 | — |
| 615 | ScreenZen | `com.screenzen` | 4 | #127 | — |
| 616 | TIDAL | `com.aspiro.tidal` | 4 | #1277 | — |
| 617 | TradingView | `com.tradingview.tradingviewapp` | 4 | #854 | — |
| 618 | VK Video | `com.vk.vkvideo` | 4 | #3 | — |
| 619 | YouTube TV | `com.google.android.apps.youtube.unplugged` | 4 | #1298 | — |
| 620 | ZEE5 (Android TV) | `com.graymatrix.did` | 4 | #1283 | — |
| 621 | 1DM+ | `idm.internet.download.manager.plus` | 3 | #7 | — |
| 622 | Android Auto | `com.google.android.projection.gearhead` | 3 | #15 | — |
| 623 | Anghami | `com.anghami` | 3 | #131 | — |
| 624 | Angry Birds 2 | `com.rovio.baba` | 3 | #991 | — |
| 625 | Apple TV | `com.apple.atve.androidtv.appletv` | 3 | #1267 | — |
| 626 | atvTools | `dev.vodik7.atvtools` | 3 | #1288 | — |
| 627 | BandLab | `com.bandlab.bandlab` | 3 | #1282 | — |
| 628 | CamScanner | `com.intsig.camscanner` | 3 | #100 | — |
| 629 | Coddy | `tech.coddy.coddyapp` | 3 | #104 | — |
| 630 | Cronometer | `com.cronometer.android.gold` | 3 | #30 | — |
| 631 | Deezer | `deezer.android.app` | 3 | #1276 | — |
| 632 | DramaWave | `com.dramawave.app` | 3 | #1291 | — |
| 633 | Facebook Lite | `com.facebook.lite` | 3 | #1274 | — |
| 634 | Flipkart | `com.flipkart.android` | 3 | #363 | — |
| 635 | Gmail | `com.google.android.gm` | 3 | #1275 | — |
| 636 | Life360 | `com.life360.android.safetymapd` | 3 | #106 | — |
| 637 | Minecraft | `com.mojang.minecraftpe` | 3 | #1285 | — |
| 638 | MX Player Pro | `com.mxtech.videoplayer.pro` | 3 | #19 | — |
| 639 | My Talking Tom 2 | `com.outfit7.mytalkingtom2` | 3 | #1278 | — |
| 640 | Netflix (Android TV) | `com.netflix.ninja` | 3 | #1268 | — |
| 641 | Niagara Launcher | `bitpit.launcher` | 3 | #901 | — |
| 642 | Opera Browser | `com.opera.browser` | 3 | #1266 | — |
| 643 | Pdb | `pdb.app` | 3 | #11 | — |
| 644 | Plague Inc. | `com.miniclip.plagueinc` | 3 | #807 | — |
| 645 | ReadEra | `org.readera` | 3 | #119 | — |
| 646 | Samsung Keyboard | `com.samsung.android.honeyboard` | 3 | #1221 | — |
| 647 | Samsung Notes | `com.samsung.android.app.notes` | 3 | #107 | — |
| 648 | Sensu | `com.piyush.pie` | 3 | #759 | — |
| 649 | Shadow Fight 2 | `com.nekki.shadowfight` | 3 | #1270 | — |
| 650 | SonyLIV (Android TV) | `com.sonyliv` | 3 | #1293 | — |
| 651 | Spotify (TV) | `com.spotify.tv.android` | 3 | #112 | — |
| 652 | Stremio Android TV | `com.stremio.one` | 3 | #1286 | — |
| 653 | Suno | `com.suno.android` | 3 | #1269 | — |
| 654 | UNO | `com.matteljv.uno` | 3 | #1271 | — |
| 655 | Video Player All Format | `video.player.videoplayer` | 3 | #1174 | — |
| 656 | VSCO | `com.vsco.cam` | 3 | #1280 | — |
| 657 | Yandex Music | `ru.yandex.music` | 3 | #1279 | — |
| 658 | YouTube VR | `com.google.android.apps.youtube.vr.oculus` | 3 | #27 | — |
| 659 | Zedge Wallpapers & Ringtones | `net.zedge.android` | 3 | #663 | — |
<!-- AI_PATCH_RANKING_END -->