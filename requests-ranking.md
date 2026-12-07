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
| 1 | Spotify | `com.spotify.music` | 707 | #566 | — |
| 2 | AdGuard VPN — private proxy | `com.adguard.vpn` | 442 | #646 | — |
| 3 | 8 Ball Pool | `com.miniclip.eightballpool` | 280 | #1351 | — |
| 4 | Balatro | `com.playstack.balatro.android` | 259 | #570 | ran |
| 5 | FL Studio Mobile | `com.imageline.FLM` | 252 | #568 | — |
| 6 | DeepL Translate | `com.deepl.mobiletranslator` | 250 | #387 | — |
| 7 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 243 | #1352 | — |
| 8 | Geometry Dash | `com.robtopx.geometryjump` | 227 | #551 | ran |
| 9 | Steam | `com.valvesoftware.android.steam.community` | 205 | #283 | — |
| 10 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 192 | #487 | — |
| 11 | Signal Private Messenger | `org.thoughtcrime.securesms` | 188 | #379 | — |
| 12 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 187 | #274 | — |
| 13 | Google Drive | `com.google.android.apps.docs` | 187 | #273 | — |
| 14 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 179 | #262 | — |
| 15 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 175 | #525 | ran |
| 16 | TP-Link Tapo | `com.tplink.iot` | 174 | #620 | ran |
| 17 | Google Translate | `com.google.android.apps.translate` | 166 | #337 | — |
| 18 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 164 | #413 | — |
| 19 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 155 | #560 | — |
| 20 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 154 | #427 | — |
| 21 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 151 | #440 | ran |
| 22 | WhatsApp | `com.whatsapp` | 149 | #500 | — |
| 23 | Truecaller | `com.truecaller` | 146 | #369 | — |
| 24 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 145 | #490 | — |
| 25 | Temp Mail - Temporary Email | `com.tempmail` | 144 | #1349 | — |
| 26 | Google Lens | `com.google.ar.lens` | 143 | #248 | — |
| 27 | Snapseed | `com.niksoftware.snapseed` | 139 | #299 | — |
| 28 | Grindr - Gay Dating & Chat | `com.grindrapp.android` | 135 | #588 | — |
| 29 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 133 | #355 | — |
| 30 | Blinkit: Groceries & more | `com.grofers.customerapp` | 128 | #630 | — |
| 31 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 121 | #574 | — |
| 32 | AdGuard Mail & Temp Mail | `com.adguard.email` | 117 | #613 | — |
| 33 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 117 | #631 | — |
| 34 | Files by Google | `com.google.android.apps.nbu.files` | 116 | #360 | — |
| 35 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 111 | #439 | — |
| 36 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 110 | #402 | — |
| 37 | Snapchat | `com.snapchat.android` | 108 | #128 | — |
| 38 | Notion: AI Workspace | `notion.id` | 103 | #290 | — |
| 39 | YouTube Studio | `com.google.android.apps.youtube.creator` | 103 | #391 | — |
| 40 | Dead Cells | `com.playdigious.deadcells.mobile` | 102 | #435 | — |
| 41 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 101 | #519 | — |
| 42 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 100 | #397 | — |
| 43 | Character AI: Chat, Talk, Text | `ai.character.app` | 100 | #507 | — |
| 44 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 97 | #241 | — |
| 45 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 96 | #189 | ran |
| 46 | Readest: EPUB & PDF Reader | `com.bilingify.readest` | 95 | #412 | ran |
| 47 | Google Assistant | `com.google.android.apps.googleassistant` | 91 | #233 | — |
| 48 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 90 | #491 | ran |
| 49 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 89 | #626 | — |
| 50 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 89 | #479 | ran |
| 51 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 88 | #495 | ran |
| 52 | Wallpaper Engine | `io.wallpaperengine.weclient` | 88 | #185 | ran |
| 53 | Google Keep - Notes and lists | `com.google.android.keep` | 83 | #272 | — |
| 54 | Udemy - Online Courses | `com.udemy.android` | 82 | #168 | — |
| 55 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 81 | #576 | — |
| 56 | TuneIn Radio: Music & Sports | `tunein.player` | 80 | #1350 | — |
| 57 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 78 | #587 | — |
| 58 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 59 | Wallpapers | `com.google.android.apps.wallpaper` | 77 | #416 | — |
| 60 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 77 | #597 | — |
| 61 | Zomato: Food Delivery & Dining | `com.application.zomato` | 76 | #628 | — |
| 62 | Google Docs | `com.google.android.apps.docs.editors.docs` | 75 | #252 | — |
| 63 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 75 | #577 | — |
| 64 | Brawl Stars | `com.supercell.brawlstars` | 74 | #425 | — |
| 65 | Photoroom: AI Photo & Video | `com.photoroom.app` | 74 | #539 | — |
| 66 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 67 | Aloha Browser - Private VPN | `com.aloha.browser` | 72 | #1353 | — |
| 68 | Ludo King® | `com.ludo.king` | 72 | #377 | — |
| 69 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 70 | #608 | — |
| 70 | Uber: Rides, eats, hotels | `com.ubercab` | 70 | #346 | — |
| 71 | addy.io | `host.stjin.anonaddy` | 67 | #323 | — |
| 72 | Google Meet | `com.google.android.apps.tachyon` | 66 | #596 | — |
| 73 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 66 | #538 | — |
| 74 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 66 | #314 | — |
| 75 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 65 | #481 | — |
| 76 | Getcontact | `app.source.getcontact` | 65 | #634 | — |
| 77 | Kagi | `com.kagi.search` | 62 | #322 | — |
| 78 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 62 | #599 | — |
| 79 | Shopee MY: No Shipping Fee | `com.shopee.my` | 61 | #611 | — |
| 80 | Stumble Guys | `com.kitkagames.fallbuddies` | 61 | #367 | — |
| 81 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 60 | #593 | — |
| 82 | Gallery | `com.google.android.apps.photosgo` | 60 | #235 | — |
| 83 | Xiaomi Home | `com.xiaomi.smarthome` | 60 | #380 | — |
| 84 | Google Earth | `com.google.earth` | 59 | #245 | — |
| 85 | BALL x PIT | `com.devolverdigital.ballxpit` | 57 | #522 | — |
| 86 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 56 | #629 | — |
| 87 | Coursera: Grow your career | `org.coursera.android` | 55 | #176 | — |
| 88 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 89 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 55 | #433 | — |
| 90 | Mobolist: Phone Prices & Specs | `com.mobolist` | 54 | #586 | — |
| 91 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 54 | #514 | — |
| 92 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 54 | #285 | — |
| 93 | Steam Link | `com.valvesoftware.steamlink` | 54 | #284 | — |
| 94 | Canva | `com.canva.editor` | 52 | #471 | — |
| 95 | Google Tasks | `com.google.android.apps.tasks` | 52 | #243 | — |
| 96 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 51 | #210 | — |
| 97 | KMPlayer - All Video Player | `com.kmplayer` | 51 | #615 | — |
| 98 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 50 | #524 | — |
| 99 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 50 | #506 | — |
| 100 | Oxford Dictionary & Thesaurus | `com.mobisystems.msdict.embedded.wireless.oxford.dictionaryofenglish` | 50 | #502 | — |
| 101 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 50 | #591 | — |
| 102 | Vinted: Shop & sell pre-loved | `fr.vinted` | 49 | #426 | ran |
| 103 | Blitzer.de PRO | `de.blitzer.plus` | 48 | #465 | — |
| 104 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 48 | #513 | — |
| 105 | Anker soundcore | `com.oceanwing.soundcore` | 47 | #430 | — |
| 106 | Google Cloud | `com.google.android.apps.cloudconsole` | 47 | #232 | — |
| 107 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 47 | #499 | — |
| 108 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 47 | #567 | — |
| 109 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 47 | #635 | — |
| 110 | Amazon Kindle: Reading App | `com.amazon.kindle` | 46 | #220 | — |
| 111 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 112 | Crunchyroll | `com.crunchyroll.crunchyroid` | 45 | #253 | — |
| 113 | Felicity Music Player (Trial) | `app.simple.felicity` | 45 | #627 | — |
| 114 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 44 | #386 | — |
| 115 | Aurora Store (gitlab version) | `com.aurora.store` | 44 | #68 | — |
| 116 | Instant Mail - disposable mail | `com.temporary.email.pro` | 44 | #643 | — |
| 117 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 44 | #342 | — |
| 118 | Qobuz: Music & Editorial | `com.qobuz.music` | 44 | #419 | — |
| 119 | Calculator | `com.google.android.calculator` | 43 | #234 | — |
| 120 | Google’s Find Hub | `com.google.android.apps.adm` | 43 | #251 | — |
| 121 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 42 | #622 | — |
| 122 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 42 | #555 | — |
| 123 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 42 | #624 | — |
| 124 | rednote | `com.xingin.xhs` | 42 | #378 | — |
| 125 | Evo Pop | `com.zeptolab.evopop` | 41 | #110 | — |
| 126 | Readle: Learn Languages Daily | `com.langster.languages` | 41 | #480 | — |
| 127 | 魔法使いの夜 | `com.aniplex.mahoyo` | 41 | #293 | — |
| 128 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 40 | #589 | — |
| 129 | Clock | `com.google.android.deskclock` | 40 | #362 | — |
| 130 | Locus Map Outdoor Navigation | `menion.android.locus` | 40 | #446 | — |
| 131 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 40 | #149 | — |
| 132 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 40 | #353 | — |
| 133 | Poweramp | `com.maxmpz.audioplayer` | 40 | #28 | — |
| 134 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 40 | #155 | — |
| 135 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 39 | #250 | — |
| 136 | METROV Launcher | `com.tuzkituan.metrov` | 39 | #473 | — |
| 137 | Google Classroom | `com.google.android.apps.classroom` | 38 | #249 | — |
| 138 | Last.fm | `fm.last.android` | 38 | #308 | — |
| 139 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 38 | #384 | — |
| 140 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 37 | #529 | — |
| 141 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 37 | #45 | — |
| 142 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 37 | #648 | — |
| 143 | Grow Empire: Rome | `com.empire.grow.rome` | 37 | #143 | — |
| 144 | HoYoLAB | `com.mihoyo.hoyolab` | 37 | #316 | — |
| 145 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 37 | #406 | — |
| 146 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 147 | The Catapult | `com.byv.TheCatapult` | 37 | #141 | — |
| 148 | Friday Night Funkin' | `me.funkin.fnf` | 36 | #559 | — |
| 149 | Indeed Job Search | `com.indeed.android.jobsearch` | 36 | #206 | — |
| 150 | stats.fm for Spotify | `dev.netlob.spotistats` | 36 | #167 | — |
| 151 | VSCO | `com.vsco.cam` | 36 | #29 | — |
| 152 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 35 | #443 | — |
| 153 | Brain Out®: Can you pass it? | `com.mind.quiz.brain.out` | 35 | #547 | — |
| 154 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 35 | #404 | — |
| 155 | Electrical Calculations | `it.Ettore.calcolielettrici` | 35 | #288 | — |
| 156 | RaiPlay | `it.rainet` | 35 | #459 | — |
| 157 | StoryGraph | `com.thestorygraph.thestorygraph` | 35 | #159 | — |
| 158 | Electrical Cost | `it.Ettore.spesaelettrica` | 34 | #47 | — |
| 159 | HelloTalk - Learn Languages | `com.hellotalk` | 34 | #409 | — |
| 160 | Meta AI | `com.facebook.stella` | 34 | #109 | — |
| 161 | MovieBox TV | `com.community.mbox.tv` | 34 | #22 | — |
| 162 | zFont 3 - Emoji & Font Changer | `com.htetznaing.zfont2` | 34 | #341 | — |
| 163 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 34 | #34 | — |
| 164 | RaspController | `it.Ettore.raspcontroller` | 33 | #44 | — |
| 165 | Slice & Dice | `com.com.tann.dice` | 33 | #503 | — |
| 166 | SonarFace | `it.ettoregallina.sonarface` | 33 | #42 | — |
| 167 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 33 | #510 | — |
| 168 | Zalo | `com.zing.zalo` | 33 | #116 | — |
| 169 | Airbrush: Face & Photo Editor | `com.magicv.airbrush` | 32 | #537 | — |
| 170 | Aloha Browser (Beta) | `com.alohamobile.browser` | 32 | #453 | — |
| 171 | ArduController | `it.Ettore.arducontroller` | 32 | #43 | — |
| 172 | ChatGPT | `com.openai.chatgpt` | 32 | #428 | — |
| 173 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 32 | #492 | — |
| 174 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 32 | #557 | — |
| 175 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 32 | #175 | — |
| 176 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 32 | #46 | — |
| 177 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 32 | #289 | — |
| 178 | Radio Garden | `com.jonathanpuckey.radiogarden` | 32 | #160 | — |
| 179 | Redact: Delete Tweets & Posts | `dev.redact.app` | 32 | #431 | — |
| 180 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 32 | #301 | — |
| 181 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 182 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 183 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 31 | #331 | — |
| 184 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 185 | MAPS.ME: Offline maps GPS Nav | `com.mapswithme.maps.pro` | 31 | #349 | — |
| 186 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 187 | Any.do - To do list & Calendar | `com.anydo` | 30 | #585 | — |
| 188 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 30 | #350 | — |
| 189 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 30 | #146 | — |
| 190 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 30 | #147 | — |
| 191 | Simply Piano: Learn Piano Fast | `com.joytunes.simplypiano` | 30 | #173 | — |
| 192 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 30 | #418 | — |
| 193 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 30 | #370 | — |
| 194 | Vice 6 Companion | `com.vice6.companion` | 30 | #298 | — |
| 195 | lares 4.0 | `it.kseniasecurity.lares4` | 29 | #41 | — |
| 196 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 29 | #122 | — |
| 197 | LightElf | `com.canwin.lightelf` | 28 | #40 | — |
| 198 | Shopee Indonesia | `com.shopee.id` | 28 | #505 | — |
| 199 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 28 | #516 | — |
| 200 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 27 | #520 | — |
| 201 | Fable: Track & Discuss Books | `co.fable.fable` | 27 | #203 | — |
| 202 | Forum, a Facebook app | `com.facebook.ember` | 27 | #317 | — |
| 203 | Health Connect | `com.google.android.apps.healthdata` | 27 | #246 | — |
| 204 | Loklok：HD Movie&TV | `com.risa.umbra` | 27 | #486 | — |
| 205 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 206 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 27 | #489 | — |
| 207 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 208 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 27 | #302 | — |
| 209 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 27 | #632 | — |
| 210 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 27 | #221 | — |
| 211 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 27 | #644 | — |
| 212 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 27 | #238 | — |
| 213 | Bingers: TV & Movie Tracker | `app.bingers` | 26 | #636 | — |
| 214 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 26 | #496 | — |
| 215 | Google Chat | `com.google.android.apps.dynamite` | 26 | #239 | — |
| 216 | Google Go | `com.google.android.apps.searchlite` | 26 | #236 | — |
| 217 | JioHotstar | `in.startv.hotstar` | 26 | #291 | — |
| 218 | Nintendo Switch App | `com.nintendo.znca` | 26 | #184 | — |
| 219 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 26 | #254 | — |
| 220 | OldRoll - Vintage Film Camera | `com.accordion.analogcam` | 26 | #602 | — |
| 221 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 25 | #469 | — |
| 222 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 25 | #464 | — |
| 223 | Google Slides | `com.google.android.apps.docs.editors.slides` | 25 | #244 | — |
| 224 | Link to Windows | `com.microsoft.appmanager` | 25 | #125 | — |
| 225 | Microsoft Authenticator | `com.azure.authenticator` | 25 | #133 | — |
| 226 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 25 | #92 | — |
| 227 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 25 | #174 | ran |
| 228 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 24 | #606 | — |
| 229 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 230 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 24 | #501 | — |
| 231 | Mango Languages Learning | `com.mango.android` | 24 | #410 | — |
| 232 | MovieBox | `com.community.oneroom` | 24 | #1331 | — |
| 233 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 24 | #590 | — |
| 234 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 24 | #515 | — |
| 235 | V380 Pro | `com.macrovideo.v380pro` | 24 | #488 | — |
| 236 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 24 | #229 | — |
| 237 | Widget Pro | `com.ayman.widget` | 24 | #598 | — |
| 238 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 23 | #401 | — |
| 239 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 240 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 23 | #509 | — |
| 241 | Microsoft Translator | `com.microsoft.translator` | 23 | #188 | — |
| 242 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 23 | #307 | — |
| 243 | Starbucks | `com.starbucks.mobilecard` | 23 | #616 | — |
| 244 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 22 | #485 | — |
| 245 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 22 | #511 | — |
| 246 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 22 | #470 | — |
| 247 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 22 | #414 | — |
| 248 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 249 | Plato: Fun Multiplayer Games | `com.plato.android` | 22 | #530 | — |
| 250 | Samsung Members | `com.samsung.android.voc` | 22 | #228 | — |
| 251 | Shopee: Mua Sắm Online | `com.shopee.vn` | 22 | #303 | — |
| 252 | eFHUB™ 27 | `com.nova.peshub22` | 21 | #543 | — |
| 253 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 21 | #260 | — |
| 254 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 21 | #383 | — |
| 255 | Moises: The Musician's AI App | `ai.moises` | 21 | #139 | — |
| 256 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 21 | #526 | — |
| 257 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 21 | #225 | — |
| 258 | Zero Cleaner: clear cache | `com.redsoft.zerocleaner` | 21 | #452 | — |
| 259 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 20 | #434 | — |
| 260 | Forest: Stay Focused | `cc.forestapp` | 20 | #295 | — |
| 261 | Google Family Link | `com.google.android.apps.kids.familylink` | 20 | #247 | — |
| 262 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 20 | #237 | — |
| 263 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 20 | #309 | — |
| 264 | mymind | `com.mymind.access` | 20 | #304 | — |
| 265 | Preply: Language lessons | `com.preply` | 20 | #212 | — |
| 266 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 20 | #345 | — |
| 267 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 268 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 269 | UNiDAYS: Student Coupons | `com.myunidays` | 20 | #637 | — |
| 270 | Chord ai - learn any song | `com.chordai` | 19 | #456 | — |
| 271 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 19 | #224 | — |
| 272 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 19 | #447 | — |
| 273 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 274 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 19 | #14 | — |
| 275 | Whering:Digital Closet Stylist | `com.whering.app` | 19 | #483 | — |
| 276 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 19 | #451 | — |
| 277 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 278 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 18 | #330 | — |
| 279 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 18 | #450 | — |
| 280 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 18 | #546 | — |
| 281 | Falou - Fast language learning | `com.moymer.falou` | 18 | #80 | — |
| 282 | Homescapes | `com.playrix.homescapes` | 18 | #343 | — |
| 283 | italki: learn any language | `com.italki.app` | 18 | #270 | — |
| 284 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 285 | Netto plus | `com.valuephone.vpnetto` | 18 | #373 | — |
| 286 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 287 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 288 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 18 | #398 | — |
| 289 | Remote Gamepad | `com.remotegamepad` | 18 | #594 | — |
| 290 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 18 | #57 | — |
| 291 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 18 | #32 | — |
| 292 | Apple Music | `com.apple.android.music` | 17 | #1334 | — |
| 293 | Carrion | `com.devolverdigital.carrion` | 17 | #497 | — |
| 294 | Cookie Clicker | `org.dashnet.cookieclicker` | 17 | #572 | — |
| 295 | HiNative - Language Learning | `com.lang8.hinative` | 17 | #204 | — |
| 296 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 297 | SHEIN-Shopping Online | `com.zzkko` | 17 | #392 | — |
| 298 | Too Good To Go: End Food Waste | `com.app.tgtg` | 17 | #158 | — |
| 299 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 300 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 16 | #332 | — |
| 301 | Hik-Connect - for End User | `com.connect.enduser` | 16 | #36 | — |
| 302 | Kik — Messaging & Chat App | `kik.android` | 16 | #457 | — |
| 303 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 16 | #258 | — |
| 304 | Shopee: Black Friday 2026 | `com.shopee.br` | 16 | #468 | — |
| 305 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 16 | #328 | — |
| 306 | Stimuler AI: English Fluency | `com.stimuler` | 16 | #478 | — |
| 307 | WEBTOON | `com.naver.linewebtoon` | 16 | #324 | — |
| 308 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 16 | #99 | — |
| 309 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 310 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 311 | Expressive Island | `app.expressiveisland` | 15 | #1322 | — |
| 312 | Google Messages | `com.google.android.apps.messaging` | 15 | #108 | — |
| 313 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 15 | #381 | — |
| 314 | Music Speed Changer | `com.smp.musicspeed` | 15 | #542 | — |
| 315 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 316 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 15 | #518 | — |
| 317 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 14 | #69 | — |
| 318 | AlfredCamera Home Security app | `com.ivuu` | 14 | #441 | — |
| 319 | Atoms - from Atomic Habits | `app.getatoms.android` | 14 | #198 | — |
| 320 | Calculator | `com.miui.calculator` | 14 | #438 | — |
| 321 | DuoCards - Vocabulary Builder | `com.duocards.app` | 14 | #407 | — |
| 322 | EWA: Learn Languages | `com.ewa.ewaapp` | 14 | #444 | — |
| 323 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 324 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 325 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 326 | Grok | `ai.x.grok` | 14 | #338 | — |
| 327 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 14 | #461 | — |
| 328 | Meta Horizon | `com.oculus.twilight` | 14 | #335 | — |
| 329 | Minecraft | `com.mojang.minecraftpe` | 14 | #102 | — |
| 330 | My Stocks Portfolio | `co.peeksoft.stocks` | 14 | #647 | — |
| 331 | Oura | `com.ouraring.oura` | 14 | #163 | — |
| 332 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 14 | #259 | — |
| 333 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 334 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 14 | #311 | — |
| 335 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 14 | #318 | — |
| 336 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 13 | #403 | — |
| 337 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 338 | Compress Image Size KB MB | `com.iloveimg` | 13 | #321 | — |
| 339 | Digital Wellbeing | `com.samsung.android.wellbeing` | 13 | #65 | — |
| 340 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 341 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 13 | #312 | — |
| 342 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 13 | #633 | — |
| 343 | German Dictionary for Learners | `de.verbformen.app` | 13 | #463 | — |
| 344 | Home Connect | `com.bshg.homeconnect.android.release` | 13 | #37 | — |
| 345 | JioGames: Play Cloud Games | `com.jio.jiogames` | 13 | #161 | — |
| 346 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 13 | #614 | — |
| 347 | Nice Catch | `com.samsung.android.app.goodcatch` | 13 | #56 | — |
| 348 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 13 | #432 | — |
| 349 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 350 | Samsung Sound | `com.sec.android.av.samsungsound` | 13 | #223 | — |
| 351 | Samsung Theme Park | `com.samsung.android.themedesigner` | 13 | #54 | — |
| 352 | Speak: Language Learning | `com.selabs.speak` | 13 | #78 | — |
| 353 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 13 | #583 | — |
| 354 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 355 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 356 | AMap Global | `com.autonavi.minimap` | 12 | #310 | — |
| 357 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 12 | #399 | — |
| 358 | Anonymous Chat / AnonChat | `io.anonchat` | 12 | #336 | — |
| 359 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 12 | #605 | — |
| 360 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 361 | Bubble Screen Translate | `com.niven.translator` | 12 | #393 | — |
| 362 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 363 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 12 | #33 | — |
| 364 | Financial Times: Business News | `com.ft.news` | 12 | #556 | — |
| 365 | HeeSay: LGBTQ+ Community | `com.blued.international` | 12 | #562 | — |
| 366 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 367 | Learn Languages with Music | `com.elasthink.lyricstraining` | 12 | #199 | — |
| 368 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 12 | #540 | — |
| 369 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 370 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 371 | Samsung Cloud | `com.samsung.android.scloud` | 12 | #64 | — |
| 372 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 12 | #48 | — |
| 373 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 12 | #66 | — |
| 374 | Samsung NotiStar | `com.samsung.systemui.notilus` | 12 | #52 | — |
| 375 | Speak English with Loora AI | `com.loora.app` | 12 | #347 | — |
| 376 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 377 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 378 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 12 | #667 | ran |
| 379 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 380 | YouTube for Android TV | `com.google.android.youtube.tv` | 12 | #130 | — |
| 381 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 11 | #358 | — |
| 382 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 11 | #390 | — |
| 383 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 384 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 385 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 11 | #532 | — |
| 386 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 11 | #385 | — |
| 387 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 11 | #84 | — |
| 388 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 389 | Display Assistant | `com.samsung.android.displayassistant` | 11 | #51 | — |
| 390 | F-Droid | `org.fdroid.fdroid` | 11 | #35 | — |
| 391 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 392 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 393 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 11 | #400 | — |
| 394 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 395 | Pitch Trainer - Ear Training | `com.eartraining.pitchtrainer` | 11 | #462 | — |
| 396 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 11 | #601 | — |
| 397 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 11 | #230 | — |
| 398 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 399 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 11 | #55 | — |
| 400 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 401 | Samsung Music | `com.sec.android.app.music` | 11 | #242 | — |
| 402 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 403 | Sprechübung | `ai.englishcoach.intensiv` | 11 | #523 | — |
| 404 | Vigloo - Premier Short Dramas | `com.vigloo` | 11 | #652 | — |
| 405 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 11 | #553 | — |
| 406 | VNeID | `com.vnid` | 11 | #294 | — |
| 407 | Air Explorer | `com.mobile.airexplorer` | 10 | #992 | ran |
| 408 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 10 | #53 | — |
| 409 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 10 | #571 | — |
| 410 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 411 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 10 | #623 | — |
| 412 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 413 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 414 | Ethaf إتحاف | `com.ASC.Ethaaf` | 10 | #202 | — |
| 415 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 416 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 417 | HBO Max | `com.wbd.hbomax` | 10 | #126 | — |
| 418 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 419 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 420 | Metronome Beats | `com.andymstone.metronome` | 10 | #448 | — |
| 421 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 422 | PaperKnife Plus - PDF Editor | `paperknife.plus` | 10 | #75 | — |
| 423 | PS Remote Play | `com.playstation.remoteplay` | 10 | #182 | — |
| 424 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 10 | #180 | — |
| 425 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 10 | #333 | — |
| 426 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 10 | #554 | — |
| 427 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 428 | Samsung News | `com.samsung.android.app.spage` | 10 | #39 | — |
| 429 | Samsung Routines + | `com.samsung.android.app.routineplus` | 10 | #50 | — |
| 430 | Suno | `com.suno.android` | 10 | #123 | — |
| 431 | Tapas – Comics and Novels | `com.tapastic` | 10 | #83 | — |
| 432 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 10 | #498 | — |
| 433 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 10 | #474 | — |
| 434 | Tinder | `com.tinder` | 10 | #1330 | — |
| 435 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 436 | Waze | `com.waze` | 10 | #114 | — |
| 437 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 438 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 439 | Al Quran Indonesia | `com.andi.alquran.id` | 9 | #477 | — |
| 440 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 441 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 442 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 9 | #371 | — |
| 443 | Bumble | `com.bumble.app` | 9 | #25 | — |
| 444 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 445 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 446 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 447 | Depop - Buy & Sell Clothes | `com.depop` | 9 | #565 | — |
| 448 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 9 | #442 | — |
| 449 | Govee Home | `com.govee.home` | 9 | #277 | — |
| 450 | Gumtree – Buy & Sell | `com.gumtree.android` | 9 | #216 | — |
| 451 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 452 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 9 | #71 | — |
| 453 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 9 | #91 | — |
| 454 | Mapy.com | `cz.seznam.mapy` | 9 | #287 | — |
| 455 | McDonald's | `com.mcdonalds.mobileapp` | 9 | #209 | — |
| 456 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 457 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 458 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 459 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | ran |
| 460 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 461 | Pentastic | `com.samsung.android.pentastic` | 9 | #67 | — |
| 462 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 463 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 9 | #179 | — |
| 464 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 9 | #63 | — |
| 465 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 466 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 467 | Root: Community Chat & Voice | `com.rootapp.mobile` | 9 | #422 | — |
| 468 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 469 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 470 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 471 | Shuffles by Pinterest | `com.pinterest.shuffles` | 9 | #420 | — |
| 472 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 9 | #580 | — |
| 473 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 474 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 9 | #87 | — |
| 475 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 9 | #429 | — |
| 476 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 477 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 478 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 9 | #10 | — |
| 479 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 9 | #376 | — |
| 480 | Yoga \| Down Dog | `com.downdogapp` | 9 | #618 | — |
| 481 | 1DM+ | `idm.internet.download.manager.plus` | 8 | #7 | — |
| 482 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 8 | #278 | — |
| 483 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 484 | BandLab | `com.bandlab.bandlab` | 8 | #76 | — |
| 485 | Bluetooth Keyboard & Mouse | `io.appground.blek` | 8 | #134 | — |
| 486 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 487 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 488 | Disney+ | `com.disney.disneyplus` | 8 | #120 | — |
| 489 | Dunk Shot | `com.ketchapp.dunkshot` | 8 | #625 | — |
| 490 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 491 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 8 | #255 | — |
| 492 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 493 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 494 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 495 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 8 | #263 | — |
| 496 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 8 | #334 | — |
| 497 | MyJio: For Everything Jio | `com.jio.myjio` | 8 | #325 | — |
| 498 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 8 | #344 | — |
| 499 | Nest | `com.nest.android` | 8 | #279 | — |
| 500 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 501 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 502 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 8 | #73 | — |
| 503 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 8 | #219 | — |
| 504 | Randonautica | `com.randonautica.app` | 8 | #296 | — |
| 505 | Samsung Tips | `com.samsung.android.app.tips` | 8 | #59 | — |
| 506 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 507 | Telegram | `org.telegram.messenger` | 8 | #113 | — |
| 508 | TeraBox | `com.dubox.drive` | 8 | #98 | — |
| 509 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 510 | Veicolo | `it.talimac.veicolo` | 8 | #1314 | ran |
| 511 | Voidpet Garden: Mental Health | `com.voidpet` | 8 | #90 | — |
| 512 | YouTube TV | `com.google.android.apps.youtube.unplugged` | 8 | #129 | — |
| 513 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 514 | AccuRadio | `com.slipstream.accuradio` | 7 | #86 | — |
| 515 | Alta Daily: Digital AI Closet | `com.alta` | 7 | #218 | — |
| 516 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 517 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 518 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 519 | Deezer | `deezer.android.app` | 7 | #8 | — |
| 520 | DramaBox | `com.storymatrix.drama` | 7 | #21 | — |
| 521 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 522 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 523 | Find Me Gluten Free | `com.fmgf.free` | 7 | #454 | — |
| 524 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 7 | #528 | — |
| 525 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 7 | #1083 | ran |
| 526 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 527 | Google Chrome | `com.android.chrome` | 7 | #256 | — |
| 528 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | — |
| 529 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 7 | #642 | — |
| 530 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 531 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 532 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 533 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 7 | #194 | — |
| 534 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 535 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 536 | Masterstrap | `com.masterstrap.app` | 7 | #666 | — |
| 537 | Mealbird: Macro Meal Planner | `app.mealbird` | 7 | #395 | — |
| 538 | MusWall: Music Album Wallpaper | `com.automan.albumwallpaper` | 7 | #1328 | — |
| 539 | NetMirror | `app.netmirror.netmirrornew` | 7 | #359 | — |
| 540 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 541 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 542 | PlayStation Family | `com.playstation.ohana.android` | 7 | #181 | — |
| 543 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 544 | PrinterShare | `com.dynamixsoftware.printershare` | 7 | #136 | — |
| 545 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 546 | Save, earn, thrive with TOTUM | `com.totum.student` | 7 | #38 | — |
| 547 | Score! Hero | `com.firsttouchgames.story` | 7 | #665 | — |
| 548 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 549 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 550 | Speech Recognition & Synthesis | `com.google.android.tts` | 7 | #121 | — |
| 551 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 552 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 553 | TIDAL | `com.aspiro.tidal` | 7 | #9 | — |
| 554 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 7 | #103 | — |
| 555 | TradingView | `com.tradingview.tradingviewapp` | 7 | #854 | — |
| 556 | Whicons - White Icon Pack | `com.whicons.iconpack` | 7 | #196 | — |
| 557 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 558 | ZEE5 (Android TV) | `com.graymatrix.did` | 7 | #95 | — |
| 559 | DramaWave | `com.dramawave.app` | 6 | #115 | — |
| 560 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 561 | Emochi: Chat With Character | `com.flow.mobile` | 6 | #1317 | — |
| 562 | Facebook Lite | `com.facebook.lite` | 6 | #4 | — |
| 563 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 564 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 565 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 566 | Kick | `com.kick.mobile` | 6 | #1323 | — |
| 567 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 568 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 569 | MX Player Pro | `com.mxtech.videoplayer.pro` | 6 | #19 | — |
| 570 | Ninja Arashi 3 | `com.bpg.ninjaarashi3` | 6 | #18 | — |
| 571 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
| 572 | Opera Browser | `com.opera.browser` | 6 | #1266 | ran |
| 573 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 574 | Pinterest | `com.pinterest` | 6 | #758 | — |
| 575 | Prime Video | `com.amazon.avod.thirdpartyclient` | 6 | #101 | — |
| 576 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 577 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 578 | Skool | `com.skool.skoolcommunities` | 6 | #88 | — |
| 579 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 580 | SoundCloud | `com.soundcloud.android` | 6 | #1337 | — |
| 581 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 582 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 583 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 584 | UNO | `com.matteljv.uno` | 6 | #995 | ran |
| 585 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 586 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 6 | #79 | — |
| 587 | Yandex Music | `ru.yandex.music` | 6 | #16 | — |
| 588 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 589 | APKMirror Installer | `com.apkmirror.helper.prod` | 5 | #140 | — |
| 590 | atvTools | `dev.vodik7.atvtools` | 5 | #1149 | ran |
| 591 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | — |
| 592 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 593 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 594 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 595 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 596 | Elevate - Brain Training Games | `com.wonder` | 5 | #1342 | — |
| 597 | Firefox | `org.mozilla.firefox` | 5 | #1324 | — |
| 598 | Frameo: Share to photo frames | `net.frameo.app` | 5 | #1348 | — |
| 599 | Fuji X Weekly — Film Recipes | `com.fujixweekly.FujiXWeekly` | 5 | #1339 | ran |
| 600 | Gemini Notebook | `com.google.android.apps.labs.language.tailwind` | 5 | #1356 | — |
| 601 | Gmail | `com.google.android.gm` | 5 | #5 | — |
| 602 | GoodShort - Short Dramas Hub | `com.newreading.goodreels` | 5 | #1326 | — |
| 603 | Google | `com.google.android.googlequicksearchbox` | 5 | #364 | — |
| 604 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 605 | Influenster | `com.influenster` | 5 | #267 | — |
| 606 | INSMART Health | `com.lefu.insmart` | 5 | #170 | — |
| 607 | iPusnas | `mam.reader.ipusnas` | 5 | #595 | — |
| 608 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 609 | JBL Headphones | `jbl.stc.com` | 5 | #240 | — |
| 610 | Life360 | `com.life360.android.safetymapd` | 5 | #106 | — |
| 611 | LINE | `jp.naver.line.android` | 5 | #20 | — |
| 612 | mObywatel | `pl.nask.mobywatel` | 5 | #1360 | — |
| 613 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 5 | #494 | — |
| 614 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 615 | Pattern Health | `health.pattern.android` | 5 | #150 | — |
| 616 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 5 | #437 | — |
| 617 | PKP INTERCITY - Kupuj bilety | `pkp.ic.eicmobile` | 5 | #1359 | — |
| 618 | POLREGIO - bilety kolejowe | `pl.polregio` | 5 | #1358 | — |
| 619 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 620 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 621 | Samsung Keyboard | `com.samsung.android.honeyboard` | 5 | #1221 | — |
| 622 | Screen Translate | `com.spaceship.screen.textcopy` | 5 | #297 | — |
| 623 | Shadow Fight 2 | `com.nekki.shadowfight` | 5 | #1329 | — |
| 624 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 625 | SonyLIV (Android TV) | `com.sonyliv` | 5 | #118 | — |
| 626 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 5 | #201 | — |
| 627 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 628 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 629 | Tomb Raider Reloaded | `com.squareenix.oko` | 5 | #1332 | — |
| 630 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 5 | #423 | — |
| 631 | VK Video | `com.vk.vkvideo` | 5 | #3 | — |
| 632 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 5 | #6 | — |
| 633 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 634 | Wink | `com.meitu.wink` | 5 | #31 | — |
| 635 | Yanosik | `pl.neptis.yanosik.mobi.android` | 5 | #1320 | — |
| 636 | zeta: AI Chat, Story, Play | `com.scatterlab.messenger` | 5 | #1354 | — |
| 637 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 638 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 639 | Apple TV | `com.apple.atve.androidtv.appletv` | 4 | #1267 | — |
| 640 | BitLife | `com.candywriter.bitlife` | 4 | #1338 | ran |
| 641 | Clip Studio Paint | `jp.co.celsys.clipstudiopaint.googleplay` | 4 | #1336 | ran |
| 642 | Coddy | `tech.coddy.coddyapp` | 4 | #104 | — |
| 643 | Hinge | `co.hinge.app` | 4 | #1319 | — |
| 644 | MEGA | `mega.privacy.android.app` | 4 | #26 | — |
| 645 | NeoFilm | `com.zerodev.neofilm` | 4 | #1355 | — |
| 646 | Netflix (Android TV) | `com.netflix.ninja` | 4 | #96 | — |
| 647 | Pdb | `pdb.app` | 4 | #11 | — |
| 648 | PicsArt | `com.picsart.studio` | 4 | #1343 | — |
| 649 | ScreenZen | `com.screenzen` | 4 | #127 | — |
| 650 | Spotify (TV) | `com.spotify.tv.android` | 4 | #112 | — |
| 651 | Stick War: Legacy | `com.maxgames.stickwarlegacy` | 4 | #1313 | ran |
| 652 | Stremio Android TV | `com.stremio.one` | 4 | #105 | — |
| 653 | Video Player All Format | `video.player.videoplayer` | 4 | #1174 | — |
| 654 | All Video Downloader & Ace Player | `videoplayer.videodownloader.downloader` | 3 | #1315 | ran |
| 655 | Android Auto | `com.google.android.projection.gearhead` | 3 | #15 | — |
| 656 | Anghami | `com.anghami` | 3 | #131 | — |
| 657 | Angry Birds 2 | `com.rovio.baba` | 3 | #991 | — |
| 658 | AutoZen | `com.zenthek.autozen` | 3 | #1344 | — |
| 659 | CamScanner | `com.intsig.camscanner` | 3 | #100 | — |
| 660 | Cronometer | `com.cronometer.android.gold` | 3 | #30 | — |
| 661 | Flightradar24 | `com.flightradar24free` | 3 | #1340 | — |
| 662 | Flipkart | `com.flipkart.android` | 3 | #363 | — |
| 663 | Google Phone | `com.google.android.dialer` | 3 | #1357 | — |
| 664 | GTA: SA (classic) | `com.rockstargames.gtasa` | 3 | #1345 | — |
| 665 | HelloChinese | `com.hellochinese` | 3 | #1347 | — |
| 666 | LinkedIn | `com.linkedin.android` | 3 | #1325 | — |
| 667 | My Talking Tom 2 | `com.outfit7.mytalkingtom2` | 3 | #1002 | ran |
| 668 | Niagara Launcher | `bitpit.launcher` | 3 | #901 | — |
| 669 | PineDrama - Short Dramas | `com.ss.android.ttmd.video` | 3 | #1346 | — |
| 670 | Plague Inc. | `com.miniclip.plagueinc` | 3 | #807 | — |
| 671 | Proton Pass | `proton.android.pass` | 3 | #1318 | — |
| 672 | ReadEra | `org.readera` | 3 | #119 | — |
| 673 | Reddit | `com.rubenmayayo.reddit` | 3 | #1341 | — |
| 674 | Samsung Notes | `com.samsung.android.app.notes` | 3 | #107 | — |
| 675 | Sensu | `com.piyush.pie` | 3 | #759 | — |
| 676 | VKontakte | `com.vkontakte.android` | 3 | #1327 | — |
| 677 | YouTube VR | `com.google.android.apps.youtube.vr.oculus` | 3 | #27 | — |
| 678 | Zedge Wallpapers & Ringtones | `net.zedge.android` | 3 | #1333 | — |
| 679 | Zoom Workplace | `us.zoom.videomeetings` | 3 | #1335 | ran |
<!-- AI_PATCH_RANKING_END -->