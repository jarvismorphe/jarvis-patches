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
| 1 | AdGuard VPN — private proxy | `com.adguard.vpn` | 391 | #646 | — |
| 2 | Spotify | `com.spotify.music` | 308 | #945 | — |
| 3 | 8 Ball Pool | `com.miniclip.eightballpool` | 255 | #482 | — |
| 4 | Obsidian | `md.obsidian` | 252 | #183 | — |
| 5 | Balatro | `com.playstack.balatro.android` | 239 | #570 | — |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 227 | #563 | — |
| 7 | DeepL Translate | `com.deepl.mobiletranslator` | 221 | #387 | — |
| 8 | FL Studio Mobile | `com.imageline.FLM` | 218 | #568 | — |
| 9 | Geometry Dash | `com.robtopx.geometryjump` | 201 | #551 | — |
| 10 | Instagram Lite | `com.instagram.lite` | 194 | #436 | — |
| 11 | MediaFire | `com.mediafire.android` | 179 | #389 | — |
| 12 | Steam | `com.valvesoftware.android.steam.community` | 177 | #283 | — |
| 13 | Glassify: Widgets & Themes | `com.mahmoudzadah.glassifywidgets` | 168 | #600 | ran |
| 14 | Google Drive | `com.google.android.apps.docs` | 166 | #273 | — |
| 15 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 163 | #487 | — |
| 16 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 157 | #525 | — |
| 17 | TP-Link Tapo | `com.tplink.iot` | 155 | #620 | — |
| 18 | Signal Private Messenger | `org.thoughtcrime.securesms` | 154 | #379 | — |
| 19 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 151 | #413 | — |
| 20 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 147 | #274 | — |
| 21 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 147 | #262 | — |
| 22 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 138 | #427 | — |
| 23 | Temp Mail - Temporary Email | `com.tempmail` | 137 | #352 | — |
| 24 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 136 | #560 | — |
| 25 | Google Translate | `com.google.android.apps.translate` | 135 | #337 | — |
| 26 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 131 | #490 | — |
| 27 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 131 | #440 | — |
| 28 | BitLife - Life Simulator | `com.candywriter.bitlife` | 127 | #512 | — |
| 29 | Blinkit: Groceries & more | `com.grofers.customerapp` | 126 | #630 | — |
| 30 | Google Lens | `com.google.ar.lens` | 122 | #248 | — |
| 31 | Grindr - Gay Dating & Chat | `com.grindrapp.android` | 121 | #588 | — |
| 32 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 117 | #355 | — |
| 33 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 115 | #631 | — |
| 34 | Snapseed | `com.niksoftware.snapseed` | 114 | #299 | — |
| 35 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 113 | #574 | — |
| 36 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 105 | #402 | — |
| 37 | Files by Google | `com.google.android.apps.nbu.files` | 101 | #360 | — |
| 38 | AdGuard Mail & Temp Mail | `com.adguard.email` | 100 | #613 | — |
| 39 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 100 | #439 | — |
| 40 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 95 | #519 | — |
| 41 | YouTube Studio | `com.google.android.apps.youtube.creator` | 95 | #391 | — |
| 42 | Dead Cells | `com.playdigious.deadcells.mobile` | 93 | #435 | — |
| 43 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 89 | #397 | — |
| 44 | Notion: AI Workspace | `notion.id` | 89 | #290 | — |
| 45 | Character AI: Chat, Talk, Text | `ai.character.app` | 88 | #507 | — |
| 46 | Google Assistant | `com.google.android.apps.googleassistant` | 83 | #233 | — |
| 47 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 83 | #626 | — |
| 48 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 81 | #241 | — |
| 49 | Readest: EPUB & PDF Reader | `com.bilingify.readest` | 79 | #412 | — |
| 50 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 79 | #189 | — |
| 51 | TuneIn Radio: Music & Sports | `tunein.player` | 78 | #455 | — |
| 52 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 78 | #491 | — |
| 53 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | — |
| 54 | Wallpaper Engine | `io.wallpaperengine.weclient` | 77 | #185 | — |
| 55 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 77 | #479 | — |
| 56 | Google Keep - Notes and lists | `com.google.android.keep` | 76 | #272 | — |
| 57 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 75 | #576 | — |
| 58 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 75 | #495 | — |
| 59 | Udemy - Online Courses | `com.udemy.android` | 74 | #168 | — |
| 60 | Zomato: Food Delivery & Dining | `com.application.zomato` | 74 | #628 | — |
| 61 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 62 | Aloha Browser - Private VPN | `com.aloha.browser` | 70 | #619 | — |
| 63 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 70 | #587 | — |
| 64 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 70 | #577 | — |
| 65 | Google Docs | `com.google.android.apps.docs.editors.docs` | 69 | #252 | — |
| 66 | Wallpapers | `com.google.android.apps.wallpaper` | 68 | #416 | — |
| 67 | WhatsApp | `com.whatsapp` | 68 | #943 | — |
| 68 | Brawl Stars | `com.supercell.brawlstars` | 67 | #425 | — |
| 69 | Uber: Rides, eats, hotels | `com.ubercab` | 66 | #346 | — |
| 70 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 65 | #608 | — |
| 71 | Ludo King® | `com.ludo.king` | 64 | #377 | — |
| 72 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 64 | #597 | — |
| 73 | Photoroom: AI Photo & Video | `com.photoroom.app` | 63 | #539 | — |
| 74 | Google Meet | `com.google.android.apps.tachyon` | 62 | #596 | — |
| 75 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 59 | #481 | — |
| 76 | Getcontact | `app.source.getcontact` | 59 | #634 | — |
| 77 | addy.io | `host.stjin.anonaddy` | 57 | #323 | — |
| 78 | Shopee MY: No Shipping Fee | `com.shopee.my` | 57 | #611 | — |
| 79 | TDM: Files Download Manager | `com.tdm.manager` | 57 | #582 | — |
| 80 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 56 | #538 | — |
| 81 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 56 | #599 | — |
| 82 | Stumble Guys | `com.kitkagames.fallbuddies` | 56 | #367 | — |
| 83 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 84 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 55 | #314 | — |
| 85 | Automatic Tag Editor | `com.fillobotto.mp3tagger` | 54 | #372 | — |
| 86 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 54 | #593 | — |
| 87 | Google Earth | `com.google.earth` | 54 | #245 | — |
| 88 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 54 | #629 | — |
| 89 | Gallery | `com.google.android.apps.photosgo` | 53 | #235 | — |
| 90 | Mobolist: Phone Prices & Specs | `com.mobolist` | 53 | #586 | — |
| 91 | Coursera: Grow your career | `org.coursera.android` | 51 | #176 | — |
| 92 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 51 | #514 | — |
| 93 | Xiaomi Home | `com.xiaomi.smarthome` | 51 | #380 | — |
| 94 | BALL x PIT | `com.devolverdigital.ballxpit` | 50 | #522 | — |
| 95 | Kagi | `com.kagi.search` | 50 | #322 | — |
| 96 | Google Home | `com.google.android.apps.chromecast.app` | 48 | #286 | — |
| 97 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 48 | #433 | — |
| 98 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 48 | #591 | — |
| 99 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 46 | #524 | — |
| 100 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 46 | #210 | — |
| 101 | Google Tasks | `com.google.android.apps.tasks` | 46 | #243 | — |
| 102 | Netflix | `com.netflix.mediaclient` | 46 | #941 | — |
| 103 | Oxford Dictionary & Thesaurus | `com.mobisystems.msdict.embedded.wireless.oxford.dictionaryofenglish` | 46 | #502 | — |
| 104 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 105 | Vinted: Shop & sell pre-loved | `fr.vinted` | 46 | #426 | ran |
| 106 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 45 | #506 | — |
| 107 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 45 | #285 | — |
| 108 | Steam Link | `com.valvesoftware.steamlink` | 45 | #284 | — |
| 109 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 45 | #635 | — |
| 110 | Anker soundcore | `com.oceanwing.soundcore` | 44 | #430 | — |
| 111 | Google Cloud | `com.google.android.apps.cloudconsole` | 43 | #232 | — |
| 112 | KMPlayer - All Video Player | `com.kmplayer` | 43 | #615 | — |
| 113 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 42 | #386 | — |
| 114 | Evo Pop | `com.zeptolab.evopop` | 42 | #110 | — |
| 115 | Blitzer.de PRO | `de.blitzer.plus` | 41 | #465 | — |
| 116 | Qobuz: Music & Editorial | `com.qobuz.music` | 41 | #419 | — |
| 117 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 41 | #567 | — |
| 118 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 41 | #513 | — |
| 119 | Calculator | `com.google.android.calculator` | 40 | #234 | — |
| 120 | Instant Mail - disposable mail | `com.temporary.email.pro` | 40 | #643 | — |
| 121 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 39 | #499 | — |
| 122 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 39 | #353 | — |
| 123 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 39 | #624 | — |
| 124 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 39 | #155 | — |
| 125 | Amazon Kindle: Reading App | `com.amazon.kindle` | 38 | #220 | — |
| 126 | Google’s Find Hub | `com.google.android.apps.adm` | 38 | #251 | — |
| 127 | Grow Empire: Rome | `com.empire.grow.rome` | 38 | #143 | — |
| 128 | rednote | `com.xingin.xhs` | 38 | #378 | — |
| 129 | The Catapult | `com.byv.TheCatapult` | 38 | #141 | — |
| 130 | 魔法使いの夜 | `com.aniplex.mahoyo` | 38 | #293 | — |
| 131 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 132 | Felicity Music Player (Trial) | `app.simple.felicity` | 36 | #627 | — |
| 133 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 36 | #250 | — |
| 134 | HoYoLAB | `com.mihoyo.hoyolab` | 36 | #316 | — |
| 135 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 36 | #342 | — |
| 136 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 36 | #384 | — |
| 137 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 35 | #589 | — |
| 138 | Clock | `com.google.android.deskclock` | 35 | #362 | — |
| 139 | MovieBox | `com.community.oneroom` | 35 | #944 | — |
| 140 | Readle: Learn Languages Daily | `com.langster.languages` | 35 | #480 | — |
| 141 | Tap To Translate Screen | `com.tap_to_translate.snap_translate` | 35 | #365 | — |
| 142 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 34 | #404 | — |
| 143 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 34 | #648 | — |
| 144 | Friday Night Funkin' | `me.funkin.fnf` | 34 | #559 | — |
| 145 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 34 | #622 | — |
| 146 | Last.fm | `fm.last.android` | 34 | #308 | — |
| 147 | Brain Out®: Can you pass it? | `com.mind.quiz.brain.out` | 33 | #547 | — |
| 148 | Google Classroom | `com.google.android.apps.classroom` | 33 | #249 | — |
| 149 | Locus Map Outdoor Navigation | `menion.android.locus` | 33 | #446 | — |
| 150 | stats.fm for Spotify | `dev.netlob.spotistats` | 33 | #167 | — |
| 151 | Aurora Store (gitlab version) | `com.aurora.store` | 32 | #68 | — |
| 152 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 32 | #557 | — |
| 153 | Indeed Job Search | `com.indeed.android.jobsearch` | 32 | #206 | — |
| 154 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 32 | #555 | — |
| 155 | Slice & Dice | `com.com.tann.dice` | 32 | #503 | — |
| 156 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 157 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 158 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 31 | #443 | — |
| 159 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 160 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 31 | #175 | — |
| 161 | HelloTalk - Learn Languages | `com.hellotalk` | 31 | #409 | — |
| 162 | RaiPlay | `it.rainet` | 31 | #459 | — |
| 163 | Redact: Delete Tweets & Posts | `dev.redact.app` | 31 | #431 | — |
| 164 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 31 | #301 | — |
| 165 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 166 | zFont 3 - Emoji & Font Changer | `com.htetznaing.zfont2` | 31 | #341 | — |
| 167 | com.pandavpn.androidproxy | `com.pandavpn.androidproxy` | 30 | #17 | — |
| 168 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 30 | #406 | — |
| 169 | MAPS.ME: Offline maps GPS Nav | `com.mapswithme.maps.pro` | 30 | #349 | — |
| 170 | METROV Launcher | `com.tuzkituan.metrov` | 30 | #473 | — |
| 171 | Aloha Browser (Beta) | `com.alohamobile.browser` | 29 | #453 | — |
| 172 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 29 | #529 | — |
| 173 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 29 | #350 | — |
| 174 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 29 | #149 | — |
| 175 | Any.do - To do list & Calendar | `com.anydo` | 28 | #585 | — |
| 176 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 28 | #492 | — |
| 177 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 28 | #418 | — |
| 178 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 28 | #370 | — |
| 179 | Truecaller | `com.truecaller` | 28 | #940 | — |
| 180 | Meta AI | `com.facebook.stella` | 27 | #109 | — |
| 181 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 182 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 183 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 27 | #510 | — |
| 184 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 27 | #238 | — |
| 185 | Airbrush: Face & Photo Editor | `com.magicv.airbrush` | 26 | #537 | — |
| 186 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 26 | #331 | — |
| 187 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 26 | #520 | — |
| 188 | Google Chat | `com.google.android.apps.dynamite` | 26 | #239 | — |
| 189 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 26 | #489 | — |
| 190 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 26 | #302 | — |
| 191 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 26 | #221 | — |
| 192 | StoryGraph | `com.thestorygraph.thestorygraph` | 26 | #159 | — |
| 193 | ChatGPT | `com.openai.chatgpt` | 25 | #428 | — |
| 194 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 25 | #464 | — |
| 195 | Forum, a Facebook app | `com.facebook.ember` | 25 | #317 | — |
| 196 | MemeOS Enhancer: for HyperOS | `en.hyperosdownloader` | 25 | #604 | — |
| 197 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 25 | #632 | — |
| 198 | Simply Piano: Learn Piano Fast | `com.joytunes.simplypiano` | 25 | #173 | — |
| 199 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 25 | #644 | — |
| 200 | Vidio: Sports, Movies, Series | `com.vidio.android` | 25 | #527 | — |
| 201 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 25 | #34 | — |
| 202 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 24 | #469 | — |
| 203 | Bingers: TV & Movie Tracker | `app.bingers` | 24 | #636 | — |
| 204 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 205 | Google Go | `com.google.android.apps.searchlite` | 24 | #236 | — |
| 206 | Google Slides | `com.google.android.apps.docs.editors.slides` | 24 | #244 | — |
| 207 | Health Connect | `com.google.android.apps.healthdata` | 24 | #246 | — |
| 208 | Loklok：HD Movie&TV | `com.risa.umbra` | 24 | #486 | — |
| 209 | Shopee Indonesia | `com.shopee.id` | 24 | #505 | — |
| 210 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 24 | #516 | — |
| 211 | Vice 6 Companion | `com.vice6.companion` | 24 | #298 | — |
| 212 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 23 | #606 | — |
| 213 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 23 | #501 | — |
| 214 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 215 | Nintendo Switch App | `com.nintendo.znca` | 23 | #184 | — |
| 216 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 23 | #254 | — |
| 217 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 23 | #515 | — |
| 218 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 23 | #122 | — |
| 219 | V380 Pro | `com.macrovideo.v380pro` | 23 | #488 | — |
| 220 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 22 | #511 | — |
| 221 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 22 | #401 | — |
| 222 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 223 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 22 | #496 | — |
| 224 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 22 | #146 | — |
| 225 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 22 | #147 | — |
| 226 | OldRoll - Vintage Film Camera | `com.accordion.analogcam` | 22 | #602 | — |
| 227 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 22 | #307 | — |
| 228 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 22 | #174 | — |
| 229 | Snapchat | `com.snapchat.android` | 22 | #930 | — |
| 230 | Starbucks | `com.starbucks.mobilecard` | 22 | #616 | — |
| 231 | Fable: Track & Discuss Books | `co.fable.fable` | 21 | #203 | — |
| 232 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 21 | #383 | — |
| 233 | Mango Languages Learning | `com.mango.android` | 21 | #410 | — |
| 234 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 21 | #590 | — |
| 235 | Plato: Fun Multiplayer Games | `com.plato.android` | 21 | #530 | — |
| 236 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 21 | #92 | — |
| 237 | Shopee: Mua Sắm Online | `com.shopee.vn` | 21 | #303 | — |
| 238 | Zero Cleaner: clear cache | `com.redsoft.zerocleaner` | 21 | #452 | — |
| 239 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 20 | #485 | — |
| 240 | eFHUB™ 27 | `com.nova.peshub22` | 20 | #543 | — |
| 241 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 20 | #470 | — |
| 242 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 20 | #414 | — |
| 243 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 20 | #309 | — |
| 244 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 20 | #526 | — |
| 245 | Samsung Members | `com.samsung.android.voc` | 20 | #228 | — |
| 246 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 247 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 248 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 20 | #229 | — |
| 249 | Microsoft Translator | `com.microsoft.translator` | 19 | #188 | — |
| 250 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 251 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 19 | #225 | — |
| 252 | UNiDAYS: Student Coupons | `com.myunidays` | 19 | #637 | — |
| 253 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 19 | #451 | — |
| 254 | Widget Pro | `com.ayman.widget` | 19 | #598 | — |
| 255 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 256 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 18 | #330 | — |
| 257 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 18 | #546 | — |
| 258 | Google Family Link | `com.google.android.apps.kids.familylink` | 18 | #247 | — |
| 259 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 18 | #237 | — |
| 260 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 261 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 18 | #509 | — |
| 262 | Link to Windows | `com.microsoft.appmanager` | 18 | #125 | — |
| 263 | Microsoft Authenticator | `com.azure.authenticator` | 18 | #133 | — |
| 264 | mymind | `com.mymind.access` | 18 | #304 | — |
| 265 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 266 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 267 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 18 | #398 | — |
| 268 | Preply: Language lessons | `com.preply` | 18 | #212 | — |
| 269 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 18 | #345 | — |
| 270 | Chord ai - learn any song | `com.chordai` | 17 | #456 | — |
| 271 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 17 | #450 | — |
| 272 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 17 | #434 | — |
| 273 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 17 | #260 | — |
| 274 | HiNative - Language Learning | `com.lang8.hinative` | 17 | #204 | — |
| 275 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 276 | italki: learn any language | `com.italki.app` | 17 | #270 | — |
| 277 | Radio Garden | `com.jonathanpuckey.radiogarden` | 17 | #160 | — |
| 278 | Remote Gamepad | `com.remotegamepad` | 17 | #594 | — |
| 279 | Carrion | `com.devolverdigital.carrion` | 16 | #497 | — |
| 280 | Cookie Clicker | `org.dashnet.cookieclicker` | 16 | #572 | — |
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
| 305 | Crunchyroll | `com.crunchyroll.crunchyroid` | 14 | #935 | — |
| 306 | DuoCards - Vocabulary Builder | `com.duocards.app` | 14 | #407 | — |
| 307 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 308 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 309 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 14 | #381 | — |
| 310 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 14 | #258 | — |
| 311 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 312 | Too Good To Go: End Food Waste | `com.app.tgtg` | 14 | #158 | — |
| 313 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 14 | #318 | — |
| 314 | Calculator | `com.miui.calculator` | 13 | #438 | — |
| 315 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 316 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 13 | #366 | — |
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
| 333 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 12 | #292 | — |
| 334 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 335 | Compress Image Size KB MB | `com.iloveimg` | 12 | #321 | — |
| 336 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 337 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 338 | Resplash - Wallpapers | `com.b_lam.resplash` | 12 | #415 | — |
| 339 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 12 | #259 | — |
| 340 | Samsung Theme Park | `com.samsung.android.themedesigner` | 12 | #54 | — |
| 341 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 12 | #583 | — |
| 342 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 343 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 344 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 345 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 11 | #399 | — |
| 346 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 347 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 348 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 11 | #605 | — |
| 349 | BBC Weather | `bbc.mobile.weather` | 11 | #171 | — |
| 350 | Canva | `com.canva.editor` | 11 | #942 | — |
| 351 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 352 | Digital Wellbeing | `com.samsung.android.wellbeing` | 11 | #65 | — |
| 353 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 11 | #33 | — |
| 354 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 11 | #312 | — |
| 355 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 356 | HeeSay: LGBTQ+ Community | `com.blued.international` | 11 | #562 | — |
| 357 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 358 | Learn Languages with Music | `com.elasthink.lyricstraining` | 11 | #199 | — |
| 359 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 11 | #540 | — |
| 360 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 11 | #517 | — |
| 361 | Pitch Trainer - Ear Training | `com.eartraining.pitchtrainer` | 11 | #462 | — |
| 362 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 11 | #230 | — |
| 363 | Samsung Cloud | `com.samsung.android.scloud` | 11 | #64 | — |
| 364 | Samsung Sound | `com.sec.android.av.samsungsound` | 11 | #223 | — |
| 365 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 366 | Speak English with Loora AI | `com.loora.app` | 11 | #347 | — |
| 367 | Sprechübung | `ai.englishcoach.intensiv` | 11 | #523 | — |
| 368 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 11 | #14 | — |
| 369 | Vigloo - Premier Short Dramas | `com.vigloo` | 11 | #652 | — |
| 370 | YouTube for Android TV | `com.google.android.youtube.tv` | 11 | #932 | — |
| 371 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 10 | #69 | — |
| 372 | AMap Global | `com.autonavi.minimap` | 10 | #310 | — |
| 373 | Apple Music | `com.apple.android.music` | 10 | #933 | — |
| 374 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 10 | #532 | — |
| 375 | Bubble Screen Translate | `com.niven.translator` | 10 | #393 | — |
| 376 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 10 | #571 | — |
| 377 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 378 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 10 | #45 | — |
| 379 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 380 | Electrical Calculations | `it.Ettore.calcolielettrici` | 10 | #288 | — |
| 381 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 382 | EWA: Learn Languages | `com.ewa.ewaapp` | 10 | #444 | — |
| 383 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 384 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 385 | Financial Times: Business News | `com.ft.news` | 10 | #556 | — |
| 386 | Glovo: Food & Grocery Delivery | `com.glovo` | 10 | #340 | — |
| 387 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 388 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 10 | #400 | — |
| 389 | Metronome Beats | `com.andymstone.metronome` | 10 | #448 | — |
| 390 | Nice Catch | `com.samsung.android.app.goodcatch` | 10 | #56 | — |
| 391 | Node Motion | `com.shallwaystudio.nodemotion` | 10 | #449 | — |
| 392 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 393 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 10 | #333 | — |
| 394 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 10 | #554 | — |
| 395 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 396 | Samsung Accessory Service | `com.samsung.accessory` | 10 | #226 | — |
| 397 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 10 | #48 | — |
| 398 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 10 | #66 | — |
| 399 | Samsung NotiStar | `com.samsung.systemui.notilus` | 10 | #52 | — |
| 400 | Speak: Language Learning | `com.selabs.speak` | 10 | #78 | — |
| 401 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 402 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 403 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 9 | #390 | — |
| 404 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 405 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 406 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 9 | #385 | — |
| 407 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 9 | #84 | — |
| 408 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 409 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 410 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 411 | Display Assistant | `com.samsung.android.displayassistant` | 9 | #51 | — |
| 412 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 9 | #633 | — |
| 413 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 414 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 9 | #71 | — |
| 415 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 9 | #475 | — |
| 416 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 417 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 418 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 419 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | ran |
| 420 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 421 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 422 | PS Remote Play | `com.playstation.remoteplay` | 9 | #182 | — |
| 423 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 9 | #180 | — |
| 424 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 9 | #179 | — |
| 425 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 426 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 427 | Root: Community Chat & Voice | `com.rootapp.mobile` | 9 | #422 | — |
| 428 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 9 | #55 | — |
| 429 | Samsung Food: Meal Planner | `com.foodient.whisk` | 9 | #354 | — |
| 430 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 431 | Samsung Routines + | `com.samsung.android.app.routineplus` | 9 | #50 | — |
| 432 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 433 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 434 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 9 | #580 | — |
| 435 | Tapas – Comics and Novels | `com.tapastic` | 9 | #83 | — |
| 436 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 437 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 9 | #498 | — |
| 438 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 9 | #474 | — |
| 439 | Tinder | `com.tinder` | 9 | #936 | — |
| 440 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 9 | #429 | — |
| 441 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 442 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 9 | #553 | — |
| 443 | VNeID | `com.vnid` | 9 | #294 | — |
| 444 | Waze | `com.waze` | 9 | #114 | — |
| 445 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 9 | #668 | — |
| 446 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 8 | #358 | — |
| 447 | Al Quran Indonesia | `com.andi.alquran.id` | 8 | #477 | — |
| 448 | ArduController | `it.Ettore.arducontroller` | 8 | #43 | — |
| 449 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 450 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 8 | #371 | — |
| 451 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 452 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 8 | #53 | — |
| 453 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 454 | Depop - Buy & Sell Clothes | `com.depop` | 8 | #565 | — |
| 455 | Disney+ | `com.disney.disneyplus` | 8 | #927 | — |
| 456 | Dunk Shot | `com.ketchapp.dunkshot` | 8 | #625 | — |
| 457 | Electrical Cost | `it.Ettore.spesaelettrica` | 8 | #47 | — |
| 458 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 459 | Govee Home | `com.govee.home` | 8 | #277 | — |
| 460 | Gumtree – Buy & Sell | `com.gumtree.android` | 8 | #216 | — |
| 461 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 462 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 463 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 464 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 8 | #91 | — |
| 465 | Mapy.com | `cz.seznam.mapy` | 8 | #287 | — |
| 466 | MyJio: For Everything Jio | `com.jio.myjio` | 8 | #325 | — |
| 467 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 8 | #344 | — |
| 468 | Nest | `com.nest.android` | 8 | #279 | — |
| 469 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 470 | PaperKnife Plus - PDF Editor | `paperknife.plus` | 8 | #75 | — |
| 471 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 8 | #289 | — |
| 472 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 473 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 8 | #73 | — |
| 474 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 8 | #601 | — |
| 475 | Proton VPN | `ch.protonvpn.android` | 8 | #117 | — |
| 476 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 8 | #63 | — |
| 477 | RaspController | `it.Ettore.raspcontroller` | 8 | #44 | — |
| 478 | Samsung News | `com.samsung.android.app.spage` | 8 | #39 | — |
| 479 | Shuffles by Pinterest | `com.pinterest.shuffles` | 8 | #420 | — |
| 480 | SonarFace | `it.ettoregallina.sonarface` | 8 | #42 | — |
| 481 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 482 | TeraBox | `com.dubox.drive` | 8 | #98 | — |
| 483 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 8 | #87 | — |
| 484 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 485 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 8 | #667 | — |
| 486 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 8 | #124 | — |
| 487 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 8 | #376 | — |
| 488 | Yoga \| Down Dog | `com.downdogapp` | 8 | #618 | — |
| 489 | Zalo | `com.zing.zalo` | 8 | #925 | — |
| 490 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 491 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 7 | #278 | — |
| 492 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 493 | Bluetooth Keyboard & Mouse | `io.appground.blek` | 7 | #134 | — |
| 494 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 495 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 7 | #623 | — |
| 496 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 7 | #442 | — |
| 497 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 498 | Ethaf إتحاف | `com.ASC.Ethaaf` | 7 | #202 | — |
| 499 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 500 | F-Droid | `org.fdroid.fdroid` | 7 | #35 | — |
| 501 | Find Me Gluten Free | `com.fmgf.free` | 7 | #454 | — |
| 502 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 7 | #528 | — |
| 503 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 504 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 7 | #255 | — |
| 505 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 7 | #263 | — |
| 506 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | — |
| 507 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 7 | #642 | — |
| 508 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 509 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 510 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 511 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 7 | #194 | — |
| 512 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 7 | #46 | — |
| 513 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 514 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 515 | Masterstrap | `com.masterstrap.app` | 7 | #666 | — |
| 516 | Mealbird: Macro Meal Planner | `app.mealbird` | 7 | #395 | — |
| 517 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 7 | #334 | — |
| 518 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 519 | Pentastic | `com.samsung.android.pentastic` | 7 | #67 | — |
| 520 | PlayStation Family | `com.playstation.ohana.android` | 7 | #181 | — |
| 521 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 522 | Prime Video | `com.amazon.avod.thirdpartyclient` | 7 | #917 | — |
| 523 | PrinterShare | `com.dynamixsoftware.printershare` | 7 | #136 | — |
| 524 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 7 | #219 | — |
| 525 | Randonautica | `com.randonautica.app` | 7 | #296 | — |
| 526 | Samsung Tips | `com.samsung.android.app.tips` | 7 | #59 | — |
| 527 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 528 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 529 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 530 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 7 | #103 | — |
| 531 | Voidpet Garden: Mental Health | `com.voidpet` | 7 | #90 | — |
| 532 | WEBTOON | `com.naver.linewebtoon` | 7 | #938 | — |
| 533 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 534 | AccuRadio | `com.slipstream.accuradio` | 6 | #86 | — |
| 535 | Alta Daily: Digital AI Closet | `com.alta` | 6 | #218 | — |
| 536 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 6 | #82 | — |
| 537 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 538 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 539 | Google Chrome | `com.android.chrome` | 6 | #256 | — |
| 540 | Grok | `ai.x.grok` | 6 | #939 | — |
| 541 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 542 | HBO Max | `com.wbd.hbomax` | 6 | #929 | — |
| 543 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 544 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 545 | lares 4.0 | `it.kseniasecurity.lares4` | 6 | #41 | — |
| 546 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 547 | LightElf | `com.canwin.lightelf` | 6 | #40 | — |
| 548 | McDonald's | `com.mcdonalds.mobileapp` | 6 | #209 | — |
| 549 | NetMirror | `app.netmirror.netmirrornew` | 6 | #359 | — |
| 550 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 551 | Poweramp | `com.maxmpz.audioplayer` | 6 | #928 | — |
| 552 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 553 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 554 | Samsung Kids | `com.sec.android.app.kidshome` | 6 | #49 | — |
| 555 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 6 | #132 | — |
| 556 | Skool | `com.skool.skoolcommunities` | 6 | #88 | — |
| 557 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 558 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 559 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 560 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 561 | Whicons - White Icon Pack | `com.whicons.iconpack` | 6 | #196 | — |
| 562 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 563 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | — |
| 564 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 565 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 566 | Bumble | `com.bumble.app` | 5 | #25 | — |
| 567 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 568 | F-Droid Basic | `org.fdroid.basic` | 5 | #809 | — |
| 569 | Google Messages | `com.google.android.apps.messaging` | 5 | #920 | — |
| 570 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 571 | Influenster | `com.influenster` | 5 | #267 | — |
| 572 | INSMART Health | `com.lefu.insmart` | 5 | #170 | — |
| 573 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 574 | JBL Headphones | `jbl.stc.com` | 5 | #240 | — |
| 575 | JioHotstar | `in.startv.hotstar` | 5 | #937 | — |
| 576 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 5 | #494 | — |
| 577 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 578 | Ninja Arashi 3 | `com.bpg.ninjaarashi3` | 5 | #18 | — |
| 579 | Northern train tickets & times | `org.northernrail.android` | 5 | #271 | — |
| 580 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 5 | #81 | — |
| 581 | Pattern Health | `health.pattern.android` | 5 | #150 | — |
| 582 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 5 | #437 | — |
| 583 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 584 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 585 | Samsung Music | `com.sec.android.app.music` | 5 | #934 | — |
| 586 | Save, earn, thrive with TOTUM | `com.totum.student` | 5 | #38 | — |
| 587 | Score! Hero | `com.firsttouchgames.story` | 5 | #665 | — |
| 588 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 589 | SoundCloud | `com.soundcloud.android` | 5 | #922 | — |
| 590 | Speech Recognition & Synthesis | `com.google.android.tts` | 5 | #121 | — |
| 591 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 5 | #201 | — |
| 592 | Telegram | `org.telegram.messenger` | 5 | #923 | — |
| 593 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 594 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 595 | The Hindu: India & World News | `com.mobstac.thehindu` | 5 | #351 | — |
| 596 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 5 | #10 | — |
| 597 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 5 | #423 | — |
| 598 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 5 | #6 | — |
| 599 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 5 | #79 | — |
| 600 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 601 | Wink | `com.meitu.wink` | 5 | #31 | — |
| 602 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 603 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 604 | AdGuard | `com.adguard.android` | 4 | #23 | — |
| 605 | APKMirror Installer | `com.apkmirror.helper.prod` | 4 | #140 | — |
| 606 | DramaBox | `com.storymatrix.drama` | 4 | #912 | — |
| 607 | Google | `com.google.android.googlequicksearchbox` | 4 | #364 | — |
| 608 | iPusnas | `mam.reader.ipusnas` | 4 | #595 | — |
| 609 | LINE | `jp.naver.line.android` | 4 | #20 | — |
| 610 | MEGA | `mega.privacy.android.app` | 4 | #26 | — |
| 611 | MovieBox TV | `com.community.mbox.tv` | 4 | #905 | — |
| 612 | Pinterest | `com.pinterest` | 4 | #904 | — |
| 613 | Screen Translate | `com.spaceship.screen.textcopy` | 4 | #297 | — |
| 614 | ScreenZen | `com.screenzen` | 4 | #127 | — |
| 615 | TIDAL | `com.aspiro.tidal` | 4 | #909 | — |
| 616 | TradingView | `com.tradingview.tradingviewapp` | 4 | #854 | — |
| 617 | VK Video | `com.vk.vkvideo` | 4 | #3 | — |
| 618 | YouTube TV | `com.google.android.apps.youtube.unplugged` | 4 | #931 | — |
| 619 | ZEE5 (Android TV) | `com.graymatrix.did` | 4 | #915 | — |
| 620 | 1DM+ | `idm.internet.download.manager.plus` | 3 | #7 | — |
| 621 | Android Auto | `com.google.android.projection.gearhead` | 3 | #15 | — |
| 622 | Anghami | `com.anghami` | 3 | #131 | — |
| 623 | atvTools | `dev.vodik7.atvtools` | 3 | #921 | — |
| 624 | BandLab | `com.bandlab.bandlab` | 3 | #914 | — |
| 625 | CamScanner | `com.intsig.camscanner` | 3 | #100 | — |
| 626 | Coddy | `tech.coddy.coddyapp` | 3 | #104 | — |
| 627 | Cronometer | `com.cronometer.android.gold` | 3 | #30 | — |
| 628 | Deezer | `deezer.android.app` | 3 | #908 | — |
| 629 | DramaWave | `com.dramawave.app` | 3 | #924 | — |
| 630 | Facebook Lite | `com.facebook.lite` | 3 | #906 | — |
| 631 | Flipkart | `com.flipkart.android` | 3 | #363 | — |
| 632 | Gmail | `com.google.android.gm` | 3 | #907 | — |
| 633 | Life360 | `com.life360.android.safetymapd` | 3 | #106 | — |
| 634 | Minecraft | `com.mojang.minecraftpe` | 3 | #918 | — |
| 635 | MX Player Pro | `com.mxtech.videoplayer.pro` | 3 | #19 | — |
| 636 | My Talking Tom 2 | `com.outfit7.mytalkingtom2` | 3 | #910 | — |
| 637 | Netflix (Android TV) | `com.netflix.ninja` | 3 | #916 | — |
| 638 | Niagara Launcher | `bitpit.launcher` | 3 | #901 | — |
| 639 | Pdb | `pdb.app` | 3 | #11 | — |
| 640 | Plague Inc. | `com.miniclip.plagueinc` | 3 | #807 | — |
| 641 | ReadEra | `org.readera` | 3 | #119 | — |
| 642 | Samsung Notes | `com.samsung.android.app.notes` | 3 | #107 | — |
| 643 | Sensu | `com.piyush.pie` | 3 | #759 | — |
| 644 | Shadow Fight 2 | `com.nekki.shadowfight` | 3 | #902 | — |
| 645 | SonyLIV (Android TV) | `com.sonyliv` | 3 | #926 | — |
| 646 | Spotify (TV) | `com.spotify.tv.android` | 3 | #112 | — |
| 647 | Stremio Android TV | `com.stremio.one` | 3 | #919 | — |
| 648 | Suno | `com.suno.android` | 3 | #900 | — |
| 649 | UNO | `com.matteljv.uno` | 3 | #903 | — |
| 650 | VSCO | `com.vsco.cam` | 3 | #913 | — |
| 651 | Yandex Music | `ru.yandex.music` | 3 | #911 | — |
| 652 | YouTube VR | `com.google.android.apps.youtube.vr.oculus` | 3 | #27 | — |
| 653 | Zedge Wallpapers & Ringtones | `net.zedge.android` | 3 | #663 | — |
<!-- AI_PATCH_RANKING_END -->