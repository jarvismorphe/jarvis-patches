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
| 1 | Spotify | `com.spotify.music` | 628 | #566 | — |
| 2 | AdGuard VPN — private proxy | `com.adguard.vpn` | 405 | #646 | — |
| 3 | Obsidian | `md.obsidian` | 274 | #183 | — |
| 4 | 8 Ball Pool | `com.miniclip.eightballpool` | 266 | #482 | — |
| 5 | Balatro | `com.playstack.balatro.android` | 246 | #570 | ran |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 234 | #563 | ran |
| 7 | DeepL Translate | `com.deepl.mobiletranslator` | 230 | #387 | — |
| 8 | FL Studio Mobile | `com.imageline.FLM` | 225 | #568 | — |
| 9 | Geometry Dash | `com.robtopx.geometryjump` | 207 | #551 | ran |
| 10 | Steam | `com.valvesoftware.android.steam.community` | 186 | #283 | — |
| 11 | MediaFire | `com.mediafire.android` | 185 | #389 | — |
| 12 | Glassify: Widgets & Themes | `com.mahmoudzadah.glassifywidgets` | 178 | #600 | ran |
| 13 | Google Drive | `com.google.android.apps.docs` | 174 | #273 | — |
| 14 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 172 | #487 | — |
| 15 | Signal Private Messenger | `org.thoughtcrime.securesms` | 164 | #379 | — |
| 16 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 161 | #262 | — |
| 17 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 160 | #525 | ran |
| 18 | TP-Link Tapo | `com.tplink.iot` | 160 | #620 | ran |
| 19 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 159 | #274 | — |
| 20 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 155 | #413 | — |
| 21 | Google Translate | `com.google.android.apps.translate` | 148 | #337 | — |
| 22 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 144 | #427 | — |
| 23 | Temp Mail - Temporary Email | `com.tempmail` | 142 | #352 | — |
| 24 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 140 | #440 | ran |
| 25 | Truecaller | `com.truecaller` | 139 | #369 | — |
| 26 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 138 | #560 | — |
| 27 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 133 | #490 | — |
| 28 | WhatsApp | `com.whatsapp` | 131 | #500 | — |
| 29 | BitLife - Life Simulator | `com.candywriter.bitlife` | 130 | #512 | — |
| 30 | Google Lens | `com.google.ar.lens` | 130 | #248 | — |
| 31 | Blinkit: Groceries & more | `com.grofers.customerapp` | 127 | #630 | — |
| 32 | Grindr - Gay Dating & Chat | `com.grindrapp.android` | 126 | #588 | — |
| 33 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 121 | #355 | — |
| 34 | Snapseed | `com.niksoftware.snapseed` | 121 | #299 | — |
| 35 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 116 | #631 | — |
| 36 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 113 | #574 | — |
| 37 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 107 | #402 | — |
| 38 | AdGuard Mail & Temp Mail | `com.adguard.email` | 106 | #613 | — |
| 39 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 104 | #439 | — |
| 40 | Files by Google | `com.google.android.apps.nbu.files` | 103 | #360 | — |
| 41 | YouTube Studio | `com.google.android.apps.youtube.creator` | 99 | #391 | — |
| 42 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 97 | #519 | — |
| 43 | Snapchat | `com.snapchat.android` | 96 | #128 | — |
| 44 | Dead Cells | `com.playdigious.deadcells.mobile` | 95 | #435 | — |
| 45 | Notion: AI Workspace | `notion.id` | 94 | #290 | — |
| 46 | Character AI: Chat, Talk, Text | `ai.character.app` | 93 | #507 | — |
| 47 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 92 | #397 | — |
| 48 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 87 | #241 | — |
| 49 | Google Assistant | `com.google.android.apps.googleassistant` | 86 | #233 | — |
| 50 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 85 | #626 | — |
| 51 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 85 | #189 | ran |
| 52 | Readest: EPUB & PDF Reader | `com.bilingify.readest` | 82 | #412 | ran |
| 53 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 81 | #491 | ran |
| 54 | Wallpaper Engine | `io.wallpaperengine.weclient` | 80 | #185 | ran |
| 55 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 79 | #479 | ran |
| 56 | TuneIn Radio: Music & Sports | `tunein.player` | 78 | #455 | — |
| 57 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 78 | #495 | ran |
| 58 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 59 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 77 | #576 | — |
| 60 | Udemy - Online Courses | `com.udemy.android` | 77 | #168 | — |
| 61 | Google Keep - Notes and lists | `com.google.android.keep` | 76 | #272 | — |
| 62 | Zomato: Food Delivery & Dining | `com.application.zomato` | 75 | #628 | — |
| 63 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 64 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 72 | #577 | — |
| 65 | Aloha Browser - Private VPN | `com.aloha.browser` | 71 | #619 | — |
| 66 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 71 | #597 | — |
| 67 | Brawl Stars | `com.supercell.brawlstars` | 70 | #425 | — |
| 68 | Google Docs | `com.google.android.apps.docs.editors.docs` | 70 | #252 | — |
| 69 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 70 | #587 | — |
| 70 | Wallpapers | `com.google.android.apps.wallpaper` | 70 | #416 | — |
| 71 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 67 | #608 | — |
| 72 | Ludo King® | `com.ludo.king` | 67 | #377 | — |
| 73 | Photoroom: AI Photo & Video | `com.photoroom.app` | 66 | #539 | — |
| 74 | Uber: Rides, eats, hotels | `com.ubercab` | 66 | #346 | — |
| 75 | Google Meet | `com.google.android.apps.tachyon` | 63 | #596 | — |
| 76 | Netflix | `com.netflix.mediaclient` | 61 | #396 | — |
| 77 | addy.io | `host.stjin.anonaddy` | 60 | #323 | — |
| 78 | Getcontact | `app.source.getcontact` | 60 | #634 | — |
| 79 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 60 | #314 | — |
| 80 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 59 | #481 | — |
| 81 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 59 | #538 | — |
| 82 | Shopee MY: No Shipping Fee | `com.shopee.my` | 58 | #611 | — |
| 83 | TDM: Files Download Manager | `com.tdm.manager` | 58 | #582 | — |
| 84 | Automatic Tag Editor | `com.fillobotto.mp3tagger` | 57 | #372 | — |
| 85 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 57 | #599 | — |
| 86 | Stumble Guys | `com.kitkagames.fallbuddies` | 57 | #367 | — |
| 87 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 88 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 54 | #593 | — |
| 89 | Google Earth | `com.google.earth` | 54 | #245 | — |
| 90 | Xiaomi Home | `com.xiaomi.smarthome` | 54 | #380 | — |
| 91 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 54 | #629 | — |
| 92 | Gallery | `com.google.android.apps.photosgo` | 53 | #235 | — |
| 93 | Kagi | `com.kagi.search` | 53 | #322 | — |
| 94 | Mobolist: Phone Prices & Specs | `com.mobolist` | 53 | #586 | — |
| 95 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 53 | #514 | — |
| 96 | Coursera: Grow your career | `org.coursera.android` | 52 | #176 | — |
| 97 | Google Home | `com.google.android.apps.chromecast.app` | 51 | #286 | — |
| 98 | BALL x PIT | `com.devolverdigital.ballxpit` | 50 | #522 | — |
| 99 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 50 | #433 | — |
| 100 | Canva | `com.canva.editor` | 49 | #471 | — |
| 101 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 49 | #591 | — |
| 102 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 48 | #524 | — |
| 103 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 48 | #210 | — |
| 104 | Oxford Dictionary & Thesaurus | `com.mobisystems.msdict.embedded.wireless.oxford.dictionaryofenglish` | 48 | #502 | — |
| 105 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 48 | #285 | — |
| 106 | Steam Link | `com.valvesoftware.steamlink` | 48 | #284 | — |
| 107 | Vinted: Shop & sell pre-loved | `fr.vinted` | 48 | #426 | ran |
| 108 | Google Tasks | `com.google.android.apps.tasks` | 47 | #243 | — |
| 109 | KMPlayer - All Video Player | `com.kmplayer` | 46 | #615 | — |
| 110 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 46 | #506 | — |
| 111 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 112 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 46 | #635 | — |
| 113 | Anker soundcore | `com.oceanwing.soundcore` | 45 | #430 | — |
| 114 | Qobuz: Music & Editorial | `com.qobuz.music` | 44 | #419 | — |
| 115 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 43 | #386 | — |
| 116 | Blitzer.de PRO | `de.blitzer.plus` | 43 | #465 | — |
| 117 | Google Cloud | `com.google.android.apps.cloudconsole` | 43 | #232 | — |
| 118 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 43 | #567 | — |
| 119 | Evo Pop | `com.zeptolab.evopop` | 42 | #110 | — |
| 120 | Amazon Kindle: Reading App | `com.amazon.kindle` | 41 | #220 | — |
| 121 | Calculator | `com.google.android.calculator` | 41 | #234 | — |
| 122 | Google’s Find Hub | `com.google.android.apps.adm` | 41 | #251 | — |
| 123 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 41 | #513 | — |
| 124 | Instant Mail - disposable mail | `com.temporary.email.pro` | 40 | #643 | — |
| 125 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 40 | #499 | — |
| 126 | Felicity Music Player (Trial) | `app.simple.felicity` | 39 | #627 | — |
| 127 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 39 | #353 | — |
| 128 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 39 | #624 | — |
| 129 | rednote | `com.xingin.xhs` | 39 | #378 | — |
| 130 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 39 | #155 | — |
| 131 | 魔法使いの夜 | `com.aniplex.mahoyo` | 39 | #293 | — |
| 132 | Grow Empire: Rome | `com.empire.grow.rome` | 38 | #143 | — |
| 133 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 38 | #342 | — |
| 134 | The Catapult | `com.byv.TheCatapult` | 38 | #141 | — |
| 135 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 37 | #589 | — |
| 136 | Clock | `com.google.android.deskclock` | 37 | #362 | — |
| 137 | Crunchyroll | `com.crunchyroll.crunchyroid` | 37 | #253 | — |
| 138 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 37 | #622 | — |
| 139 | HoYoLAB | `com.mihoyo.hoyolab` | 37 | #316 | — |
| 140 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 37 | #384 | — |
| 141 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 142 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 36 | #648 | — |
| 143 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 36 | #250 | — |
| 144 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 36 | #555 | — |
| 145 | Brain Out®: Can you pass it? | `com.mind.quiz.brain.out` | 35 | #547 | — |
| 146 | Friday Night Funkin' | `me.funkin.fnf` | 35 | #559 | — |
| 147 | Google Classroom | `com.google.android.apps.classroom` | 35 | #249 | — |
| 148 | Locus Map Outdoor Navigation | `menion.android.locus` | 35 | #446 | — |
| 149 | Readle: Learn Languages Daily | `com.langster.languages` | 35 | #480 | — |
| 150 | Aurora Store (gitlab version) | `com.aurora.store` | 34 | #68 | — |
| 151 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 34 | #404 | — |
| 152 | Indeed Job Search | `com.indeed.android.jobsearch` | 34 | #206 | — |
| 153 | Last.fm | `fm.last.android` | 34 | #308 | — |
| 154 | METROV Launcher | `com.tuzkituan.metrov` | 34 | #473 | — |
| 155 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 33 | #529 | — |
| 156 | MovieBox TV | `com.community.mbox.tv` | 33 | #22 | — |
| 157 | Poweramp | `com.maxmpz.audioplayer` | 33 | #28 | — |
| 158 | stats.fm for Spotify | `dev.netlob.spotistats` | 33 | #167 | — |
| 159 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 32 | #443 | — |
| 160 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 32 | #557 | — |
| 161 | HelloTalk - Learn Languages | `com.hellotalk` | 32 | #409 | — |
| 162 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 32 | #406 | — |
| 163 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 32 | #149 | — |
| 164 | Slice & Dice | `com.com.tann.dice` | 32 | #503 | — |
| 165 | VSCO | `com.vsco.cam` | 32 | #29 | — |
| 166 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 167 | zFont 3 - Emoji & Font Changer | `com.htetznaing.zfont2` | 32 | #341 | — |
| 168 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 169 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 170 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 31 | #175 | — |
| 171 | MAPS.ME: Offline maps GPS Nav | `com.mapswithme.maps.pro` | 31 | #349 | — |
| 172 | Meta AI | `com.facebook.stella` | 31 | #109 | — |
| 173 | RaiPlay | `it.rainet` | 31 | #459 | — |
| 174 | Redact: Delete Tweets & Posts | `dev.redact.app` | 31 | #431 | — |
| 175 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 31 | #301 | — |
| 176 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 177 | Zalo | `com.zing.zalo` | 30 | #116 | — |
| 178 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 30 | #34 | — |
| 179 | Aloha Browser (Beta) | `com.alohamobile.browser` | 29 | #453 | — |
| 180 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 29 | #331 | — |
| 181 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 29 | #492 | — |
| 182 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 29 | #350 | — |
| 183 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 29 | #370 | — |
| 184 | Any.do - To do list & Calendar | `com.anydo` | 28 | #585 | — |
| 185 | Simply Piano: Learn Piano Fast | `com.joytunes.simplypiano` | 28 | #173 | — |
| 186 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 28 | #418 | — |
| 187 | Airbrush: Face & Photo Editor | `com.magicv.airbrush` | 27 | #537 | — |
| 188 | ChatGPT | `com.openai.chatgpt` | 27 | #428 | — |
| 189 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 190 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 27 | #489 | — |
| 191 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 192 | Shopee Indonesia | `com.shopee.id` | 27 | #505 | — |
| 193 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 27 | #644 | — |
| 194 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 27 | #510 | — |
| 195 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 27 | #238 | — |
| 196 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 26 | #520 | — |
| 197 | Google Chat | `com.google.android.apps.dynamite` | 26 | #239 | — |
| 198 | Health Connect | `com.google.android.apps.healthdata` | 26 | #246 | — |
| 199 | MemeOS Enhancer: for HyperOS | `en.hyperosdownloader` | 26 | #604 | — |
| 200 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 26 | #146 | — |
| 201 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 26 | #147 | — |
| 202 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 26 | #302 | — |
| 203 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 26 | #632 | — |
| 204 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 26 | #122 | — |
| 205 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 26 | #221 | — |
| 206 | StoryGraph | `com.thestorygraph.thestorygraph` | 26 | #159 | — |
| 207 | Apple Music | `com.apple.android.music` | 25 | #135 | — |
| 208 | Bingers: TV & Movie Tracker | `app.bingers` | 25 | #636 | — |
| 209 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 25 | #464 | — |
| 210 | Forum, a Facebook app | `com.facebook.ember` | 25 | #317 | — |
| 211 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 25 | #496 | — |
| 212 | Loklok：HD Movie&TV | `com.risa.umbra` | 25 | #486 | — |
| 213 | Nintendo Switch App | `com.nintendo.znca` | 25 | #184 | — |
| 214 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 25 | #254 | — |
| 215 | Vice 6 Companion | `com.vice6.companion` | 25 | #298 | — |
| 216 | Vidio: Sports, Movies, Series | `com.vidio.android` | 25 | #527 | — |
| 217 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 24 | #469 | — |
| 218 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 24 | #606 | — |
| 219 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 220 | Google Go | `com.google.android.apps.searchlite` | 24 | #236 | — |
| 221 | Google Slides | `com.google.android.apps.docs.editors.slides` | 24 | #244 | — |
| 222 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 24 | #515 | — |
| 223 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 24 | #174 | ran |
| 224 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 24 | #516 | — |
| 225 | V380 Pro | `com.macrovideo.v380pro` | 24 | #488 | — |
| 226 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 23 | #401 | — |
| 227 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 23 | #501 | — |
| 228 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 229 | JioHotstar | `in.startv.hotstar` | 23 | #291 | — |
| 230 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 23 | #590 | — |
| 231 | OldRoll - Vintage Film Camera | `com.accordion.analogcam` | 23 | #602 | — |
| 232 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 23 | #307 | — |
| 233 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 23 | #92 | — |
| 234 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 23 | #229 | — |
| 235 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 22 | #511 | — |
| 236 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 237 | Radio Garden | `com.jonathanpuckey.radiogarden` | 22 | #160 | — |
| 238 | Starbucks | `com.starbucks.mobilecard` | 22 | #616 | — |
| 239 | Fable: Track & Discuss Books | `co.fable.fable` | 21 | #203 | — |
| 240 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 21 | #383 | — |
| 241 | Mango Languages Learning | `com.mango.android` | 21 | #410 | — |
| 242 | Plato: Fun Multiplayer Games | `com.plato.android` | 21 | #530 | — |
| 243 | Samsung Members | `com.samsung.android.voc` | 21 | #228 | — |
| 244 | Shopee: Mua Sắm Online | `com.shopee.vn` | 21 | #303 | — |
| 245 | Zero Cleaner: clear cache | `com.redsoft.zerocleaner` | 21 | #452 | — |
| 246 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 20 | #485 | — |
| 247 | eFHUB™ 27 | `com.nova.peshub22` | 20 | #543 | — |
| 248 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 20 | #470 | — |
| 249 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 20 | #414 | — |
| 250 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 20 | #309 | — |
| 251 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 20 | #526 | — |
| 252 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 20 | #225 | — |
| 253 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 254 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 255 | Widget Pro | `com.ayman.widget` | 20 | #598 | — |
| 256 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 19 | #260 | — |
| 257 | Google Family Link | `com.google.android.apps.kids.familylink` | 19 | #247 | — |
| 258 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 19 | #509 | — |
| 259 | Link to Windows | `com.microsoft.appmanager` | 19 | #125 | — |
| 260 | Microsoft Authenticator | `com.azure.authenticator` | 19 | #133 | — |
| 261 | Microsoft Translator | `com.microsoft.translator` | 19 | #188 | — |
| 262 | mymind | `com.mymind.access` | 19 | #304 | — |
| 263 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 264 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 19 | #345 | — |
| 265 | UNiDAYS: Student Coupons | `com.myunidays` | 19 | #637 | — |
| 266 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 19 | #451 | — |
| 267 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 268 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 18 | #330 | — |
| 269 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 18 | #434 | — |
| 270 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 18 | #546 | — |
| 271 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 18 | #237 | — |
| 272 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 273 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 274 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 275 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 18 | #398 | — |
| 276 | Preply: Language lessons | `com.preply` | 18 | #212 | — |
| 277 | Carrion | `com.devolverdigital.carrion` | 17 | #497 | — |
| 278 | Chord ai - learn any song | `com.chordai` | 17 | #456 | — |
| 279 | Cookie Clicker | `org.dashnet.cookieclicker` | 17 | #572 | — |
| 280 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 17 | #450 | — |
| 281 | Forest: Stay Focused | `cc.forestapp` | 17 | #295 | — |
| 282 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 17 | #224 | — |
| 283 | HiNative - Language Learning | `com.lang8.hinative` | 17 | #204 | — |
| 284 | Homescapes | `com.playrix.homescapes` | 17 | #343 | — |
| 285 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 286 | italki: learn any language | `com.italki.app` | 17 | #270 | — |
| 287 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 17 | #447 | — |
| 288 | Moises: The Musician's AI App | `ai.moises` | 17 | #139 | — |
| 289 | Remote Gamepad | `com.remotegamepad` | 17 | #594 | — |
| 290 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 17 | #32 | — |
| 291 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 292 | Falou - Fast language learning | `com.moymer.falou` | 16 | #80 | — |
| 293 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 16 | #332 | — |
| 294 | Netto plus | `com.valuephone.vpnetto` | 16 | #373 | — |
| 295 | SHEIN-Shopping Online | `com.zzkko` | 16 | #392 | — |
| 296 | Stimuler AI: English Fluency | `com.stimuler` | 16 | #478 | — |
| 297 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 16 | #14 | — |
| 298 | Whering:Digital Closet Stylist | `com.whering.app` | 16 | #483 | — |
| 299 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 16 | #99 | — |
| 300 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 301 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 15 | #45 | — |
| 302 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 303 | Electrical Calculations | `it.Ettore.calcolielettrici` | 15 | #288 | — |
| 304 | Kik — Messaging & Chat App | `kik.android` | 15 | #457 | — |
| 305 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 15 | #57 | — |
| 306 | Shopee: Black Friday 2026 | `com.shopee.br` | 15 | #468 | — |
| 307 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 15 | #328 | — |
| 308 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 309 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 15 | #518 | — |
| 310 | Too Good To Go: End Food Waste | `com.app.tgtg` | 15 | #158 | — |
| 311 | AlfredCamera Home Security app | `com.ivuu` | 14 | #441 | — |
| 312 | Atoms - from Atomic Habits | `app.getatoms.android` | 14 | #198 | — |
| 313 | DuoCards - Vocabulary Builder | `com.duocards.app` | 14 | #407 | — |
| 314 | Electrical Cost | `it.Ettore.spesaelettrica` | 14 | #47 | — |
| 315 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 316 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 317 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 318 | Google Messages | `com.google.android.apps.messaging` | 14 | #108 | — |
| 319 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 14 | #381 | — |
| 320 | Hik-Connect - for End User | `com.connect.enduser` | 14 | #36 | — |
| 321 | Meta Horizon | `com.oculus.twilight` | 14 | #335 | — |
| 322 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 14 | #258 | — |
| 323 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 324 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 14 | #311 | — |
| 325 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 14 | #318 | — |
| 326 | ArduController | `it.Ettore.arducontroller` | 13 | #43 | — |
| 327 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 328 | Calculator | `com.miui.calculator` | 13 | #438 | — |
| 329 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 330 | German Dictionary for Learners | `de.verbformen.app` | 13 | #463 | — |
| 331 | Grok | `ai.x.grok` | 13 | #338 | — |
| 332 | Home Connect | `com.bshg.homeconnect.android.release` | 13 | #37 | — |
| 333 | JioGames: Play Cloud Games | `com.jio.jiogames` | 13 | #161 | — |
| 334 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 13 | #461 | — |
| 335 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 13 | #614 | — |
| 336 | Music Speed Changer | `com.smp.musicspeed` | 13 | #542 | — |
| 337 | My Stocks Portfolio | `co.peeksoft.stocks` | 13 | #647 | — |
| 338 | Oura | `com.ouraring.oura` | 13 | #163 | — |
| 339 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 13 | #432 | — |
| 340 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 13 | #289 | — |
| 341 | RaspController | `it.Ettore.raspcontroller` | 13 | #44 | — |
| 342 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 343 | SonarFace | `it.ettoregallina.sonarface` | 13 | #42 | — |
| 344 | SoundCloud | `com.soundcloud.android` | 13 | #111 | — |
| 345 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 13 | #583 | — |
| 346 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 347 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 348 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 12 | #403 | — |
| 349 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 12 | #399 | — |
| 350 | Anonymous Chat / AnonChat | `io.anonchat` | 12 | #336 | — |
| 351 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 352 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 353 | Compress Image Size KB MB | `com.iloveimg` | 12 | #321 | — |
| 354 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 12 | #33 | — |
| 355 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 12 | #312 | — |
| 356 | Financial Times: Business News | `com.ft.news` | 12 | #556 | — |
| 357 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 358 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 12 | #46 | — |
| 359 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 360 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 361 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 12 | #259 | — |
| 362 | Samsung Sound | `com.sec.android.av.samsungsound` | 12 | #223 | — |
| 363 | Samsung Theme Park | `com.samsung.android.themedesigner` | 12 | #54 | — |
| 364 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 365 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 366 | WEBTOON | `com.naver.linewebtoon` | 12 | #324 | — |
| 367 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 368 | YouTube for Android TV | `com.google.android.youtube.tv` | 12 | #130 | — |
| 369 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 11 | #69 | — |
| 370 | AMap Global | `com.autonavi.minimap` | 11 | #310 | — |
| 371 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 372 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 373 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 11 | #605 | — |
| 374 | Bubble Screen Translate | `com.niven.translator` | 11 | #393 | — |
| 375 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 376 | Digital Wellbeing | `com.samsung.android.wellbeing` | 11 | #65 | — |
| 377 | EWA: Learn Languages | `com.ewa.ewaapp` | 11 | #444 | — |
| 378 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 379 | HeeSay: LGBTQ+ Community | `com.blued.international` | 11 | #562 | — |
| 380 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 381 | lares 4.0 | `it.kseniasecurity.lares4` | 11 | #41 | — |
| 382 | Learn Languages with Music | `com.elasthink.lyricstraining` | 11 | #199 | — |
| 383 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 11 | #540 | — |
| 384 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 385 | Pitch Trainer - Ear Training | `com.eartraining.pitchtrainer` | 11 | #462 | — |
| 386 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 11 | #230 | — |
| 387 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 388 | Samsung Cloud | `com.samsung.android.scloud` | 11 | #64 | — |
| 389 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 11 | #48 | — |
| 390 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 391 | Samsung Music | `com.sec.android.app.music` | 11 | #242 | — |
| 392 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 393 | Speak English with Loora AI | `com.loora.app` | 11 | #347 | — |
| 394 | Speak: Language Learning | `com.selabs.speak` | 11 | #78 | — |
| 395 | Sprechübung | `ai.englishcoach.intensiv` | 11 | #523 | — |
| 396 | Vigloo - Premier Short Dramas | `com.vigloo` | 11 | #652 | — |
| 397 | Air Explorer | `com.mobile.airexplorer` | 10 | #992 | — |
| 398 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 10 | #532 | — |
| 399 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 10 | #571 | — |
| 400 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 401 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 402 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 403 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 404 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 405 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 10 | #633 | — |
| 406 | Glovo: Food & Grocery Delivery | `com.glovo` | 10 | #340 | — |
| 407 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 408 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 409 | LightElf | `com.canwin.lightelf` | 10 | #40 | — |
| 410 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 10 | #400 | — |
| 411 | Metronome Beats | `com.andymstone.metronome` | 10 | #448 | — |
| 412 | Minecraft | `com.mojang.minecraftpe` | 10 | #102 | — |
| 413 | Nice Catch | `com.samsung.android.app.goodcatch` | 10 | #56 | — |
| 414 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 415 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 10 | #180 | — |
| 416 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 10 | #333 | — |
| 417 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 10 | #554 | — |
| 418 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 419 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 10 | #66 | — |
| 420 | Samsung NotiStar | `com.samsung.systemui.notilus` | 10 | #52 | — |
| 421 | Shadow Fight 2 | `com.nekki.shadowfight` | 10 | #97 | — |
| 422 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 423 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 10 | #553 | — |
| 424 | Waze | `com.waze` | 10 | #114 | — |
| 425 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | — |
| 426 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 427 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 9 | #358 | — |
| 428 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 9 | #390 | — |
| 429 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 430 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 431 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 9 | #385 | — |
| 432 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 9 | #84 | — |
| 433 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 9 | #53 | — |
| 434 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 435 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 436 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 437 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 9 | #623 | — |
| 438 | Display Assistant | `com.samsung.android.displayassistant` | 9 | #51 | — |
| 439 | F-Droid | `org.fdroid.fdroid` | 9 | #35 | — |
| 440 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 441 | HBO Max | `com.wbd.hbomax` | 9 | #126 | — |
| 442 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 9 | #71 | — |
| 443 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 444 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 445 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 446 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | ran |
| 447 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 448 | PaperKnife Plus - PDF Editor | `paperknife.plus` | 9 | #75 | — |
| 449 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 450 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 9 | #601 | — |
| 451 | Proton VPN | `ch.protonvpn.android` | 9 | #117 | — |
| 452 | PS Remote Play | `com.playstation.remoteplay` | 9 | #182 | — |
| 453 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 9 | #179 | — |
| 454 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 455 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 456 | Root: Community Chat & Voice | `com.rootapp.mobile` | 9 | #422 | — |
| 457 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 9 | #55 | — |
| 458 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 459 | Samsung Routines + | `com.samsung.android.app.routineplus` | 9 | #50 | — |
| 460 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 461 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 462 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 9 | #580 | — |
| 463 | Tapas – Comics and Novels | `com.tapastic` | 9 | #83 | — |
| 464 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 465 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 9 | #498 | — |
| 466 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 9 | #474 | — |
| 467 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 9 | #667 | — |
| 468 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 9 | #429 | — |
| 469 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 470 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 471 | VNeID | `com.vnid` | 9 | #294 | — |
| 472 | Al Quran Indonesia | `com.andi.alquran.id` | 8 | #477 | — |
| 473 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 474 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 8 | #371 | — |
| 475 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 476 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 477 | Depop - Buy & Sell Clothes | `com.depop` | 8 | #565 | — |
| 478 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 8 | #442 | — |
| 479 | Dunk Shot | `com.ketchapp.dunkshot` | 8 | #625 | — |
| 480 | Ethaf إتحاف | `com.ASC.Ethaaf` | 8 | #202 | — |
| 481 | F-Droid Basic | `org.fdroid.basic` | 8 | #809 | — |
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
| 496 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 497 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 8 | #73 | — |
| 498 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 8 | #63 | — |
| 499 | Samsung News | `com.samsung.android.app.spage` | 8 | #39 | — |
| 500 | Shuffles by Pinterest | `com.pinterest.shuffles` | 8 | #420 | — |
| 501 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 502 | Suno | `com.suno.android` | 8 | #123 | — |
| 503 | TeraBox | `com.dubox.drive` | 8 | #98 | — |
| 504 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 8 | #87 | — |
| 505 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 506 | Voidpet Garden: Mental Health | `com.voidpet` | 8 | #90 | — |
| 507 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 8 | #376 | — |
| 508 | Yoga \| Down Dog | `com.downdogapp` | 8 | #618 | — |
| 509 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 510 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 7 | #278 | — |
| 511 | BandLab | `com.bandlab.bandlab` | 7 | #76 | — |
| 512 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 513 | Bluetooth Keyboard & Mouse | `io.appground.blek` | 7 | #134 | — |
| 514 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 515 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 516 | Disney+ | `com.disney.disneyplus` | 7 | #120 | — |
| 517 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 518 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 519 | Find Me Gluten Free | `com.fmgf.free` | 7 | #454 | — |
| 520 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 7 | #528 | — |
| 521 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 522 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 7 | #255 | — |
| 523 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 7 | #263 | — |
| 524 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | — |
| 525 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 7 | #642 | — |
| 526 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 527 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 528 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 529 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 7 | #194 | — |
| 530 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 531 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 532 | Masterstrap | `com.masterstrap.app` | 7 | #666 | — |
| 533 | Mealbird: Macro Meal Planner | `app.mealbird` | 7 | #395 | — |
| 534 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 535 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 536 | Pentastic | `com.samsung.android.pentastic` | 7 | #67 | — |
| 537 | PlayStation Family | `com.playstation.ohana.android` | 7 | #181 | — |
| 538 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 539 | PrinterShare | `com.dynamixsoftware.printershare` | 7 | #136 | — |
| 540 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 7 | #219 | — |
| 541 | Randonautica | `com.randonautica.app` | 7 | #296 | — |
| 542 | Samsung Tips | `com.samsung.android.app.tips` | 7 | #59 | — |
| 543 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 544 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 545 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 546 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 547 | Telegram | `org.telegram.messenger` | 7 | #113 | — |
| 548 | TIDAL | `com.aspiro.tidal` | 7 | #9 | — |
| 549 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 7 | #103 | — |
| 550 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 7 | #10 | — |
| 551 | Veicolo | `it.talimac.veicolo` | 7 | #1314 | — |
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
| 572 | Samsung Kids | `com.sec.android.app.kidshome` | 6 | #49 | — |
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
| 588 | Bumble | `com.bumble.app` | 5 | #25 | — |
| 589 | DramaBox | `com.storymatrix.drama` | 5 | #21 | — |
| 590 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 591 | Gmail | `com.google.android.gm` | 5 | #5 | — |
| 592 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 593 | Influenster | `com.influenster` | 5 | #267 | — |
| 594 | INSMART Health | `com.lefu.insmart` | 5 | #170 | — |
| 595 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 596 | JBL Headphones | `jbl.stc.com` | 5 | #240 | — |
| 597 | MX Player Pro | `com.mxtech.videoplayer.pro` | 5 | #19 | — |
| 598 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 5 | #494 | — |
| 599 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 600 | Ninja Arashi 3 | `com.bpg.ninjaarashi3` | 5 | #18 | — |
| 601 | Northern train tickets & times | `org.northernrail.android` | 5 | #271 | — |
| 602 | Opera Browser | `com.opera.browser` | 5 | #1266 | — |
| 603 | Pattern Health | `health.pattern.android` | 5 | #150 | — |
| 604 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 5 | #437 | — |
| 605 | Pinterest | `com.pinterest` | 5 | #758 | — |
| 606 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 607 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 608 | Score! Hero | `com.firsttouchgames.story` | 5 | #665 | — |
| 609 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 610 | SonyLIV (Android TV) | `com.sonyliv` | 5 | #118 | — |
| 611 | Speech Recognition & Synthesis | `com.google.android.tts` | 5 | #121 | — |
| 612 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 5 | #201 | — |
| 613 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 614 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 615 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 5 | #423 | — |
| 616 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 5 | #6 | — |
| 617 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 618 | Wink | `com.meitu.wink` | 5 | #31 | — |
| 619 | Yandex Music | `ru.yandex.music` | 5 | #16 | — |
| 620 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 621 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 622 | AdGuard | `com.adguard.android` | 4 | #23 | — |
| 623 | APKMirror Installer | `com.apkmirror.helper.prod` | 4 | #140 | — |
| 624 | DramaWave | `com.dramawave.app` | 4 | #115 | — |
| 625 | Facebook Lite | `com.facebook.lite` | 4 | #4 | — |
| 626 | Google | `com.google.android.googlequicksearchbox` | 4 | #364 | — |
| 627 | iPusnas | `mam.reader.ipusnas` | 4 | #595 | — |
| 628 | LINE | `jp.naver.line.android` | 4 | #20 | — |
| 629 | MEGA | `mega.privacy.android.app` | 4 | #26 | — |
| 630 | Samsung Keyboard | `com.samsung.android.honeyboard` | 4 | #1221 | — |
| 631 | Screen Translate | `com.spaceship.screen.textcopy` | 4 | #297 | — |
| 632 | ScreenZen | `com.screenzen` | 4 | #127 | — |
| 633 | Stick War: Legacy | `com.maxgames.stickwarlegacy` | 4 | #1313 | — |
| 634 | Tinder | `com.tinder` | 4 | #269 | — |
| 635 | TradingView | `com.tradingview.tradingviewapp` | 4 | #854 | — |
| 636 | VK Video | `com.vk.vkvideo` | 4 | #3 | — |
| 637 | 1DM+ | `idm.internet.download.manager.plus` | 3 | #7 | — |
| 638 | All Video Downloader & Ace Player | `videoplayer.videodownloader.downloader` | 3 | #1315 | — |
| 639 | Android Auto | `com.google.android.projection.gearhead` | 3 | #15 | — |
| 640 | Anghami | `com.anghami` | 3 | #131 | — |
| 641 | Angry Birds 2 | `com.rovio.baba` | 3 | #991 | — |
| 642 | Apple TV | `com.apple.atve.androidtv.appletv` | 3 | #1267 | — |
| 643 | CamScanner | `com.intsig.camscanner` | 3 | #100 | — |
| 644 | Chess.com | `com.chess` | 3 | #1316 | — |
| 645 | Coddy | `tech.coddy.coddyapp` | 3 | #104 | — |
| 646 | Cronometer | `com.cronometer.android.gold` | 3 | #30 | — |
| 647 | Flipkart | `com.flipkart.android` | 3 | #363 | — |
| 648 | Life360 | `com.life360.android.safetymapd` | 3 | #106 | — |
| 649 | My Talking Tom 2 | `com.outfit7.mytalkingtom2` | 3 | #1002 | ran |
| 650 | Netflix (Android TV) | `com.netflix.ninja` | 3 | #96 | — |
| 651 | Niagara Launcher | `bitpit.launcher` | 3 | #901 | — |
| 652 | Pdb | `pdb.app` | 3 | #11 | — |
| 653 | Plague Inc. | `com.miniclip.plagueinc` | 3 | #807 | — |
| 654 | ReadEra | `org.readera` | 3 | #119 | — |
| 655 | Samsung Notes | `com.samsung.android.app.notes` | 3 | #107 | — |
| 656 | Sensu | `com.piyush.pie` | 3 | #759 | — |
| 657 | Spotify (TV) | `com.spotify.tv.android` | 3 | #112 | — |
| 658 | Stremio Android TV | `com.stremio.one` | 3 | #105 | — |
| 659 | Video Player All Format | `video.player.videoplayer` | 3 | #1174 | — |
| 660 | YouTube VR | `com.google.android.apps.youtube.vr.oculus` | 3 | #27 | — |
| 661 | Zedge Wallpapers & Ringtones | `net.zedge.android` | 3 | #663 | — |
<!-- AI_PATCH_RANKING_END -->