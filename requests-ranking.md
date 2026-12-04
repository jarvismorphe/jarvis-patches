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
| 1 | AdGuard VPN — private proxy | `com.adguard.vpn` | 381 | #646 | — |
| 2 | Spotify | `com.spotify.music` | 289 | #712 | — |
| 3 | 8 Ball Pool | `com.miniclip.eightballpool` | 250 | #482 | — |
| 4 | Obsidian | `md.obsidian` | 243 | #183 | — |
| 5 | Balatro | `com.playstack.balatro.android` | 235 | #570 | — |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 222 | #563 | — |
| 7 | DeepL Translate | `com.deepl.mobiletranslator` | 215 | #387 | — |
| 8 | FL Studio Mobile | `com.imageline.FLM` | 212 | #568 | — |
| 9 | Geometry Dash | `com.robtopx.geometryjump` | 194 | #551 | — |
| 10 | Instagram Lite | `com.instagram.lite` | 192 | #436 | — |
| 11 | MediaFire | `com.mediafire.android` | 175 | #389 | — |
| 12 | Steam | `com.valvesoftware.android.steam.community` | 172 | #283 | — |
| 13 | Glassify: Widgets & Themes | `com.mahmoudzadah.glassifywidgets` | 166 | #600 | — |
| 14 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 160 | #487 | — |
| 15 | Google Drive | `com.google.android.apps.docs` | 157 | #273 | — |
| 16 | TP-Link Tapo | `com.tplink.iot` | 152 | #620 | — |
| 17 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 151 | #525 | — |
| 18 | Signal Private Messenger | `org.thoughtcrime.securesms` | 149 | #379 | — |
| 19 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 149 | #413 | — |
| 20 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 140 | #262 | — |
| 21 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 138 | #274 | — |
| 22 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 135 | #427 | — |
| 23 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 134 | #560 | — |
| 24 | Temp Mail - Temporary Email | `com.tempmail` | 133 | #352 | — |
| 25 | Google Translate | `com.google.android.apps.translate` | 130 | #337 | — |
| 26 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 128 | #440 | — |
| 27 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 126 | #490 | — |
| 28 | Blinkit: Groceries & more | `com.grofers.customerapp` | 125 | #630 | — |
| 29 | Cryptomator: Protect Privacy | `org.cryptomator.freemium` | 123 | #544 | — |
| 30 | BitLife - Life Simulator | `com.candywriter.bitlife` | 121 | #512 | — |
| 31 | Google Lens | `com.google.ar.lens` | 119 | #248 | — |
| 32 | Grindr - Gay Dating & Chat | `com.grindrapp.android` | 116 | #588 | — |
| 33 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 115 | #631 | — |
| 34 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 113 | #574 | — |
| 35 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 112 | #355 | — |
| 36 | Snapseed | `com.niksoftware.snapseed` | 109 | #299 | — |
| 37 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 103 | #402 | — |
| 38 | AdGuard Mail & Temp Mail | `com.adguard.email` | 99 | #613 | — |
| 39 | Files by Google | `com.google.android.apps.nbu.files` | 98 | #360 | — |
| 40 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 96 | #439 | — |
| 41 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 93 | #519 | — |
| 42 | YouTube Studio | `com.google.android.apps.youtube.creator` | 93 | #391 | — |
| 43 | Dead Cells | `com.playdigious.deadcells.mobile` | 92 | #435 | — |
| 44 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 89 | #397 | — |
| 45 | Notion: AI Workspace | `notion.id` | 86 | #290 | — |
| 46 | Character AI: Chat, Talk, Text | `ai.character.app` | 85 | #507 | — |
| 47 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 83 | #626 | — |
| 48 | Google Assistant | `com.google.android.apps.googleassistant` | 82 | #233 | — |
| 49 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 79 | #241 | — |
| 50 | Readest: EPUB & PDF Reader | `com.bilingify.readest` | 78 | #412 | — |
| 51 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | — |
| 52 | TuneIn Radio: Music & Sports | `tunein.player` | 77 | #455 | — |
| 53 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 77 | #491 | — |
| 54 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 77 | #189 | — |
| 55 | Google Keep - Notes and lists | `com.google.android.keep` | 76 | #272 | — |
| 56 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 75 | #479 | — |
| 57 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 74 | #576 | — |
| 58 | Wallpaper Engine | `io.wallpaperengine.weclient` | 74 | #185 | — |
| 59 | Zomato: Food Delivery & Dining | `com.application.zomato` | 74 | #628 | — |
| 60 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 61 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 73 | #495 | — |
| 62 | Udemy - Online Courses | `com.udemy.android` | 72 | #168 | — |
| 63 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 70 | #587 | — |
| 64 | Aloha Browser - Private VPN | `com.aloha.browser` | 69 | #619 | — |
| 65 | Google Docs | `com.google.android.apps.docs.editors.docs` | 69 | #252 | — |
| 66 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 69 | #577 | — |
| 67 | Wallpapers | `com.google.android.apps.wallpaper` | 67 | #416 | — |
| 68 | WhatsApp | `com.whatsapp` | 67 | #710 | — |
| 69 | Uber: Rides, eats, hotels | `com.ubercab` | 66 | #346 | — |
| 70 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 65 | #608 | — |
| 71 | Brawl Stars | `com.supercell.brawlstars` | 64 | #425 | — |
| 72 | Ludo King® | `com.ludo.king` | 63 | #377 | — |
| 73 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 63 | #597 | — |
| 74 | Photoroom: AI Photo & Video | `com.photoroom.app` | 62 | #539 | — |
| 75 | Google Meet | `com.google.android.apps.tachyon` | 61 | #596 | — |
| 76 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 58 | #481 | — |
| 77 | Getcontact | `app.source.getcontact` | 58 | #634 | — |
| 78 | TDM: Files Download Manager | `com.tdm.manager` | 57 | #582 | — |
| 79 | addy.io | `host.stjin.anonaddy` | 55 | #323 | — |
| 80 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 81 | Nextcloud | `com.nextcloud.client` | 55 | #472 | — |
| 82 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 55 | #599 | — |
| 83 | Shopee MY: No Shipping Fee | `com.shopee.my` | 55 | #611 | — |
| 84 | GeForce NOW Cloud Gaming | `com.nvidia.geforcenow` | 54 | #162 | — |
| 85 | Google Earth | `com.google.earth` | 54 | #245 | — |
| 86 | Stumble Guys | `com.kitkagames.fallbuddies` | 54 | #367 | — |
| 87 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 54 | #629 | — |
| 88 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 53 | #593 | — |
| 89 | Gallery | `com.google.android.apps.photosgo` | 53 | #235 | — |
| 90 | Mobolist: Phone Prices & Specs | `com.mobolist` | 53 | #586 | — |
| 91 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 53 | #538 | — |
| 92 | Automatic Tag Editor | `com.fillobotto.mp3tagger` | 52 | #372 | — |
| 93 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 52 | #314 | — |
| 94 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 51 | #514 | — |
| 95 | BALL x PIT | `com.devolverdigital.ballxpit` | 50 | #522 | — |
| 96 | Coursera: Grow your career | `org.coursera.android` | 50 | #176 | — |
| 97 | Kagi | `com.kagi.search` | 50 | #322 | — |
| 98 | Xiaomi Home | `com.xiaomi.smarthome` | 50 | #380 | — |
| 99 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 48 | #591 | — |
| 100 | Google Home | `com.google.android.apps.chromecast.app` | 47 | #286 | — |
| 101 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 46 | #524 | — |
| 102 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 46 | #210 | — |
| 103 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 104 | Vinted: Shop & sell pre-loved | `fr.vinted` | 46 | #426 | — |
| 105 | Google Tasks | `com.google.android.apps.tasks` | 45 | #243 | — |
| 106 | Oxford Dictionary & Thesaurus | `com.mobisystems.msdict.embedded.wireless.oxford.dictionaryofenglish` | 45 | #502 | — |
| 107 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 45 | #433 | — |
| 108 | Anker soundcore | `com.oceanwing.soundcore` | 44 | #430 | — |
| 109 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 44 | #506 | — |
| 110 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 44 | #285 | — |
| 111 | Steam Link | `com.valvesoftware.steamlink` | 44 | #284 | — |
| 112 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 43 | #635 | — |
| 113 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 42 | #386 | — |
| 114 | Evo Pop | `com.zeptolab.evopop` | 42 | #110 | — |
| 115 | Google Cloud | `com.google.android.apps.cloudconsole` | 42 | #232 | — |
| 116 | KMPlayer - All Video Player | `com.kmplayer` | 42 | #615 | — |
| 117 | Netflix | `com.netflix.mediaclient` | 42 | #708 | — |
| 118 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 41 | #567 | — |
| 119 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 41 | #513 | — |
| 120 | Calculator | `com.google.android.calculator` | 40 | #234 | — |
| 121 | Qobuz: Music & Editorial | `com.qobuz.music` | 40 | #419 | — |
| 122 | Blitzer.de PRO | `de.blitzer.plus` | 39 | #465 | — |
| 123 | Instant Mail - disposable mail | `com.temporary.email.pro` | 39 | #643 | — |
| 124 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 39 | #499 | — |
| 125 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 39 | #353 | — |
| 126 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 39 | #624 | — |
| 127 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 39 | #155 | — |
| 128 | Amazon Kindle: Reading App | `com.amazon.kindle` | 38 | #220 | — |
| 129 | Google’s Find Hub | `com.google.android.apps.adm` | 38 | #251 | — |
| 130 | The Catapult | `com.byv.TheCatapult` | 38 | #141 | — |
| 131 | 魔法使いの夜 | `com.aniplex.mahoyo` | 38 | #293 | — |
| 132 | Grow Empire: Rome | `com.empire.grow.rome` | 37 | #143 | — |
| 133 | rednote | `com.xingin.xhs` | 37 | #378 | — |
| 134 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 135 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 36 | #250 | — |
| 136 | HoYoLAB | `com.mihoyo.hoyolab` | 36 | #316 | — |
| 137 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 36 | #384 | — |
| 138 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 35 | #589 | — |
| 139 | Clock | `com.google.android.deskclock` | 35 | #362 | — |
| 140 | Felicity Music Player (Trial) | `app.simple.felicity` | 35 | #627 | — |
| 141 | MovieBox | `com.community.oneroom` | 35 | #711 | — |
| 142 | Readle: Learn Languages Daily | `com.langster.languages` | 35 | #480 | — |
| 143 | Tap To Translate Screen | `com.tap_to_translate.snap_translate` | 35 | #365 | — |
| 144 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 34 | #404 | — |
| 145 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 34 | #648 | — |
| 146 | Last.fm | `fm.last.android` | 34 | #308 | — |
| 147 | Friday Night Funkin' | `me.funkin.fnf` | 33 | #559 | — |
| 148 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 33 | #622 | — |
| 149 | Google Classroom | `com.google.android.apps.classroom` | 33 | #249 | — |
| 150 | stats.fm for Spotify | `dev.netlob.spotistats` | 33 | #167 | — |
| 151 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 32 | #557 | — |
| 152 | Indeed Job Search | `com.indeed.android.jobsearch` | 32 | #206 | — |
| 153 | Locus Map Outdoor Navigation | `menion.android.locus` | 32 | #446 | — |
| 154 | Slice & Dice | `com.com.tann.dice` | 32 | #503 | — |
| 155 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 156 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 157 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 31 | #443 | — |
| 158 | Brain Out®: Can you pass it? | `com.mind.quiz.brain.out` | 31 | #547 | — |
| 159 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 160 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 31 | #175 | — |
| 161 | HelloTalk - Learn Languages | `com.hellotalk` | 31 | #409 | — |
| 162 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 31 | #342 | — |
| 163 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 31 | #555 | — |
| 164 | RaiPlay | `it.rainet` | 31 | #459 | — |
| 165 | Redact: Delete Tweets & Posts | `dev.redact.app` | 31 | #431 | — |
| 166 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 167 | Aurora Store (gitlab version) | `com.aurora.store` | 30 | #68 | — |
| 168 | com.pandavpn.androidproxy | `com.pandavpn.androidproxy` | 30 | #17 | — |
| 169 | MAPS.ME: Offline maps GPS Nav | `com.mapswithme.maps.pro` | 30 | #349 | — |
| 170 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 30 | #301 | — |
| 171 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 29 | #529 | — |
| 172 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 29 | #406 | — |
| 173 | METROV Launcher | `com.tuzkituan.metrov` | 29 | #473 | — |
| 174 | zFont 3 - Emoji & Font Changer | `com.htetznaing.zfont2` | 29 | #341 | — |
| 175 | Aloha Browser (Beta) | `com.alohamobile.browser` | 28 | #453 | — |
| 176 | Any.do - To do list & Calendar | `com.anydo` | 28 | #585 | — |
| 177 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 28 | #492 | — |
| 178 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 28 | #350 | — |
| 179 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 28 | #418 | — |
| 180 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 28 | #370 | — |
| 181 | Truecaller | `com.truecaller` | 28 | #707 | — |
| 182 | Meta AI | `com.facebook.stella` | 27 | #109 | — |
| 183 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 27 | #149 | — |
| 184 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 185 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 27 | #510 | — |
| 186 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 27 | #238 | — |
| 187 | Airbrush: Face & Photo Editor | `com.magicv.airbrush` | 26 | #537 | — |
| 188 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 26 | #520 | — |
| 189 | Google Chat | `com.google.android.apps.dynamite` | 26 | #239 | — |
| 190 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 26 | #489 | — |
| 191 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 26 | #579 | — |
| 192 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 26 | #302 | — |
| 193 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 26 | #221 | — |
| 194 | StoryGraph | `com.thestorygraph.thestorygraph` | 26 | #159 | — |
| 195 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 25 | #464 | — |
| 196 | Forum, a Facebook app | `com.facebook.ember` | 25 | #317 | — |
| 197 | Google Go | `com.google.android.apps.searchlite` | 25 | #236 | — |
| 198 | MemeOS Enhancer: for HyperOS | `en.hyperosdownloader` | 25 | #604 | — |
| 199 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 25 | #632 | — |
| 200 | Simply Piano: Learn Piano Fast | `com.joytunes.simplypiano` | 25 | #173 | — |
| 201 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 25 | #644 | — |
| 202 | Vidio: Sports, Movies, Series | `com.vidio.android` | 25 | #527 | — |
| 203 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 24 | #331 | — |
| 204 | ChatGPT | `com.openai.chatgpt` | 24 | #428 | — |
| 205 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 206 | Google Slides | `com.google.android.apps.docs.editors.slides` | 24 | #244 | — |
| 207 | Health Connect | `com.google.android.apps.healthdata` | 24 | #246 | — |
| 208 | Shopee Indonesia | `com.shopee.id` | 24 | #505 | — |
| 209 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 24 | #516 | — |
| 210 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 24 | #34 | — |
| 211 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 23 | #469 | — |
| 212 | Bingers: TV & Movie Tracker | `app.bingers` | 23 | #636 | — |
| 213 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 23 | #501 | — |
| 214 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 215 | Loklok：HD Movie&TV | `com.risa.umbra` | 23 | #486 | — |
| 216 | Nintendo Switch App | `com.nintendo.znca` | 23 | #184 | — |
| 217 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 23 | #254 | — |
| 218 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 23 | #515 | — |
| 219 | V380 Pro | `com.macrovideo.v380pro` | 23 | #488 | — |
| 220 | Vice 6 Companion | `com.vice6.companion` | 23 | #298 | — |
| 221 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 22 | #511 | — |
| 222 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 22 | #401 | — |
| 223 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 22 | #496 | — |
| 224 | OldRoll - Vintage Film Camera | `com.accordion.analogcam` | 22 | #602 | — |
| 225 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 22 | #307 | — |
| 226 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 22 | #122 | — |
| 227 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 22 | #174 | — |
| 228 | Starbucks | `com.starbucks.mobilecard` | 22 | #616 | — |
| 229 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 21 | #606 | — |
| 230 | Fable: Track & Discuss Books | `co.fable.fable` | 21 | #203 | — |
| 231 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 21 | #508 | — |
| 232 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 21 | #383 | — |
| 233 | Mango Languages Learning | `com.mango.android` | 21 | #410 | — |
| 234 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 21 | #590 | — |
| 235 | Plato: Fun Multiplayer Games | `com.plato.android` | 21 | #530 | — |
| 236 | Shopee: Mua Sắm Online | `com.shopee.vn` | 21 | #303 | — |
| 237 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 20 | #485 | — |
| 238 | eFHUB™ 27 | `com.nova.peshub22` | 20 | #543 | — |
| 239 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 20 | #414 | — |
| 240 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 20 | #146 | — |
| 241 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 20 | #147 | — |
| 242 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 20 | #526 | — |
| 243 | Samsung Members | `com.samsung.android.voc` | 20 | #228 | — |
| 244 | Snapchat | `com.snapchat.android` | 20 | #697 | — |
| 245 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 246 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 20 | #229 | — |
| 247 | Zero Cleaner: clear cache | `com.redsoft.zerocleaner` | 20 | #452 | — |
| 248 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 19 | #470 | — |
| 249 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 19 | #309 | — |
| 250 | Microsoft Translator | `com.microsoft.translator` | 19 | #188 | — |
| 251 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 252 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 19 | #225 | — |
| 253 | Twilio Authy Authenticator | `com.authy.authy` | 19 | #214 | — |
| 254 | UNiDAYS: Student Coupons | `com.myunidays` | 19 | #637 | — |
| 255 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 19 | #451 | — |
| 256 | Widget Pro | `com.ayman.widget` | 19 | #598 | — |
| 257 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 258 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 18 | #546 | — |
| 259 | Google Family Link | `com.google.android.apps.kids.familylink` | 18 | #247 | — |
| 260 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 18 | #237 | — |
| 261 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 262 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 18 | #509 | — |
| 263 | Link to Windows | `com.microsoft.appmanager` | 18 | #125 | — |
| 264 | Microsoft Authenticator | `com.azure.authenticator` | 18 | #133 | — |
| 265 | mymind | `com.mymind.access` | 18 | #304 | — |
| 266 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 267 | Preply: Language lessons | `com.preply` | 18 | #212 | — |
| 268 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 18 | #92 | — |
| 269 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 18 | #345 | — |
| 270 | Chord ai - learn any song | `com.chordai` | 17 | #456 | — |
| 271 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 17 | #330 | — |
| 272 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 17 | #450 | — |
| 273 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 17 | #260 | — |
| 274 | HiNative - Language Learning | `com.lang8.hinative` | 17 | #204 | — |
| 275 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 276 | italki: learn any language | `com.italki.app` | 17 | #270 | — |
| 277 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 17 | #361 | — |
| 278 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 17 | #398 | — |
| 279 | Remote Gamepad | `com.remotegamepad` | 17 | #594 | — |
| 280 | Carrion | `com.devolverdigital.carrion` | 16 | #497 | — |
| 281 | Cookie Clicker | `org.dashnet.cookieclicker` | 16 | #572 | — |
| 282 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 283 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 16 | #434 | — |
| 284 | Falou - Fast language learning | `com.moymer.falou` | 16 | #80 | — |
| 285 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 16 | #224 | — |
| 286 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 16 | #447 | — |
| 287 | Netto plus | `com.valuephone.vpnetto` | 16 | #373 | — |
| 288 | Radio Garden | `com.jonathanpuckey.radiogarden` | 16 | #160 | — |
| 289 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 16 | #32 | — |
| 290 | Stimuler AI: English Fluency | `com.stimuler` | 16 | #478 | — |
| 291 | Whering:Digital Closet Stylist | `com.whering.app` | 16 | #483 | — |
| 292 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 16 | #99 | — |
| 293 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 294 | Forest: Stay Focused | `cc.forestapp` | 15 | #295 | — |
| 295 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 15 | #332 | — |
| 296 | Homescapes | `com.playrix.homescapes` | 15 | #343 | — |
| 297 | Kik — Messaging & Chat App | `kik.android` | 15 | #457 | — |
| 298 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 15 | #57 | — |
| 299 | SHEIN-Shopping Online | `com.zzkko` | 15 | #392 | — |
| 300 | Shopee: Black Friday 2026 | `com.shopee.br` | 15 | #468 | — |
| 301 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 15 | #328 | — |
| 302 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 303 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 15 | #518 | — |
| 304 | AppKiller: close apps | `com.redsoft.appkiller` | 14 | #394 | — |
| 305 | Atoms - from Atomic Habits | `app.getatoms.android` | 14 | #198 | — |
| 306 | DuoCards - Vocabulary Builder | `com.duocards.app` | 14 | #407 | — |
| 307 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 308 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 309 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 14 | #381 | — |
| 310 | Moises: The Musician's AI App | `ai.moises` | 14 | #139 | — |
| 311 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 14 | #258 | — |
| 312 | Samsung Pass | `com.samsung.android.samsungpass` | 14 | #62 | — |
| 313 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 314 | Too Good To Go: End Food Waste | `com.app.tgtg` | 14 | #158 | — |
| 315 | AlfredCamera Home Security app | `com.ivuu` | 13 | #441 | — |
| 316 | Calculator | `com.miui.calculator` | 13 | #438 | — |
| 317 | Crunchyroll | `com.crunchyroll.crunchyroid` | 13 | #702 | — |
| 318 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 13 | #366 | — |
| 319 | German Dictionary for Learners | `de.verbformen.app` | 13 | #463 | — |
| 320 | Hik-Connect - for End User | `com.connect.enduser` | 13 | #36 | — |
| 321 | Home Connect | `com.bshg.homeconnect.android.release` | 13 | #37 | — |
| 322 | JioGames: Play Cloud Games | `com.jio.jiogames` | 13 | #161 | — |
| 323 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 13 | #461 | — |
| 324 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 13 | #614 | — |
| 325 | Meta Horizon | `com.oculus.twilight` | 13 | #335 | — |
| 326 | Music Speed Changer | `com.smp.musicspeed` | 13 | #542 | — |
| 327 | My Stocks Portfolio | `co.peeksoft.stocks` | 13 | #647 | — |
| 328 | Oura | `com.ouraring.oura` | 13 | #163 | — |
| 329 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 13 | #432 | — |
| 330 | Samsung Smart Switch Mobile | `com.sec.android.easyMover` | 13 | #257 | — |
| 331 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 13 | #311 | — |
| 332 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 333 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 13 | #318 | — |
| 334 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 335 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 12 | #403 | — |
| 336 | Anonymous Chat / AnonChat | `io.anonchat` | 12 | #336 | — |
| 337 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 12 | #292 | — |
| 338 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 339 | Compress Image Size KB MB | `com.iloveimg` | 12 | #321 | — |
| 340 | Educato: Exam Prep & Study | `com.educato.educato` | 12 | #313 | — |
| 341 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 342 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 343 | Resplash - Wallpapers | `com.b_lam.resplash` | 12 | #415 | — |
| 344 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 12 | #259 | — |
| 345 | Samsung Galaxy Store (Galaxy Apps) | `com.sec.android.app.samsungapps` | 12 | #58 | — |
| 346 | Samsung Theme Park | `com.samsung.android.themedesigner` | 12 | #54 | — |
| 347 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 12 | #583 | — |
| 348 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 349 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 350 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 351 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 11 | #399 | — |
| 352 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 353 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 354 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 11 | #605 | — |
| 355 | BBC Weather | `bbc.mobile.weather` | 11 | #171 | — |
| 356 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 357 | Digital Wellbeing | `com.samsung.android.wellbeing` | 11 | #65 | — |
| 358 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 11 | #33 | — |
| 359 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 11 | #312 | — |
| 360 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 361 | HeeSay: LGBTQ+ Community | `com.blued.international` | 11 | #562 | — |
| 362 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 363 | Learn Languages with Music | `com.elasthink.lyricstraining` | 11 | #199 | — |
| 364 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 11 | #540 | — |
| 365 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 11 | #517 | — |
| 366 | Pitch Trainer - Ear Training | `com.eartraining.pitchtrainer` | 11 | #462 | — |
| 367 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 11 | #230 | — |
| 368 | Samsung Cloud | `com.samsung.android.scloud` | 11 | #64 | — |
| 369 | Samsung Sound | `com.sec.android.av.samsungsound` | 11 | #223 | — |
| 370 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 371 | Speak English with Loora AI | `com.loora.app` | 11 | #347 | — |
| 372 | Sprechübung | `ai.englishcoach.intensiv` | 11 | #523 | — |
| 373 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 11 | #14 | — |
| 374 | Vigloo - Premier Short Dramas | `com.vigloo` | 11 | #652 | — |
| 375 | YouTube for Android TV | `com.google.android.youtube.tv` | 11 | #699 | — |
| 376 | AMap Global | `com.autonavi.minimap` | 10 | #310 | — |
| 377 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 10 | #532 | — |
| 378 | Bubble Screen Translate | `com.niven.translator` | 10 | #393 | — |
| 379 | Canva | `com.canva.editor` | 10 | #709 | — |
| 380 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 10 | #571 | — |
| 381 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 382 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 10 | #45 | — |
| 383 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 384 | Electrical Calculations | `it.Ettore.calcolielettrici` | 10 | #288 | — |
| 385 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 386 | EWA: Learn Languages | `com.ewa.ewaapp` | 10 | #444 | — |
| 387 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 388 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 389 | Financial Times: Business News | `com.ft.news` | 10 | #556 | — |
| 390 | Glovo: Food & Grocery Delivery | `com.glovo` | 10 | #340 | — |
| 391 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 392 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 10 | #400 | — |
| 393 | Metronome Beats | `com.andymstone.metronome` | 10 | #448 | — |
| 394 | Nice Catch | `com.samsung.android.app.goodcatch` | 10 | #56 | — |
| 395 | Node Motion | `com.shallwaystudio.nodemotion` | 10 | #449 | — |
| 396 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 397 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 10 | #554 | — |
| 398 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 399 | Samsung Accessory Service | `com.samsung.accessory` | 10 | #226 | — |
| 400 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 10 | #48 | — |
| 401 | Samsung NotiStar | `com.samsung.systemui.notilus` | 10 | #52 | — |
| 402 | Speak: Language Learning | `com.selabs.speak` | 10 | #78 | — |
| 403 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 404 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 405 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 9 | #69 | — |
| 406 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 9 | #390 | — |
| 407 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 408 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 409 | Apple Music | `com.apple.android.music` | 9 | #700 | — |
| 410 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 9 | #385 | — |
| 411 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 9 | #84 | — |
| 412 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 413 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 414 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 415 | Display Assistant | `com.samsung.android.displayassistant` | 9 | #51 | — |
| 416 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 9 | #633 | — |
| 417 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 418 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 9 | #475 | — |
| 419 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 420 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 421 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 422 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | — |
| 423 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 424 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 425 | PS Remote Play | `com.playstation.remoteplay` | 9 | #182 | — |
| 426 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 9 | #180 | — |
| 427 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 9 | #179 | — |
| 428 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 429 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 9 | #333 | — |
| 430 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 431 | Root: Community Chat & Voice | `com.rootapp.mobile` | 9 | #422 | — |
| 432 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 9 | #55 | — |
| 433 | Samsung Food: Meal Planner | `com.foodient.whisk` | 9 | #354 | — |
| 434 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 9 | #66 | — |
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
| 446 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 9 | #553 | — |
| 447 | VNeID | `com.vnid` | 9 | #294 | — |
| 448 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 9 | #668 | — |
| 449 | XBOX Family Settings | `com.microsoft.xboxfamily` | 9 | #178 | — |
| 450 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 8 | #358 | — |
| 451 | Al Quran Indonesia | `com.andi.alquran.id` | 8 | #477 | — |
| 452 | ArduController | `it.Ettore.arducontroller` | 8 | #43 | — |
| 453 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 454 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 8 | #371 | — |
| 455 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 456 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 8 | #53 | — |
| 457 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 458 | Depop - Buy & Sell Clothes | `com.depop` | 8 | #565 | — |
| 459 | Disney+ | `com.disney.disneyplus` | 8 | #694 | — |
| 460 | Dunk Shot | `com.ketchapp.dunkshot` | 8 | #625 | — |
| 461 | Electrical Cost | `it.Ettore.spesaelettrica` | 8 | #47 | — |
| 462 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 463 | Govee Home | `com.govee.home` | 8 | #277 | — |
| 464 | Gumtree – Buy & Sell | `com.gumtree.android` | 8 | #216 | — |
| 465 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 466 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 8 | #71 | — |
| 467 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 468 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 469 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 8 | #91 | — |
| 470 | Mapy.com | `cz.seznam.mapy` | 8 | #287 | — |
| 471 | MyJio: For Everything Jio | `com.jio.myjio` | 8 | #325 | — |
| 472 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 8 | #344 | — |
| 473 | Nest | `com.nest.android` | 8 | #279 | — |
| 474 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 475 | PaperKnife Plus - PDF Editor | `paperknife.plus` | 8 | #75 | — |
| 476 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 8 | #289 | — |
| 477 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 478 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 8 | #73 | — |
| 479 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 8 | #601 | — |
| 480 | Proton VPN | `ch.protonvpn.android` | 8 | #117 | — |
| 481 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 8 | #63 | — |
| 482 | RaspController | `it.Ettore.raspcontroller` | 8 | #44 | — |
| 483 | Samsung News | `com.samsung.android.app.spage` | 8 | #39 | — |
| 484 | Shuffles by Pinterest | `com.pinterest.shuffles` | 8 | #420 | — |
| 485 | SonarFace | `it.ettoregallina.sonarface` | 8 | #42 | — |
| 486 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 487 | TeraBox | `com.dubox.drive` | 8 | #98 | — |
| 488 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 8 | #87 | — |
| 489 | Tinder | `com.tinder` | 8 | #703 | — |
| 490 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 491 | Waze | `com.waze` | 8 | #114 | — |
| 492 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 8 | #376 | — |
| 493 | Yoga \| Down Dog | `com.downdogapp` | 8 | #618 | — |
| 494 | Zalo | `com.zing.zalo` | 8 | #692 | — |
| 495 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 496 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 7 | #278 | — |
| 497 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 498 | Bluetooth Keyboard & Mouse | `io.appground.blek` | 7 | #134 | — |
| 499 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 7 | #623 | — |
| 500 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 7 | #442 | — |
| 501 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 502 | Ethaf إتحاف | `com.ASC.Ethaaf` | 7 | #202 | — |
| 503 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 504 | Find Me Gluten Free | `com.fmgf.free` | 7 | #454 | — |
| 505 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 7 | #528 | — |
| 506 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 507 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 7 | #255 | — |
| 508 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 7 | #263 | — |
| 509 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | — |
| 510 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 7 | #642 | — |
| 511 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 512 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 513 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 514 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 7 | #194 | — |
| 515 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 7 | #46 | — |
| 516 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 517 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 518 | Masterstrap | `com.masterstrap.app` | 7 | #666 | — |
| 519 | Mealbird: Macro Meal Planner | `app.mealbird` | 7 | #395 | — |
| 520 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 7 | #334 | — |
| 521 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 522 | Pentastic | `com.samsung.android.pentastic` | 7 | #67 | — |
| 523 | PlayStation Family | `com.playstation.ohana.android` | 7 | #181 | — |
| 524 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 525 | Prime Video | `com.amazon.avod.thirdpartyclient` | 7 | #685 | — |
| 526 | PrinterShare | `com.dynamixsoftware.printershare` | 7 | #136 | — |
| 527 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 7 | #219 | — |
| 528 | Randonautica | `com.randonautica.app` | 7 | #296 | — |
| 529 | Samsung Tips | `com.samsung.android.app.tips` | 7 | #59 | — |
| 530 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 531 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 532 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 533 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 7 | #103 | — |
| 534 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 7 | #667 | — |
| 535 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 7 | #124 | — |
| 536 | Voidpet Garden: Mental Health | `com.voidpet` | 7 | #90 | — |
| 537 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 538 | Xbox 360 SmartGlass | `com.microsoft.smartglass` | 7 | #72 | — |
| 539 | AccuRadio | `com.slipstream.accuradio` | 6 | #86 | — |
| 540 | Alta Daily: Digital AI Closet | `com.alta` | 6 | #218 | — |
| 541 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 6 | #484 | — |
| 542 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 6 | #82 | — |
| 543 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 544 | F-Droid | `org.fdroid.fdroid` | 6 | #35 | — |
| 545 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 546 | Google Chrome | `com.android.chrome` | 6 | #256 | — |
| 547 | GOV.UK One Login | `uk.gov.onelogin` | 6 | #190 | — |
| 548 | Grok | `ai.x.grok` | 6 | #706 | — |
| 549 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 550 | HBO Max | `com.wbd.hbomax` | 6 | #696 | — |
| 551 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 552 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 553 | lares 4.0 | `it.kseniasecurity.lares4` | 6 | #41 | — |
| 554 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 555 | LightElf | `com.canwin.lightelf` | 6 | #40 | — |
| 556 | McDonald's | `com.mcdonalds.mobileapp` | 6 | #209 | — |
| 557 | NetMirror | `app.netmirror.netmirrornew` | 6 | #359 | — |
| 558 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 559 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 560 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 561 | Samsung Kids | `com.sec.android.app.kidshome` | 6 | #49 | — |
| 562 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 6 | #132 | — |
| 563 | Skool | `com.skool.skoolcommunities` | 6 | #88 | — |
| 564 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 565 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 566 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 567 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 568 | Whicons - White Icon Pack | `com.whicons.iconpack` | 6 | #196 | — |
| 569 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 570 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | — |
| 571 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 572 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 573 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 574 | Google Messages | `com.google.android.apps.messaging` | 5 | #688 | — |
| 575 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 576 | Influenster | `com.influenster` | 5 | #267 | — |
| 577 | INSMART Health | `com.lefu.insmart` | 5 | #170 | — |
| 578 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 579 | JBL Headphones | `jbl.stc.com` | 5 | #240 | — |
| 580 | JioHotstar | `in.startv.hotstar` | 5 | #704 | — |
| 581 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 5 | #494 | — |
| 582 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 583 | Ninja Arashi 3 | `com.bpg.ninjaarashi3` | 5 | #18 | — |
| 584 | Northern train tickets & times | `org.northernrail.android` | 5 | #271 | — |
| 585 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 5 | #81 | — |
| 586 | Pattern Health | `health.pattern.android` | 5 | #150 | — |
| 587 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 5 | #437 | — |
| 588 | Poweramp | `com.maxmpz.audioplayer` | 5 | #679 | — |
| 589 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 590 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 591 | Samsung Music | `com.sec.android.app.music` | 5 | #701 | — |
| 592 | Save, earn, thrive with TOTUM | `com.totum.student` | 5 | #38 | — |
| 593 | Score! Hero | `com.firsttouchgames.story` | 5 | #665 | — |
| 594 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 595 | SoundCloud | `com.soundcloud.android` | 5 | #689 | — |
| 596 | Speech Recognition & Synthesis | `com.google.android.tts` | 5 | #121 | — |
| 597 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 5 | #201 | — |
| 598 | Telegram | `org.telegram.messenger` | 5 | #690 | — |
| 599 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 600 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 601 | The Hindu: India & World News | `com.mobstac.thehindu` | 5 | #351 | — |
| 602 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 5 | #10 | — |
| 603 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 5 | #423 | — |
| 604 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 5 | #6 | — |
| 605 | WEBTOON | `com.naver.linewebtoon` | 5 | #705 | — |
| 606 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 5 | #79 | — |
| 607 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 608 | Wink | `com.meitu.wink` | 5 | #31 | — |
| 609 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 610 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 611 | AdGuard | `com.adguard.android` | 4 | #23 | — |
| 612 | APKMirror Installer | `com.apkmirror.helper.prod` | 4 | #140 | — |
| 613 | Bumble | `com.bumble.app` | 4 | #25 | — |
| 614 | DramaBox | `com.storymatrix.drama` | 4 | #677 | — |
| 615 | Google | `com.google.android.googlequicksearchbox` | 4 | #364 | — |
| 616 | iPusnas | `mam.reader.ipusnas` | 4 | #595 | — |
| 617 | LINE | `jp.naver.line.android` | 4 | #20 | — |
| 618 | Screen Translate | `com.spaceship.screen.textcopy` | 4 | #297 | — |
| 619 | ScreenZen | `com.screenzen` | 4 | #127 | — |
| 620 | Shadow Fight 2 | `com.nekki.shadowfight` | 4 | #684 | — |
| 621 | Suno | `com.suno.android` | 4 | #695 | — |
| 622 | YouTube TV | `com.google.android.apps.youtube.unplugged` | 4 | #698 | — |
| 623 | ZEE5 (Android TV) | `com.graymatrix.did` | 4 | #682 | — |
| 624 | 1DM+ | `idm.internet.download.manager.plus` | 3 | #7 | — |
| 625 | Android Auto | `com.google.android.projection.gearhead` | 3 | #15 | — |
| 626 | Anghami | `com.anghami` | 3 | #131 | — |
| 627 | atvTools | `dev.vodik7.atvtools` | 3 | #678 | — |
| 628 | BandLab | `com.bandlab.bandlab` | 3 | #681 | — |
| 629 | CamScanner | `com.intsig.camscanner` | 3 | #100 | — |
| 630 | Coddy | `tech.coddy.coddyapp` | 3 | #104 | — |
| 631 | Cronometer | `com.cronometer.android.gold` | 3 | #30 | — |
| 632 | Deezer | `deezer.android.app` | 3 | #673 | — |
| 633 | DramaWave | `com.dramawave.app` | 3 | #691 | — |
| 634 | Facebook Lite | `com.facebook.lite` | 3 | #671 | — |
| 635 | Flipkart | `com.flipkart.android` | 3 | #363 | — |
| 636 | Gmail | `com.google.android.gm` | 3 | #672 | — |
| 637 | Life360 | `com.life360.android.safetymapd` | 3 | #106 | — |
| 638 | MEGA | `mega.privacy.android.app` | 3 | #26 | — |
| 639 | Minecraft | `com.mojang.minecraftpe` | 3 | #686 | — |
| 640 | MovieBox TV | `com.community.mbox.tv` | 3 | #669 | — |
| 641 | MX Player Pro | `com.mxtech.videoplayer.pro` | 3 | #19 | — |
| 642 | My Talking Tom 2 | `com.outfit7.mytalkingtom2` | 3 | #675 | — |
| 643 | Netflix (Android TV) | `com.netflix.ninja` | 3 | #683 | — |
| 644 | Pdb | `pdb.app` | 3 | #11 | — |
| 645 | ReadEra | `org.readera` | 3 | #119 | — |
| 646 | Samsung Notes | `com.samsung.android.app.notes` | 3 | #107 | — |
| 647 | SonyLIV (Android TV) | `com.sonyliv` | 3 | #693 | — |
| 648 | Spotify (TV) | `com.spotify.tv.android` | 3 | #112 | — |
| 649 | Stremio Android TV | `com.stremio.one` | 3 | #687 | — |
| 650 | TIDAL | `com.aspiro.tidal` | 3 | #674 | — |
| 651 | UNO | `com.matteljv.uno` | 3 | #670 | — |
| 652 | VK Video | `com.vk.vkvideo` | 3 | #3 | — |
| 653 | VSCO | `com.vsco.cam` | 3 | #680 | — |
| 654 | Yandex Music | `ru.yandex.music` | 3 | #676 | — |
| 655 | YouTube VR | `com.google.android.apps.youtube.vr.oculus` | 3 | #27 | — |
| 656 | Zedge Wallpapers & Ringtones | `net.zedge.android` | 3 | #663 | — |
<!-- AI_PATCH_RANKING_END -->