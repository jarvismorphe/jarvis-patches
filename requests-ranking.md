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
| 1 | Spotify | `com.spotify.music` | 686 | #566 | — |
| 2 | AdGuard VPN — private proxy | `com.adguard.vpn` | 434 | #646 | — |
| 3 | Balatro | `com.playstack.balatro.android` | 254 | #570 | ran |
| 4 | FL Studio Mobile | `com.imageline.FLM` | 247 | #568 | — |
| 5 | DeepL Translate | `com.deepl.mobiletranslator` | 242 | #387 | — |
| 6 | Geometry Dash | `com.robtopx.geometryjump` | 225 | #551 | ran |
| 7 | Steam | `com.valvesoftware.android.steam.community` | 200 | #283 | — |
| 8 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 187 | #487 | — |
| 9 | Google Drive | `com.google.android.apps.docs` | 183 | #273 | — |
| 10 | Signal Private Messenger | `org.thoughtcrime.securesms` | 182 | #379 | — |
| 11 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 178 | #274 | — |
| 12 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 175 | #525 | ran |
| 13 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 175 | #262 | — |
| 14 | TP-Link Tapo | `com.tplink.iot` | 170 | #620 | ran |
| 15 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 163 | #413 | — |
| 16 | Google Translate | `com.google.android.apps.translate` | 161 | #337 | — |
| 17 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 150 | #427 | — |
| 18 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 149 | #560 | — |
| 19 | WhatsApp | `com.whatsapp` | 148 | #500 | — |
| 20 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 147 | #440 | ran |
| 21 | Truecaller | `com.truecaller` | 145 | #369 | — |
| 22 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 142 | #490 | — |
| 23 | Google Lens | `com.google.ar.lens` | 138 | #248 | — |
| 24 | Snapseed | `com.niksoftware.snapseed` | 136 | #299 | — |
| 25 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 132 | #355 | — |
| 26 | Blinkit: Groceries & more | `com.grofers.customerapp` | 128 | #630 | — |
| 27 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 120 | #574 | — |
| 28 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 117 | #631 | — |
| 29 | AdGuard Mail & Temp Mail | `com.adguard.email` | 116 | #613 | — |
| 30 | Files by Google | `com.google.android.apps.nbu.files` | 115 | #360 | — |
| 31 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 110 | #439 | — |
| 32 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 108 | #402 | — |
| 33 | Snapchat | `com.snapchat.android` | 106 | #128 | — |
| 34 | Dead Cells | `com.playdigious.deadcells.mobile` | 101 | #435 | — |
| 35 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 101 | #519 | — |
| 36 | Notion: AI Workspace | `notion.id` | 101 | #290 | — |
| 37 | YouTube Studio | `com.google.android.apps.youtube.creator` | 101 | #391 | — |
| 38 | Character AI: Chat, Talk, Text | `ai.character.app` | 99 | #507 | — |
| 39 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 98 | #397 | — |
| 40 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 95 | #189 | ran |
| 41 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 94 | #241 | — |
| 42 | Readest: EPUB & PDF Reader | `com.bilingify.readest` | 92 | #412 | ran |
| 43 | Google Assistant | `com.google.android.apps.googleassistant` | 91 | #233 | — |
| 44 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 89 | #626 | — |
| 45 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 89 | #479 | ran |
| 46 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 88 | #491 | ran |
| 47 | Wallpaper Engine | `io.wallpaperengine.weclient` | 86 | #185 | ran |
| 48 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 85 | #495 | ran |
| 49 | Google Keep - Notes and lists | `com.google.android.keep` | 83 | #272 | — |
| 50 | Udemy - Online Courses | `com.udemy.android` | 82 | #168 | — |
| 51 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 81 | #576 | — |
| 52 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 78 | #587 | — |
| 53 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 54 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 77 | #597 | — |
| 55 | Wallpapers | `com.google.android.apps.wallpaper` | 76 | #416 | — |
| 56 | Zomato: Food Delivery & Dining | `com.application.zomato` | 76 | #628 | — |
| 57 | Brawl Stars | `com.supercell.brawlstars` | 74 | #425 | — |
| 58 | Google Docs | `com.google.android.apps.docs.editors.docs` | 74 | #252 | — |
| 59 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 74 | #577 | — |
| 60 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 61 | Ludo King® | `com.ludo.king` | 71 | #377 | — |
| 62 | Photoroom: AI Photo & Video | `com.photoroom.app` | 71 | #539 | — |
| 63 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 70 | #608 | — |
| 64 | Uber: Rides, eats, hotels | `com.ubercab` | 70 | #346 | — |
| 65 | addy.io | `host.stjin.anonaddy` | 66 | #323 | — |
| 66 | Google Meet | `com.google.android.apps.tachyon` | 66 | #596 | — |
| 67 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 65 | #481 | — |
| 68 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 65 | #314 | — |
| 69 | Getcontact | `app.source.getcontact` | 64 | #634 | — |
| 70 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 64 | #538 | — |
| 71 | Automatic Tag Editor | `com.fillobotto.mp3tagger` | 63 | #372 | — |
| 72 | Kagi | `com.kagi.search` | 62 | #322 | — |
| 73 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 61 | #599 | — |
| 74 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 60 | #593 | — |
| 75 | Stumble Guys | `com.kitkagames.fallbuddies` | 60 | #367 | — |
| 76 | Google Earth | `com.google.earth` | 59 | #245 | — |
| 77 | Shopee MY: No Shipping Fee | `com.shopee.my` | 59 | #611 | — |
| 78 | Gallery | `com.google.android.apps.photosgo` | 58 | #235 | — |
| 79 | Xiaomi Home | `com.xiaomi.smarthome` | 58 | #380 | — |
| 80 | BALL x PIT | `com.devolverdigital.ballxpit` | 56 | #522 | — |
| 81 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 56 | #629 | — |
| 82 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 83 | Coursera: Grow your career | `org.coursera.android` | 54 | #176 | — |
| 84 | Mobolist: Phone Prices & Specs | `com.mobolist` | 54 | #586 | — |
| 85 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 54 | #514 | — |
| 86 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 53 | #433 | — |
| 87 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 53 | #285 | — |
| 88 | Steam Link | `com.valvesoftware.steamlink` | 53 | #284 | — |
| 89 | Canva | `com.canva.editor` | 52 | #471 | — |
| 90 | Google Tasks | `com.google.android.apps.tasks` | 52 | #243 | — |
| 91 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 50 | #524 | — |
| 92 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 50 | #210 | — |
| 93 | KMPlayer - All Video Player | `com.kmplayer` | 50 | #615 | — |
| 94 | Oxford Dictionary & Thesaurus | `com.mobisystems.msdict.embedded.wireless.oxford.dictionaryofenglish` | 50 | #502 | — |
| 95 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 50 | #591 | — |
| 96 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 49 | #506 | — |
| 97 | Vinted: Shop & sell pre-loved | `fr.vinted` | 49 | #426 | ran |
| 98 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 48 | #513 | — |
| 99 | Anker soundcore | `com.oceanwing.soundcore` | 47 | #430 | — |
| 100 | Blitzer.de PRO | `de.blitzer.plus` | 47 | #465 | — |
| 101 | Google Cloud | `com.google.android.apps.cloudconsole` | 47 | #232 | — |
| 102 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 47 | #499 | — |
| 103 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 47 | #635 | — |
| 104 | Amazon Kindle: Reading App | `com.amazon.kindle` | 46 | #220 | — |
| 105 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 106 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 45 | #567 | — |
| 107 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 44 | #386 | — |
| 108 | Crunchyroll | `com.crunchyroll.crunchyroid` | 44 | #253 | — |
| 109 | Felicity Music Player (Trial) | `app.simple.felicity` | 44 | #627 | — |
| 110 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 44 | #342 | — |
| 111 | Qobuz: Music & Editorial | `com.qobuz.music` | 44 | #419 | — |
| 112 | Calculator | `com.google.android.calculator` | 43 | #234 | — |
| 113 | Google’s Find Hub | `com.google.android.apps.adm` | 43 | #251 | — |
| 114 | Instant Mail - disposable mail | `com.temporary.email.pro` | 43 | #643 | — |
| 115 | Aurora Store (gitlab version) | `com.aurora.store` | 42 | #68 | — |
| 116 | rednote | `com.xingin.xhs` | 42 | #378 | — |
| 117 | Evo Pop | `com.zeptolab.evopop` | 41 | #110 | — |
| 118 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 41 | #622 | — |
| 119 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 41 | #555 | — |
| 120 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 41 | #624 | — |
| 121 | Readle: Learn Languages Daily | `com.langster.languages` | 41 | #480 | — |
| 122 | 魔法使いの夜 | `com.aniplex.mahoyo` | 41 | #293 | — |
| 123 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 40 | #353 | — |
| 124 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 40 | #155 | — |
| 125 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 39 | #589 | — |
| 126 | Clock | `com.google.android.deskclock` | 39 | #362 | — |
| 127 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 39 | #250 | — |
| 128 | Locus Map Outdoor Navigation | `menion.android.locus` | 39 | #446 | — |
| 129 | Poweramp | `com.maxmpz.audioplayer` | 39 | #28 | — |
| 130 | Google Classroom | `com.google.android.apps.classroom` | 38 | #249 | — |
| 131 | Last.fm | `fm.last.android` | 38 | #308 | — |
| 132 | METROV Launcher | `com.tuzkituan.metrov` | 38 | #473 | — |
| 133 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 38 | #149 | — |
| 134 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 38 | #384 | — |
| 135 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 37 | #529 | — |
| 136 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 37 | #45 | — |
| 137 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 37 | #648 | — |
| 138 | Grow Empire: Rome | `com.empire.grow.rome` | 37 | #143 | — |
| 139 | HoYoLAB | `com.mihoyo.hoyolab` | 37 | #316 | — |
| 140 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 141 | The Catapult | `com.byv.TheCatapult` | 37 | #141 | — |
| 142 | Indeed Job Search | `com.indeed.android.jobsearch` | 36 | #206 | — |
| 143 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 36 | #406 | — |
| 144 | stats.fm for Spotify | `dev.netlob.spotistats` | 36 | #167 | — |
| 145 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 35 | #443 | — |
| 146 | Brain Out®: Can you pass it? | `com.mind.quiz.brain.out` | 35 | #547 | — |
| 147 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 35 | #404 | — |
| 148 | Electrical Calculations | `it.Ettore.calcolielettrici` | 35 | #288 | — |
| 149 | Friday Night Funkin' | `me.funkin.fnf` | 35 | #559 | — |
| 150 | RaiPlay | `it.rainet` | 35 | #459 | — |
| 151 | StoryGraph | `com.thestorygraph.thestorygraph` | 35 | #159 | — |
| 152 | VSCO | `com.vsco.cam` | 35 | #29 | — |
| 153 | Electrical Cost | `it.Ettore.spesaelettrica` | 34 | #47 | — |
| 154 | HelloTalk - Learn Languages | `com.hellotalk` | 34 | #409 | — |
| 155 | MovieBox TV | `com.community.mbox.tv` | 34 | #22 | — |
| 156 | RaspController | `it.Ettore.raspcontroller` | 33 | #44 | — |
| 157 | Slice & Dice | `com.com.tann.dice` | 33 | #503 | — |
| 158 | SonarFace | `it.ettoregallina.sonarface` | 33 | #42 | — |
| 159 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 33 | #510 | — |
| 160 | Zalo | `com.zing.zalo` | 33 | #116 | — |
| 161 | zFont 3 - Emoji & Font Changer | `com.htetznaing.zfont2` | 33 | #341 | — |
| 162 | Airbrush: Face & Photo Editor | `com.magicv.airbrush` | 32 | #537 | — |
| 163 | ArduController | `it.Ettore.arducontroller` | 32 | #43 | — |
| 164 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 32 | #492 | — |
| 165 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 32 | #557 | — |
| 166 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 32 | #175 | — |
| 167 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 32 | #46 | — |
| 168 | Meta AI | `com.facebook.stella` | 32 | #109 | — |
| 169 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 32 | #289 | — |
| 170 | Redact: Delete Tweets & Posts | `dev.redact.app` | 32 | #431 | — |
| 171 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 32 | #301 | — |
| 172 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 173 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 32 | #34 | — |
| 174 | Aloha Browser (Beta) | `com.alohamobile.browser` | 31 | #453 | — |
| 175 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 176 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 31 | #331 | — |
| 177 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 178 | ChatGPT | `com.openai.chatgpt` | 31 | #428 | — |
| 179 | MAPS.ME: Offline maps GPS Nav | `com.mapswithme.maps.pro` | 31 | #349 | — |
| 180 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 181 | Any.do - To do list & Calendar | `com.anydo` | 30 | #585 | — |
| 182 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 30 | #350 | — |
| 183 | Radio Garden | `com.jonathanpuckey.radiogarden` | 30 | #160 | — |
| 184 | Simply Piano: Learn Piano Fast | `com.joytunes.simplypiano` | 30 | #173 | — |
| 185 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 30 | #418 | — |
| 186 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 30 | #370 | — |
| 187 | lares 4.0 | `it.kseniasecurity.lares4` | 29 | #41 | — |
| 188 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 29 | #146 | — |
| 189 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 29 | #147 | — |
| 190 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 29 | #122 | — |
| 191 | Vice 6 Companion | `com.vice6.companion` | 29 | #298 | — |
| 192 | LightElf | `com.canwin.lightelf` | 28 | #40 | — |
| 193 | Shopee Indonesia | `com.shopee.id` | 28 | #505 | — |
| 194 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 28 | #516 | — |
| 195 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 27 | #520 | — |
| 196 | Fable: Track & Discuss Books | `co.fable.fable` | 27 | #203 | — |
| 197 | Forum, a Facebook app | `com.facebook.ember` | 27 | #317 | — |
| 198 | Health Connect | `com.google.android.apps.healthdata` | 27 | #246 | — |
| 199 | Loklok：HD Movie&TV | `com.risa.umbra` | 27 | #486 | — |
| 200 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 201 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 27 | #489 | — |
| 202 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 203 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 27 | #302 | — |
| 204 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 27 | #632 | — |
| 205 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 27 | #221 | — |
| 206 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 27 | #644 | — |
| 207 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 27 | #238 | — |
| 208 | Bingers: TV & Movie Tracker | `app.bingers` | 26 | #636 | — |
| 209 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 26 | #496 | — |
| 210 | Google Chat | `com.google.android.apps.dynamite` | 26 | #239 | — |
| 211 | Google Go | `com.google.android.apps.searchlite` | 26 | #236 | — |
| 212 | JioHotstar | `in.startv.hotstar` | 26 | #291 | — |
| 213 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 25 | #469 | — |
| 214 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 25 | #464 | — |
| 215 | Google Slides | `com.google.android.apps.docs.editors.slides` | 25 | #244 | — |
| 216 | Nintendo Switch App | `com.nintendo.znca` | 25 | #184 | — |
| 217 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 25 | #254 | — |
| 218 | OldRoll - Vintage Film Camera | `com.accordion.analogcam` | 25 | #602 | — |
| 219 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 25 | #92 | — |
| 220 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 25 | #174 | ran |
| 221 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 24 | #606 | — |
| 222 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 223 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 24 | #501 | — |
| 224 | MovieBox | `com.community.oneroom` | 24 | #1331 | — |
| 225 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 24 | #590 | — |
| 226 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 24 | #515 | — |
| 227 | V380 Pro | `com.macrovideo.v380pro` | 24 | #488 | — |
| 228 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 24 | #229 | — |
| 229 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 23 | #401 | — |
| 230 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 231 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 23 | #509 | — |
| 232 | Mango Languages Learning | `com.mango.android` | 23 | #410 | — |
| 233 | Microsoft Authenticator | `com.azure.authenticator` | 23 | #133 | — |
| 234 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 23 | #307 | — |
| 235 | Starbucks | `com.starbucks.mobilecard` | 23 | #616 | — |
| 236 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 22 | #511 | — |
| 237 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 22 | #470 | — |
| 238 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 22 | #414 | — |
| 239 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 240 | Link to Windows | `com.microsoft.appmanager` | 22 | #125 | — |
| 241 | Microsoft Translator | `com.microsoft.translator` | 22 | #188 | — |
| 242 | Plato: Fun Multiplayer Games | `com.plato.android` | 22 | #530 | — |
| 243 | Samsung Members | `com.samsung.android.voc` | 22 | #228 | — |
| 244 | Shopee: Mua Sắm Online | `com.shopee.vn` | 22 | #303 | — |
| 245 | Widget Pro | `com.ayman.widget` | 22 | #598 | — |
| 246 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 21 | #485 | — |
| 247 | eFHUB™ 27 | `com.nova.peshub22` | 21 | #543 | — |
| 248 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 21 | #383 | — |
| 249 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 21 | #526 | — |
| 250 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 21 | #225 | — |
| 251 | Zero Cleaner: clear cache | `com.redsoft.zerocleaner` | 21 | #452 | — |
| 252 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 20 | #434 | — |
| 253 | Forest: Stay Focused | `cc.forestapp` | 20 | #295 | — |
| 254 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 20 | #260 | — |
| 255 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 20 | #309 | — |
| 256 | Moises: The Musician's AI App | `ai.moises` | 20 | #139 | — |
| 257 | mymind | `com.mymind.access` | 20 | #304 | — |
| 258 | Preply: Language lessons | `com.preply` | 20 | #212 | — |
| 259 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 20 | #345 | — |
| 260 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 261 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 262 | UNiDAYS: Student Coupons | `com.myunidays` | 20 | #637 | — |
| 263 | Google Family Link | `com.google.android.apps.kids.familylink` | 19 | #247 | — |
| 264 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 19 | #237 | — |
| 265 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 266 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 19 | #14 | — |
| 267 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 19 | #451 | — |
| 268 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 269 | Chord ai - learn any song | `com.chordai` | 18 | #456 | — |
| 270 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 18 | #330 | — |
| 271 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 18 | #546 | — |
| 272 | Falou - Fast language learning | `com.moymer.falou` | 18 | #80 | — |
| 273 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 18 | #224 | — |
| 274 | Homescapes | `com.playrix.homescapes` | 18 | #343 | — |
| 275 | italki: learn any language | `com.italki.app` | 18 | #270 | — |
| 276 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 277 | Netto plus | `com.valuephone.vpnetto` | 18 | #373 | — |
| 278 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 279 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 280 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 18 | #398 | — |
| 281 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 18 | #57 | — |
| 282 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 18 | #32 | — |
| 283 | Whering:Digital Closet Stylist | `com.whering.app` | 18 | #483 | — |
| 284 | Apple Music | `com.apple.android.music` | 17 | #1334 | — |
| 285 | Carrion | `com.devolverdigital.carrion` | 17 | #497 | — |
| 286 | Cookie Clicker | `org.dashnet.cookieclicker` | 17 | #572 | — |
| 287 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 17 | #450 | — |
| 288 | HiNative - Language Learning | `com.lang8.hinative` | 17 | #204 | — |
| 289 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 290 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 17 | #447 | — |
| 291 | Remote Gamepad | `com.remotegamepad` | 17 | #594 | — |
| 292 | Too Good To Go: End Food Waste | `com.app.tgtg` | 17 | #158 | — |
| 293 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 294 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 16 | #332 | — |
| 295 | Kik — Messaging & Chat App | `kik.android` | 16 | #457 | — |
| 296 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 16 | #258 | — |
| 297 | SHEIN-Shopping Online | `com.zzkko` | 16 | #392 | — |
| 298 | Stimuler AI: English Fluency | `com.stimuler` | 16 | #478 | — |
| 299 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 16 | #99 | — |
| 300 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 301 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 302 | Google Messages | `com.google.android.apps.messaging` | 15 | #108 | — |
| 303 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 15 | #381 | — |
| 304 | Hik-Connect - for End User | `com.connect.enduser` | 15 | #36 | — |
| 305 | Music Speed Changer | `com.smp.musicspeed` | 15 | #542 | — |
| 306 | Shopee: Black Friday 2026 | `com.shopee.br` | 15 | #468 | — |
| 307 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 15 | #328 | — |
| 308 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 309 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 15 | #518 | — |
| 310 | WEBTOON | `com.naver.linewebtoon` | 15 | #324 | — |
| 311 | AlfredCamera Home Security app | `com.ivuu` | 14 | #441 | — |
| 312 | Atoms - from Atomic Habits | `app.getatoms.android` | 14 | #198 | — |
| 313 | Calculator | `com.miui.calculator` | 14 | #438 | — |
| 314 | DuoCards - Vocabulary Builder | `com.duocards.app` | 14 | #407 | — |
| 315 | EWA: Learn Languages | `com.ewa.ewaapp` | 14 | #444 | — |
| 316 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 317 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 318 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 319 | Grok | `ai.x.grok` | 14 | #338 | — |
| 320 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 14 | #461 | — |
| 321 | Meta Horizon | `com.oculus.twilight` | 14 | #335 | — |
| 322 | Oura | `com.ouraring.oura` | 14 | #163 | — |
| 323 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 14 | #259 | — |
| 324 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 325 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 14 | #311 | — |
| 326 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 14 | #318 | — |
| 327 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 13 | #403 | — |
| 328 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 13 | #69 | — |
| 329 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 330 | Compress Image Size KB MB | `com.iloveimg` | 13 | #321 | — |
| 331 | Digital Wellbeing | `com.samsung.android.wellbeing` | 13 | #65 | — |
| 332 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 333 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 13 | #312 | — |
| 334 | German Dictionary for Learners | `de.verbformen.app` | 13 | #463 | — |
| 335 | Home Connect | `com.bshg.homeconnect.android.release` | 13 | #37 | — |
| 336 | JioGames: Play Cloud Games | `com.jio.jiogames` | 13 | #161 | — |
| 337 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 13 | #614 | — |
| 338 | My Stocks Portfolio | `co.peeksoft.stocks` | 13 | #647 | — |
| 339 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 13 | #432 | — |
| 340 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 341 | Samsung Sound | `com.sec.android.av.samsungsound` | 13 | #223 | — |
| 342 | Samsung Theme Park | `com.samsung.android.themedesigner` | 13 | #54 | — |
| 343 | Speak: Language Learning | `com.selabs.speak` | 13 | #78 | — |
| 344 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 13 | #583 | — |
| 345 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 346 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 347 | AMap Global | `com.autonavi.minimap` | 12 | #310 | — |
| 348 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 12 | #399 | — |
| 349 | Anonymous Chat / AnonChat | `io.anonchat` | 12 | #336 | — |
| 350 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 12 | #605 | — |
| 351 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 352 | Bubble Screen Translate | `com.niven.translator` | 12 | #393 | — |
| 353 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 354 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 12 | #33 | — |
| 355 | Expressive Island | `app.expressiveisland` | 12 | #1322 | — |
| 356 | Financial Times: Business News | `com.ft.news` | 12 | #556 | — |
| 357 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 358 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 12 | #540 | — |
| 359 | Minecraft | `com.mojang.minecraftpe` | 12 | #102 | — |
| 360 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 361 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 362 | Nice Catch | `com.samsung.android.app.goodcatch` | 12 | #56 | — |
| 363 | Samsung Cloud | `com.samsung.android.scloud` | 12 | #64 | — |
| 364 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 12 | #48 | — |
| 365 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 12 | #66 | — |
| 366 | Speak English with Loora AI | `com.loora.app` | 12 | #347 | — |
| 367 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 368 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 369 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 12 | #667 | ran |
| 370 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 371 | YouTube for Android TV | `com.google.android.youtube.tv` | 12 | #130 | — |
| 372 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 373 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 374 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 11 | #532 | — |
| 375 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 11 | #385 | — |
| 376 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 377 | Display Assistant | `com.samsung.android.displayassistant` | 11 | #51 | — |
| 378 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 379 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 11 | #633 | — |
| 380 | HeeSay: LGBTQ+ Community | `com.blued.international` | 11 | #562 | — |
| 381 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 382 | Learn Languages with Music | `com.elasthink.lyricstraining` | 11 | #199 | — |
| 383 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 384 | Pitch Trainer - Ear Training | `com.eartraining.pitchtrainer` | 11 | #462 | — |
| 385 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 11 | #601 | — |
| 386 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 11 | #230 | — |
| 387 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 388 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 11 | #55 | — |
| 389 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 390 | Samsung Music | `com.sec.android.app.music` | 11 | #242 | — |
| 391 | Samsung NotiStar | `com.samsung.systemui.notilus` | 11 | #52 | — |
| 392 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 393 | Sprechübung | `ai.englishcoach.intensiv` | 11 | #523 | — |
| 394 | Vigloo - Premier Short Dramas | `com.vigloo` | 11 | #652 | — |
| 395 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 11 | #553 | — |
| 396 | VNeID | `com.vnid` | 11 | #294 | — |
| 397 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 10 | #358 | — |
| 398 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 10 | #390 | — |
| 399 | Air Explorer | `com.mobile.airexplorer` | 10 | #992 | ran |
| 400 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 10 | #84 | — |
| 401 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 10 | #53 | — |
| 402 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 10 | #571 | — |
| 403 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 404 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 10 | #623 | — |
| 405 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 406 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 407 | Ethaf إتحاف | `com.ASC.Ethaaf` | 10 | #202 | — |
| 408 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 409 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 410 | HBO Max | `com.wbd.hbomax` | 10 | #126 | — |
| 411 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 412 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 413 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 10 | #400 | — |
| 414 | Metronome Beats | `com.andymstone.metronome` | 10 | #448 | — |
| 415 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 416 | PS Remote Play | `com.playstation.remoteplay` | 10 | #182 | — |
| 417 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 10 | #180 | — |
| 418 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 10 | #333 | — |
| 419 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 10 | #554 | — |
| 420 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 421 | Samsung News | `com.samsung.android.app.spage` | 10 | #39 | — |
| 422 | Samsung Routines + | `com.samsung.android.app.routineplus` | 10 | #50 | — |
| 423 | Suno | `com.suno.android` | 10 | #123 | — |
| 424 | Tapas – Comics and Novels | `com.tapastic` | 10 | #83 | — |
| 425 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 10 | #498 | — |
| 426 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 10 | #474 | — |
| 427 | Tinder | `com.tinder` | 10 | #1330 | — |
| 428 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 429 | Waze | `com.waze` | 10 | #114 | — |
| 430 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 431 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 432 | Al Quran Indonesia | `com.andi.alquran.id` | 9 | #477 | — |
| 433 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 434 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 435 | Bumble | `com.bumble.app` | 9 | #25 | — |
| 436 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 437 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 438 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 439 | Depop - Buy & Sell Clothes | `com.depop` | 9 | #565 | — |
| 440 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 9 | #442 | — |
| 441 | F-Droid | `org.fdroid.fdroid` | 9 | #35 | — |
| 442 | Govee Home | `com.govee.home` | 9 | #277 | — |
| 443 | Gumtree – Buy & Sell | `com.gumtree.android` | 9 | #216 | — |
| 444 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 445 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 9 | #71 | — |
| 446 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 9 | #91 | — |
| 447 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 448 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 449 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 450 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | ran |
| 451 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 452 | PaperKnife Plus - PDF Editor | `paperknife.plus` | 9 | #75 | — |
| 453 | Pentastic | `com.samsung.android.pentastic` | 9 | #67 | — |
| 454 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 455 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 9 | #179 | — |
| 456 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 9 | #63 | — |
| 457 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 458 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 459 | Root: Community Chat & Voice | `com.rootapp.mobile` | 9 | #422 | — |
| 460 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 461 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 462 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 463 | Shuffles by Pinterest | `com.pinterest.shuffles` | 9 | #420 | — |
| 464 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 9 | #580 | — |
| 465 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 466 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 9 | #429 | — |
| 467 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 468 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 469 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 9 | #376 | — |
| 470 | Yoga \| Down Dog | `com.downdogapp` | 9 | #618 | — |
| 471 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 8 | #278 | — |
| 472 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 473 | BandLab | `com.bandlab.bandlab` | 8 | #76 | — |
| 474 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 8 | #371 | — |
| 475 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 476 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 477 | Disney+ | `com.disney.disneyplus` | 8 | #120 | — |
| 478 | Dunk Shot | `com.ketchapp.dunkshot` | 8 | #625 | — |
| 479 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 480 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 8 | #255 | — |
| 481 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 482 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 483 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 484 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 8 | #263 | — |
| 485 | Mapy.com | `cz.seznam.mapy` | 8 | #287 | — |
| 486 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 8 | #334 | — |
| 487 | MyJio: For Everything Jio | `com.jio.myjio` | 8 | #325 | — |
| 488 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 8 | #344 | — |
| 489 | Nest | `com.nest.android` | 8 | #279 | — |
| 490 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 491 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 492 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 8 | #73 | — |
| 493 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 8 | #219 | — |
| 494 | Randonautica | `com.randonautica.app` | 8 | #296 | — |
| 495 | Samsung Tips | `com.samsung.android.app.tips` | 8 | #59 | — |
| 496 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 497 | Telegram | `org.telegram.messenger` | 8 | #113 | — |
| 498 | TeraBox | `com.dubox.drive` | 8 | #98 | — |
| 499 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 8 | #87 | — |
| 500 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 501 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 8 | #10 | — |
| 502 | Veicolo | `it.talimac.veicolo` | 8 | #1314 | ran |
| 503 | Voidpet Garden: Mental Health | `com.voidpet` | 8 | #90 | — |
| 504 | YouTube TV | `com.google.android.apps.youtube.unplugged` | 8 | #129 | — |
| 505 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 506 | AccuRadio | `com.slipstream.accuradio` | 7 | #86 | — |
| 507 | Alta Daily: Digital AI Closet | `com.alta` | 7 | #218 | — |
| 508 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 509 | Bluetooth Keyboard & Mouse | `io.appground.blek` | 7 | #134 | — |
| 510 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 511 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 512 | Deezer | `deezer.android.app` | 7 | #8 | — |
| 513 | DramaBox | `com.storymatrix.drama` | 7 | #21 | — |
| 514 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 515 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 516 | Find Me Gluten Free | `com.fmgf.free` | 7 | #454 | — |
| 517 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 7 | #528 | — |
| 518 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 7 | #1083 | ran |
| 519 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 520 | Google Chrome | `com.android.chrome` | 7 | #256 | — |
| 521 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | — |
| 522 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 7 | #642 | — |
| 523 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 524 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 525 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 526 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 7 | #194 | — |
| 527 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 528 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 529 | Masterstrap | `com.masterstrap.app` | 7 | #666 | — |
| 530 | McDonald's | `com.mcdonalds.mobileapp` | 7 | #209 | — |
| 531 | Mealbird: Macro Meal Planner | `app.mealbird` | 7 | #395 | — |
| 532 | MusWall: Music Album Wallpaper | `com.automan.albumwallpaper` | 7 | #1328 | — |
| 533 | NetMirror | `app.netmirror.netmirrornew` | 7 | #359 | — |
| 534 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 535 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 536 | PlayStation Family | `com.playstation.ohana.android` | 7 | #181 | — |
| 537 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 538 | PrinterShare | `com.dynamixsoftware.printershare` | 7 | #136 | — |
| 539 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 540 | Save, earn, thrive with TOTUM | `com.totum.student` | 7 | #38 | — |
| 541 | Score! Hero | `com.firsttouchgames.story` | 7 | #665 | — |
| 542 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 543 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 544 | Speech Recognition & Synthesis | `com.google.android.tts` | 7 | #121 | — |
| 545 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 546 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 547 | TIDAL | `com.aspiro.tidal` | 7 | #9 | — |
| 548 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 7 | #103 | — |
| 549 | Whicons - White Icon Pack | `com.whicons.iconpack` | 7 | #196 | — |
| 550 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 551 | ZEE5 (Android TV) | `com.graymatrix.did` | 7 | #95 | — |
| 552 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 553 | Emochi: Chat With Character | `com.flow.mobile` | 6 | #1317 | — |
| 554 | Facebook Lite | `com.facebook.lite` | 6 | #4 | — |
| 555 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 556 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 557 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 558 | Kick | `com.kick.mobile` | 6 | #1323 | — |
| 559 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 560 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 561 | MX Player Pro | `com.mxtech.videoplayer.pro` | 6 | #19 | — |
| 562 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
| 563 | Opera Browser | `com.opera.browser` | 6 | #1266 | ran |
| 564 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 565 | Prime Video | `com.amazon.avod.thirdpartyclient` | 6 | #101 | — |
| 566 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 567 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 568 | Skool | `com.skool.skoolcommunities` | 6 | #88 | — |
| 569 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 570 | SoundCloud | `com.soundcloud.android` | 6 | #1337 | — |
| 571 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 572 | TradingView | `com.tradingview.tradingviewapp` | 6 | #854 | — |
| 573 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 574 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 575 | UNO | `com.matteljv.uno` | 6 | #995 | ran |
| 576 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 577 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 6 | #79 | — |
| 578 | Yandex Music | `ru.yandex.music` | 6 | #16 | — |
| 579 | 1DM+ | `idm.internet.download.manager.plus` | 5 | #7 | — |
| 580 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 581 | APKMirror Installer | `com.apkmirror.helper.prod` | 5 | #140 | — |
| 582 | atvTools | `dev.vodik7.atvtools` | 5 | #1149 | ran |
| 583 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | — |
| 584 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 585 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 586 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 587 | DramaWave | `com.dramawave.app` | 5 | #115 | — |
| 588 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 589 | Elevate - Brain Training Games | `com.wonder` | 5 | #1342 | — |
| 590 | Firefox | `org.mozilla.firefox` | 5 | #1324 | — |
| 591 | Fuji X Weekly — Film Recipes | `com.fujixweekly.FujiXWeekly` | 5 | #1339 | ran |
| 592 | Gmail | `com.google.android.gm` | 5 | #5 | — |
| 593 | GoodShort - Short Dramas Hub | `com.newreading.goodreels` | 5 | #1326 | — |
| 594 | Google | `com.google.android.googlequicksearchbox` | 5 | #364 | — |
| 595 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 596 | Influenster | `com.influenster` | 5 | #267 | — |
| 597 | INSMART Health | `com.lefu.insmart` | 5 | #170 | — |
| 598 | iPusnas | `mam.reader.ipusnas` | 5 | #595 | — |
| 599 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 600 | JBL Headphones | `jbl.stc.com` | 5 | #240 | — |
| 601 | Life360 | `com.life360.android.safetymapd` | 5 | #106 | — |
| 602 | LINE | `jp.naver.line.android` | 5 | #20 | — |
| 603 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 5 | #494 | — |
| 604 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 605 | Ninja Arashi 3 | `com.bpg.ninjaarashi3` | 5 | #18 | — |
| 606 | Pattern Health | `health.pattern.android` | 5 | #150 | — |
| 607 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 5 | #437 | — |
| 608 | Pinterest | `com.pinterest` | 5 | #758 | — |
| 609 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 610 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 611 | Screen Translate | `com.spaceship.screen.textcopy` | 5 | #297 | — |
| 612 | Shadow Fight 2 | `com.nekki.shadowfight` | 5 | #1329 | — |
| 613 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 614 | SonyLIV (Android TV) | `com.sonyliv` | 5 | #118 | — |
| 615 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 5 | #201 | — |
| 616 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 617 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 618 | Tomb Raider Reloaded | `com.squareenix.oko` | 5 | #1332 | — |
| 619 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 5 | #423 | — |
| 620 | VK Video | `com.vk.vkvideo` | 5 | #3 | — |
| 621 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 5 | #6 | — |
| 622 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 623 | Wink | `com.meitu.wink` | 5 | #31 | — |
| 624 | Yanosik | `pl.neptis.yanosik.mobi.android` | 5 | #1320 | — |
| 625 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 626 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 627 | Apple TV | `com.apple.atve.androidtv.appletv` | 4 | #1267 | — |
| 628 | BitLife | `com.candywriter.bitlife` | 4 | #1338 | ran |
| 629 | Clip Studio Paint | `jp.co.celsys.clipstudiopaint.googleplay` | 4 | #1336 | ran |
| 630 | Coddy | `tech.coddy.coddyapp` | 4 | #104 | — |
| 631 | Hinge | `co.hinge.app` | 4 | #1319 | — |
| 632 | MEGA | `mega.privacy.android.app` | 4 | #26 | — |
| 633 | Netflix (Android TV) | `com.netflix.ninja` | 4 | #96 | — |
| 634 | Pdb | `pdb.app` | 4 | #11 | — |
| 635 | Samsung Keyboard | `com.samsung.android.honeyboard` | 4 | #1221 | — |
| 636 | ScreenZen | `com.screenzen` | 4 | #127 | — |
| 637 | Spotify (TV) | `com.spotify.tv.android` | 4 | #112 | — |
| 638 | Stick War: Legacy | `com.maxgames.stickwarlegacy` | 4 | #1313 | ran |
| 639 | Stremio Android TV | `com.stremio.one` | 4 | #105 | — |
| 640 | Video Player All Format | `video.player.videoplayer` | 4 | #1174 | — |
| 641 | All Video Downloader & Ace Player | `videoplayer.videodownloader.downloader` | 3 | #1315 | ran |
| 642 | Android Auto | `com.google.android.projection.gearhead` | 3 | #15 | — |
| 643 | Anghami | `com.anghami` | 3 | #131 | — |
| 644 | Angry Birds 2 | `com.rovio.baba` | 3 | #991 | — |
| 645 | AutoZen | `com.zenthek.autozen` | 3 | #1344 | — |
| 646 | CamScanner | `com.intsig.camscanner` | 3 | #100 | — |
| 647 | Cronometer | `com.cronometer.android.gold` | 3 | #30 | — |
| 648 | Flightradar24 | `com.flightradar24free` | 3 | #1340 | — |
| 649 | Flipkart | `com.flipkart.android` | 3 | #363 | — |
| 650 | LinkedIn | `com.linkedin.android` | 3 | #1325 | — |
| 651 | My Talking Tom 2 | `com.outfit7.mytalkingtom2` | 3 | #1002 | ran |
| 652 | Niagara Launcher | `bitpit.launcher` | 3 | #901 | — |
| 653 | PicsArt | `com.picsart.studio` | 3 | #1343 | — |
| 654 | Plague Inc. | `com.miniclip.plagueinc` | 3 | #807 | — |
| 655 | Proton Pass | `proton.android.pass` | 3 | #1318 | — |
| 656 | ReadEra | `org.readera` | 3 | #119 | — |
| 657 | Reddit | `com.rubenmayayo.reddit` | 3 | #1341 | — |
| 658 | Samsung Notes | `com.samsung.android.app.notes` | 3 | #107 | — |
| 659 | Sensu | `com.piyush.pie` | 3 | #759 | — |
| 660 | VKontakte | `com.vkontakte.android` | 3 | #1327 | — |
| 661 | YouTube VR | `com.google.android.apps.youtube.vr.oculus` | 3 | #27 | — |
| 662 | Zedge Wallpapers & Ringtones | `net.zedge.android` | 3 | #1333 | — |
| 663 | Zoom Workplace | `us.zoom.videomeetings` | 3 | #1335 | ran |
<!-- AI_PATCH_RANKING_END -->