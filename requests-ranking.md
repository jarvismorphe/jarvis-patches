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
| 1 | Spotify | `com.spotify.music` | 632 | #566 | — |
| 2 | AdGuard VPN — private proxy | `com.adguard.vpn` | 409 | #646 | — |
| 3 | Obsidian | `md.obsidian` | 275 | #183 | — |
| 4 | 8 Ball Pool | `com.miniclip.eightballpool` | 267 | #482 | — |
| 5 | Balatro | `com.playstack.balatro.android` | 248 | #570 | ran |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 235 | #563 | ran |
| 7 | DeepL Translate | `com.deepl.mobiletranslator` | 231 | #387 | — |
| 8 | FL Studio Mobile | `com.imageline.FLM` | 226 | #568 | — |
| 9 | Geometry Dash | `com.robtopx.geometryjump` | 210 | #551 | ran |
| 10 | Steam | `com.valvesoftware.android.steam.community` | 186 | #283 | — |
| 11 | MediaFire | `com.mediafire.android` | 185 | #389 | — |
| 12 | Glassify: Widgets & Themes | `com.mahmoudzadah.glassifywidgets` | 178 | #600 | ran |
| 13 | Google Drive | `com.google.android.apps.docs` | 175 | #273 | — |
| 14 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 173 | #487 | — |
| 15 | Signal Private Messenger | `org.thoughtcrime.securesms` | 165 | #379 | — |
| 16 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 161 | #262 | — |
| 17 | TP-Link Tapo | `com.tplink.iot` | 161 | #620 | ran |
| 18 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 160 | #274 | — |
| 19 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 160 | #525 | ran |
| 20 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 155 | #413 | — |
| 21 | Google Translate | `com.google.android.apps.translate` | 148 | #337 | — |
| 22 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 144 | #427 | — |
| 23 | Temp Mail - Temporary Email | `com.tempmail` | 142 | #352 | — |
| 24 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 140 | #440 | ran |
| 25 | Truecaller | `com.truecaller` | 140 | #369 | — |
| 26 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 139 | #560 | — |
| 27 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 133 | #490 | — |
| 28 | WhatsApp | `com.whatsapp` | 132 | #500 | — |
| 29 | BitLife - Life Simulator | `com.candywriter.bitlife` | 131 | #512 | — |
| 30 | Google Lens | `com.google.ar.lens` | 130 | #248 | — |
| 31 | Blinkit: Groceries & more | `com.grofers.customerapp` | 127 | #630 | — |
| 32 | Grindr - Gay Dating & Chat | `com.grindrapp.android` | 126 | #588 | — |
| 33 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 121 | #355 | — |
| 34 | Snapseed | `com.niksoftware.snapseed` | 121 | #299 | — |
| 35 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 116 | #631 | — |
| 36 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 113 | #574 | — |
| 37 | AdGuard Mail & Temp Mail | `com.adguard.email` | 107 | #613 | — |
| 38 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 107 | #402 | — |
| 39 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 104 | #439 | — |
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
| 53 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 81 | #491 | ran |
| 54 | Wallpaper Engine | `io.wallpaperengine.weclient` | 80 | #185 | ran |
| 55 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 80 | #479 | ran |
| 56 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 79 | #495 | ran |
| 57 | TuneIn Radio: Music & Sports | `tunein.player` | 78 | #455 | — |
| 58 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 59 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 77 | #576 | — |
| 60 | Udemy - Online Courses | `com.udemy.android` | 77 | #168 | — |
| 61 | Google Keep - Notes and lists | `com.google.android.keep` | 76 | #272 | — |
| 62 | Zomato: Food Delivery & Dining | `com.application.zomato` | 75 | #628 | — |
| 63 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 64 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 72 | #577 | — |
| 65 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 72 | #597 | — |
| 66 | Aloha Browser - Private VPN | `com.aloha.browser` | 71 | #619 | — |
| 67 | Brawl Stars | `com.supercell.brawlstars` | 70 | #425 | — |
| 68 | Google Docs | `com.google.android.apps.docs.editors.docs` | 70 | #252 | — |
| 69 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 70 | #587 | — |
| 70 | Wallpapers | `com.google.android.apps.wallpaper` | 70 | #416 | — |
| 71 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 67 | #608 | — |
| 72 | Ludo King® | `com.ludo.king` | 67 | #377 | — |
| 73 | Photoroom: AI Photo & Video | `com.photoroom.app` | 66 | #539 | — |
| 74 | Uber: Rides, eats, hotels | `com.ubercab` | 66 | #346 | — |
| 75 | Google Meet | `com.google.android.apps.tachyon` | 63 | #596 | — |
| 76 | Netflix | `com.netflix.mediaclient` | 62 | #396 | — |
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
| 88 | Google Earth | `com.google.earth` | 55 | #245 | — |
| 89 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 54 | #593 | — |
| 90 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 54 | #514 | — |
| 91 | Xiaomi Home | `com.xiaomi.smarthome` | 54 | #380 | — |
| 92 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 54 | #629 | — |
| 93 | Gallery | `com.google.android.apps.photosgo` | 53 | #235 | — |
| 94 | Kagi | `com.kagi.search` | 53 | #322 | — |
| 95 | Mobolist: Phone Prices & Specs | `com.mobolist` | 53 | #586 | — |
| 96 | Coursera: Grow your career | `org.coursera.android` | 52 | #176 | — |
| 97 | Google Home | `com.google.android.apps.chromecast.app` | 51 | #286 | — |
| 98 | BALL x PIT | `com.devolverdigital.ballxpit` | 50 | #522 | — |
| 99 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 50 | #433 | — |
| 100 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 49 | #524 | — |
| 101 | Canva | `com.canva.editor` | 49 | #471 | — |
| 102 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 49 | #591 | — |
| 103 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 48 | #210 | — |
| 104 | Oxford Dictionary & Thesaurus | `com.mobisystems.msdict.embedded.wireless.oxford.dictionaryofenglish` | 48 | #502 | — |
| 105 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 48 | #285 | — |
| 106 | Steam Link | `com.valvesoftware.steamlink` | 48 | #284 | — |
| 107 | Vinted: Shop & sell pre-loved | `fr.vinted` | 48 | #426 | ran |
| 108 | Google Tasks | `com.google.android.apps.tasks` | 47 | #243 | — |
| 109 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 47 | #635 | — |
| 110 | KMPlayer - All Video Player | `com.kmplayer` | 46 | #615 | — |
| 111 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 46 | #506 | — |
| 112 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 113 | Anker soundcore | `com.oceanwing.soundcore` | 45 | #430 | — |
| 114 | Google Cloud | `com.google.android.apps.cloudconsole` | 44 | #232 | — |
| 115 | Qobuz: Music & Editorial | `com.qobuz.music` | 44 | #419 | — |
| 116 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 43 | #386 | — |
| 117 | Blitzer.de PRO | `de.blitzer.plus` | 43 | #465 | — |
| 118 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 43 | #567 | — |
| 119 | Amazon Kindle: Reading App | `com.amazon.kindle` | 42 | #220 | — |
| 120 | Evo Pop | `com.zeptolab.evopop` | 42 | #110 | — |
| 121 | Calculator | `com.google.android.calculator` | 41 | #234 | — |
| 122 | Google’s Find Hub | `com.google.android.apps.adm` | 41 | #251 | — |
| 123 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 41 | #513 | — |
| 124 | Felicity Music Player (Trial) | `app.simple.felicity` | 40 | #627 | — |
| 125 | Instant Mail - disposable mail | `com.temporary.email.pro` | 40 | #643 | — |
| 126 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 40 | #499 | — |
| 127 | rednote | `com.xingin.xhs` | 40 | #378 | — |
| 128 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 39 | #353 | — |
| 129 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 39 | #624 | — |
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
| 143 | Google Classroom | `com.google.android.apps.classroom` | 36 | #249 | — |
| 144 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 36 | #250 | — |
| 145 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 36 | #555 | — |
| 146 | Brain Out®: Can you pass it? | `com.mind.quiz.brain.out` | 35 | #547 | — |
| 147 | Friday Night Funkin' | `me.funkin.fnf` | 35 | #559 | — |
| 148 | Locus Map Outdoor Navigation | `menion.android.locus` | 35 | #446 | — |
| 149 | Readle: Learn Languages Daily | `com.langster.languages` | 35 | #480 | — |
| 150 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 34 | #529 | — |
| 151 | Aurora Store (gitlab version) | `com.aurora.store` | 34 | #68 | — |
| 152 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 34 | #404 | — |
| 153 | Indeed Job Search | `com.indeed.android.jobsearch` | 34 | #206 | — |
| 154 | Last.fm | `fm.last.android` | 34 | #308 | — |
| 155 | METROV Launcher | `com.tuzkituan.metrov` | 34 | #473 | — |
| 156 | Poweramp | `com.maxmpz.audioplayer` | 34 | #28 | — |
| 157 | MovieBox TV | `com.community.mbox.tv` | 33 | #22 | — |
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
| 177 | Zalo | `com.zing.zalo` | 31 | #116 | — |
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
| 188 | Apple Music | `com.apple.android.music` | 27 | #135 | — |
| 189 | ChatGPT | `com.openai.chatgpt` | 27 | #428 | — |
| 190 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 191 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 27 | #489 | — |
| 192 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 27 | #146 | — |
| 193 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 194 | Shopee Indonesia | `com.shopee.id` | 27 | #505 | — |
| 195 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 27 | #644 | — |
| 196 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 27 | #510 | — |
| 197 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 27 | #238 | — |
| 198 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 26 | #520 | — |
| 199 | Forum, a Facebook app | `com.facebook.ember` | 26 | #317 | — |
| 200 | Google Chat | `com.google.android.apps.dynamite` | 26 | #239 | — |
| 201 | Health Connect | `com.google.android.apps.healthdata` | 26 | #246 | — |
| 202 | MemeOS Enhancer: for HyperOS | `en.hyperosdownloader` | 26 | #604 | — |
| 203 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 26 | #147 | — |
| 204 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 26 | #302 | — |
| 205 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 26 | #632 | — |
| 206 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 26 | #122 | — |
| 207 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 26 | #221 | — |
| 208 | StoryGraph | `com.thestorygraph.thestorygraph` | 26 | #159 | — |
| 209 | Bingers: TV & Movie Tracker | `app.bingers` | 25 | #636 | — |
| 210 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 25 | #464 | — |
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
| 222 | OldRoll - Vintage Film Camera | `com.accordion.analogcam` | 24 | #602 | — |
| 223 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 24 | #515 | — |
| 224 | Radio Garden | `com.jonathanpuckey.radiogarden` | 24 | #160 | — |
| 225 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 24 | #174 | ran |
| 226 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 24 | #516 | — |
| 227 | V380 Pro | `com.macrovideo.v380pro` | 24 | #488 | — |
| 228 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 23 | #401 | — |
| 229 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 23 | #501 | — |
| 230 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 231 | JioHotstar | `in.startv.hotstar` | 23 | #291 | — |
| 232 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 23 | #590 | — |
| 233 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 23 | #307 | — |
| 234 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 23 | #92 | — |
| 235 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 23 | #229 | — |
| 236 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 22 | #511 | — |
| 237 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 238 | Starbucks | `com.starbucks.mobilecard` | 22 | #616 | — |
| 239 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 21 | #45 | — |
| 240 | Electrical Calculations | `it.Ettore.calcolielettrici` | 21 | #288 | — |
| 241 | Fable: Track & Discuss Books | `co.fable.fable` | 21 | #203 | — |
| 242 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 21 | #383 | — |
| 243 | Mango Languages Learning | `com.mango.android` | 21 | #410 | — |
| 244 | Plato: Fun Multiplayer Games | `com.plato.android` | 21 | #530 | — |
| 245 | Samsung Members | `com.samsung.android.voc` | 21 | #228 | — |
| 246 | Shopee: Mua Sắm Online | `com.shopee.vn` | 21 | #303 | — |
| 247 | Zero Cleaner: clear cache | `com.redsoft.zerocleaner` | 21 | #452 | — |
| 248 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 20 | #485 | — |
| 249 | eFHUB™ 27 | `com.nova.peshub22` | 20 | #543 | — |
| 250 | Electrical Cost | `it.Ettore.spesaelettrica` | 20 | #47 | — |
| 251 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 20 | #470 | — |
| 252 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 20 | #414 | — |
| 253 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 20 | #309 | — |
| 254 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 20 | #526 | — |
| 255 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 20 | #225 | — |
| 256 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 20 | #345 | — |
| 257 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 258 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 259 | Widget Pro | `com.ayman.widget` | 20 | #598 | — |
| 260 | ArduController | `it.Ettore.arducontroller` | 19 | #43 | — |
| 261 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 19 | #260 | — |
| 262 | Google Family Link | `com.google.android.apps.kids.familylink` | 19 | #247 | — |
| 263 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 19 | #509 | — |
| 264 | Link to Windows | `com.microsoft.appmanager` | 19 | #125 | — |
| 265 | Microsoft Authenticator | `com.azure.authenticator` | 19 | #133 | — |
| 266 | Microsoft Translator | `com.microsoft.translator` | 19 | #188 | — |
| 267 | mymind | `com.mymind.access` | 19 | #304 | — |
| 268 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 269 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 19 | #289 | — |
| 270 | RaspController | `it.Ettore.raspcontroller` | 19 | #44 | — |
| 271 | SonarFace | `it.ettoregallina.sonarface` | 19 | #42 | — |
| 272 | UNiDAYS: Student Coupons | `com.myunidays` | 19 | #637 | — |
| 273 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 19 | #451 | — |
| 274 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 275 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 18 | #330 | — |
| 276 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 18 | #434 | — |
| 277 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 18 | #546 | — |
| 278 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 18 | #237 | — |
| 279 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 280 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 18 | #46 | — |
| 281 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 282 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 283 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 18 | #398 | — |
| 284 | Preply: Language lessons | `com.preply` | 18 | #212 | — |
| 285 | Carrion | `com.devolverdigital.carrion` | 17 | #497 | — |
| 286 | Chord ai - learn any song | `com.chordai` | 17 | #456 | — |
| 287 | Cookie Clicker | `org.dashnet.cookieclicker` | 17 | #572 | — |
| 288 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 17 | #450 | — |
| 289 | Forest: Stay Focused | `cc.forestapp` | 17 | #295 | — |
| 290 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 17 | #224 | — |
| 291 | HiNative - Language Learning | `com.lang8.hinative` | 17 | #204 | — |
| 292 | Homescapes | `com.playrix.homescapes` | 17 | #343 | — |
| 293 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 294 | italki: learn any language | `com.italki.app` | 17 | #270 | — |
| 295 | lares 4.0 | `it.kseniasecurity.lares4` | 17 | #41 | — |
| 296 | LightElf | `com.canwin.lightelf` | 17 | #40 | — |
| 297 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 17 | #447 | — |
| 298 | Moises: The Musician's AI App | `ai.moises` | 17 | #139 | — |
| 299 | Remote Gamepad | `com.remotegamepad` | 17 | #594 | — |
| 300 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 17 | #32 | — |
| 301 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 17 | #14 | — |
| 302 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 303 | Falou - Fast language learning | `com.moymer.falou` | 16 | #80 | — |
| 304 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 16 | #332 | — |
| 305 | Netto plus | `com.valuephone.vpnetto` | 16 | #373 | — |
| 306 | SHEIN-Shopping Online | `com.zzkko` | 16 | #392 | — |
| 307 | Stimuler AI: English Fluency | `com.stimuler` | 16 | #478 | — |
| 308 | Whering:Digital Closet Stylist | `com.whering.app` | 16 | #483 | — |
| 309 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 16 | #99 | — |
| 310 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 311 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 312 | Kik — Messaging & Chat App | `kik.android` | 15 | #457 | — |
| 313 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 15 | #57 | — |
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
| 330 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 14 | #258 | — |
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
| 347 | SoundCloud | `com.soundcloud.android` | 13 | #111 | — |
| 348 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 13 | #583 | — |
| 349 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 350 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 351 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 12 | #403 | — |
| 352 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 12 | #69 | — |
| 353 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 12 | #399 | — |
| 354 | Anonymous Chat / AnonChat | `io.anonchat` | 12 | #336 | — |
| 355 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 356 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 357 | Compress Image Size KB MB | `com.iloveimg` | 12 | #321 | — |
| 358 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 12 | #33 | — |
| 359 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 12 | #312 | — |
| 360 | Financial Times: Business News | `com.ft.news` | 12 | #556 | — |
| 361 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 362 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 363 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 364 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 12 | #259 | — |
| 365 | Samsung Sound | `com.sec.android.av.samsungsound` | 12 | #223 | — |
| 366 | Samsung Theme Park | `com.samsung.android.themedesigner` | 12 | #54 | — |
| 367 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 368 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 369 | WEBTOON | `com.naver.linewebtoon` | 12 | #324 | — |
| 370 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 371 | YouTube for Android TV | `com.google.android.youtube.tv` | 12 | #130 | — |
| 372 | AMap Global | `com.autonavi.minimap` | 11 | #310 | — |
| 373 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 374 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 375 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 11 | #605 | — |
| 376 | Bubble Screen Translate | `com.niven.translator` | 11 | #393 | — |
| 377 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 378 | Digital Wellbeing | `com.samsung.android.wellbeing` | 11 | #65 | — |
| 379 | EWA: Learn Languages | `com.ewa.ewaapp` | 11 | #444 | — |
| 380 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 381 | HeeSay: LGBTQ+ Community | `com.blued.international` | 11 | #562 | — |
| 382 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 383 | Learn Languages with Music | `com.elasthink.lyricstraining` | 11 | #199 | — |
| 384 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 11 | #540 | — |
| 385 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 386 | Pitch Trainer - Ear Training | `com.eartraining.pitchtrainer` | 11 | #462 | — |
| 387 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 11 | #230 | — |
| 388 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 389 | Samsung Cloud | `com.samsung.android.scloud` | 11 | #64 | — |
| 390 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 11 | #48 | — |
| 391 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 392 | Samsung Music | `com.sec.android.app.music` | 11 | #242 | — |
| 393 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 394 | Speak English with Loora AI | `com.loora.app` | 11 | #347 | — |
| 395 | Speak: Language Learning | `com.selabs.speak` | 11 | #78 | — |
| 396 | Sprechübung | `ai.englishcoach.intensiv` | 11 | #523 | — |
| 397 | Vigloo - Premier Short Dramas | `com.vigloo` | 11 | #652 | — |
| 398 | Air Explorer | `com.mobile.airexplorer` | 10 | #992 | ran |
| 399 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 10 | #532 | — |
| 400 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 10 | #571 | — |
| 401 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 402 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 403 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 404 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 405 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 406 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 10 | #633 | — |
| 407 | Glovo: Food & Grocery Delivery | `com.glovo` | 10 | #340 | — |
| 408 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 409 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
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
| 422 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 10 | #474 | — |
| 423 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 424 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 10 | #553 | — |
| 425 | Waze | `com.waze` | 10 | #114 | — |
| 426 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 427 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 428 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 9 | #358 | — |
| 429 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 9 | #390 | — |
| 430 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 431 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 432 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 9 | #385 | — |
| 433 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 9 | #84 | — |
| 434 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 9 | #53 | — |
| 435 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 436 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 437 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 438 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 9 | #623 | — |
| 439 | Display Assistant | `com.samsung.android.displayassistant` | 9 | #51 | — |
| 440 | F-Droid | `org.fdroid.fdroid` | 9 | #35 | — |
| 441 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 442 | HBO Max | `com.wbd.hbomax` | 9 | #126 | — |
| 443 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 9 | #71 | — |
| 444 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 445 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 446 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 447 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | ran |
| 448 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 449 | PaperKnife Plus - PDF Editor | `paperknife.plus` | 9 | #75 | — |
| 450 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 451 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 9 | #601 | — |
| 452 | Proton VPN | `ch.protonvpn.android` | 9 | #117 | — |
| 453 | PS Remote Play | `com.playstation.remoteplay` | 9 | #182 | — |
| 454 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 9 | #179 | — |
| 455 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 456 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 457 | Root: Community Chat & Voice | `com.rootapp.mobile` | 9 | #422 | — |
| 458 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 9 | #55 | — |
| 459 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 460 | Samsung Routines + | `com.samsung.android.app.routineplus` | 9 | #50 | — |
| 461 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 462 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 463 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 9 | #580 | — |
| 464 | Tapas – Comics and Novels | `com.tapastic` | 9 | #83 | — |
| 465 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 466 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 9 | #498 | — |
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
| 481 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 482 | Govee Home | `com.govee.home` | 8 | #277 | — |
| 483 | Gumtree – Buy & Sell | `com.gumtree.android` | 8 | #216 | — |
| 484 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 485 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 486 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 487 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 8 | #91 | — |
| 488 | Mapy.com | `cz.seznam.mapy` | 8 | #287 | — |
| 489 | MovieBox | `com.community.oneroom` | 8 | #564 | — |
| 490 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 8 | #334 | — |
| 491 | MyJio: For Everything Jio | `com.jio.myjio` | 8 | #325 | — |
| 492 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 8 | #344 | — |
| 493 | Nest | `com.nest.android` | 8 | #279 | — |
| 494 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 495 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 496 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 8 | #73 | — |
| 497 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 8 | #63 | — |
| 498 | Samsung News | `com.samsung.android.app.spage` | 8 | #39 | — |
| 499 | Shuffles by Pinterest | `com.pinterest.shuffles` | 8 | #420 | — |
| 500 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 501 | Suno | `com.suno.android` | 8 | #123 | — |
| 502 | TeraBox | `com.dubox.drive` | 8 | #98 | — |
| 503 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 8 | #87 | — |
| 504 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 505 | Veicolo | `it.talimac.veicolo` | 8 | #1314 | ran |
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
| 551 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 552 | YouTube TV | `com.google.android.apps.youtube.unplugged` | 7 | #129 | — |
| 553 | ZEE5 (Android TV) | `com.graymatrix.did` | 7 | #95 | — |
| 554 | AccuRadio | `com.slipstream.accuradio` | 6 | #86 | — |
| 555 | Alta Daily: Digital AI Closet | `com.alta` | 6 | #218 | — |
| 556 | Deezer | `deezer.android.app` | 6 | #8 | — |
| 557 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 558 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 6 | #1083 | ran |
| 559 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 560 | Google Chrome | `com.android.chrome` | 6 | #256 | — |
| 561 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 562 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 563 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 564 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 565 | McDonald's | `com.mcdonalds.mobileapp` | 6 | #209 | — |
| 566 | NetMirror | `app.netmirror.netmirrornew` | 6 | #359 | — |
| 567 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 568 | Prime Video | `com.amazon.avod.thirdpartyclient` | 6 | #101 | — |
| 569 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 570 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 571 | Samsung Kids | `com.sec.android.app.kidshome` | 6 | #49 | — |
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
| 588 | DramaBox | `com.storymatrix.drama` | 5 | #21 | — |
| 589 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 590 | Emochi: Chat With Character | `com.flow.mobile` | 5 | #1317 | — |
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
| 602 | Opera Browser | `com.opera.browser` | 5 | #1266 | ran |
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
| 622 | 1DM+ | `idm.internet.download.manager.plus` | 4 | #7 | — |
| 623 | AdGuard | `com.adguard.android` | 4 | #23 | — |
| 624 | APKMirror Installer | `com.apkmirror.helper.prod` | 4 | #140 | — |
| 625 | DramaWave | `com.dramawave.app` | 4 | #115 | — |
| 626 | Facebook Lite | `com.facebook.lite` | 4 | #4 | — |
| 627 | Google | `com.google.android.googlequicksearchbox` | 4 | #364 | — |
| 628 | iPusnas | `mam.reader.ipusnas` | 4 | #595 | — |
| 629 | Life360 | `com.life360.android.safetymapd` | 4 | #106 | — |
| 630 | LINE | `jp.naver.line.android` | 4 | #20 | — |
| 631 | MEGA | `mega.privacy.android.app` | 4 | #26 | — |
| 632 | Samsung Keyboard | `com.samsung.android.honeyboard` | 4 | #1221 | — |
| 633 | Screen Translate | `com.spaceship.screen.textcopy` | 4 | #297 | — |
| 634 | ScreenZen | `com.screenzen` | 4 | #127 | — |
| 635 | Stick War: Legacy | `com.maxgames.stickwarlegacy` | 4 | #1313 | ran |
| 636 | Tinder | `com.tinder` | 4 | #269 | — |
| 637 | TradingView | `com.tradingview.tradingviewapp` | 4 | #854 | — |
| 638 | VK Video | `com.vk.vkvideo` | 4 | #3 | — |
| 639 | All Video Downloader & Ace Player | `videoplayer.videodownloader.downloader` | 3 | #1315 | ran |
| 640 | Android Auto | `com.google.android.projection.gearhead` | 3 | #15 | — |
| 641 | Anghami | `com.anghami` | 3 | #131 | — |
| 642 | Angry Birds 2 | `com.rovio.baba` | 3 | #991 | — |
| 643 | Apple TV | `com.apple.atve.androidtv.appletv` | 3 | #1267 | — |
| 644 | CamScanner | `com.intsig.camscanner` | 3 | #100 | — |
| 645 | Chess.com | `com.chess` | 3 | #1316 | — |
| 646 | Coddy | `tech.coddy.coddyapp` | 3 | #104 | — |
| 647 | Cronometer | `com.cronometer.android.gold` | 3 | #30 | — |
| 648 | Flipkart | `com.flipkart.android` | 3 | #363 | — |
| 649 | Hinge | `co.hinge.app` | 3 | #1319 | — |
| 650 | My Talking Tom 2 | `com.outfit7.mytalkingtom2` | 3 | #1002 | ran |
| 651 | Netflix (Android TV) | `com.netflix.ninja` | 3 | #96 | — |
| 652 | Niagara Launcher | `bitpit.launcher` | 3 | #901 | — |
| 653 | Pdb | `pdb.app` | 3 | #11 | — |
| 654 | Plague Inc. | `com.miniclip.plagueinc` | 3 | #807 | — |
| 655 | Proton Pass | `proton.android.pass` | 3 | #1318 | — |
| 656 | ReadEra | `org.readera` | 3 | #119 | — |
| 657 | Samsung Notes | `com.samsung.android.app.notes` | 3 | #107 | — |
| 658 | Sensu | `com.piyush.pie` | 3 | #759 | — |
| 659 | Spotify (TV) | `com.spotify.tv.android` | 3 | #112 | — |
| 660 | Stremio Android TV | `com.stremio.one` | 3 | #105 | — |
| 661 | Video Player All Format | `video.player.videoplayer` | 3 | #1174 | — |
| 662 | YouTube VR | `com.google.android.apps.youtube.vr.oculus` | 3 | #27 | — |
| 663 | Zedge Wallpapers & Ringtones | `net.zedge.android` | 3 | #663 | — |
<!-- AI_PATCH_RANKING_END -->