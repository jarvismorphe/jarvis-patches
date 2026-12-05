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
| 1 | Spotify | `com.spotify.music` | 642 | #566 | — |
| 2 | AdGuard VPN — private proxy | `com.adguard.vpn` | 413 | #646 | — |
| 3 | Obsidian | `md.obsidian` | 279 | #183 | — |
| 4 | 8 Ball Pool | `com.miniclip.eightballpool` | 269 | #482 | — |
| 5 | Balatro | `com.playstack.balatro.android` | 248 | #570 | ran |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 239 | #563 | ran |
| 7 | DeepL Translate | `com.deepl.mobiletranslator` | 233 | #387 | — |
| 8 | FL Studio Mobile | `com.imageline.FLM` | 230 | #568 | — |
| 9 | Geometry Dash | `com.robtopx.geometryjump` | 211 | #551 | ran |
| 10 | Steam | `com.valvesoftware.android.steam.community` | 190 | #283 | — |
| 11 | MediaFire | `com.mediafire.android` | 186 | #389 | — |
| 12 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 179 | #487 | — |
| 13 | Google Drive | `com.google.android.apps.docs` | 175 | #273 | — |
| 14 | Signal Private Messenger | `org.thoughtcrime.securesms` | 170 | #379 | — |
| 15 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 164 | #274 | — |
| 16 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 164 | #525 | ran |
| 17 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 163 | #262 | — |
| 18 | TP-Link Tapo | `com.tplink.iot` | 162 | #620 | ran |
| 19 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 157 | #413 | — |
| 20 | Google Translate | `com.google.android.apps.translate` | 149 | #337 | — |
| 21 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 145 | #427 | — |
| 22 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 142 | #440 | ran |
| 23 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 140 | #560 | — |
| 24 | Truecaller | `com.truecaller` | 140 | #369 | — |
| 25 | WhatsApp | `com.whatsapp` | 134 | #500 | — |
| 26 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 133 | #490 | — |
| 27 | BitLife - Life Simulator | `com.candywriter.bitlife` | 132 | #512 | — |
| 28 | Google Lens | `com.google.ar.lens` | 130 | #248 | — |
| 29 | Blinkit: Groceries & more | `com.grofers.customerapp` | 127 | #630 | — |
| 30 | Grindr - Gay Dating & Chat | `com.grindrapp.android` | 126 | #588 | — |
| 31 | Snapseed | `com.niksoftware.snapseed` | 126 | #299 | — |
| 32 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 123 | #355 | — |
| 33 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 116 | #631 | — |
| 34 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 113 | #574 | — |
| 35 | AdGuard Mail & Temp Mail | `com.adguard.email` | 109 | #613 | — |
| 36 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 107 | #402 | — |
| 37 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 105 | #439 | — |
| 38 | Files by Google | `com.google.android.apps.nbu.files` | 105 | #360 | — |
| 39 | YouTube Studio | `com.google.android.apps.youtube.creator` | 99 | #391 | — |
| 40 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 98 | #519 | — |
| 41 | Snapchat | `com.snapchat.android` | 97 | #128 | — |
| 42 | Dead Cells | `com.playdigious.deadcells.mobile` | 95 | #435 | — |
| 43 | Notion: AI Workspace | `notion.id` | 95 | #290 | — |
| 44 | Character AI: Chat, Talk, Text | `ai.character.app` | 93 | #507 | — |
| 45 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 92 | #397 | — |
| 46 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 89 | #241 | — |
| 47 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 87 | #189 | ran |
| 48 | Google Assistant | `com.google.android.apps.googleassistant` | 86 | #233 | — |
| 49 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 86 | #626 | — |
| 50 | Readest: EPUB & PDF Reader | `com.bilingify.readest` | 83 | #412 | ran |
| 51 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 83 | #491 | ran |
| 52 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 81 | #495 | ran |
| 53 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 81 | #479 | ran |
| 54 | Wallpaper Engine | `io.wallpaperengine.weclient` | 80 | #185 | ran |
| 55 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 56 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 77 | #576 | — |
| 57 | Google Keep - Notes and lists | `com.google.android.keep` | 77 | #272 | — |
| 58 | Udemy - Online Courses | `com.udemy.android` | 77 | #168 | — |
| 59 | Zomato: Food Delivery & Dining | `com.application.zomato` | 75 | #628 | — |
| 60 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 73 | #577 | — |
| 61 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 62 | Wallpapers | `com.google.android.apps.wallpaper` | 72 | #416 | — |
| 63 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 72 | #597 | — |
| 64 | Brawl Stars | `com.supercell.brawlstars` | 71 | #425 | — |
| 65 | Google Docs | `com.google.android.apps.docs.editors.docs` | 70 | #252 | — |
| 66 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 70 | #587 | — |
| 67 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 67 | #608 | — |
| 68 | Ludo King® | `com.ludo.king` | 67 | #377 | — |
| 69 | Photoroom: AI Photo & Video | `com.photoroom.app` | 66 | #539 | — |
| 70 | Uber: Rides, eats, hotels | `com.ubercab` | 66 | #346 | — |
| 71 | Google Meet | `com.google.android.apps.tachyon` | 63 | #596 | — |
| 72 | Netflix | `com.netflix.mediaclient` | 63 | #396 | — |
| 73 | addy.io | `host.stjin.anonaddy` | 62 | #323 | — |
| 74 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 62 | #314 | — |
| 75 | Getcontact | `app.source.getcontact` | 61 | #634 | — |
| 76 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 61 | #538 | — |
| 77 | Automatic Tag Editor | `com.fillobotto.mp3tagger` | 59 | #372 | — |
| 78 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 59 | #481 | — |
| 79 | Shopee MY: No Shipping Fee | `com.shopee.my` | 58 | #611 | — |
| 80 | TDM: Files Download Manager | `com.tdm.manager` | 58 | #582 | — |
| 81 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 57 | #599 | — |
| 82 | Stumble Guys | `com.kitkagames.fallbuddies` | 57 | #367 | — |
| 83 | Kagi | `com.kagi.search` | 56 | #322 | — |
| 84 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 85 | Google Earth | `com.google.earth` | 55 | #245 | — |
| 86 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 54 | #593 | — |
| 87 | Gallery | `com.google.android.apps.photosgo` | 54 | #235 | — |
| 88 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 54 | #514 | — |
| 89 | Xiaomi Home | `com.xiaomi.smarthome` | 54 | #380 | — |
| 90 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 54 | #629 | — |
| 91 | Mobolist: Phone Prices & Specs | `com.mobolist` | 53 | #586 | — |
| 92 | Coursera: Grow your career | `org.coursera.android` | 52 | #176 | — |
| 93 | BALL x PIT | `com.devolverdigital.ballxpit` | 50 | #522 | — |
| 94 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 50 | #433 | — |
| 95 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 50 | #285 | — |
| 96 | Steam Link | `com.valvesoftware.steamlink` | 50 | #284 | — |
| 97 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 49 | #524 | — |
| 98 | Canva | `com.canva.editor` | 49 | #471 | — |
| 99 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 49 | #591 | — |
| 100 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 48 | #210 | — |
| 101 | KMPlayer - All Video Player | `com.kmplayer` | 48 | #615 | — |
| 102 | Oxford Dictionary & Thesaurus | `com.mobisystems.msdict.embedded.wireless.oxford.dictionaryofenglish` | 48 | #502 | — |
| 103 | Vinted: Shop & sell pre-loved | `fr.vinted` | 48 | #426 | ran |
| 104 | Google Tasks | `com.google.android.apps.tasks` | 47 | #243 | — |
| 105 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 47 | #635 | — |
| 106 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 46 | #506 | — |
| 107 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 108 | Anker soundcore | `com.oceanwing.soundcore` | 45 | #430 | — |
| 109 | Blitzer.de PRO | `de.blitzer.plus` | 45 | #465 | — |
| 110 | Google Cloud | `com.google.android.apps.cloudconsole` | 44 | #232 | — |
| 111 | Qobuz: Music & Editorial | `com.qobuz.music` | 44 | #419 | — |
| 112 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 43 | #386 | — |
| 113 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 43 | #567 | — |
| 114 | Amazon Kindle: Reading App | `com.amazon.kindle` | 42 | #220 | — |
| 115 | Calculator | `com.google.android.calculator` | 42 | #234 | — |
| 116 | Felicity Music Player (Trial) | `app.simple.felicity` | 42 | #627 | — |
| 117 | Evo Pop | `com.zeptolab.evopop` | 41 | #110 | — |
| 118 | Google’s Find Hub | `com.google.android.apps.adm` | 41 | #251 | — |
| 119 | Instant Mail - disposable mail | `com.temporary.email.pro` | 41 | #643 | — |
| 120 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 41 | #513 | — |
| 121 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 40 | #499 | — |
| 122 | rednote | `com.xingin.xhs` | 40 | #378 | — |
| 123 | Crunchyroll | `com.crunchyroll.crunchyroid` | 39 | #253 | — |
| 124 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 39 | #622 | — |
| 125 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 39 | #353 | — |
| 126 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 39 | #624 | — |
| 127 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 39 | #155 | — |
| 128 | 魔法使いの夜 | `com.aniplex.mahoyo` | 39 | #293 | — |
| 129 | Clock | `com.google.android.deskclock` | 38 | #362 | — |
| 130 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 38 | #342 | — |
| 131 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 38 | #555 | — |
| 132 | Aurora Store (gitlab version) | `com.aurora.store` | 37 | #68 | — |
| 133 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 37 | #589 | — |
| 134 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 37 | #250 | — |
| 135 | Grow Empire: Rome | `com.empire.grow.rome` | 37 | #143 | — |
| 136 | HoYoLAB | `com.mihoyo.hoyolab` | 37 | #316 | — |
| 137 | Locus Map Outdoor Navigation | `menion.android.locus` | 37 | #446 | — |
| 138 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 37 | #384 | — |
| 139 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 140 | The Catapult | `com.byv.TheCatapult` | 37 | #141 | — |
| 141 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 36 | #648 | — |
| 142 | Google Classroom | `com.google.android.apps.classroom` | 36 | #249 | — |
| 143 | METROV Launcher | `com.tuzkituan.metrov` | 36 | #473 | — |
| 144 | Poweramp | `com.maxmpz.audioplayer` | 36 | #28 | — |
| 145 | Brain Out®: Can you pass it? | `com.mind.quiz.brain.out` | 35 | #547 | — |
| 146 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 35 | #45 | — |
| 147 | Electrical Calculations | `it.Ettore.calcolielettrici` | 35 | #288 | — |
| 148 | Friday Night Funkin' | `me.funkin.fnf` | 35 | #559 | — |
| 149 | Readle: Learn Languages Daily | `com.langster.languages` | 35 | #480 | — |
| 150 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 34 | #529 | — |
| 151 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 34 | #404 | — |
| 152 | Electrical Cost | `it.Ettore.spesaelettrica` | 34 | #47 | — |
| 153 | Indeed Job Search | `com.indeed.android.jobsearch` | 34 | #206 | — |
| 154 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 34 | #406 | — |
| 155 | Last.fm | `fm.last.android` | 34 | #308 | — |
| 156 | stats.fm for Spotify | `dev.netlob.spotistats` | 34 | #167 | — |
| 157 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 33 | #149 | — |
| 158 | MovieBox TV | `com.community.mbox.tv` | 33 | #22 | — |
| 159 | RaspController | `it.Ettore.raspcontroller` | 33 | #44 | — |
| 160 | SonarFace | `it.ettoregallina.sonarface` | 33 | #42 | — |
| 161 | VSCO | `com.vsco.cam` | 33 | #29 | — |
| 162 | ArduController | `it.Ettore.arducontroller` | 32 | #43 | — |
| 163 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 32 | #443 | — |
| 164 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 32 | #557 | — |
| 165 | HelloTalk - Learn Languages | `com.hellotalk` | 32 | #409 | — |
| 166 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 32 | #46 | — |
| 167 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 32 | #289 | — |
| 168 | Slice & Dice | `com.com.tann.dice` | 32 | #503 | — |
| 169 | Zalo | `com.zing.zalo` | 32 | #116 | — |
| 170 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 171 | zFont 3 - Emoji & Font Changer | `com.htetznaing.zfont2` | 32 | #341 | — |
| 172 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 173 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 174 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 31 | #175 | — |
| 175 | MAPS.ME: Offline maps GPS Nav | `com.mapswithme.maps.pro` | 31 | #349 | — |
| 176 | Meta AI | `com.facebook.stella` | 31 | #109 | — |
| 177 | RaiPlay | `it.rainet` | 31 | #459 | — |
| 178 | Redact: Delete Tweets & Posts | `dev.redact.app` | 31 | #431 | — |
| 179 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 31 | #301 | — |
| 180 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 181 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 30 | #492 | — |
| 182 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 30 | #34 | — |
| 183 | Aloha Browser (Beta) | `com.alohamobile.browser` | 29 | #453 | — |
| 184 | Apple Music | `com.apple.android.music` | 29 | #135 | — |
| 185 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 29 | #331 | — |
| 186 | ChatGPT | `com.openai.chatgpt` | 29 | #428 | — |
| 187 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 29 | #350 | — |
| 188 | lares 4.0 | `it.kseniasecurity.lares4` | 29 | #41 | — |
| 189 | Simply Piano: Learn Piano Fast | `com.joytunes.simplypiano` | 29 | #173 | — |
| 190 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 29 | #370 | — |
| 191 | Any.do - To do list & Calendar | `com.anydo` | 28 | #585 | — |
| 192 | LightElf | `com.canwin.lightelf` | 28 | #40 | — |
| 193 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 28 | #122 | — |
| 194 | Shopee Indonesia | `com.shopee.id` | 28 | #505 | — |
| 195 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 28 | #418 | — |
| 196 | Airbrush: Face & Photo Editor | `com.magicv.airbrush` | 27 | #537 | — |
| 197 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 198 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 27 | #489 | — |
| 199 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 27 | #146 | — |
| 200 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 27 | #147 | — |
| 201 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 202 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 27 | #644 | — |
| 203 | Vice 6 Companion | `com.vice6.companion` | 27 | #298 | — |
| 204 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 27 | #510 | — |
| 205 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 27 | #238 | — |
| 206 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 26 | #520 | — |
| 207 | Forum, a Facebook app | `com.facebook.ember` | 26 | #317 | — |
| 208 | Google Chat | `com.google.android.apps.dynamite` | 26 | #239 | — |
| 209 | Health Connect | `com.google.android.apps.healthdata` | 26 | #246 | — |
| 210 | MemeOS Enhancer: for HyperOS | `en.hyperosdownloader` | 26 | #604 | — |
| 211 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 26 | #302 | — |
| 212 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 26 | #632 | — |
| 213 | Radio Garden | `com.jonathanpuckey.radiogarden` | 26 | #160 | — |
| 214 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 26 | #221 | — |
| 215 | StoryGraph | `com.thestorygraph.thestorygraph` | 26 | #159 | — |
| 216 | Bingers: TV & Movie Tracker | `app.bingers` | 25 | #636 | — |
| 217 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 25 | #464 | — |
| 218 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 25 | #496 | — |
| 219 | Loklok：HD Movie&TV | `com.risa.umbra` | 25 | #486 | — |
| 220 | Nintendo Switch App | `com.nintendo.znca` | 25 | #184 | — |
| 221 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 25 | #254 | — |
| 222 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 25 | #174 | ran |
| 223 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 24 | #469 | — |
| 224 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 24 | #606 | — |
| 225 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 226 | Google Go | `com.google.android.apps.searchlite` | 24 | #236 | — |
| 227 | Google Slides | `com.google.android.apps.docs.editors.slides` | 24 | #244 | — |
| 228 | OldRoll - Vintage Film Camera | `com.accordion.analogcam` | 24 | #602 | — |
| 229 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 24 | #515 | — |
| 230 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 24 | #516 | — |
| 231 | V380 Pro | `com.macrovideo.v380pro` | 24 | #488 | — |
| 232 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 24 | #229 | — |
| 233 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 23 | #401 | — |
| 234 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 23 | #501 | — |
| 235 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 236 | JioHotstar | `in.startv.hotstar` | 23 | #291 | — |
| 237 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 23 | #590 | — |
| 238 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 23 | #307 | — |
| 239 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 23 | #92 | — |
| 240 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 22 | #511 | — |
| 241 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 242 | Samsung Members | `com.samsung.android.voc` | 22 | #228 | — |
| 243 | Starbucks | `com.starbucks.mobilecard` | 22 | #616 | — |
| 244 | Fable: Track & Discuss Books | `co.fable.fable` | 21 | #203 | — |
| 245 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 21 | #383 | — |
| 246 | Mango Languages Learning | `com.mango.android` | 21 | #410 | — |
| 247 | Plato: Fun Multiplayer Games | `com.plato.android` | 21 | #530 | — |
| 248 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 21 | #225 | — |
| 249 | Shopee: Mua Sắm Online | `com.shopee.vn` | 21 | #303 | — |
| 250 | Zero Cleaner: clear cache | `com.redsoft.zerocleaner` | 21 | #452 | — |
| 251 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 20 | #485 | — |
| 252 | eFHUB™ 27 | `com.nova.peshub22` | 20 | #543 | — |
| 253 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 20 | #470 | — |
| 254 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 20 | #414 | — |
| 255 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 20 | #260 | — |
| 256 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 20 | #309 | — |
| 257 | Microsoft Translator | `com.microsoft.translator` | 20 | #188 | — |
| 258 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 20 | #526 | — |
| 259 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 20 | #345 | — |
| 260 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 261 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 262 | Widget Pro | `com.ayman.widget` | 20 | #598 | — |
| 263 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 19 | #434 | — |
| 264 | Google Family Link | `com.google.android.apps.kids.familylink` | 19 | #247 | — |
| 265 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 19 | #509 | — |
| 266 | Link to Windows | `com.microsoft.appmanager` | 19 | #125 | — |
| 267 | Microsoft Authenticator | `com.azure.authenticator` | 19 | #133 | — |
| 268 | mymind | `com.mymind.access` | 19 | #304 | — |
| 269 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 270 | UNiDAYS: Student Coupons | `com.myunidays` | 19 | #637 | — |
| 271 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 19 | #451 | — |
| 272 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 273 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 18 | #330 | — |
| 274 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 18 | #546 | — |
| 275 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 18 | #224 | — |
| 276 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 18 | #237 | — |
| 277 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 278 | Netto plus | `com.valuephone.vpnetto` | 18 | #373 | — |
| 279 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 280 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 281 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 18 | #398 | — |
| 282 | Preply: Language lessons | `com.preply` | 18 | #212 | — |
| 283 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 18 | #32 | — |
| 284 | Carrion | `com.devolverdigital.carrion` | 17 | #497 | — |
| 285 | Chord ai - learn any song | `com.chordai` | 17 | #456 | — |
| 286 | Cookie Clicker | `org.dashnet.cookieclicker` | 17 | #572 | — |
| 287 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 17 | #450 | — |
| 288 | Forest: Stay Focused | `cc.forestapp` | 17 | #295 | — |
| 289 | HiNative - Language Learning | `com.lang8.hinative` | 17 | #204 | — |
| 290 | Homescapes | `com.playrix.homescapes` | 17 | #343 | — |
| 291 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 292 | italki: learn any language | `com.italki.app` | 17 | #270 | — |
| 293 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 17 | #447 | — |
| 294 | Moises: The Musician's AI App | `ai.moises` | 17 | #139 | — |
| 295 | Remote Gamepad | `com.remotegamepad` | 17 | #594 | — |
| 296 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 17 | #14 | — |
| 297 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 298 | Falou - Fast language learning | `com.moymer.falou` | 16 | #80 | — |
| 299 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 16 | #332 | — |
| 300 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 16 | #57 | — |
| 301 | SHEIN-Shopping Online | `com.zzkko` | 16 | #392 | — |
| 302 | Stimuler AI: English Fluency | `com.stimuler` | 16 | #478 | — |
| 303 | Whering:Digital Closet Stylist | `com.whering.app` | 16 | #483 | — |
| 304 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 16 | #99 | — |
| 305 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 306 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 307 | Kik — Messaging & Chat App | `kik.android` | 15 | #457 | — |
| 308 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 15 | #258 | — |
| 309 | Shopee: Black Friday 2026 | `com.shopee.br` | 15 | #468 | — |
| 310 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 15 | #328 | — |
| 311 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 312 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 15 | #518 | — |
| 313 | Too Good To Go: End Food Waste | `com.app.tgtg` | 15 | #158 | — |
| 314 | AlfredCamera Home Security app | `com.ivuu` | 14 | #441 | — |
| 315 | Atoms - from Atomic Habits | `app.getatoms.android` | 14 | #198 | — |
| 316 | DuoCards - Vocabulary Builder | `com.duocards.app` | 14 | #407 | — |
| 317 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 318 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 319 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 320 | Google Messages | `com.google.android.apps.messaging` | 14 | #108 | — |
| 321 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 14 | #381 | — |
| 322 | Hik-Connect - for End User | `com.connect.enduser` | 14 | #36 | — |
| 323 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 14 | #461 | — |
| 324 | Meta Horizon | `com.oculus.twilight` | 14 | #335 | — |
| 325 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 326 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 14 | #311 | — |
| 327 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 14 | #318 | — |
| 328 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 329 | Calculator | `com.miui.calculator` | 13 | #438 | — |
| 330 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 331 | German Dictionary for Learners | `de.verbformen.app` | 13 | #463 | — |
| 332 | Grok | `ai.x.grok` | 13 | #338 | — |
| 333 | Home Connect | `com.bshg.homeconnect.android.release` | 13 | #37 | — |
| 334 | JioGames: Play Cloud Games | `com.jio.jiogames` | 13 | #161 | — |
| 335 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 13 | #614 | — |
| 336 | Music Speed Changer | `com.smp.musicspeed` | 13 | #542 | — |
| 337 | My Stocks Portfolio | `co.peeksoft.stocks` | 13 | #647 | — |
| 338 | Oura | `com.ouraring.oura` | 13 | #163 | — |
| 339 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 13 | #432 | — |
| 340 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 341 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 13 | #259 | — |
| 342 | Samsung Theme Park | `com.samsung.android.themedesigner` | 13 | #54 | — |
| 343 | SoundCloud | `com.soundcloud.android` | 13 | #111 | — |
| 344 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 13 | #583 | — |
| 345 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 346 | WEBTOON | `com.naver.linewebtoon` | 13 | #324 | — |
| 347 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 348 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 12 | #403 | — |
| 349 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 12 | #69 | — |
| 350 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 12 | #399 | — |
| 351 | Anonymous Chat / AnonChat | `io.anonchat` | 12 | #336 | — |
| 352 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 353 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 354 | Compress Image Size KB MB | `com.iloveimg` | 12 | #321 | — |
| 355 | Digital Wellbeing | `com.samsung.android.wellbeing` | 12 | #65 | — |
| 356 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 12 | #33 | — |
| 357 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 12 | #312 | — |
| 358 | Financial Times: Business News | `com.ft.news` | 12 | #556 | — |
| 359 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 360 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 361 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 362 | Samsung Cloud | `com.samsung.android.scloud` | 12 | #64 | — |
| 363 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 12 | #48 | — |
| 364 | Samsung Sound | `com.sec.android.av.samsungsound` | 12 | #223 | — |
| 365 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 366 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 367 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 368 | YouTube for Android TV | `com.google.android.youtube.tv` | 12 | #130 | — |
| 369 | AMap Global | `com.autonavi.minimap` | 11 | #310 | — |
| 370 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 371 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 372 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 11 | #605 | — |
| 373 | Bubble Screen Translate | `com.niven.translator` | 11 | #393 | — |
| 374 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 375 | EWA: Learn Languages | `com.ewa.ewaapp` | 11 | #444 | — |
| 376 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 377 | HeeSay: LGBTQ+ Community | `com.blued.international` | 11 | #562 | — |
| 378 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 379 | Learn Languages with Music | `com.elasthink.lyricstraining` | 11 | #199 | — |
| 380 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 11 | #540 | — |
| 381 | Nice Catch | `com.samsung.android.app.goodcatch` | 11 | #56 | — |
| 382 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 383 | Pitch Trainer - Ear Training | `com.eartraining.pitchtrainer` | 11 | #462 | — |
| 384 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 11 | #230 | — |
| 385 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 386 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 387 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 11 | #66 | — |
| 388 | Samsung Music | `com.sec.android.app.music` | 11 | #242 | — |
| 389 | Samsung NotiStar | `com.samsung.systemui.notilus` | 11 | #52 | — |
| 390 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 391 | Speak English with Loora AI | `com.loora.app` | 11 | #347 | — |
| 392 | Speak: Language Learning | `com.selabs.speak` | 11 | #78 | — |
| 393 | Sprechübung | `ai.englishcoach.intensiv` | 11 | #523 | — |
| 394 | Vigloo - Premier Short Dramas | `com.vigloo` | 11 | #652 | — |
| 395 | Air Explorer | `com.mobile.airexplorer` | 10 | #992 | ran |
| 396 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 10 | #532 | — |
| 397 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 10 | #53 | — |
| 398 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 10 | #571 | — |
| 399 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 400 | Display Assistant | `com.samsung.android.displayassistant` | 10 | #51 | — |
| 401 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 402 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 403 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 404 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 405 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 10 | #633 | — |
| 406 | Glovo: Food & Grocery Delivery | `com.glovo` | 10 | #340 | — |
| 407 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 408 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 409 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 10 | #400 | — |
| 410 | Metronome Beats | `com.andymstone.metronome` | 10 | #448 | — |
| 411 | Minecraft | `com.mojang.minecraftpe` | 10 | #102 | — |
| 412 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 413 | Proton VPN | `ch.protonvpn.android` | 10 | #117 | — |
| 414 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 10 | #180 | — |
| 415 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 10 | #333 | — |
| 416 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 10 | #554 | — |
| 417 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 418 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 10 | #55 | — |
| 419 | Samsung Routines + | `com.samsung.android.app.routineplus` | 10 | #50 | — |
| 420 | Shadow Fight 2 | `com.nekki.shadowfight` | 10 | #97 | — |
| 421 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 10 | #474 | — |
| 422 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 423 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 10 | #553 | — |
| 424 | Waze | `com.waze` | 10 | #114 | — |
| 425 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 426 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 427 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 9 | #358 | — |
| 428 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 9 | #390 | — |
| 429 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 430 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 431 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 9 | #385 | — |
| 432 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 9 | #84 | — |
| 433 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 434 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 435 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 436 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 9 | #623 | — |
| 437 | F-Droid | `org.fdroid.fdroid` | 9 | #35 | — |
| 438 | Govee Home | `com.govee.home` | 9 | #277 | — |
| 439 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 440 | HBO Max | `com.wbd.hbomax` | 9 | #126 | — |
| 441 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 9 | #71 | — |
| 442 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 443 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 444 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 445 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | ran |
| 446 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 447 | PaperKnife Plus - PDF Editor | `paperknife.plus` | 9 | #75 | — |
| 448 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 449 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 9 | #601 | — |
| 450 | PS Remote Play | `com.playstation.remoteplay` | 9 | #182 | — |
| 451 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 9 | #179 | — |
| 452 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 453 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 454 | Root: Community Chat & Voice | `com.rootapp.mobile` | 9 | #422 | — |
| 455 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 456 | Samsung News | `com.samsung.android.app.spage` | 9 | #39 | — |
| 457 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 458 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 459 | Suno | `com.suno.android` | 9 | #123 | — |
| 460 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 9 | #580 | — |
| 461 | Tapas – Comics and Novels | `com.tapastic` | 9 | #83 | — |
| 462 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 463 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 9 | #498 | — |
| 464 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 9 | #667 | ran |
| 465 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 9 | #429 | — |
| 466 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 467 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 468 | VNeID | `com.vnid` | 9 | #294 | — |
| 469 | Al Quran Indonesia | `com.andi.alquran.id` | 8 | #477 | — |
| 470 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 471 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 8 | #371 | — |
| 472 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 473 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 474 | Depop - Buy & Sell Clothes | `com.depop` | 8 | #565 | — |
| 475 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 8 | #442 | — |
| 476 | Dunk Shot | `com.ketchapp.dunkshot` | 8 | #625 | — |
| 477 | Ethaf إتحاف | `com.ASC.Ethaaf` | 8 | #202 | — |
| 478 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 479 | Gumtree – Buy & Sell | `com.gumtree.android` | 8 | #216 | — |
| 480 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 481 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 482 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 483 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 8 | #91 | — |
| 484 | Mapy.com | `cz.seznam.mapy` | 8 | #287 | — |
| 485 | MovieBox | `com.community.oneroom` | 8 | #564 | — |
| 486 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 8 | #334 | — |
| 487 | MyJio: For Everything Jio | `com.jio.myjio` | 8 | #325 | — |
| 488 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 8 | #344 | — |
| 489 | Nest | `com.nest.android` | 8 | #279 | — |
| 490 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 491 | Pentastic | `com.samsung.android.pentastic` | 8 | #67 | — |
| 492 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 493 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 8 | #73 | — |
| 494 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 8 | #63 | — |
| 495 | Samsung Tips | `com.samsung.android.app.tips` | 8 | #59 | — |
| 496 | Shuffles by Pinterest | `com.pinterest.shuffles` | 8 | #420 | — |
| 497 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 498 | TeraBox | `com.dubox.drive` | 8 | #98 | — |
| 499 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 8 | #87 | — |
| 500 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 501 | Veicolo | `it.talimac.veicolo` | 8 | #1314 | ran |
| 502 | Voidpet Garden: Mental Health | `com.voidpet` | 8 | #90 | — |
| 503 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 8 | #376 | — |
| 504 | Yoga \| Down Dog | `com.downdogapp` | 8 | #618 | — |
| 505 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 506 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 7 | #278 | — |
| 507 | BandLab | `com.bandlab.bandlab` | 7 | #76 | — |
| 508 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 509 | Bluetooth Keyboard & Mouse | `io.appground.blek` | 7 | #134 | — |
| 510 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 511 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 512 | Deezer | `deezer.android.app` | 7 | #8 | — |
| 513 | Disney+ | `com.disney.disneyplus` | 7 | #120 | — |
| 514 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 515 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 516 | Expressive Island | `app.expressiveisland` | 7 | #1322 | — |
| 517 | Find Me Gluten Free | `com.fmgf.free` | 7 | #454 | — |
| 518 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 7 | #528 | — |
| 519 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 520 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 7 | #255 | — |
| 521 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 7 | #263 | — |
| 522 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | — |
| 523 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 7 | #642 | — |
| 524 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 525 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 526 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 527 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 7 | #194 | — |
| 528 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 529 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 530 | Masterstrap | `com.masterstrap.app` | 7 | #666 | — |
| 531 | Mealbird: Macro Meal Planner | `app.mealbird` | 7 | #395 | — |
| 532 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 533 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 534 | PlayStation Family | `com.playstation.ohana.android` | 7 | #181 | — |
| 535 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 536 | PrinterShare | `com.dynamixsoftware.printershare` | 7 | #136 | — |
| 537 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 7 | #219 | — |
| 538 | Randonautica | `com.randonautica.app` | 7 | #296 | — |
| 539 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 540 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 541 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 542 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 543 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 544 | Telegram | `org.telegram.messenger` | 7 | #113 | — |
| 545 | TIDAL | `com.aspiro.tidal` | 7 | #9 | — |
| 546 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 7 | #103 | — |
| 547 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 7 | #10 | — |
| 548 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 549 | YouTube TV | `com.google.android.apps.youtube.unplugged` | 7 | #129 | — |
| 550 | ZEE5 (Android TV) | `com.graymatrix.did` | 7 | #95 | — |
| 551 | AccuRadio | `com.slipstream.accuradio` | 6 | #86 | — |
| 552 | Alta Daily: Digital AI Closet | `com.alta` | 6 | #218 | — |
| 553 | Bumble | `com.bumble.app` | 6 | #25 | — |
| 554 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 555 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 6 | #1083 | ran |
| 556 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 557 | Google Chrome | `com.android.chrome` | 6 | #256 | — |
| 558 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 559 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 560 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 561 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 562 | McDonald's | `com.mcdonalds.mobileapp` | 6 | #209 | — |
| 563 | NetMirror | `app.netmirror.netmirrornew` | 6 | #359 | — |
| 564 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 565 | Prime Video | `com.amazon.avod.thirdpartyclient` | 6 | #101 | — |
| 566 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 567 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 568 | Save, earn, thrive with TOTUM | `com.totum.student` | 6 | #38 | — |
| 569 | Skool | `com.skool.skoolcommunities` | 6 | #88 | — |
| 570 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 571 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 572 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 573 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 574 | UNO | `com.matteljv.uno` | 6 | #995 | ran |
| 575 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 576 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 6 | #79 | — |
| 577 | Whicons - White Icon Pack | `com.whicons.iconpack` | 6 | #196 | — |
| 578 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 579 | atvTools | `dev.vodik7.atvtools` | 5 | #1149 | ran |
| 580 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | — |
| 581 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 582 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 583 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 584 | DramaBox | `com.storymatrix.drama` | 5 | #21 | — |
| 585 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 586 | Emochi: Chat With Character | `com.flow.mobile` | 5 | #1317 | — |
| 587 | Gmail | `com.google.android.gm` | 5 | #5 | — |
| 588 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 589 | Influenster | `com.influenster` | 5 | #267 | — |
| 590 | INSMART Health | `com.lefu.insmart` | 5 | #170 | — |
| 591 | iPusnas | `mam.reader.ipusnas` | 5 | #595 | — |
| 592 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 593 | JBL Headphones | `jbl.stc.com` | 5 | #240 | — |
| 594 | MX Player Pro | `com.mxtech.videoplayer.pro` | 5 | #19 | — |
| 595 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 5 | #494 | — |
| 596 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 597 | Ninja Arashi 3 | `com.bpg.ninjaarashi3` | 5 | #18 | — |
| 598 | Northern train tickets & times | `org.northernrail.android` | 5 | #271 | — |
| 599 | Opera Browser | `com.opera.browser` | 5 | #1266 | ran |
| 600 | Pattern Health | `health.pattern.android` | 5 | #150 | — |
| 601 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 5 | #437 | — |
| 602 | Pinterest | `com.pinterest` | 5 | #758 | — |
| 603 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 604 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 605 | Score! Hero | `com.firsttouchgames.story` | 5 | #665 | — |
| 606 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 607 | SonyLIV (Android TV) | `com.sonyliv` | 5 | #118 | — |
| 608 | Speech Recognition & Synthesis | `com.google.android.tts` | 5 | #121 | — |
| 609 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 5 | #201 | — |
| 610 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 611 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 612 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 5 | #423 | — |
| 613 | VK Video | `com.vk.vkvideo` | 5 | #3 | — |
| 614 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 5 | #6 | — |
| 615 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 616 | Wink | `com.meitu.wink` | 5 | #31 | — |
| 617 | Yandex Music | `ru.yandex.music` | 5 | #16 | — |
| 618 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 619 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 620 | 1DM+ | `idm.internet.download.manager.plus` | 4 | #7 | — |
| 621 | AdGuard | `com.adguard.android` | 4 | #23 | — |
| 622 | APKMirror Installer | `com.apkmirror.helper.prod` | 4 | #140 | — |
| 623 | Coddy | `tech.coddy.coddyapp` | 4 | #104 | — |
| 624 | DramaWave | `com.dramawave.app` | 4 | #115 | — |
| 625 | Facebook Lite | `com.facebook.lite` | 4 | #4 | — |
| 626 | Google | `com.google.android.googlequicksearchbox` | 4 | #364 | — |
| 627 | Kick | `com.kick.mobile` | 4 | #1323 | — |
| 628 | Life360 | `com.life360.android.safetymapd` | 4 | #106 | — |
| 629 | LINE | `jp.naver.line.android` | 4 | #20 | — |
| 630 | MEGA | `mega.privacy.android.app` | 4 | #26 | — |
| 631 | Netflix (Android TV) | `com.netflix.ninja` | 4 | #96 | — |
| 632 | Samsung Keyboard | `com.samsung.android.honeyboard` | 4 | #1221 | — |
| 633 | Screen Translate | `com.spaceship.screen.textcopy` | 4 | #297 | — |
| 634 | ScreenZen | `com.screenzen` | 4 | #127 | — |
| 635 | Stick War: Legacy | `com.maxgames.stickwarlegacy` | 4 | #1313 | ran |
| 636 | Tinder | `com.tinder` | 4 | #269 | — |
| 637 | TradingView | `com.tradingview.tradingviewapp` | 4 | #854 | — |
| 638 | Yanosik | `pl.neptis.yanosik.mobi.android` | 4 | #1320 | — |
| 639 | Zedge Wallpapers & Ringtones | `net.zedge.android` | 4 | #663 | — |
| 640 | All Video Downloader & Ace Player | `videoplayer.videodownloader.downloader` | 3 | #1315 | ran |
| 641 | Android Auto | `com.google.android.projection.gearhead` | 3 | #15 | — |
| 642 | Anghami | `com.anghami` | 3 | #131 | — |
| 643 | Angry Birds 2 | `com.rovio.baba` | 3 | #991 | — |
| 644 | Apple TV | `com.apple.atve.androidtv.appletv` | 3 | #1267 | — |
| 645 | CamScanner | `com.intsig.camscanner` | 3 | #100 | — |
| 646 | Chess.com | `com.chess` | 3 | #1316 | — |
| 647 | Cronometer | `com.cronometer.android.gold` | 3 | #30 | — |
| 648 | Firefox | `org.mozilla.firefox` | 3 | #1324 | — |
| 649 | Flipkart | `com.flipkart.android` | 3 | #363 | — |
| 650 | Hinge | `co.hinge.app` | 3 | #1319 | — |
| 651 | My Talking Tom 2 | `com.outfit7.mytalkingtom2` | 3 | #1002 | ran |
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
<!-- AI_PATCH_RANKING_END -->