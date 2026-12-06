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
| 1 | Spotify | `com.spotify.music` | 646 | #566 | — |
| 2 | AdGuard VPN — private proxy | `com.adguard.vpn` | 414 | #646 | — |
| 3 | Obsidian | `md.obsidian` | 282 | #183 | — |
| 4 | 8 Ball Pool | `com.miniclip.eightballpool` | 272 | #482 | — |
| 5 | Balatro | `com.playstack.balatro.android` | 249 | #570 | ran |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 240 | #563 | ran |
| 7 | DeepL Translate | `com.deepl.mobiletranslator` | 234 | #387 | — |
| 8 | FL Studio Mobile | `com.imageline.FLM` | 232 | #568 | — |
| 9 | Geometry Dash | `com.robtopx.geometryjump` | 213 | #551 | ran |
| 10 | Steam | `com.valvesoftware.android.steam.community` | 190 | #283 | — |
| 11 | MediaFire | `com.mediafire.android` | 187 | #389 | — |
| 12 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 181 | #487 | — |
| 13 | Google Drive | `com.google.android.apps.docs` | 176 | #273 | — |
| 14 | Signal Private Messenger | `org.thoughtcrime.securesms` | 171 | #379 | — |
| 15 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 167 | #274 | — |
| 16 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 165 | #525 | ran |
| 17 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 165 | #262 | — |
| 18 | TP-Link Tapo | `com.tplink.iot` | 162 | #620 | ran |
| 19 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 157 | #413 | — |
| 20 | Google Translate | `com.google.android.apps.translate` | 152 | #337 | — |
| 21 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 145 | #427 | — |
| 22 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 142 | #560 | — |
| 23 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 142 | #440 | ran |
| 24 | Truecaller | `com.truecaller` | 142 | #369 | — |
| 25 | WhatsApp | `com.whatsapp` | 136 | #500 | — |
| 26 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 134 | #490 | — |
| 27 | BitLife - Life Simulator | `com.candywriter.bitlife` | 132 | #512 | — |
| 28 | Google Lens | `com.google.ar.lens` | 131 | #248 | — |
| 29 | Blinkit: Groceries & more | `com.grofers.customerapp` | 127 | #630 | — |
| 30 | Grindr - Gay Dating & Chat | `com.grindrapp.android` | 127 | #588 | — |
| 31 | Snapseed | `com.niksoftware.snapseed` | 126 | #299 | — |
| 32 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 124 | #355 | — |
| 33 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 116 | #631 | — |
| 34 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 114 | #574 | — |
| 35 | AdGuard Mail & Temp Mail | `com.adguard.email` | 110 | #613 | — |
| 36 | Files by Google | `com.google.android.apps.nbu.files` | 107 | #360 | — |
| 37 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 107 | #402 | — |
| 38 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 105 | #439 | — |
| 39 | Snapchat | `com.snapchat.android` | 99 | #128 | — |
| 40 | YouTube Studio | `com.google.android.apps.youtube.creator` | 99 | #391 | — |
| 41 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 98 | #519 | — |
| 42 | Dead Cells | `com.playdigious.deadcells.mobile` | 96 | #435 | — |
| 43 | Notion: AI Workspace | `notion.id` | 96 | #290 | — |
| 44 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 95 | #397 | — |
| 45 | Character AI: Chat, Talk, Text | `ai.character.app` | 93 | #507 | — |
| 46 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 90 | #241 | — |
| 47 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 89 | #189 | ran |
| 48 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 87 | #626 | — |
| 49 | Google Assistant | `com.google.android.apps.googleassistant` | 86 | #233 | — |
| 50 | Readest: EPUB & PDF Reader | `com.bilingify.readest` | 83 | #412 | ran |
| 51 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 83 | #491 | ran |
| 52 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 83 | #479 | ran |
| 53 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 82 | #495 | ran |
| 54 | Wallpaper Engine | `io.wallpaperengine.weclient` | 80 | #185 | ran |
| 55 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 78 | #576 | — |
| 56 | Google Keep - Notes and lists | `com.google.android.keep` | 78 | #272 | — |
| 57 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 58 | Udemy - Online Courses | `com.udemy.android` | 77 | #168 | — |
| 59 | Zomato: Food Delivery & Dining | `com.application.zomato` | 75 | #628 | — |
| 60 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 74 | #597 | — |
| 61 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 73 | #577 | — |
| 62 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 63 | Wallpapers | `com.google.android.apps.wallpaper` | 73 | #416 | — |
| 64 | Brawl Stars | `com.supercell.brawlstars` | 71 | #425 | — |
| 65 | Google Docs | `com.google.android.apps.docs.editors.docs` | 70 | #252 | — |
| 66 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 70 | #587 | — |
| 67 | Ludo King® | `com.ludo.king` | 68 | #377 | — |
| 68 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 67 | #608 | — |
| 69 | Uber: Rides, eats, hotels | `com.ubercab` | 67 | #346 | — |
| 70 | Photoroom: AI Photo & Video | `com.photoroom.app` | 66 | #539 | — |
| 71 | Netflix | `com.netflix.mediaclient` | 64 | #396 | — |
| 72 | Google Meet | `com.google.android.apps.tachyon` | 63 | #596 | — |
| 73 | addy.io | `host.stjin.anonaddy` | 62 | #323 | — |
| 74 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 62 | #314 | — |
| 75 | Getcontact | `app.source.getcontact` | 61 | #634 | — |
| 76 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 61 | #538 | — |
| 77 | Automatic Tag Editor | `com.fillobotto.mp3tagger` | 59 | #372 | — |
| 78 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 59 | #481 | — |
| 79 | Shopee MY: No Shipping Fee | `com.shopee.my` | 59 | #611 | — |
| 80 | Stumble Guys | `com.kitkagames.fallbuddies` | 58 | #367 | — |
| 81 | TDM: Files Download Manager | `com.tdm.manager` | 58 | #582 | — |
| 82 | Kagi | `com.kagi.search` | 57 | #322 | — |
| 83 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 57 | #599 | — |
| 84 | Google Earth | `com.google.earth` | 56 | #245 | — |
| 85 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 86 | Xiaomi Home | `com.xiaomi.smarthome` | 55 | #380 | — |
| 87 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 54 | #593 | — |
| 88 | Gallery | `com.google.android.apps.photosgo` | 54 | #235 | — |
| 89 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 54 | #514 | — |
| 90 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 54 | #629 | — |
| 91 | Mobolist: Phone Prices & Specs | `com.mobolist` | 53 | #586 | — |
| 92 | Coursera: Grow your career | `org.coursera.android` | 52 | #176 | — |
| 93 | BALL x PIT | `com.devolverdigital.ballxpit` | 50 | #522 | — |
| 94 | Canva | `com.canva.editor` | 50 | #471 | — |
| 95 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 50 | #433 | — |
| 96 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 50 | #285 | — |
| 97 | Steam Link | `com.valvesoftware.steamlink` | 50 | #284 | — |
| 98 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 49 | #524 | — |
| 99 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 49 | #210 | — |
| 100 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 49 | #591 | — |
| 101 | KMPlayer - All Video Player | `com.kmplayer` | 48 | #615 | — |
| 102 | Oxford Dictionary & Thesaurus | `com.mobisystems.msdict.embedded.wireless.oxford.dictionaryofenglish` | 48 | #502 | — |
| 103 | Vinted: Shop & sell pre-loved | `fr.vinted` | 48 | #426 | ran |
| 104 | Google Tasks | `com.google.android.apps.tasks` | 47 | #243 | — |
| 105 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 47 | #635 | — |
| 106 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 46 | #506 | — |
| 107 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 108 | Anker soundcore | `com.oceanwing.soundcore` | 45 | #430 | — |
| 109 | Blitzer.de PRO | `de.blitzer.plus` | 45 | #465 | — |
| 110 | Amazon Kindle: Reading App | `com.amazon.kindle` | 44 | #220 | — |
| 111 | Google Cloud | `com.google.android.apps.cloudconsole` | 44 | #232 | — |
| 112 | Qobuz: Music & Editorial | `com.qobuz.music` | 44 | #419 | — |
| 113 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 44 | #567 | — |
| 114 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 43 | #386 | — |
| 115 | Calculator | `com.google.android.calculator` | 42 | #234 | — |
| 116 | Felicity Music Player (Trial) | `app.simple.felicity` | 42 | #627 | — |
| 117 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 42 | #513 | — |
| 118 | Evo Pop | `com.zeptolab.evopop` | 41 | #110 | — |
| 119 | Google’s Find Hub | `com.google.android.apps.adm` | 41 | #251 | — |
| 120 | Instant Mail - disposable mail | `com.temporary.email.pro` | 41 | #643 | — |
| 121 | rednote | `com.xingin.xhs` | 41 | #378 | — |
| 122 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 40 | #499 | — |
| 123 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 40 | #624 | — |
| 124 | 魔法使いの夜 | `com.aniplex.mahoyo` | 40 | #293 | — |
| 125 | Crunchyroll | `com.crunchyroll.crunchyroid` | 39 | #253 | — |
| 126 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 39 | #622 | — |
| 127 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 39 | #353 | — |
| 128 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 39 | #555 | — |
| 129 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 39 | #155 | — |
| 130 | Clock | `com.google.android.deskclock` | 38 | #362 | — |
| 131 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 38 | #342 | — |
| 132 | Aurora Store (gitlab version) | `com.aurora.store` | 37 | #68 | — |
| 133 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 37 | #589 | — |
| 134 | Google Classroom | `com.google.android.apps.classroom` | 37 | #249 | — |
| 135 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 37 | #250 | — |
| 136 | Grow Empire: Rome | `com.empire.grow.rome` | 37 | #143 | — |
| 137 | HoYoLAB | `com.mihoyo.hoyolab` | 37 | #316 | — |
| 138 | Locus Map Outdoor Navigation | `menion.android.locus` | 37 | #446 | — |
| 139 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 37 | #384 | — |
| 140 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 141 | The Catapult | `com.byv.TheCatapult` | 37 | #141 | — |
| 142 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 36 | #529 | — |
| 143 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 36 | #648 | — |
| 144 | METROV Launcher | `com.tuzkituan.metrov` | 36 | #473 | — |
| 145 | Poweramp | `com.maxmpz.audioplayer` | 36 | #28 | — |
| 146 | Brain Out®: Can you pass it? | `com.mind.quiz.brain.out` | 35 | #547 | — |
| 147 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 35 | #45 | — |
| 148 | Electrical Calculations | `it.Ettore.calcolielettrici` | 35 | #288 | — |
| 149 | Friday Night Funkin' | `me.funkin.fnf` | 35 | #559 | — |
| 150 | Indeed Job Search | `com.indeed.android.jobsearch` | 35 | #206 | — |
| 151 | Last.fm | `fm.last.android` | 35 | #308 | — |
| 152 | Readle: Learn Languages Daily | `com.langster.languages` | 35 | #480 | — |
| 153 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 34 | #404 | — |
| 154 | Electrical Cost | `it.Ettore.spesaelettrica` | 34 | #47 | — |
| 155 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 34 | #406 | — |
| 156 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 34 | #149 | — |
| 157 | stats.fm for Spotify | `dev.netlob.spotistats` | 34 | #167 | — |
| 158 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 33 | #443 | — |
| 159 | MovieBox TV | `com.community.mbox.tv` | 33 | #22 | — |
| 160 | RaiPlay | `it.rainet` | 33 | #459 | — |
| 161 | RaspController | `it.Ettore.raspcontroller` | 33 | #44 | — |
| 162 | SonarFace | `it.ettoregallina.sonarface` | 33 | #42 | — |
| 163 | VSCO | `com.vsco.cam` | 33 | #29 | — |
| 164 | ArduController | `it.Ettore.arducontroller` | 32 | #43 | — |
| 165 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 32 | #557 | — |
| 166 | HelloTalk - Learn Languages | `com.hellotalk` | 32 | #409 | — |
| 167 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 32 | #46 | — |
| 168 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 32 | #289 | — |
| 169 | Slice & Dice | `com.com.tann.dice` | 32 | #503 | — |
| 170 | Zalo | `com.zing.zalo` | 32 | #116 | — |
| 171 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 172 | zFont 3 - Emoji & Font Changer | `com.htetznaing.zfont2` | 32 | #341 | — |
| 173 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 174 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 175 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 31 | #175 | — |
| 176 | MAPS.ME: Offline maps GPS Nav | `com.mapswithme.maps.pro` | 31 | #349 | — |
| 177 | Meta AI | `com.facebook.stella` | 31 | #109 | — |
| 178 | Redact: Delete Tweets & Posts | `dev.redact.app` | 31 | #431 | — |
| 179 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 31 | #301 | — |
| 180 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 181 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 31 | #34 | — |
| 182 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 30 | #492 | — |
| 183 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 30 | #350 | — |
| 184 | Aloha Browser (Beta) | `com.alohamobile.browser` | 29 | #453 | — |
| 185 | Apple Music | `com.apple.android.music` | 29 | #135 | — |
| 186 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 29 | #331 | — |
| 187 | ChatGPT | `com.openai.chatgpt` | 29 | #428 | — |
| 188 | lares 4.0 | `it.kseniasecurity.lares4` | 29 | #41 | — |
| 189 | Simply Piano: Learn Piano Fast | `com.joytunes.simplypiano` | 29 | #173 | — |
| 190 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 29 | #418 | — |
| 191 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 29 | #370 | — |
| 192 | Any.do - To do list & Calendar | `com.anydo` | 28 | #585 | — |
| 193 | LightElf | `com.canwin.lightelf` | 28 | #40 | — |
| 194 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 28 | #146 | — |
| 195 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 28 | #122 | — |
| 196 | Shopee Indonesia | `com.shopee.id` | 28 | #505 | — |
| 197 | Airbrush: Face & Photo Editor | `com.magicv.airbrush` | 27 | #537 | — |
| 198 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 199 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 27 | #489 | — |
| 200 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 27 | #147 | — |
| 201 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 202 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 27 | #302 | — |
| 203 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 27 | #644 | — |
| 204 | Vice 6 Companion | `com.vice6.companion` | 27 | #298 | — |
| 205 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 27 | #510 | — |
| 206 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 27 | #238 | — |
| 207 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 26 | #520 | — |
| 208 | Forum, a Facebook app | `com.facebook.ember` | 26 | #317 | — |
| 209 | Google Chat | `com.google.android.apps.dynamite` | 26 | #239 | — |
| 210 | Health Connect | `com.google.android.apps.healthdata` | 26 | #246 | — |
| 211 | Loklok：HD Movie&TV | `com.risa.umbra` | 26 | #486 | — |
| 212 | MemeOS Enhancer: for HyperOS | `en.hyperosdownloader` | 26 | #604 | — |
| 213 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 26 | #632 | — |
| 214 | Radio Garden | `com.jonathanpuckey.radiogarden` | 26 | #160 | — |
| 215 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 26 | #221 | — |
| 216 | StoryGraph | `com.thestorygraph.thestorygraph` | 26 | #159 | — |
| 217 | Bingers: TV & Movie Tracker | `app.bingers` | 25 | #636 | — |
| 218 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 25 | #464 | — |
| 219 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 25 | #496 | — |
| 220 | Google Go | `com.google.android.apps.searchlite` | 25 | #236 | — |
| 221 | Nintendo Switch App | `com.nintendo.znca` | 25 | #184 | — |
| 222 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 25 | #254 | — |
| 223 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 25 | #174 | ran |
| 224 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 24 | #469 | — |
| 225 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 24 | #606 | — |
| 226 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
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
| 241 | Fable: Track & Discuss Books | `co.fable.fable` | 22 | #203 | — |
| 242 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 243 | Samsung Members | `com.samsung.android.voc` | 22 | #228 | — |
| 244 | Starbucks | `com.starbucks.mobilecard` | 22 | #616 | — |
| 245 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 21 | #383 | — |
| 246 | Mango Languages Learning | `com.mango.android` | 21 | #410 | — |
| 247 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 21 | #526 | — |
| 248 | Plato: Fun Multiplayer Games | `com.plato.android` | 21 | #530 | — |
| 249 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 21 | #225 | — |
| 250 | Shopee: Mua Sắm Online | `com.shopee.vn` | 21 | #303 | — |
| 251 | Zero Cleaner: clear cache | `com.redsoft.zerocleaner` | 21 | #452 | — |
| 252 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 20 | #485 | — |
| 253 | eFHUB™ 27 | `com.nova.peshub22` | 20 | #543 | — |
| 254 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 20 | #470 | — |
| 255 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 20 | #414 | — |
| 256 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 20 | #260 | — |
| 257 | Link to Windows | `com.microsoft.appmanager` | 20 | #125 | — |
| 258 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 20 | #309 | — |
| 259 | Microsoft Translator | `com.microsoft.translator` | 20 | #188 | — |
| 260 | mymind | `com.mymind.access` | 20 | #304 | — |
| 261 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 20 | #345 | — |
| 262 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 263 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 264 | Widget Pro | `com.ayman.widget` | 20 | #598 | — |
| 265 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 19 | #434 | — |
| 266 | Google Family Link | `com.google.android.apps.kids.familylink` | 19 | #247 | — |
| 267 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 19 | #509 | — |
| 268 | Microsoft Authenticator | `com.azure.authenticator` | 19 | #133 | — |
| 269 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 270 | UNiDAYS: Student Coupons | `com.myunidays` | 19 | #637 | — |
| 271 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 19 | #451 | — |
| 272 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 273 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 18 | #330 | — |
| 274 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 18 | #546 | — |
| 275 | Forest: Stay Focused | `cc.forestapp` | 18 | #295 | — |
| 276 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 18 | #224 | — |
| 277 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 18 | #237 | — |
| 278 | italki: learn any language | `com.italki.app` | 18 | #270 | — |
| 279 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 280 | Netto plus | `com.valuephone.vpnetto` | 18 | #373 | — |
| 281 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 282 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 283 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 18 | #398 | — |
| 284 | Preply: Language lessons | `com.preply` | 18 | #212 | — |
| 285 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 18 | #32 | — |
| 286 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 18 | #14 | — |
| 287 | Carrion | `com.devolverdigital.carrion` | 17 | #497 | — |
| 288 | Chord ai - learn any song | `com.chordai` | 17 | #456 | — |
| 289 | Cookie Clicker | `org.dashnet.cookieclicker` | 17 | #572 | — |
| 290 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 17 | #450 | — |
| 291 | HiNative - Language Learning | `com.lang8.hinative` | 17 | #204 | — |
| 292 | Homescapes | `com.playrix.homescapes` | 17 | #343 | — |
| 293 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 294 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 17 | #447 | — |
| 295 | Moises: The Musician's AI App | `ai.moises` | 17 | #139 | — |
| 296 | Remote Gamepad | `com.remotegamepad` | 17 | #594 | — |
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
| 307 | Google Messages | `com.google.android.apps.messaging` | 15 | #108 | — |
| 308 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 15 | #381 | — |
| 309 | Kik — Messaging & Chat App | `kik.android` | 15 | #457 | — |
| 310 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 15 | #258 | — |
| 311 | Shopee: Black Friday 2026 | `com.shopee.br` | 15 | #468 | — |
| 312 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 15 | #328 | — |
| 313 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 314 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 15 | #518 | — |
| 315 | Too Good To Go: End Food Waste | `com.app.tgtg` | 15 | #158 | — |
| 316 | AlfredCamera Home Security app | `com.ivuu` | 14 | #441 | — |
| 317 | Atoms - from Atomic Habits | `app.getatoms.android` | 14 | #198 | — |
| 318 | DuoCards - Vocabulary Builder | `com.duocards.app` | 14 | #407 | — |
| 319 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 320 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 321 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 322 | Hik-Connect - for End User | `com.connect.enduser` | 14 | #36 | — |
| 323 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 14 | #461 | — |
| 324 | Meta Horizon | `com.oculus.twilight` | 14 | #335 | — |
| 325 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 326 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 14 | #311 | — |
| 327 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 14 | #318 | — |
| 328 | WEBTOON | `com.naver.linewebtoon` | 14 | #324 | — |
| 329 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 330 | Calculator | `com.miui.calculator` | 13 | #438 | — |
| 331 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 332 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 13 | #312 | — |
| 333 | German Dictionary for Learners | `de.verbformen.app` | 13 | #463 | — |
| 334 | Grok | `ai.x.grok` | 13 | #338 | — |
| 335 | Home Connect | `com.bshg.homeconnect.android.release` | 13 | #37 | — |
| 336 | JioGames: Play Cloud Games | `com.jio.jiogames` | 13 | #161 | — |
| 337 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 13 | #614 | — |
| 338 | Music Speed Changer | `com.smp.musicspeed` | 13 | #542 | — |
| 339 | My Stocks Portfolio | `co.peeksoft.stocks` | 13 | #647 | — |
| 340 | Oura | `com.ouraring.oura` | 13 | #163 | — |
| 341 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 13 | #432 | — |
| 342 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 343 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 13 | #259 | — |
| 344 | Samsung Sound | `com.sec.android.av.samsungsound` | 13 | #223 | — |
| 345 | Samsung Theme Park | `com.samsung.android.themedesigner` | 13 | #54 | — |
| 346 | SoundCloud | `com.soundcloud.android` | 13 | #111 | — |
| 347 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 13 | #583 | — |
| 348 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 349 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 350 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 12 | #403 | — |
| 351 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 12 | #69 | — |
| 352 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 12 | #399 | — |
| 353 | Anonymous Chat / AnonChat | `io.anonchat` | 12 | #336 | — |
| 354 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 355 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 356 | Compress Image Size KB MB | `com.iloveimg` | 12 | #321 | — |
| 357 | Digital Wellbeing | `com.samsung.android.wellbeing` | 12 | #65 | — |
| 358 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 12 | #33 | — |
| 359 | EWA: Learn Languages | `com.ewa.ewaapp` | 12 | #444 | — |
| 360 | Financial Times: Business News | `com.ft.news` | 12 | #556 | — |
| 361 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 362 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 363 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 364 | Samsung Cloud | `com.samsung.android.scloud` | 12 | #64 | — |
| 365 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 12 | #48 | — |
| 366 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 12 | #66 | — |
| 367 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 368 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 369 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 370 | YouTube for Android TV | `com.google.android.youtube.tv` | 12 | #130 | — |
| 371 | AMap Global | `com.autonavi.minimap` | 11 | #310 | — |
| 372 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 373 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 374 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 11 | #605 | — |
| 375 | Bubble Screen Translate | `com.niven.translator` | 11 | #393 | — |
| 376 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 377 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 378 | HeeSay: LGBTQ+ Community | `com.blued.international` | 11 | #562 | — |
| 379 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 380 | Learn Languages with Music | `com.elasthink.lyricstraining` | 11 | #199 | — |
| 381 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 11 | #540 | — |
| 382 | Minecraft | `com.mojang.minecraftpe` | 11 | #102 | — |
| 383 | Nice Catch | `com.samsung.android.app.goodcatch` | 11 | #56 | — |
| 384 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 385 | Pitch Trainer - Ear Training | `com.eartraining.pitchtrainer` | 11 | #462 | — |
| 386 | Proton VPN | `ch.protonvpn.android` | 11 | #117 | — |
| 387 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 11 | #230 | — |
| 388 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 389 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 390 | Samsung Music | `com.sec.android.app.music` | 11 | #242 | — |
| 391 | Samsung NotiStar | `com.samsung.systemui.notilus` | 11 | #52 | — |
| 392 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 393 | Speak English with Loora AI | `com.loora.app` | 11 | #347 | — |
| 394 | Speak: Language Learning | `com.selabs.speak` | 11 | #78 | — |
| 395 | Sprechübung | `ai.englishcoach.intensiv` | 11 | #523 | — |
| 396 | Vigloo - Premier Short Dramas | `com.vigloo` | 11 | #652 | — |
| 397 | Air Explorer | `com.mobile.airexplorer` | 10 | #992 | ran |
| 398 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 10 | #532 | — |
| 399 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 10 | #53 | — |
| 400 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 10 | #571 | — |
| 401 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 402 | Display Assistant | `com.samsung.android.displayassistant` | 10 | #51 | — |
| 403 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 404 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 405 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 406 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 407 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 10 | #633 | — |
| 408 | Glovo: Food & Grocery Delivery | `com.glovo` | 10 | #340 | — |
| 409 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 410 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 411 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 10 | #400 | — |
| 412 | Metronome Beats | `com.andymstone.metronome` | 10 | #448 | — |
| 413 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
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
| 424 | VNeID | `com.vnid` | 10 | #294 | — |
| 425 | Waze | `com.waze` | 10 | #114 | — |
| 426 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 427 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 428 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 9 | #358 | — |
| 429 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 9 | #390 | — |
| 430 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 431 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 432 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 9 | #385 | — |
| 433 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 9 | #84 | — |
| 434 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 435 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 436 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 437 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 9 | #623 | — |
| 438 | F-Droid | `org.fdroid.fdroid` | 9 | #35 | — |
| 439 | Govee Home | `com.govee.home` | 9 | #277 | — |
| 440 | Gumtree – Buy & Sell | `com.gumtree.android` | 9 | #216 | — |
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
| 452 | PS Remote Play | `com.playstation.remoteplay` | 9 | #182 | — |
| 453 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 9 | #179 | — |
| 454 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 455 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 456 | Root: Community Chat & Voice | `com.rootapp.mobile` | 9 | #422 | — |
| 457 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 458 | Samsung News | `com.samsung.android.app.spage` | 9 | #39 | — |
| 459 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 460 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 461 | Suno | `com.suno.android` | 9 | #123 | — |
| 462 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 9 | #580 | — |
| 463 | Tapas – Comics and Novels | `com.tapastic` | 9 | #83 | — |
| 464 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 465 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 9 | #498 | — |
| 466 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 9 | #667 | ran |
| 467 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 9 | #429 | — |
| 468 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 469 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 470 | Al Quran Indonesia | `com.andi.alquran.id` | 8 | #477 | — |
| 471 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 472 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 8 | #371 | — |
| 473 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 474 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 475 | Depop - Buy & Sell Clothes | `com.depop` | 8 | #565 | — |
| 476 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 8 | #442 | — |
| 477 | Dunk Shot | `com.ketchapp.dunkshot` | 8 | #625 | — |
| 478 | Ethaf إتحاف | `com.ASC.Ethaaf` | 8 | #202 | — |
| 479 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 480 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 8 | #255 | — |
| 481 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 482 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 483 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 484 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 8 | #91 | — |
| 485 | Mapy.com | `cz.seznam.mapy` | 8 | #287 | — |
| 486 | MovieBox | `com.community.oneroom` | 8 | #564 | — |
| 487 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 8 | #334 | — |
| 488 | MyJio: For Everything Jio | `com.jio.myjio` | 8 | #325 | — |
| 489 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 8 | #344 | — |
| 490 | Nest | `com.nest.android` | 8 | #279 | — |
| 491 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 492 | Pentastic | `com.samsung.android.pentastic` | 8 | #67 | — |
| 493 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 494 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 8 | #73 | — |
| 495 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 8 | #63 | — |
| 496 | Samsung Tips | `com.samsung.android.app.tips` | 8 | #59 | — |
| 497 | Shuffles by Pinterest | `com.pinterest.shuffles` | 8 | #420 | — |
| 498 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 499 | TeraBox | `com.dubox.drive` | 8 | #98 | — |
| 500 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 8 | #87 | — |
| 501 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 502 | Veicolo | `it.talimac.veicolo` | 8 | #1314 | ran |
| 503 | Voidpet Garden: Mental Health | `com.voidpet` | 8 | #90 | — |
| 504 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 8 | #376 | — |
| 505 | Yoga \| Down Dog | `com.downdogapp` | 8 | #618 | — |
| 506 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 507 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 7 | #278 | — |
| 508 | BandLab | `com.bandlab.bandlab` | 7 | #76 | — |
| 509 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 510 | Bluetooth Keyboard & Mouse | `io.appground.blek` | 7 | #134 | — |
| 511 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 512 | Bumble | `com.bumble.app` | 7 | #25 | — |
| 513 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 514 | Deezer | `deezer.android.app` | 7 | #8 | — |
| 515 | Disney+ | `com.disney.disneyplus` | 7 | #120 | — |
| 516 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 517 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 518 | Expressive Island | `app.expressiveisland` | 7 | #1322 | — |
| 519 | Find Me Gluten Free | `com.fmgf.free` | 7 | #454 | — |
| 520 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 7 | #528 | — |
| 521 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 522 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 7 | #263 | — |
| 523 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | — |
| 524 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 7 | #642 | — |
| 525 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 526 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 527 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 528 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 7 | #194 | — |
| 529 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 530 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 531 | Masterstrap | `com.masterstrap.app` | 7 | #666 | — |
| 532 | Mealbird: Macro Meal Planner | `app.mealbird` | 7 | #395 | — |
| 533 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 534 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 535 | PlayStation Family | `com.playstation.ohana.android` | 7 | #181 | — |
| 536 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 537 | PrinterShare | `com.dynamixsoftware.printershare` | 7 | #136 | — |
| 538 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 7 | #219 | — |
| 539 | Randonautica | `com.randonautica.app` | 7 | #296 | — |
| 540 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 541 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 542 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 543 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 544 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 545 | Telegram | `org.telegram.messenger` | 7 | #113 | — |
| 546 | TIDAL | `com.aspiro.tidal` | 7 | #9 | — |
| 547 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 7 | #103 | — |
| 548 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 7 | #10 | — |
| 549 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 550 | YouTube TV | `com.google.android.apps.youtube.unplugged` | 7 | #129 | — |
| 551 | ZEE5 (Android TV) | `com.graymatrix.did` | 7 | #95 | — |
| 552 | AccuRadio | `com.slipstream.accuradio` | 6 | #86 | — |
| 553 | Alta Daily: Digital AI Closet | `com.alta` | 6 | #218 | — |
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
| 564 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
| 565 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 566 | Prime Video | `com.amazon.avod.thirdpartyclient` | 6 | #101 | — |
| 567 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 568 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 569 | Save, earn, thrive with TOTUM | `com.totum.student` | 6 | #38 | — |
| 570 | Skool | `com.skool.skoolcommunities` | 6 | #88 | — |
| 571 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 572 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 573 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 574 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 575 | UNO | `com.matteljv.uno` | 6 | #995 | ran |
| 576 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 577 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 6 | #79 | — |
| 578 | Whicons - White Icon Pack | `com.whicons.iconpack` | 6 | #196 | — |
| 579 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 580 | atvTools | `dev.vodik7.atvtools` | 5 | #1149 | ran |
| 581 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | — |
| 582 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 583 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 584 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 585 | DramaBox | `com.storymatrix.drama` | 5 | #21 | — |
| 586 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 587 | Emochi: Chat With Character | `com.flow.mobile` | 5 | #1317 | — |
| 588 | Facebook Lite | `com.facebook.lite` | 5 | #4 | — |
| 589 | Firefox | `org.mozilla.firefox` | 5 | #1324 | — |
| 590 | Gmail | `com.google.android.gm` | 5 | #5 | — |
| 591 | GoodShort - Short Dramas Hub | `com.newreading.goodreels` | 5 | #1326 | — |
| 592 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 593 | Influenster | `com.influenster` | 5 | #267 | — |
| 594 | INSMART Health | `com.lefu.insmart` | 5 | #170 | — |
| 595 | iPusnas | `mam.reader.ipusnas` | 5 | #595 | — |
| 596 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 597 | JBL Headphones | `jbl.stc.com` | 5 | #240 | — |
| 598 | MX Player Pro | `com.mxtech.videoplayer.pro` | 5 | #19 | — |
| 599 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 5 | #494 | — |
| 600 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 601 | Ninja Arashi 3 | `com.bpg.ninjaarashi3` | 5 | #18 | — |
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
| 615 | TradingView | `com.tradingview.tradingviewapp` | 5 | #854 | — |
| 616 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 5 | #423 | — |
| 617 | VK Video | `com.vk.vkvideo` | 5 | #3 | — |
| 618 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 5 | #6 | — |
| 619 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 620 | Wink | `com.meitu.wink` | 5 | #31 | — |
| 621 | Yandex Music | `ru.yandex.music` | 5 | #16 | — |
| 622 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 623 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 624 | 1DM+ | `idm.internet.download.manager.plus` | 4 | #7 | — |
| 625 | AdGuard | `com.adguard.android` | 4 | #23 | — |
| 626 | APKMirror Installer | `com.apkmirror.helper.prod` | 4 | #140 | — |
| 627 | Coddy | `tech.coddy.coddyapp` | 4 | #104 | — |
| 628 | DramaWave | `com.dramawave.app` | 4 | #115 | — |
| 629 | Google | `com.google.android.googlequicksearchbox` | 4 | #364 | — |
| 630 | Kick | `com.kick.mobile` | 4 | #1323 | — |
| 631 | Life360 | `com.life360.android.safetymapd` | 4 | #106 | — |
| 632 | LINE | `jp.naver.line.android` | 4 | #20 | — |
| 633 | MEGA | `mega.privacy.android.app` | 4 | #26 | — |
| 634 | Netflix (Android TV) | `com.netflix.ninja` | 4 | #96 | — |
| 635 | Samsung Keyboard | `com.samsung.android.honeyboard` | 4 | #1221 | — |
| 636 | Screen Translate | `com.spaceship.screen.textcopy` | 4 | #297 | — |
| 637 | ScreenZen | `com.screenzen` | 4 | #127 | — |
| 638 | Stick War: Legacy | `com.maxgames.stickwarlegacy` | 4 | #1313 | ran |
| 639 | Tinder | `com.tinder` | 4 | #269 | — |
| 640 | Video Player All Format | `video.player.videoplayer` | 4 | #1174 | — |
| 641 | Yanosik | `pl.neptis.yanosik.mobi.android` | 4 | #1320 | — |
| 642 | Zedge Wallpapers & Ringtones | `net.zedge.android` | 4 | #663 | — |
| 643 | All Video Downloader & Ace Player | `videoplayer.videodownloader.downloader` | 3 | #1315 | ran |
| 644 | Android Auto | `com.google.android.projection.gearhead` | 3 | #15 | — |
| 645 | Anghami | `com.anghami` | 3 | #131 | — |
| 646 | Angry Birds 2 | `com.rovio.baba` | 3 | #991 | — |
| 647 | Apple TV | `com.apple.atve.androidtv.appletv` | 3 | #1267 | — |
| 648 | CamScanner | `com.intsig.camscanner` | 3 | #100 | — |
| 649 | Chess.com | `com.chess` | 3 | #1316 | — |
| 650 | Cronometer | `com.cronometer.android.gold` | 3 | #30 | — |
| 651 | Flipkart | `com.flipkart.android` | 3 | #363 | — |
| 652 | Hinge | `co.hinge.app` | 3 | #1319 | — |
| 653 | LinkedIn | `com.linkedin.android` | 3 | #1325 | — |
| 654 | My Talking Tom 2 | `com.outfit7.mytalkingtom2` | 3 | #1002 | ran |
| 655 | Niagara Launcher | `bitpit.launcher` | 3 | #901 | — |
| 656 | Pdb | `pdb.app` | 3 | #11 | — |
| 657 | Plague Inc. | `com.miniclip.plagueinc` | 3 | #807 | — |
| 658 | Proton Pass | `proton.android.pass` | 3 | #1318 | — |
| 659 | ReadEra | `org.readera` | 3 | #119 | — |
| 660 | Samsung Notes | `com.samsung.android.app.notes` | 3 | #107 | — |
| 661 | Sensu | `com.piyush.pie` | 3 | #759 | — |
| 662 | Spotify (TV) | `com.spotify.tv.android` | 3 | #112 | — |
| 663 | Stremio Android TV | `com.stremio.one` | 3 | #105 | — |
| 664 | YouTube VR | `com.google.android.apps.youtube.vr.oculus` | 3 | #27 | — |
<!-- AI_PATCH_RANKING_END -->