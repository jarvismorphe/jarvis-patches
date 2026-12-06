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
| 1 | Spotify | `com.spotify.music` | 656 | #566 | — |
| 2 | AdGuard VPN — private proxy | `com.adguard.vpn` | 420 | #646 | — |
| 3 | 8 Ball Pool | `com.miniclip.eightballpool` | 273 | #482 | — |
| 4 | Balatro | `com.playstack.balatro.android` | 249 | #570 | ran |
| 5 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 243 | #563 | ran |
| 6 | DeepL Translate | `com.deepl.mobiletranslator` | 236 | #387 | — |
| 7 | FL Studio Mobile | `com.imageline.FLM` | 233 | #568 | — |
| 8 | Geometry Dash | `com.robtopx.geometryjump` | 216 | #551 | ran |
| 9 | Steam | `com.valvesoftware.android.steam.community` | 191 | #283 | — |
| 10 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 184 | #487 | — |
| 11 | Google Drive | `com.google.android.apps.docs` | 178 | #273 | — |
| 12 | Signal Private Messenger | `org.thoughtcrime.securesms` | 173 | #379 | — |
| 13 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 170 | #274 | — |
| 14 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 168 | #525 | ran |
| 15 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 166 | #262 | — |
| 16 | TP-Link Tapo | `com.tplink.iot` | 165 | #620 | ran |
| 17 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 159 | #413 | — |
| 18 | Google Translate | `com.google.android.apps.translate` | 154 | #337 | — |
| 19 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 147 | #427 | — |
| 20 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 144 | #560 | — |
| 21 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 143 | #440 | ran |
| 22 | Truecaller | `com.truecaller` | 143 | #369 | — |
| 23 | WhatsApp | `com.whatsapp` | 137 | #500 | — |
| 24 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 135 | #490 | — |
| 25 | BitLife - Life Simulator | `com.candywriter.bitlife` | 133 | #512 | — |
| 26 | Google Lens | `com.google.ar.lens` | 133 | #248 | — |
| 27 | Snapseed | `com.niksoftware.snapseed` | 130 | #299 | — |
| 28 | Blinkit: Groceries & more | `com.grofers.customerapp` | 128 | #630 | — |
| 29 | Grindr - Gay Dating & Chat | `com.grindrapp.android` | 127 | #588 | — |
| 30 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 127 | #355 | — |
| 31 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 117 | #631 | — |
| 32 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 114 | #574 | — |
| 33 | AdGuard Mail & Temp Mail | `com.adguard.email` | 112 | #613 | — |
| 34 | Files by Google | `com.google.android.apps.nbu.files` | 109 | #360 | — |
| 35 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 107 | #402 | — |
| 36 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 106 | #439 | — |
| 37 | Snapchat | `com.snapchat.android` | 101 | #128 | — |
| 38 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 100 | #519 | — |
| 39 | YouTube Studio | `com.google.android.apps.youtube.creator` | 100 | #391 | — |
| 40 | Dead Cells | `com.playdigious.deadcells.mobile` | 98 | #435 | — |
| 41 | Notion: AI Workspace | `notion.id` | 98 | #290 | — |
| 42 | Character AI: Chat, Talk, Text | `ai.character.app` | 96 | #507 | — |
| 43 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 95 | #397 | — |
| 44 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 93 | #241 | — |
| 45 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 92 | #189 | ran |
| 46 | Google Assistant | `com.google.android.apps.googleassistant` | 88 | #233 | — |
| 47 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 87 | #626 | — |
| 48 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 85 | #491 | ran |
| 49 | Readest: EPUB & PDF Reader | `com.bilingify.readest` | 84 | #412 | ran |
| 50 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 84 | #479 | ran |
| 51 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 83 | #495 | ran |
| 52 | Wallpaper Engine | `io.wallpaperengine.weclient` | 82 | #185 | ran |
| 53 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 79 | #576 | — |
| 54 | Google Keep - Notes and lists | `com.google.android.keep` | 79 | #272 | — |
| 55 | Udemy - Online Courses | `com.udemy.android` | 78 | #168 | — |
| 56 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 57 | Zomato: Food Delivery & Dining | `com.application.zomato` | 76 | #628 | — |
| 58 | Wallpapers | `com.google.android.apps.wallpaper` | 75 | #416 | — |
| 59 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 75 | #597 | — |
| 60 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 73 | #577 | — |
| 61 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 62 | Brawl Stars | `com.supercell.brawlstars` | 72 | #425 | — |
| 63 | Google Docs | `com.google.android.apps.docs.editors.docs` | 72 | #252 | — |
| 64 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 70 | #587 | — |
| 65 | Ludo King® | `com.ludo.king` | 69 | #377 | — |
| 66 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 68 | #608 | — |
| 67 | Photoroom: AI Photo & Video | `com.photoroom.app` | 68 | #539 | — |
| 68 | Uber: Rides, eats, hotels | `com.ubercab` | 68 | #346 | — |
| 69 | Google Meet | `com.google.android.apps.tachyon` | 64 | #596 | — |
| 70 | addy.io | `host.stjin.anonaddy` | 62 | #323 | — |
| 71 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 62 | #314 | — |
| 72 | Getcontact | `app.source.getcontact` | 61 | #634 | — |
| 73 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 61 | #538 | — |
| 74 | Automatic Tag Editor | `com.fillobotto.mp3tagger` | 59 | #372 | — |
| 75 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 59 | #481 | — |
| 76 | Shopee MY: No Shipping Fee | `com.shopee.my` | 59 | #611 | — |
| 77 | Stumble Guys | `com.kitkagames.fallbuddies` | 59 | #367 | — |
| 78 | Google Earth | `com.google.earth` | 58 | #245 | — |
| 79 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 58 | #599 | — |
| 80 | Gallery | `com.google.android.apps.photosgo` | 57 | #235 | — |
| 81 | Kagi | `com.kagi.search` | 57 | #322 | — |
| 82 | Xiaomi Home | `com.xiaomi.smarthome` | 57 | #380 | — |
| 83 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 56 | #629 | — |
| 84 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 85 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 54 | #593 | — |
| 86 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 54 | #514 | — |
| 87 | Coursera: Grow your career | `org.coursera.android` | 53 | #176 | — |
| 88 | Mobolist: Phone Prices & Specs | `com.mobolist` | 53 | #586 | — |
| 89 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 52 | #433 | — |
| 90 | Canva | `com.canva.editor` | 51 | #471 | — |
| 91 | BALL x PIT | `com.devolverdigital.ballxpit` | 50 | #522 | — |
| 92 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 50 | #210 | — |
| 93 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 50 | #285 | — |
| 94 | Steam Link | `com.valvesoftware.steamlink` | 50 | #284 | — |
| 95 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 49 | #524 | — |
| 96 | Google Tasks | `com.google.android.apps.tasks` | 49 | #243 | — |
| 97 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 49 | #591 | — |
| 98 | KMPlayer - All Video Player | `com.kmplayer` | 48 | #615 | — |
| 99 | Oxford Dictionary & Thesaurus | `com.mobisystems.msdict.embedded.wireless.oxford.dictionaryofenglish` | 48 | #502 | — |
| 100 | Vinted: Shop & sell pre-loved | `fr.vinted` | 48 | #426 | ran |
| 101 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 47 | #506 | — |
| 102 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 47 | #635 | — |
| 103 | Anker soundcore | `com.oceanwing.soundcore` | 46 | #430 | — |
| 104 | Google Cloud | `com.google.android.apps.cloudconsole` | 46 | #232 | — |
| 105 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 106 | Amazon Kindle: Reading App | `com.amazon.kindle` | 45 | #220 | — |
| 107 | Blitzer.de PRO | `de.blitzer.plus` | 45 | #465 | — |
| 108 | Qobuz: Music & Editorial | `com.qobuz.music` | 44 | #419 | — |
| 109 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 44 | #567 | — |
| 110 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 43 | #386 | — |
| 111 | Calculator | `com.google.android.calculator` | 43 | #234 | — |
| 112 | Google’s Find Hub | `com.google.android.apps.adm` | 43 | #251 | — |
| 113 | Felicity Music Player (Trial) | `app.simple.felicity` | 42 | #627 | — |
| 114 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 42 | #513 | — |
| 115 | Evo Pop | `com.zeptolab.evopop` | 41 | #110 | — |
| 116 | Instant Mail - disposable mail | `com.temporary.email.pro` | 41 | #643 | — |
| 117 | rednote | `com.xingin.xhs` | 41 | #378 | — |
| 118 | Crunchyroll | `com.crunchyroll.crunchyroid` | 40 | #253 | — |
| 119 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 40 | #499 | — |
| 120 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 40 | #353 | — |
| 121 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 40 | #624 | — |
| 122 | 魔法使いの夜 | `com.aniplex.mahoyo` | 40 | #293 | — |
| 123 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 39 | #622 | — |
| 124 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 39 | #555 | — |
| 125 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 39 | #155 | — |
| 126 | Aurora Store (gitlab version) | `com.aurora.store` | 38 | #68 | — |
| 127 | Clock | `com.google.android.deskclock` | 38 | #362 | — |
| 128 | Google Classroom | `com.google.android.apps.classroom` | 38 | #249 | — |
| 129 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 38 | #250 | — |
| 130 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 38 | #342 | — |
| 131 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 37 | #589 | — |
| 132 | Grow Empire: Rome | `com.empire.grow.rome` | 37 | #143 | — |
| 133 | HoYoLAB | `com.mihoyo.hoyolab` | 37 | #316 | — |
| 134 | Locus Map Outdoor Navigation | `menion.android.locus` | 37 | #446 | — |
| 135 | Poweramp | `com.maxmpz.audioplayer` | 37 | #28 | — |
| 136 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 37 | #384 | — |
| 137 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 138 | The Catapult | `com.byv.TheCatapult` | 37 | #141 | — |
| 139 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 36 | #529 | — |
| 140 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 36 | #648 | — |
| 141 | Indeed Job Search | `com.indeed.android.jobsearch` | 36 | #206 | — |
| 142 | Last.fm | `fm.last.android` | 36 | #308 | — |
| 143 | METROV Launcher | `com.tuzkituan.metrov` | 36 | #473 | — |
| 144 | Brain Out®: Can you pass it? | `com.mind.quiz.brain.out` | 35 | #547 | — |
| 145 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 35 | #45 | — |
| 146 | Electrical Calculations | `it.Ettore.calcolielettrici` | 35 | #288 | — |
| 147 | Friday Night Funkin' | `me.funkin.fnf` | 35 | #559 | — |
| 148 | Readle: Learn Languages Daily | `com.langster.languages` | 35 | #480 | — |
| 149 | stats.fm for Spotify | `dev.netlob.spotistats` | 35 | #167 | — |
| 150 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 34 | #404 | — |
| 151 | Electrical Cost | `it.Ettore.spesaelettrica` | 34 | #47 | — |
| 152 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 34 | #406 | — |
| 153 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 34 | #149 | — |
| 154 | VSCO | `com.vsco.cam` | 34 | #29 | — |
| 155 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 33 | #443 | — |
| 156 | MovieBox TV | `com.community.mbox.tv` | 33 | #22 | — |
| 157 | RaiPlay | `it.rainet` | 33 | #459 | — |
| 158 | RaspController | `it.Ettore.raspcontroller` | 33 | #44 | — |
| 159 | SonarFace | `it.ettoregallina.sonarface` | 33 | #42 | — |
| 160 | zFont 3 - Emoji & Font Changer | `com.htetznaing.zfont2` | 33 | #341 | — |
| 161 | ArduController | `it.Ettore.arducontroller` | 32 | #43 | — |
| 162 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 32 | #557 | — |
| 163 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 32 | #175 | — |
| 164 | HelloTalk - Learn Languages | `com.hellotalk` | 32 | #409 | — |
| 165 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 32 | #46 | — |
| 166 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 32 | #289 | — |
| 167 | Slice & Dice | `com.com.tann.dice` | 32 | #503 | — |
| 168 | Zalo | `com.zing.zalo` | 32 | #116 | — |
| 169 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 170 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 171 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 172 | MAPS.ME: Offline maps GPS Nav | `com.mapswithme.maps.pro` | 31 | #349 | — |
| 173 | Meta AI | `com.facebook.stella` | 31 | #109 | — |
| 174 | Redact: Delete Tweets & Posts | `dev.redact.app` | 31 | #431 | — |
| 175 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 31 | #301 | — |
| 176 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 177 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 31 | #34 | — |
| 178 | ChatGPT | `com.openai.chatgpt` | 30 | #428 | — |
| 179 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 30 | #492 | — |
| 180 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 30 | #350 | — |
| 181 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 30 | #370 | — |
| 182 | Aloha Browser (Beta) | `com.alohamobile.browser` | 29 | #453 | — |
| 183 | Any.do - To do list & Calendar | `com.anydo` | 29 | #585 | — |
| 184 | Apple Music | `com.apple.android.music` | 29 | #135 | — |
| 185 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 29 | #331 | — |
| 186 | lares 4.0 | `it.kseniasecurity.lares4` | 29 | #41 | — |
| 187 | Simply Piano: Learn Piano Fast | `com.joytunes.simplypiano` | 29 | #173 | — |
| 188 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 29 | #418 | — |
| 189 | Airbrush: Face & Photo Editor | `com.magicv.airbrush` | 28 | #537 | — |
| 190 | Health Connect | `com.google.android.apps.healthdata` | 28 | #246 | — |
| 191 | LightElf | `com.canwin.lightelf` | 28 | #40 | — |
| 192 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 28 | #146 | — |
| 193 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 28 | #122 | — |
| 194 | Shopee Indonesia | `com.shopee.id` | 28 | #505 | — |
| 195 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 28 | #238 | — |
| 196 | Google Chat | `com.google.android.apps.dynamite` | 27 | #239 | — |
| 197 | Loklok：HD Movie&TV | `com.risa.umbra` | 27 | #486 | — |
| 198 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 199 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 27 | #489 | — |
| 200 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 27 | #147 | — |
| 201 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 202 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 27 | #302 | — |
| 203 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 27 | #632 | — |
| 204 | Radio Garden | `com.jonathanpuckey.radiogarden` | 27 | #160 | — |
| 205 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 27 | #644 | — |
| 206 | Vice 6 Companion | `com.vice6.companion` | 27 | #298 | — |
| 207 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 27 | #510 | — |
| 208 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 26 | #520 | — |
| 209 | Forum, a Facebook app | `com.facebook.ember` | 26 | #317 | — |
| 210 | Google Go | `com.google.android.apps.searchlite` | 26 | #236 | — |
| 211 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 26 | #221 | — |
| 212 | StoryGraph | `com.thestorygraph.thestorygraph` | 26 | #159 | — |
| 213 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 25 | #469 | — |
| 214 | Bingers: TV & Movie Tracker | `app.bingers` | 25 | #636 | — |
| 215 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 25 | #464 | — |
| 216 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 25 | #496 | — |
| 217 | Google Slides | `com.google.android.apps.docs.editors.slides` | 25 | #244 | — |
| 218 | Nintendo Switch App | `com.nintendo.znca` | 25 | #184 | — |
| 219 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 25 | #254 | — |
| 220 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 25 | #174 | ran |
| 221 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 24 | #606 | — |
| 222 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 223 | JioHotstar | `in.startv.hotstar` | 24 | #291 | — |
| 224 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 24 | #590 | — |
| 225 | OldRoll - Vintage Film Camera | `com.accordion.analogcam` | 24 | #602 | — |
| 226 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 24 | #515 | — |
| 227 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 24 | #516 | — |
| 228 | V380 Pro | `com.macrovideo.v380pro` | 24 | #488 | — |
| 229 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 24 | #229 | — |
| 230 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 23 | #401 | — |
| 231 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 23 | #501 | — |
| 232 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 233 | MovieBox | `com.community.oneroom` | 23 | #1331 | — |
| 234 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 23 | #307 | — |
| 235 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 23 | #92 | — |
| 236 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 22 | #511 | — |
| 237 | Fable: Track & Discuss Books | `co.fable.fable` | 22 | #203 | — |
| 238 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 239 | Link to Windows | `com.microsoft.appmanager` | 22 | #125 | — |
| 240 | Samsung Members | `com.samsung.android.voc` | 22 | #228 | — |
| 241 | Starbucks | `com.starbucks.mobilecard` | 22 | #616 | — |
| 242 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 21 | #383 | — |
| 243 | Mango Languages Learning | `com.mango.android` | 21 | #410 | — |
| 244 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 21 | #526 | — |
| 245 | Plato: Fun Multiplayer Games | `com.plato.android` | 21 | #530 | — |
| 246 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 21 | #225 | — |
| 247 | Shopee: Mua Sắm Online | `com.shopee.vn` | 21 | #303 | — |
| 248 | Zero Cleaner: clear cache | `com.redsoft.zerocleaner` | 21 | #452 | — |
| 249 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 20 | #485 | — |
| 250 | eFHUB™ 27 | `com.nova.peshub22` | 20 | #543 | — |
| 251 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 20 | #470 | — |
| 252 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 20 | #414 | — |
| 253 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 20 | #260 | — |
| 254 | Google Family Link | `com.google.android.apps.kids.familylink` | 20 | #247 | — |
| 255 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 20 | #309 | — |
| 256 | Microsoft Authenticator | `com.azure.authenticator` | 20 | #133 | — |
| 257 | Microsoft Translator | `com.microsoft.translator` | 20 | #188 | — |
| 258 | mymind | `com.mymind.access` | 20 | #304 | — |
| 259 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 20 | #345 | — |
| 260 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 261 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 262 | Widget Pro | `com.ayman.widget` | 20 | #598 | — |
| 263 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 19 | #434 | — |
| 264 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 19 | #237 | — |
| 265 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 19 | #509 | — |
| 266 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 267 | UNiDAYS: Student Coupons | `com.myunidays` | 19 | #637 | — |
| 268 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 19 | #451 | — |
| 269 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 270 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 18 | #330 | — |
| 271 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 18 | #546 | — |
| 272 | Forest: Stay Focused | `cc.forestapp` | 18 | #295 | — |
| 273 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 18 | #224 | — |
| 274 | italki: learn any language | `com.italki.app` | 18 | #270 | — |
| 275 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 276 | Netto plus | `com.valuephone.vpnetto` | 18 | #373 | — |
| 277 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 278 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 279 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 18 | #398 | — |
| 280 | Preply: Language lessons | `com.preply` | 18 | #212 | — |
| 281 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 18 | #32 | — |
| 282 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 18 | #14 | — |
| 283 | Carrion | `com.devolverdigital.carrion` | 17 | #497 | — |
| 284 | Chord ai - learn any song | `com.chordai` | 17 | #456 | — |
| 285 | Cookie Clicker | `org.dashnet.cookieclicker` | 17 | #572 | — |
| 286 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 17 | #450 | — |
| 287 | HiNative - Language Learning | `com.lang8.hinative` | 17 | #204 | — |
| 288 | Homescapes | `com.playrix.homescapes` | 17 | #343 | — |
| 289 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 290 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 17 | #447 | — |
| 291 | Moises: The Musician's AI App | `ai.moises` | 17 | #139 | — |
| 292 | Remote Gamepad | `com.remotegamepad` | 17 | #594 | — |
| 293 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 17 | #57 | — |
| 294 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 295 | Falou - Fast language learning | `com.moymer.falou` | 16 | #80 | — |
| 296 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 16 | #332 | — |
| 297 | SHEIN-Shopping Online | `com.zzkko` | 16 | #392 | — |
| 298 | Stimuler AI: English Fluency | `com.stimuler` | 16 | #478 | — |
| 299 | Whering:Digital Closet Stylist | `com.whering.app` | 16 | #483 | — |
| 300 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 16 | #99 | — |
| 301 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 302 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 303 | Google Messages | `com.google.android.apps.messaging` | 15 | #108 | — |
| 304 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 15 | #381 | — |
| 305 | Kik — Messaging & Chat App | `kik.android` | 15 | #457 | — |
| 306 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 15 | #258 | — |
| 307 | Shopee: Black Friday 2026 | `com.shopee.br` | 15 | #468 | — |
| 308 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 15 | #328 | — |
| 309 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 310 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 15 | #518 | — |
| 311 | Too Good To Go: End Food Waste | `com.app.tgtg` | 15 | #158 | — |
| 312 | AlfredCamera Home Security app | `com.ivuu` | 14 | #441 | — |
| 313 | Atoms - from Atomic Habits | `app.getatoms.android` | 14 | #198 | — |
| 314 | DuoCards - Vocabulary Builder | `com.duocards.app` | 14 | #407 | — |
| 315 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 316 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 317 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 318 | Hik-Connect - for End User | `com.connect.enduser` | 14 | #36 | — |
| 319 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 14 | #461 | — |
| 320 | Meta Horizon | `com.oculus.twilight` | 14 | #335 | — |
| 321 | Music Speed Changer | `com.smp.musicspeed` | 14 | #542 | — |
| 322 | Samsung Theme Park | `com.samsung.android.themedesigner` | 14 | #54 | — |
| 323 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 324 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 14 | #311 | — |
| 325 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 14 | #318 | — |
| 326 | WEBTOON | `com.naver.linewebtoon` | 14 | #324 | — |
| 327 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 328 | Calculator | `com.miui.calculator` | 13 | #438 | — |
| 329 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 330 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 13 | #312 | — |
| 331 | German Dictionary for Learners | `de.verbformen.app` | 13 | #463 | — |
| 332 | Grok | `ai.x.grok` | 13 | #338 | — |
| 333 | Home Connect | `com.bshg.homeconnect.android.release` | 13 | #37 | — |
| 334 | JioGames: Play Cloud Games | `com.jio.jiogames` | 13 | #161 | — |
| 335 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 13 | #614 | — |
| 336 | My Stocks Portfolio | `co.peeksoft.stocks` | 13 | #647 | — |
| 337 | Oura | `com.ouraring.oura` | 13 | #163 | — |
| 338 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 13 | #432 | — |
| 339 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 340 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 13 | #259 | — |
| 341 | Samsung Sound | `com.sec.android.av.samsungsound` | 13 | #223 | — |
| 342 | SoundCloud | `com.soundcloud.android` | 13 | #111 | — |
| 343 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 13 | #583 | — |
| 344 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 345 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 346 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 12 | #403 | — |
| 347 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 12 | #69 | — |
| 348 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 12 | #399 | — |
| 349 | Anonymous Chat / AnonChat | `io.anonchat` | 12 | #336 | — |
| 350 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 351 | Bubble Screen Translate | `com.niven.translator` | 12 | #393 | — |
| 352 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 353 | Compress Image Size KB MB | `com.iloveimg` | 12 | #321 | — |
| 354 | Digital Wellbeing | `com.samsung.android.wellbeing` | 12 | #65 | — |
| 355 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 12 | #33 | — |
| 356 | EWA: Learn Languages | `com.ewa.ewaapp` | 12 | #444 | — |
| 357 | Financial Times: Business News | `com.ft.news` | 12 | #556 | — |
| 358 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 359 | Minecraft | `com.mojang.minecraftpe` | 12 | #102 | — |
| 360 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 361 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 362 | Samsung Cloud | `com.samsung.android.scloud` | 12 | #64 | — |
| 363 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 12 | #48 | — |
| 364 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 12 | #66 | — |
| 365 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 366 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 367 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 368 | YouTube for Android TV | `com.google.android.youtube.tv` | 12 | #130 | — |
| 369 | AMap Global | `com.autonavi.minimap` | 11 | #310 | — |
| 370 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 371 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 372 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 11 | #605 | — |
| 373 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 374 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 375 | HeeSay: LGBTQ+ Community | `com.blued.international` | 11 | #562 | — |
| 376 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 377 | Learn Languages with Music | `com.elasthink.lyricstraining` | 11 | #199 | — |
| 378 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 11 | #540 | — |
| 379 | Nice Catch | `com.samsung.android.app.goodcatch` | 11 | #56 | — |
| 380 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 381 | Pitch Trainer - Ear Training | `com.eartraining.pitchtrainer` | 11 | #462 | — |
| 382 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 11 | #230 | — |
| 383 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 384 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 385 | Samsung Music | `com.sec.android.app.music` | 11 | #242 | — |
| 386 | Samsung NotiStar | `com.samsung.systemui.notilus` | 11 | #52 | — |
| 387 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 388 | Speak English with Loora AI | `com.loora.app` | 11 | #347 | — |
| 389 | Speak: Language Learning | `com.selabs.speak` | 11 | #78 | — |
| 390 | Sprechübung | `ai.englishcoach.intensiv` | 11 | #523 | — |
| 391 | Vigloo - Premier Short Dramas | `com.vigloo` | 11 | #652 | — |
| 392 | VNeID | `com.vnid` | 11 | #294 | — |
| 393 | Air Explorer | `com.mobile.airexplorer` | 10 | #992 | ran |
| 394 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 10 | #532 | — |
| 395 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 10 | #84 | — |
| 396 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 10 | #53 | — |
| 397 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 10 | #571 | — |
| 398 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 399 | Display Assistant | `com.samsung.android.displayassistant` | 10 | #51 | — |
| 400 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 401 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 402 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 403 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 404 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 10 | #633 | — |
| 405 | Glovo: Food & Grocery Delivery | `com.glovo` | 10 | #340 | — |
| 406 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 407 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 408 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 10 | #400 | — |
| 409 | Metronome Beats | `com.andymstone.metronome` | 10 | #448 | — |
| 410 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 411 | PS Remote Play | `com.playstation.remoteplay` | 10 | #182 | — |
| 412 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 10 | #180 | — |
| 413 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 10 | #333 | — |
| 414 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 10 | #554 | — |
| 415 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 416 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 10 | #55 | — |
| 417 | Samsung News | `com.samsung.android.app.spage` | 10 | #39 | — |
| 418 | Samsung Routines + | `com.samsung.android.app.routineplus` | 10 | #50 | — |
| 419 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 10 | #474 | — |
| 420 | Tinder | `com.tinder` | 10 | #1330 | — |
| 421 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 422 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 10 | #553 | — |
| 423 | Waze | `com.waze` | 10 | #114 | — |
| 424 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 425 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 426 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 9 | #358 | — |
| 427 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 9 | #390 | — |
| 428 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 429 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 430 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 9 | #385 | — |
| 431 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 432 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 433 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 434 | Depop - Buy & Sell Clothes | `com.depop` | 9 | #565 | — |
| 435 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 9 | #623 | — |
| 436 | F-Droid | `org.fdroid.fdroid` | 9 | #35 | — |
| 437 | Govee Home | `com.govee.home` | 9 | #277 | — |
| 438 | Gumtree – Buy & Sell | `com.gumtree.android` | 9 | #216 | — |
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
| 450 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 9 | #179 | — |
| 451 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 452 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 453 | Root: Community Chat & Voice | `com.rootapp.mobile` | 9 | #422 | — |
| 454 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 455 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 456 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 457 | Suno | `com.suno.android` | 9 | #123 | — |
| 458 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 9 | #580 | — |
| 459 | Tapas – Comics and Novels | `com.tapastic` | 9 | #83 | — |
| 460 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 461 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 9 | #498 | — |
| 462 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 9 | #667 | ran |
| 463 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 9 | #429 | — |
| 464 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 465 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 466 | Al Quran Indonesia | `com.andi.alquran.id` | 8 | #477 | — |
| 467 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 468 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 8 | #371 | — |
| 469 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 470 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 471 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 8 | #442 | — |
| 472 | Dunk Shot | `com.ketchapp.dunkshot` | 8 | #625 | — |
| 473 | Ethaf إتحاف | `com.ASC.Ethaaf` | 8 | #202 | — |
| 474 | Expressive Island | `app.expressiveisland` | 8 | #1322 | — |
| 475 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 476 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 8 | #255 | — |
| 477 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 478 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 479 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 480 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 8 | #91 | — |
| 481 | Mapy.com | `cz.seznam.mapy` | 8 | #287 | — |
| 482 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 8 | #334 | — |
| 483 | MyJio: For Everything Jio | `com.jio.myjio` | 8 | #325 | — |
| 484 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 8 | #344 | — |
| 485 | Nest | `com.nest.android` | 8 | #279 | — |
| 486 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 487 | Pentastic | `com.samsung.android.pentastic` | 8 | #67 | — |
| 488 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 489 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 8 | #73 | — |
| 490 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 8 | #63 | — |
| 491 | Randonautica | `com.randonautica.app` | 8 | #296 | — |
| 492 | Samsung Tips | `com.samsung.android.app.tips` | 8 | #59 | — |
| 493 | Shuffles by Pinterest | `com.pinterest.shuffles` | 8 | #420 | — |
| 494 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 495 | TeraBox | `com.dubox.drive` | 8 | #98 | — |
| 496 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 8 | #87 | — |
| 497 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 498 | Veicolo | `it.talimac.veicolo` | 8 | #1314 | ran |
| 499 | Voidpet Garden: Mental Health | `com.voidpet` | 8 | #90 | — |
| 500 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 8 | #376 | — |
| 501 | Yoga \| Down Dog | `com.downdogapp` | 8 | #618 | — |
| 502 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 503 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 7 | #278 | — |
| 504 | BandLab | `com.bandlab.bandlab` | 7 | #76 | — |
| 505 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 506 | Bluetooth Keyboard & Mouse | `io.appground.blek` | 7 | #134 | — |
| 507 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 508 | Bumble | `com.bumble.app` | 7 | #25 | — |
| 509 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 510 | Deezer | `deezer.android.app` | 7 | #8 | — |
| 511 | Disney+ | `com.disney.disneyplus` | 7 | #120 | — |
| 512 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 513 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 514 | Find Me Gluten Free | `com.fmgf.free` | 7 | #454 | — |
| 515 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 7 | #528 | — |
| 516 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 517 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 7 | #263 | — |
| 518 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | — |
| 519 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 7 | #642 | — |
| 520 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 521 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 522 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 523 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 7 | #194 | — |
| 524 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 525 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 526 | Masterstrap | `com.masterstrap.app` | 7 | #666 | — |
| 527 | Mealbird: Macro Meal Planner | `app.mealbird` | 7 | #395 | — |
| 528 | NetMirror | `app.netmirror.netmirrornew` | 7 | #359 | — |
| 529 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 530 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 531 | PlayStation Family | `com.playstation.ohana.android` | 7 | #181 | — |
| 532 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 533 | PrinterShare | `com.dynamixsoftware.printershare` | 7 | #136 | — |
| 534 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 7 | #219 | — |
| 535 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 536 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 537 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 538 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 539 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 540 | Telegram | `org.telegram.messenger` | 7 | #113 | — |
| 541 | TIDAL | `com.aspiro.tidal` | 7 | #9 | — |
| 542 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 7 | #103 | — |
| 543 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 7 | #10 | — |
| 544 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 545 | YouTube TV | `com.google.android.apps.youtube.unplugged` | 7 | #129 | — |
| 546 | ZEE5 (Android TV) | `com.graymatrix.did` | 7 | #95 | — |
| 547 | AccuRadio | `com.slipstream.accuradio` | 6 | #86 | — |
| 548 | Alta Daily: Digital AI Closet | `com.alta` | 6 | #218 | — |
| 549 | DramaBox | `com.storymatrix.drama` | 6 | #21 | — |
| 550 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 551 | Facebook Lite | `com.facebook.lite` | 6 | #4 | — |
| 552 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 6 | #1083 | ran |
| 553 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 554 | Google Chrome | `com.android.chrome` | 6 | #256 | — |
| 555 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 556 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 557 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 558 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 559 | McDonald's | `com.mcdonalds.mobileapp` | 6 | #209 | — |
| 560 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
| 561 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 562 | Prime Video | `com.amazon.avod.thirdpartyclient` | 6 | #101 | — |
| 563 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 564 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 565 | Save, earn, thrive with TOTUM | `com.totum.student` | 6 | #38 | — |
| 566 | Skool | `com.skool.skoolcommunities` | 6 | #88 | — |
| 567 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 568 | Speech Recognition & Synthesis | `com.google.android.tts` | 6 | #121 | — |
| 569 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 570 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 571 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 572 | UNO | `com.matteljv.uno` | 6 | #995 | ran |
| 573 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 574 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 6 | #79 | — |
| 575 | Whicons - White Icon Pack | `com.whicons.iconpack` | 6 | #196 | — |
| 576 | Yandex Music | `ru.yandex.music` | 6 | #16 | — |
| 577 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 578 | atvTools | `dev.vodik7.atvtools` | 5 | #1149 | ran |
| 579 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | — |
| 580 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 581 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 582 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 583 | DramaWave | `com.dramawave.app` | 5 | #115 | — |
| 584 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 585 | Emochi: Chat With Character | `com.flow.mobile` | 5 | #1317 | — |
| 586 | Firefox | `org.mozilla.firefox` | 5 | #1324 | — |
| 587 | Gmail | `com.google.android.gm` | 5 | #5 | — |
| 588 | GoodShort - Short Dramas Hub | `com.newreading.goodreels` | 5 | #1326 | — |
| 589 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 590 | Influenster | `com.influenster` | 5 | #267 | — |
| 591 | INSMART Health | `com.lefu.insmart` | 5 | #170 | — |
| 592 | iPusnas | `mam.reader.ipusnas` | 5 | #595 | — |
| 593 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 594 | JBL Headphones | `jbl.stc.com` | 5 | #240 | — |
| 595 | MusWall: Music Album Wallpaper | `com.automan.albumwallpaper` | 5 | #1328 | — |
| 596 | MX Player Pro | `com.mxtech.videoplayer.pro` | 5 | #19 | — |
| 597 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 5 | #494 | — |
| 598 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 599 | Ninja Arashi 3 | `com.bpg.ninjaarashi3` | 5 | #18 | — |
| 600 | Opera Browser | `com.opera.browser` | 5 | #1266 | ran |
| 601 | Pattern Health | `health.pattern.android` | 5 | #150 | — |
| 602 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 5 | #437 | — |
| 603 | Pinterest | `com.pinterest` | 5 | #758 | — |
| 604 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 605 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 606 | Score! Hero | `com.firsttouchgames.story` | 5 | #665 | — |
| 607 | Shadow Fight 2 | `com.nekki.shadowfight` | 5 | #1329 | — |
| 608 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 609 | SonyLIV (Android TV) | `com.sonyliv` | 5 | #118 | — |
| 610 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 5 | #201 | — |
| 611 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 612 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 613 | TradingView | `com.tradingview.tradingviewapp` | 5 | #854 | — |
| 614 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 5 | #423 | — |
| 615 | VK Video | `com.vk.vkvideo` | 5 | #3 | — |
| 616 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 5 | #6 | — |
| 617 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 618 | Wink | `com.meitu.wink` | 5 | #31 | — |
| 619 | Zedge Wallpapers & Ringtones | `net.zedge.android` | 5 | #663 | — |
| 620 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 621 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 622 | 1DM+ | `idm.internet.download.manager.plus` | 4 | #7 | — |
| 623 | APKMirror Installer | `com.apkmirror.helper.prod` | 4 | #140 | — |
| 624 | Apple TV | `com.apple.atve.androidtv.appletv` | 4 | #1267 | — |
| 625 | Coddy | `tech.coddy.coddyapp` | 4 | #104 | — |
| 626 | Google | `com.google.android.googlequicksearchbox` | 4 | #364 | — |
| 627 | Kick | `com.kick.mobile` | 4 | #1323 | — |
| 628 | Life360 | `com.life360.android.safetymapd` | 4 | #106 | — |
| 629 | LINE | `jp.naver.line.android` | 4 | #20 | — |
| 630 | MEGA | `mega.privacy.android.app` | 4 | #26 | — |
| 631 | Netflix (Android TV) | `com.netflix.ninja` | 4 | #96 | — |
| 632 | Samsung Keyboard | `com.samsung.android.honeyboard` | 4 | #1221 | — |
| 633 | Screen Translate | `com.spaceship.screen.textcopy` | 4 | #297 | — |
| 634 | ScreenZen | `com.screenzen` | 4 | #127 | — |
| 635 | Spotify (TV) | `com.spotify.tv.android` | 4 | #112 | — |
| 636 | Stick War: Legacy | `com.maxgames.stickwarlegacy` | 4 | #1313 | ran |
| 637 | Stremio Android TV | `com.stremio.one` | 4 | #105 | — |
| 638 | Video Player All Format | `video.player.videoplayer` | 4 | #1174 | — |
| 639 | Yanosik | `pl.neptis.yanosik.mobi.android` | 4 | #1320 | — |
| 640 | All Video Downloader & Ace Player | `videoplayer.videodownloader.downloader` | 3 | #1315 | ran |
| 641 | Android Auto | `com.google.android.projection.gearhead` | 3 | #15 | — |
| 642 | Anghami | `com.anghami` | 3 | #131 | — |
| 643 | Angry Birds 2 | `com.rovio.baba` | 3 | #991 | — |
| 644 | CamScanner | `com.intsig.camscanner` | 3 | #100 | — |
| 645 | Cronometer | `com.cronometer.android.gold` | 3 | #30 | — |
| 646 | Flipkart | `com.flipkart.android` | 3 | #363 | — |
| 647 | Hinge | `co.hinge.app` | 3 | #1319 | — |
| 648 | LinkedIn | `com.linkedin.android` | 3 | #1325 | — |
| 649 | My Talking Tom 2 | `com.outfit7.mytalkingtom2` | 3 | #1002 | ran |
| 650 | Niagara Launcher | `bitpit.launcher` | 3 | #901 | — |
| 651 | Pdb | `pdb.app` | 3 | #11 | — |
| 652 | Plague Inc. | `com.miniclip.plagueinc` | 3 | #807 | — |
| 653 | Proton Pass | `proton.android.pass` | 3 | #1318 | — |
| 654 | ReadEra | `org.readera` | 3 | #119 | — |
| 655 | Samsung Notes | `com.samsung.android.app.notes` | 3 | #107 | — |
| 656 | Sensu | `com.piyush.pie` | 3 | #759 | — |
| 657 | VKontakte | `com.vkontakte.android` | 3 | #1327 | — |
| 658 | YouTube VR | `com.google.android.apps.youtube.vr.oculus` | 3 | #27 | — |
<!-- AI_PATCH_RANKING_END -->