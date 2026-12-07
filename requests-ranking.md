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
| 1 | Spotify | `com.spotify.music` | 705 | #566 | — |
| 2 | AdGuard VPN — private proxy | `com.adguard.vpn` | 441 | #646 | — |
| 3 | 8 Ball Pool | `com.miniclip.eightballpool` | 279 | #1351 | — |
| 4 | Balatro | `com.playstack.balatro.android` | 258 | #570 | ran |
| 5 | FL Studio Mobile | `com.imageline.FLM` | 251 | #568 | — |
| 6 | DeepL Translate | `com.deepl.mobiletranslator` | 250 | #387 | — |
| 7 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 243 | #1352 | — |
| 8 | Geometry Dash | `com.robtopx.geometryjump` | 227 | #551 | ran |
| 9 | Steam | `com.valvesoftware.android.steam.community` | 204 | #283 | — |
| 10 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 191 | #487 | — |
| 11 | Google Drive | `com.google.android.apps.docs` | 186 | #273 | — |
| 12 | Signal Private Messenger | `org.thoughtcrime.securesms` | 186 | #379 | — |
| 13 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 185 | #274 | — |
| 14 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 178 | #262 | — |
| 15 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 175 | #525 | ran |
| 16 | TP-Link Tapo | `com.tplink.iot` | 174 | #620 | ran |
| 17 | Google Translate | `com.google.android.apps.translate` | 166 | #337 | — |
| 18 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 164 | #413 | — |
| 19 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 153 | #427 | — |
| 20 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 151 | #560 | — |
| 21 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 150 | #440 | ran |
| 22 | WhatsApp | `com.whatsapp` | 149 | #500 | — |
| 23 | Truecaller | `com.truecaller` | 146 | #369 | — |
| 24 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 145 | #490 | — |
| 25 | Temp Mail - Temporary Email | `com.tempmail` | 144 | #1349 | — |
| 26 | Google Lens | `com.google.ar.lens` | 142 | #248 | — |
| 27 | Snapseed | `com.niksoftware.snapseed` | 138 | #299 | — |
| 28 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 133 | #355 | — |
| 29 | Blinkit: Groceries & more | `com.grofers.customerapp` | 128 | #630 | — |
| 30 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 121 | #574 | — |
| 31 | AdGuard Mail & Temp Mail | `com.adguard.email` | 117 | #613 | — |
| 32 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 117 | #631 | — |
| 33 | Files by Google | `com.google.android.apps.nbu.files` | 116 | #360 | — |
| 34 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 111 | #439 | — |
| 35 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 110 | #402 | — |
| 36 | Snapchat | `com.snapchat.android` | 107 | #128 | — |
| 37 | Dead Cells | `com.playdigious.deadcells.mobile` | 102 | #435 | — |
| 38 | Notion: AI Workspace | `notion.id` | 102 | #290 | — |
| 39 | YouTube Studio | `com.google.android.apps.youtube.creator` | 102 | #391 | — |
| 40 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 101 | #519 | — |
| 41 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 100 | #397 | — |
| 42 | Character AI: Chat, Talk, Text | `ai.character.app` | 100 | #507 | — |
| 43 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 97 | #241 | — |
| 44 | Readest: EPUB & PDF Reader | `com.bilingify.readest` | 95 | #412 | ran |
| 45 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 95 | #189 | ran |
| 46 | Google Assistant | `com.google.android.apps.googleassistant` | 91 | #233 | — |
| 47 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 89 | #626 | — |
| 48 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 89 | #491 | ran |
| 49 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 89 | #479 | ran |
| 50 | Wallpaper Engine | `io.wallpaperengine.weclient` | 88 | #185 | ran |
| 51 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 87 | #495 | ran |
| 52 | Google Keep - Notes and lists | `com.google.android.keep` | 83 | #272 | — |
| 53 | Udemy - Online Courses | `com.udemy.android` | 82 | #168 | — |
| 54 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 81 | #576 | — |
| 55 | TuneIn Radio: Music & Sports | `tunein.player` | 79 | #1350 | — |
| 56 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 78 | #587 | — |
| 57 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 58 | Wallpapers | `com.google.android.apps.wallpaper` | 77 | #416 | — |
| 59 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 77 | #597 | — |
| 60 | Zomato: Food Delivery & Dining | `com.application.zomato` | 76 | #628 | — |
| 61 | Google Docs | `com.google.android.apps.docs.editors.docs` | 75 | #252 | — |
| 62 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 75 | #577 | — |
| 63 | Brawl Stars | `com.supercell.brawlstars` | 74 | #425 | — |
| 64 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 65 | Photoroom: AI Photo & Video | `com.photoroom.app` | 73 | #539 | — |
| 66 | Aloha Browser - Private VPN | `com.aloha.browser` | 72 | #1353 | — |
| 67 | Ludo King® | `com.ludo.king` | 72 | #377 | — |
| 68 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 70 | #608 | — |
| 69 | Uber: Rides, eats, hotels | `com.ubercab` | 70 | #346 | — |
| 70 | addy.io | `host.stjin.anonaddy` | 67 | #323 | — |
| 71 | Google Meet | `com.google.android.apps.tachyon` | 66 | #596 | — |
| 72 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 66 | #538 | — |
| 73 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 66 | #314 | — |
| 74 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 65 | #481 | — |
| 75 | Getcontact | `app.source.getcontact` | 65 | #634 | — |
| 76 | Kagi | `com.kagi.search` | 62 | #322 | — |
| 77 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 62 | #599 | — |
| 78 | Stumble Guys | `com.kitkagames.fallbuddies` | 61 | #367 | — |
| 79 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 60 | #593 | — |
| 80 | Gallery | `com.google.android.apps.photosgo` | 60 | #235 | — |
| 81 | Shopee MY: No Shipping Fee | `com.shopee.my` | 60 | #611 | — |
| 82 | Xiaomi Home | `com.xiaomi.smarthome` | 60 | #380 | — |
| 83 | Google Earth | `com.google.earth` | 59 | #245 | — |
| 84 | BALL x PIT | `com.devolverdigital.ballxpit` | 57 | #522 | — |
| 85 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 56 | #629 | — |
| 86 | Coursera: Grow your career | `org.coursera.android` | 55 | #176 | — |
| 87 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 88 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 55 | #433 | — |
| 89 | Mobolist: Phone Prices & Specs | `com.mobolist` | 54 | #586 | — |
| 90 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 54 | #514 | — |
| 91 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 54 | #285 | — |
| 92 | Steam Link | `com.valvesoftware.steamlink` | 54 | #284 | — |
| 93 | Canva | `com.canva.editor` | 52 | #471 | — |
| 94 | Google Tasks | `com.google.android.apps.tasks` | 52 | #243 | — |
| 95 | KMPlayer - All Video Player | `com.kmplayer` | 51 | #615 | — |
| 96 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 50 | #524 | — |
| 97 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 50 | #210 | — |
| 98 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 50 | #506 | — |
| 99 | Oxford Dictionary & Thesaurus | `com.mobisystems.msdict.embedded.wireless.oxford.dictionaryofenglish` | 50 | #502 | — |
| 100 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 50 | #591 | — |
| 101 | Vinted: Shop & sell pre-loved | `fr.vinted` | 49 | #426 | ran |
| 102 | Blitzer.de PRO | `de.blitzer.plus` | 48 | #465 | — |
| 103 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 48 | #513 | — |
| 104 | Anker soundcore | `com.oceanwing.soundcore` | 47 | #430 | — |
| 105 | Google Cloud | `com.google.android.apps.cloudconsole` | 47 | #232 | — |
| 106 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 47 | #499 | — |
| 107 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 47 | #567 | — |
| 108 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 47 | #635 | — |
| 109 | Amazon Kindle: Reading App | `com.amazon.kindle` | 46 | #220 | — |
| 110 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 111 | Felicity Music Player (Trial) | `app.simple.felicity` | 45 | #627 | — |
| 112 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 44 | #386 | — |
| 113 | Crunchyroll | `com.crunchyroll.crunchyroid` | 44 | #253 | — |
| 114 | Instant Mail - disposable mail | `com.temporary.email.pro` | 44 | #643 | — |
| 115 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 44 | #342 | — |
| 116 | Qobuz: Music & Editorial | `com.qobuz.music` | 44 | #419 | — |
| 117 | Aurora Store (gitlab version) | `com.aurora.store` | 43 | #68 | — |
| 118 | Calculator | `com.google.android.calculator` | 43 | #234 | — |
| 119 | Google’s Find Hub | `com.google.android.apps.adm` | 43 | #251 | — |
| 120 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 42 | #622 | — |
| 121 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 42 | #555 | — |
| 122 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 42 | #624 | — |
| 123 | rednote | `com.xingin.xhs` | 42 | #378 | — |
| 124 | Evo Pop | `com.zeptolab.evopop` | 41 | #110 | — |
| 125 | Readle: Learn Languages Daily | `com.langster.languages` | 41 | #480 | — |
| 126 | 魔法使いの夜 | `com.aniplex.mahoyo` | 41 | #293 | — |
| 127 | Clock | `com.google.android.deskclock` | 40 | #362 | — |
| 128 | Locus Map Outdoor Navigation | `menion.android.locus` | 40 | #446 | — |
| 129 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 40 | #353 | — |
| 130 | Poweramp | `com.maxmpz.audioplayer` | 40 | #28 | — |
| 131 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 40 | #155 | — |
| 132 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 39 | #589 | — |
| 133 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 39 | #250 | — |
| 134 | METROV Launcher | `com.tuzkituan.metrov` | 39 | #473 | — |
| 135 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 39 | #149 | — |
| 136 | Google Classroom | `com.google.android.apps.classroom` | 38 | #249 | — |
| 137 | Last.fm | `fm.last.android` | 38 | #308 | — |
| 138 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 38 | #384 | — |
| 139 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 37 | #529 | — |
| 140 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 37 | #45 | — |
| 141 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 37 | #648 | — |
| 142 | Grow Empire: Rome | `com.empire.grow.rome` | 37 | #143 | — |
| 143 | HoYoLAB | `com.mihoyo.hoyolab` | 37 | #316 | — |
| 144 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 37 | #406 | — |
| 145 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 146 | The Catapult | `com.byv.TheCatapult` | 37 | #141 | — |
| 147 | Friday Night Funkin' | `me.funkin.fnf` | 36 | #559 | — |
| 148 | Indeed Job Search | `com.indeed.android.jobsearch` | 36 | #206 | — |
| 149 | stats.fm for Spotify | `dev.netlob.spotistats` | 36 | #167 | — |
| 150 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 35 | #443 | — |
| 151 | Brain Out®: Can you pass it? | `com.mind.quiz.brain.out` | 35 | #547 | — |
| 152 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 35 | #404 | — |
| 153 | Electrical Calculations | `it.Ettore.calcolielettrici` | 35 | #288 | — |
| 154 | RaiPlay | `it.rainet` | 35 | #459 | — |
| 155 | StoryGraph | `com.thestorygraph.thestorygraph` | 35 | #159 | — |
| 156 | VSCO | `com.vsco.cam` | 35 | #29 | — |
| 157 | Electrical Cost | `it.Ettore.spesaelettrica` | 34 | #47 | — |
| 158 | HelloTalk - Learn Languages | `com.hellotalk` | 34 | #409 | — |
| 159 | Meta AI | `com.facebook.stella` | 34 | #109 | — |
| 160 | MovieBox TV | `com.community.mbox.tv` | 34 | #22 | — |
| 161 | zFont 3 - Emoji & Font Changer | `com.htetznaing.zfont2` | 34 | #341 | — |
| 162 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 34 | #34 | — |
| 163 | RaspController | `it.Ettore.raspcontroller` | 33 | #44 | — |
| 164 | Slice & Dice | `com.com.tann.dice` | 33 | #503 | — |
| 165 | SonarFace | `it.ettoregallina.sonarface` | 33 | #42 | — |
| 166 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 33 | #510 | — |
| 167 | Zalo | `com.zing.zalo` | 33 | #116 | — |
| 168 | Airbrush: Face & Photo Editor | `com.magicv.airbrush` | 32 | #537 | — |
| 169 | Aloha Browser (Beta) | `com.alohamobile.browser` | 32 | #453 | — |
| 170 | ArduController | `it.Ettore.arducontroller` | 32 | #43 | — |
| 171 | ChatGPT | `com.openai.chatgpt` | 32 | #428 | — |
| 172 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 32 | #492 | — |
| 173 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 32 | #557 | — |
| 174 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 32 | #175 | — |
| 175 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 32 | #46 | — |
| 176 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 32 | #289 | — |
| 177 | Radio Garden | `com.jonathanpuckey.radiogarden` | 32 | #160 | — |
| 178 | Redact: Delete Tweets & Posts | `dev.redact.app` | 32 | #431 | — |
| 179 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 32 | #301 | — |
| 180 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 181 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 182 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 31 | #331 | — |
| 183 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 184 | MAPS.ME: Offline maps GPS Nav | `com.mapswithme.maps.pro` | 31 | #349 | — |
| 185 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 186 | Any.do - To do list & Calendar | `com.anydo` | 30 | #585 | — |
| 187 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 30 | #350 | — |
| 188 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 30 | #146 | — |
| 189 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 30 | #147 | — |
| 190 | Simply Piano: Learn Piano Fast | `com.joytunes.simplypiano` | 30 | #173 | — |
| 191 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 30 | #418 | — |
| 192 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 30 | #370 | — |
| 193 | Vice 6 Companion | `com.vice6.companion` | 30 | #298 | — |
| 194 | lares 4.0 | `it.kseniasecurity.lares4` | 29 | #41 | — |
| 195 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 29 | #122 | — |
| 196 | LightElf | `com.canwin.lightelf` | 28 | #40 | — |
| 197 | Shopee Indonesia | `com.shopee.id` | 28 | #505 | — |
| 198 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 28 | #516 | — |
| 199 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 27 | #520 | — |
| 200 | Fable: Track & Discuss Books | `co.fable.fable` | 27 | #203 | — |
| 201 | Forum, a Facebook app | `com.facebook.ember` | 27 | #317 | — |
| 202 | Health Connect | `com.google.android.apps.healthdata` | 27 | #246 | — |
| 203 | Loklok：HD Movie&TV | `com.risa.umbra` | 27 | #486 | — |
| 204 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 205 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 27 | #489 | — |
| 206 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 207 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 27 | #302 | — |
| 208 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 27 | #632 | — |
| 209 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 27 | #221 | — |
| 210 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 27 | #644 | — |
| 211 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 27 | #238 | — |
| 212 | Bingers: TV & Movie Tracker | `app.bingers` | 26 | #636 | — |
| 213 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 26 | #496 | — |
| 214 | Google Chat | `com.google.android.apps.dynamite` | 26 | #239 | — |
| 215 | Google Go | `com.google.android.apps.searchlite` | 26 | #236 | — |
| 216 | JioHotstar | `in.startv.hotstar` | 26 | #291 | — |
| 217 | Nintendo Switch App | `com.nintendo.znca` | 26 | #184 | — |
| 218 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 26 | #254 | — |
| 219 | OldRoll - Vintage Film Camera | `com.accordion.analogcam` | 26 | #602 | — |
| 220 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 25 | #469 | — |
| 221 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 25 | #464 | — |
| 222 | Google Slides | `com.google.android.apps.docs.editors.slides` | 25 | #244 | — |
| 223 | Microsoft Authenticator | `com.azure.authenticator` | 25 | #133 | — |
| 224 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 25 | #92 | — |
| 225 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 25 | #174 | ran |
| 226 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 24 | #606 | — |
| 227 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 228 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 24 | #501 | — |
| 229 | Link to Windows | `com.microsoft.appmanager` | 24 | #125 | — |
| 230 | MovieBox | `com.community.oneroom` | 24 | #1331 | — |
| 231 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 24 | #590 | — |
| 232 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 24 | #515 | — |
| 233 | V380 Pro | `com.macrovideo.v380pro` | 24 | #488 | — |
| 234 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 24 | #229 | — |
| 235 | Widget Pro | `com.ayman.widget` | 24 | #598 | — |
| 236 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 23 | #401 | — |
| 237 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 238 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 23 | #509 | — |
| 239 | Mango Languages Learning | `com.mango.android` | 23 | #410 | — |
| 240 | Microsoft Translator | `com.microsoft.translator` | 23 | #188 | — |
| 241 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 23 | #307 | — |
| 242 | Starbucks | `com.starbucks.mobilecard` | 23 | #616 | — |
| 243 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 22 | #485 | — |
| 244 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 22 | #511 | — |
| 245 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 22 | #470 | — |
| 246 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 22 | #414 | — |
| 247 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 248 | Plato: Fun Multiplayer Games | `com.plato.android` | 22 | #530 | — |
| 249 | Samsung Members | `com.samsung.android.voc` | 22 | #228 | — |
| 250 | Shopee: Mua Sắm Online | `com.shopee.vn` | 22 | #303 | — |
| 251 | eFHUB™ 27 | `com.nova.peshub22` | 21 | #543 | — |
| 252 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 21 | #260 | — |
| 253 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 21 | #383 | — |
| 254 | Moises: The Musician's AI App | `ai.moises` | 21 | #139 | — |
| 255 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 21 | #526 | — |
| 256 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 21 | #225 | — |
| 257 | Zero Cleaner: clear cache | `com.redsoft.zerocleaner` | 21 | #452 | — |
| 258 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 20 | #434 | — |
| 259 | Forest: Stay Focused | `cc.forestapp` | 20 | #295 | — |
| 260 | Google Family Link | `com.google.android.apps.kids.familylink` | 20 | #247 | — |
| 261 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 20 | #309 | — |
| 262 | mymind | `com.mymind.access` | 20 | #304 | — |
| 263 | Preply: Language lessons | `com.preply` | 20 | #212 | — |
| 264 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 20 | #345 | — |
| 265 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 266 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 267 | UNiDAYS: Student Coupons | `com.myunidays` | 20 | #637 | — |
| 268 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 19 | #224 | — |
| 269 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 19 | #237 | — |
| 270 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 271 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 19 | #14 | — |
| 272 | Whering:Digital Closet Stylist | `com.whering.app` | 19 | #483 | — |
| 273 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 19 | #451 | — |
| 274 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 275 | Chord ai - learn any song | `com.chordai` | 18 | #456 | — |
| 276 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 18 | #330 | — |
| 277 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 18 | #450 | — |
| 278 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 18 | #546 | — |
| 279 | Falou - Fast language learning | `com.moymer.falou` | 18 | #80 | — |
| 280 | Homescapes | `com.playrix.homescapes` | 18 | #343 | — |
| 281 | italki: learn any language | `com.italki.app` | 18 | #270 | — |
| 282 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 283 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 18 | #447 | — |
| 284 | Netto plus | `com.valuephone.vpnetto` | 18 | #373 | — |
| 285 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 286 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 287 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 18 | #398 | — |
| 288 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 18 | #57 | — |
| 289 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 18 | #32 | — |
| 290 | Apple Music | `com.apple.android.music` | 17 | #1334 | — |
| 291 | Carrion | `com.devolverdigital.carrion` | 17 | #497 | — |
| 292 | Cookie Clicker | `org.dashnet.cookieclicker` | 17 | #572 | — |
| 293 | HiNative - Language Learning | `com.lang8.hinative` | 17 | #204 | — |
| 294 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 295 | Remote Gamepad | `com.remotegamepad` | 17 | #594 | — |
| 296 | SHEIN-Shopping Online | `com.zzkko` | 17 | #392 | — |
| 297 | Too Good To Go: End Food Waste | `com.app.tgtg` | 17 | #158 | — |
| 298 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 299 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 16 | #332 | — |
| 300 | Hik-Connect - for End User | `com.connect.enduser` | 16 | #36 | — |
| 301 | Kik — Messaging & Chat App | `kik.android` | 16 | #457 | — |
| 302 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 16 | #258 | — |
| 303 | Shopee: Black Friday 2026 | `com.shopee.br` | 16 | #468 | — |
| 304 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 16 | #328 | — |
| 305 | Stimuler AI: English Fluency | `com.stimuler` | 16 | #478 | — |
| 306 | WEBTOON | `com.naver.linewebtoon` | 16 | #324 | — |
| 307 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 16 | #99 | — |
| 308 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 309 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 310 | Expressive Island | `app.expressiveisland` | 15 | #1322 | — |
| 311 | Google Messages | `com.google.android.apps.messaging` | 15 | #108 | — |
| 312 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 15 | #381 | — |
| 313 | Music Speed Changer | `com.smp.musicspeed` | 15 | #542 | — |
| 314 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 315 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 15 | #518 | — |
| 316 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 14 | #69 | — |
| 317 | AlfredCamera Home Security app | `com.ivuu` | 14 | #441 | — |
| 318 | Atoms - from Atomic Habits | `app.getatoms.android` | 14 | #198 | — |
| 319 | Calculator | `com.miui.calculator` | 14 | #438 | — |
| 320 | DuoCards - Vocabulary Builder | `com.duocards.app` | 14 | #407 | — |
| 321 | EWA: Learn Languages | `com.ewa.ewaapp` | 14 | #444 | — |
| 322 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 323 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 324 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 325 | Grok | `ai.x.grok` | 14 | #338 | — |
| 326 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 14 | #461 | — |
| 327 | Meta Horizon | `com.oculus.twilight` | 14 | #335 | — |
| 328 | Minecraft | `com.mojang.minecraftpe` | 14 | #102 | — |
| 329 | My Stocks Portfolio | `co.peeksoft.stocks` | 14 | #647 | — |
| 330 | Oura | `com.ouraring.oura` | 14 | #163 | — |
| 331 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 14 | #259 | — |
| 332 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 333 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 14 | #311 | — |
| 334 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 14 | #318 | — |
| 335 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 13 | #403 | — |
| 336 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 337 | Compress Image Size KB MB | `com.iloveimg` | 13 | #321 | — |
| 338 | Digital Wellbeing | `com.samsung.android.wellbeing` | 13 | #65 | — |
| 339 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 340 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 13 | #312 | — |
| 341 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 13 | #633 | — |
| 342 | German Dictionary for Learners | `de.verbformen.app` | 13 | #463 | — |
| 343 | Home Connect | `com.bshg.homeconnect.android.release` | 13 | #37 | — |
| 344 | JioGames: Play Cloud Games | `com.jio.jiogames` | 13 | #161 | — |
| 345 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 13 | #614 | — |
| 346 | Nice Catch | `com.samsung.android.app.goodcatch` | 13 | #56 | — |
| 347 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 13 | #432 | — |
| 348 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 349 | Samsung Sound | `com.sec.android.av.samsungsound` | 13 | #223 | — |
| 350 | Samsung Theme Park | `com.samsung.android.themedesigner` | 13 | #54 | — |
| 351 | Speak: Language Learning | `com.selabs.speak` | 13 | #78 | — |
| 352 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 13 | #583 | — |
| 353 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 354 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 355 | AMap Global | `com.autonavi.minimap` | 12 | #310 | — |
| 356 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 12 | #399 | — |
| 357 | Anonymous Chat / AnonChat | `io.anonchat` | 12 | #336 | — |
| 358 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 12 | #605 | — |
| 359 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 360 | Bubble Screen Translate | `com.niven.translator` | 12 | #393 | — |
| 361 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 362 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 12 | #33 | — |
| 363 | Financial Times: Business News | `com.ft.news` | 12 | #556 | — |
| 364 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 365 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 12 | #540 | — |
| 366 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 367 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 368 | Samsung Cloud | `com.samsung.android.scloud` | 12 | #64 | — |
| 369 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 12 | #48 | — |
| 370 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 12 | #66 | — |
| 371 | Samsung NotiStar | `com.samsung.systemui.notilus` | 12 | #52 | — |
| 372 | Speak English with Loora AI | `com.loora.app` | 12 | #347 | — |
| 373 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 374 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 375 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 12 | #667 | ran |
| 376 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 377 | YouTube for Android TV | `com.google.android.youtube.tv` | 12 | #130 | — |
| 378 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 11 | #390 | — |
| 379 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 380 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 381 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 11 | #532 | — |
| 382 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 11 | #385 | — |
| 383 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 11 | #84 | — |
| 384 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 385 | Display Assistant | `com.samsung.android.displayassistant` | 11 | #51 | — |
| 386 | F-Droid | `org.fdroid.fdroid` | 11 | #35 | — |
| 387 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 388 | HeeSay: LGBTQ+ Community | `com.blued.international` | 11 | #562 | — |
| 389 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 390 | Learn Languages with Music | `com.elasthink.lyricstraining` | 11 | #199 | — |
| 391 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 392 | Pitch Trainer - Ear Training | `com.eartraining.pitchtrainer` | 11 | #462 | — |
| 393 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 11 | #601 | — |
| 394 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 11 | #230 | — |
| 395 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 396 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 11 | #55 | — |
| 397 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 398 | Samsung Music | `com.sec.android.app.music` | 11 | #242 | — |
| 399 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 400 | Sprechübung | `ai.englishcoach.intensiv` | 11 | #523 | — |
| 401 | Vigloo - Premier Short Dramas | `com.vigloo` | 11 | #652 | — |
| 402 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 11 | #553 | — |
| 403 | VNeID | `com.vnid` | 11 | #294 | — |
| 404 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 10 | #358 | — |
| 405 | Air Explorer | `com.mobile.airexplorer` | 10 | #992 | ran |
| 406 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 10 | #53 | — |
| 407 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 10 | #571 | — |
| 408 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 409 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 10 | #623 | — |
| 410 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 411 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 412 | Ethaf إتحاف | `com.ASC.Ethaaf` | 10 | #202 | — |
| 413 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 414 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 415 | HBO Max | `com.wbd.hbomax` | 10 | #126 | — |
| 416 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 417 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 418 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 10 | #400 | — |
| 419 | Metronome Beats | `com.andymstone.metronome` | 10 | #448 | — |
| 420 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 421 | PaperKnife Plus - PDF Editor | `paperknife.plus` | 10 | #75 | — |
| 422 | PS Remote Play | `com.playstation.remoteplay` | 10 | #182 | — |
| 423 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 10 | #180 | — |
| 424 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 10 | #333 | — |
| 425 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 10 | #554 | — |
| 426 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 427 | Samsung News | `com.samsung.android.app.spage` | 10 | #39 | — |
| 428 | Samsung Routines + | `com.samsung.android.app.routineplus` | 10 | #50 | — |
| 429 | Suno | `com.suno.android` | 10 | #123 | — |
| 430 | Tapas – Comics and Novels | `com.tapastic` | 10 | #83 | — |
| 431 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 10 | #498 | — |
| 432 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 10 | #474 | — |
| 433 | Tinder | `com.tinder` | 10 | #1330 | — |
| 434 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 435 | Waze | `com.waze` | 10 | #114 | — |
| 436 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 437 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 438 | Al Quran Indonesia | `com.andi.alquran.id` | 9 | #477 | — |
| 439 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 440 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 441 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 9 | #371 | — |
| 442 | Bumble | `com.bumble.app` | 9 | #25 | — |
| 443 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 444 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 445 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 446 | Depop - Buy & Sell Clothes | `com.depop` | 9 | #565 | — |
| 447 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 9 | #442 | — |
| 448 | Govee Home | `com.govee.home` | 9 | #277 | — |
| 449 | Gumtree – Buy & Sell | `com.gumtree.android` | 9 | #216 | — |
| 450 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 451 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 9 | #71 | — |
| 452 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 9 | #91 | — |
| 453 | Mapy.com | `cz.seznam.mapy` | 9 | #287 | — |
| 454 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 455 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 456 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 457 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | ran |
| 458 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 459 | Pentastic | `com.samsung.android.pentastic` | 9 | #67 | — |
| 460 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 461 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 9 | #179 | — |
| 462 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 9 | #63 | — |
| 463 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 464 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 465 | Root: Community Chat & Voice | `com.rootapp.mobile` | 9 | #422 | — |
| 466 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 467 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 468 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 469 | Shuffles by Pinterest | `com.pinterest.shuffles` | 9 | #420 | — |
| 470 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 9 | #580 | — |
| 471 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 472 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 9 | #87 | — |
| 473 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 9 | #429 | — |
| 474 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 475 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 476 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 9 | #10 | — |
| 477 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 9 | #376 | — |
| 478 | Yoga \| Down Dog | `com.downdogapp` | 9 | #618 | — |
| 479 | 1DM+ | `idm.internet.download.manager.plus` | 8 | #7 | — |
| 480 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 8 | #278 | — |
| 481 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 482 | BandLab | `com.bandlab.bandlab` | 8 | #76 | — |
| 483 | Bluetooth Keyboard & Mouse | `io.appground.blek` | 8 | #134 | — |
| 484 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 485 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 486 | Disney+ | `com.disney.disneyplus` | 8 | #120 | — |
| 487 | Dunk Shot | `com.ketchapp.dunkshot` | 8 | #625 | — |
| 488 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 489 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 8 | #255 | — |
| 490 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 491 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 492 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 493 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 8 | #263 | — |
| 494 | McDonald's | `com.mcdonalds.mobileapp` | 8 | #209 | — |
| 495 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 8 | #334 | — |
| 496 | MyJio: For Everything Jio | `com.jio.myjio` | 8 | #325 | — |
| 497 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 8 | #344 | — |
| 498 | Nest | `com.nest.android` | 8 | #279 | — |
| 499 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 500 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 501 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 8 | #73 | — |
| 502 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 8 | #219 | — |
| 503 | Randonautica | `com.randonautica.app` | 8 | #296 | — |
| 504 | Samsung Tips | `com.samsung.android.app.tips` | 8 | #59 | — |
| 505 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 506 | Telegram | `org.telegram.messenger` | 8 | #113 | — |
| 507 | TeraBox | `com.dubox.drive` | 8 | #98 | — |
| 508 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 509 | Veicolo | `it.talimac.veicolo` | 8 | #1314 | ran |
| 510 | Voidpet Garden: Mental Health | `com.voidpet` | 8 | #90 | — |
| 511 | YouTube TV | `com.google.android.apps.youtube.unplugged` | 8 | #129 | — |
| 512 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 513 | AccuRadio | `com.slipstream.accuradio` | 7 | #86 | — |
| 514 | Alta Daily: Digital AI Closet | `com.alta` | 7 | #218 | — |
| 515 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 516 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 517 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 518 | Deezer | `deezer.android.app` | 7 | #8 | — |
| 519 | DramaBox | `com.storymatrix.drama` | 7 | #21 | — |
| 520 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 521 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 522 | Find Me Gluten Free | `com.fmgf.free` | 7 | #454 | — |
| 523 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 7 | #528 | — |
| 524 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 7 | #1083 | ran |
| 525 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 526 | Google Chrome | `com.android.chrome` | 7 | #256 | — |
| 527 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | — |
| 528 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 7 | #642 | — |
| 529 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 530 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 531 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 532 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 7 | #194 | — |
| 533 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 534 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 535 | Masterstrap | `com.masterstrap.app` | 7 | #666 | — |
| 536 | Mealbird: Macro Meal Planner | `app.mealbird` | 7 | #395 | — |
| 537 | MusWall: Music Album Wallpaper | `com.automan.albumwallpaper` | 7 | #1328 | — |
| 538 | NetMirror | `app.netmirror.netmirrornew` | 7 | #359 | — |
| 539 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 540 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 541 | PlayStation Family | `com.playstation.ohana.android` | 7 | #181 | — |
| 542 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 543 | PrinterShare | `com.dynamixsoftware.printershare` | 7 | #136 | — |
| 544 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 545 | Save, earn, thrive with TOTUM | `com.totum.student` | 7 | #38 | — |
| 546 | Score! Hero | `com.firsttouchgames.story` | 7 | #665 | — |
| 547 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 548 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 549 | Speech Recognition & Synthesis | `com.google.android.tts` | 7 | #121 | — |
| 550 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 551 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 552 | TIDAL | `com.aspiro.tidal` | 7 | #9 | — |
| 553 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 7 | #103 | — |
| 554 | TradingView | `com.tradingview.tradingviewapp` | 7 | #854 | — |
| 555 | Whicons - White Icon Pack | `com.whicons.iconpack` | 7 | #196 | — |
| 556 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 557 | ZEE5 (Android TV) | `com.graymatrix.did` | 7 | #95 | — |
| 558 | DramaWave | `com.dramawave.app` | 6 | #115 | — |
| 559 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 560 | Emochi: Chat With Character | `com.flow.mobile` | 6 | #1317 | — |
| 561 | Facebook Lite | `com.facebook.lite` | 6 | #4 | — |
| 562 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 563 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 564 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 565 | Kick | `com.kick.mobile` | 6 | #1323 | — |
| 566 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 567 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 568 | MX Player Pro | `com.mxtech.videoplayer.pro` | 6 | #19 | — |
| 569 | Ninja Arashi 3 | `com.bpg.ninjaarashi3` | 6 | #18 | — |
| 570 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
| 571 | Opera Browser | `com.opera.browser` | 6 | #1266 | ran |
| 572 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 573 | Prime Video | `com.amazon.avod.thirdpartyclient` | 6 | #101 | — |
| 574 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 575 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 576 | Skool | `com.skool.skoolcommunities` | 6 | #88 | — |
| 577 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 578 | SoundCloud | `com.soundcloud.android` | 6 | #1337 | — |
| 579 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 580 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 581 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 582 | UNO | `com.matteljv.uno` | 6 | #995 | ran |
| 583 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 584 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 6 | #79 | — |
| 585 | Yandex Music | `ru.yandex.music` | 6 | #16 | — |
| 586 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 587 | APKMirror Installer | `com.apkmirror.helper.prod` | 5 | #140 | — |
| 588 | atvTools | `dev.vodik7.atvtools` | 5 | #1149 | ran |
| 589 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | — |
| 590 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 591 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 592 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 593 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 594 | Elevate - Brain Training Games | `com.wonder` | 5 | #1342 | — |
| 595 | Firefox | `org.mozilla.firefox` | 5 | #1324 | — |
| 596 | Frameo: Share to photo frames | `net.frameo.app` | 5 | #1348 | — |
| 597 | Fuji X Weekly — Film Recipes | `com.fujixweekly.FujiXWeekly` | 5 | #1339 | ran |
| 598 | Gmail | `com.google.android.gm` | 5 | #5 | — |
| 599 | GoodShort - Short Dramas Hub | `com.newreading.goodreels` | 5 | #1326 | — |
| 600 | Google | `com.google.android.googlequicksearchbox` | 5 | #364 | — |
| 601 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 602 | Influenster | `com.influenster` | 5 | #267 | — |
| 603 | INSMART Health | `com.lefu.insmart` | 5 | #170 | — |
| 604 | iPusnas | `mam.reader.ipusnas` | 5 | #595 | — |
| 605 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 606 | JBL Headphones | `jbl.stc.com` | 5 | #240 | — |
| 607 | Life360 | `com.life360.android.safetymapd` | 5 | #106 | — |
| 608 | LINE | `jp.naver.line.android` | 5 | #20 | — |
| 609 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 5 | #494 | — |
| 610 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 611 | Pattern Health | `health.pattern.android` | 5 | #150 | — |
| 612 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 5 | #437 | — |
| 613 | Pinterest | `com.pinterest` | 5 | #758 | — |
| 614 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 615 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 616 | Samsung Keyboard | `com.samsung.android.honeyboard` | 5 | #1221 | — |
| 617 | Screen Translate | `com.spaceship.screen.textcopy` | 5 | #297 | — |
| 618 | Shadow Fight 2 | `com.nekki.shadowfight` | 5 | #1329 | — |
| 619 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 620 | SonyLIV (Android TV) | `com.sonyliv` | 5 | #118 | — |
| 621 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 5 | #201 | — |
| 622 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 623 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 624 | Tomb Raider Reloaded | `com.squareenix.oko` | 5 | #1332 | — |
| 625 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 5 | #423 | — |
| 626 | VK Video | `com.vk.vkvideo` | 5 | #3 | — |
| 627 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 5 | #6 | — |
| 628 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 629 | Wink | `com.meitu.wink` | 5 | #31 | — |
| 630 | Yanosik | `pl.neptis.yanosik.mobi.android` | 5 | #1320 | — |
| 631 | zeta: AI Chat, Story, Play | `com.scatterlab.messenger` | 5 | #1354 | — |
| 632 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 633 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 634 | Apple TV | `com.apple.atve.androidtv.appletv` | 4 | #1267 | — |
| 635 | BitLife | `com.candywriter.bitlife` | 4 | #1338 | ran |
| 636 | Clip Studio Paint | `jp.co.celsys.clipstudiopaint.googleplay` | 4 | #1336 | ran |
| 637 | Coddy | `tech.coddy.coddyapp` | 4 | #104 | — |
| 638 | Hinge | `co.hinge.app` | 4 | #1319 | — |
| 639 | MEGA | `mega.privacy.android.app` | 4 | #26 | — |
| 640 | Netflix (Android TV) | `com.netflix.ninja` | 4 | #96 | — |
| 641 | Pdb | `pdb.app` | 4 | #11 | — |
| 642 | ScreenZen | `com.screenzen` | 4 | #127 | — |
| 643 | Spotify (TV) | `com.spotify.tv.android` | 4 | #112 | — |
| 644 | Stick War: Legacy | `com.maxgames.stickwarlegacy` | 4 | #1313 | ran |
| 645 | Stremio Android TV | `com.stremio.one` | 4 | #105 | — |
| 646 | Video Player All Format | `video.player.videoplayer` | 4 | #1174 | — |
| 647 | All Video Downloader & Ace Player | `videoplayer.videodownloader.downloader` | 3 | #1315 | ran |
| 648 | Android Auto | `com.google.android.projection.gearhead` | 3 | #15 | — |
| 649 | Anghami | `com.anghami` | 3 | #131 | — |
| 650 | Angry Birds 2 | `com.rovio.baba` | 3 | #991 | — |
| 651 | AutoZen | `com.zenthek.autozen` | 3 | #1344 | — |
| 652 | CamScanner | `com.intsig.camscanner` | 3 | #100 | — |
| 653 | Cronometer | `com.cronometer.android.gold` | 3 | #30 | — |
| 654 | Flightradar24 | `com.flightradar24free` | 3 | #1340 | — |
| 655 | Flipkart | `com.flipkart.android` | 3 | #363 | — |
| 656 | GTA: SA (classic) | `com.rockstargames.gtasa` | 3 | #1345 | — |
| 657 | HelloChinese | `com.hellochinese` | 3 | #1347 | — |
| 658 | LinkedIn | `com.linkedin.android` | 3 | #1325 | — |
| 659 | My Talking Tom 2 | `com.outfit7.mytalkingtom2` | 3 | #1002 | ran |
| 660 | NeoFilm | `com.zerodev.neofilm` | 3 | #1355 | — |
| 661 | Niagara Launcher | `bitpit.launcher` | 3 | #901 | — |
| 662 | PicsArt | `com.picsart.studio` | 3 | #1343 | — |
| 663 | PineDrama - Short Dramas | `com.ss.android.ttmd.video` | 3 | #1346 | — |
| 664 | Plague Inc. | `com.miniclip.plagueinc` | 3 | #807 | — |
| 665 | Proton Pass | `proton.android.pass` | 3 | #1318 | — |
| 666 | ReadEra | `org.readera` | 3 | #119 | — |
| 667 | Reddit | `com.rubenmayayo.reddit` | 3 | #1341 | — |
| 668 | Samsung Notes | `com.samsung.android.app.notes` | 3 | #107 | — |
| 669 | Sensu | `com.piyush.pie` | 3 | #759 | — |
| 670 | VKontakte | `com.vkontakte.android` | 3 | #1327 | — |
| 671 | YouTube VR | `com.google.android.apps.youtube.vr.oculus` | 3 | #27 | — |
| 672 | Zedge Wallpapers & Ringtones | `net.zedge.android` | 3 | #1333 | — |
| 673 | Zoom Workplace | `us.zoom.videomeetings` | 3 | #1335 | ran |
<!-- AI_PATCH_RANKING_END -->