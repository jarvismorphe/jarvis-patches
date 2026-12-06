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
| 1 | Spotify | `com.spotify.music` | 670 | #566 | — |
| 2 | AdGuard VPN — private proxy | `com.adguard.vpn` | 422 | #646 | — |
| 3 | 8 Ball Pool | `com.miniclip.eightballpool` | 277 | #482 | — |
| 4 | Balatro | `com.playstack.balatro.android` | 250 | #570 | ran |
| 5 | FL Studio Mobile | `com.imageline.FLM` | 238 | #568 | — |
| 6 | DeepL Translate | `com.deepl.mobiletranslator` | 237 | #387 | — |
| 7 | Geometry Dash | `com.robtopx.geometryjump` | 218 | #551 | ran |
| 8 | Steam | `com.valvesoftware.android.steam.community` | 196 | #283 | — |
| 9 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 185 | #487 | — |
| 10 | Google Drive | `com.google.android.apps.docs` | 180 | #273 | — |
| 11 | Signal Private Messenger | `org.thoughtcrime.securesms` | 174 | #379 | — |
| 12 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 173 | #274 | — |
| 13 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 170 | #525 | ran |
| 14 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 169 | #262 | — |
| 15 | TP-Link Tapo | `com.tplink.iot` | 166 | #620 | ran |
| 16 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 160 | #413 | — |
| 17 | Google Translate | `com.google.android.apps.translate` | 158 | #337 | — |
| 18 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 148 | #427 | — |
| 19 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 146 | #560 | — |
| 20 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 145 | #440 | ran |
| 21 | Truecaller | `com.truecaller` | 144 | #369 | — |
| 22 | WhatsApp | `com.whatsapp` | 139 | #500 | — |
| 23 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 135 | #490 | — |
| 24 | BitLife - Life Simulator | `com.candywriter.bitlife` | 133 | #512 | — |
| 25 | Google Lens | `com.google.ar.lens` | 133 | #248 | — |
| 26 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 131 | #355 | — |
| 27 | Snapseed | `com.niksoftware.snapseed` | 131 | #299 | — |
| 28 | Grindr - Gay Dating & Chat | `com.grindrapp.android` | 130 | #588 | — |
| 29 | Blinkit: Groceries & more | `com.grofers.customerapp` | 128 | #630 | — |
| 30 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 117 | #631 | — |
| 31 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 116 | #574 | — |
| 32 | AdGuard Mail & Temp Mail | `com.adguard.email` | 114 | #613 | — |
| 33 | Files by Google | `com.google.android.apps.nbu.files` | 111 | #360 | — |
| 34 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 108 | #402 | — |
| 35 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 107 | #439 | — |
| 36 | Snapchat | `com.snapchat.android` | 104 | #128 | — |
| 37 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 100 | #519 | — |
| 38 | Notion: AI Workspace | `notion.id` | 100 | #290 | — |
| 39 | YouTube Studio | `com.google.android.apps.youtube.creator` | 100 | #391 | — |
| 40 | Dead Cells | `com.playdigious.deadcells.mobile` | 99 | #435 | — |
| 41 | Character AI: Chat, Talk, Text | `ai.character.app` | 97 | #507 | — |
| 42 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 96 | #397 | — |
| 43 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 93 | #241 | — |
| 44 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 93 | #189 | ran |
| 45 | Google Assistant | `com.google.android.apps.googleassistant` | 88 | #233 | — |
| 46 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 88 | #626 | — |
| 47 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 86 | #491 | ran |
| 48 | Readest: EPUB & PDF Reader | `com.bilingify.readest` | 84 | #412 | ran |
| 49 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 84 | #495 | ran |
| 50 | Wallpaper Engine | `io.wallpaperengine.weclient` | 84 | #185 | ran |
| 51 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 84 | #479 | ran |
| 52 | Google Keep - Notes and lists | `com.google.android.keep` | 81 | #272 | — |
| 53 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 79 | #576 | — |
| 54 | Udemy - Online Courses | `com.udemy.android` | 78 | #168 | — |
| 55 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 56 | Wallpapers | `com.google.android.apps.wallpaper` | 76 | #416 | — |
| 57 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 76 | #597 | — |
| 58 | Zomato: Food Delivery & Dining | `com.application.zomato` | 76 | #628 | — |
| 59 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 74 | #577 | — |
| 60 | Brawl Stars | `com.supercell.brawlstars` | 73 | #425 | — |
| 61 | Google Docs | `com.google.android.apps.docs.editors.docs` | 73 | #252 | — |
| 62 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 63 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 70 | #587 | — |
| 64 | Ludo King® | `com.ludo.king` | 70 | #377 | — |
| 65 | Photoroom: AI Photo & Video | `com.photoroom.app` | 69 | #539 | — |
| 66 | Uber: Rides, eats, hotels | `com.ubercab` | 69 | #346 | — |
| 67 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 68 | #608 | — |
| 68 | Google Meet | `com.google.android.apps.tachyon` | 65 | #596 | — |
| 69 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 64 | #314 | — |
| 70 | addy.io | `host.stjin.anonaddy` | 63 | #323 | — |
| 71 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 63 | #538 | — |
| 72 | Getcontact | `app.source.getcontact` | 61 | #634 | — |
| 73 | Automatic Tag Editor | `com.fillobotto.mp3tagger` | 60 | #372 | — |
| 74 | Stumble Guys | `com.kitkagames.fallbuddies` | 60 | #367 | — |
| 75 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 59 | #481 | — |
| 76 | Kagi | `com.kagi.search` | 59 | #322 | — |
| 77 | Shopee MY: No Shipping Fee | `com.shopee.my` | 59 | #611 | — |
| 78 | Gallery | `com.google.android.apps.photosgo` | 58 | #235 | — |
| 79 | Google Earth | `com.google.earth` | 58 | #245 | — |
| 80 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 58 | #599 | — |
| 81 | Xiaomi Home | `com.xiaomi.smarthome` | 57 | #380 | — |
| 82 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 56 | #629 | — |
| 83 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 84 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 54 | #593 | — |
| 85 | Mobolist: Phone Prices & Specs | `com.mobolist` | 54 | #586 | — |
| 86 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 54 | #514 | — |
| 87 | Coursera: Grow your career | `org.coursera.android` | 53 | #176 | — |
| 88 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 52 | #433 | — |
| 89 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 52 | #285 | — |
| 90 | Steam Link | `com.valvesoftware.steamlink` | 52 | #284 | — |
| 91 | Canva | `com.canva.editor` | 51 | #471 | — |
| 92 | BALL x PIT | `com.devolverdigital.ballxpit` | 50 | #522 | — |
| 93 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 50 | #210 | — |
| 94 | Google Tasks | `com.google.android.apps.tasks` | 50 | #243 | — |
| 95 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 50 | #591 | — |
| 96 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 49 | #524 | — |
| 97 | KMPlayer - All Video Player | `com.kmplayer` | 49 | #615 | — |
| 98 | Oxford Dictionary & Thesaurus | `com.mobisystems.msdict.embedded.wireless.oxford.dictionaryofenglish` | 48 | #502 | — |
| 99 | Vinted: Shop & sell pre-loved | `fr.vinted` | 48 | #426 | ran |
| 100 | Google Cloud | `com.google.android.apps.cloudconsole` | 47 | #232 | — |
| 101 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 47 | #506 | — |
| 102 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 47 | #635 | — |
| 103 | Amazon Kindle: Reading App | `com.amazon.kindle` | 46 | #220 | — |
| 104 | Anker soundcore | `com.oceanwing.soundcore` | 46 | #430 | — |
| 105 | Blitzer.de PRO | `de.blitzer.plus` | 46 | #465 | — |
| 106 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 107 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 45 | #567 | — |
| 108 | Google’s Find Hub | `com.google.android.apps.adm` | 44 | #251 | — |
| 109 | Qobuz: Music & Editorial | `com.qobuz.music` | 44 | #419 | — |
| 110 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 43 | #386 | — |
| 111 | Calculator | `com.google.android.calculator` | 43 | #234 | — |
| 112 | Felicity Music Player (Trial) | `app.simple.felicity` | 43 | #627 | — |
| 113 | Instant Mail - disposable mail | `com.temporary.email.pro` | 43 | #643 | — |
| 114 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 42 | #513 | — |
| 115 | Evo Pop | `com.zeptolab.evopop` | 41 | #110 | — |
| 116 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 41 | #624 | — |
| 117 | rednote | `com.xingin.xhs` | 41 | #378 | — |
| 118 | Crunchyroll | `com.crunchyroll.crunchyroid` | 40 | #253 | — |
| 119 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 40 | #622 | — |
| 120 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 40 | #499 | — |
| 121 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 40 | #353 | — |
| 122 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 40 | #555 | — |
| 123 | 魔法使いの夜 | `com.aniplex.mahoyo` | 40 | #293 | — |
| 124 | Aurora Store (gitlab version) | `com.aurora.store` | 39 | #68 | — |
| 125 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 39 | #342 | — |
| 126 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 39 | #155 | — |
| 127 | Clock | `com.google.android.deskclock` | 38 | #362 | — |
| 128 | Google Classroom | `com.google.android.apps.classroom` | 38 | #249 | — |
| 129 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 38 | #250 | — |
| 130 | Locus Map Outdoor Navigation | `menion.android.locus` | 38 | #446 | — |
| 131 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 38 | #384 | — |
| 132 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 37 | #529 | — |
| 133 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 37 | #589 | — |
| 134 | Grow Empire: Rome | `com.empire.grow.rome` | 37 | #143 | — |
| 135 | HoYoLAB | `com.mihoyo.hoyolab` | 37 | #316 | — |
| 136 | Last.fm | `fm.last.android` | 37 | #308 | — |
| 137 | METROV Launcher | `com.tuzkituan.metrov` | 37 | #473 | — |
| 138 | Poweramp | `com.maxmpz.audioplayer` | 37 | #28 | — |
| 139 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 140 | The Catapult | `com.byv.TheCatapult` | 37 | #141 | — |
| 141 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 36 | #45 | — |
| 142 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 36 | #648 | — |
| 143 | Indeed Job Search | `com.indeed.android.jobsearch` | 36 | #206 | — |
| 144 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 36 | #149 | — |
| 145 | Brain Out®: Can you pass it? | `com.mind.quiz.brain.out` | 35 | #547 | — |
| 146 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 35 | #404 | — |
| 147 | Electrical Calculations | `it.Ettore.calcolielettrici` | 35 | #288 | — |
| 148 | Friday Night Funkin' | `me.funkin.fnf` | 35 | #559 | — |
| 149 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 35 | #406 | — |
| 150 | Readle: Learn Languages Daily | `com.langster.languages` | 35 | #480 | — |
| 151 | stats.fm for Spotify | `dev.netlob.spotistats` | 35 | #167 | — |
| 152 | Electrical Cost | `it.Ettore.spesaelettrica` | 34 | #47 | — |
| 153 | VSCO | `com.vsco.cam` | 34 | #29 | — |
| 154 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 33 | #443 | — |
| 155 | MovieBox TV | `com.community.mbox.tv` | 33 | #22 | — |
| 156 | RaiPlay | `it.rainet` | 33 | #459 | — |
| 157 | RaspController | `it.Ettore.raspcontroller` | 33 | #44 | — |
| 158 | SonarFace | `it.ettoregallina.sonarface` | 33 | #42 | — |
| 159 | zFont 3 - Emoji & Font Changer | `com.htetznaing.zfont2` | 33 | #341 | — |
| 160 | ArduController | `it.Ettore.arducontroller` | 32 | #43 | — |
| 161 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 32 | #557 | — |
| 162 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 32 | #175 | — |
| 163 | HelloTalk - Learn Languages | `com.hellotalk` | 32 | #409 | — |
| 164 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 32 | #46 | — |
| 165 | Meta AI | `com.facebook.stella` | 32 | #109 | — |
| 166 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 32 | #289 | — |
| 167 | Redact: Delete Tweets & Posts | `dev.redact.app` | 32 | #431 | — |
| 168 | Slice & Dice | `com.com.tann.dice` | 32 | #503 | — |
| 169 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 32 | #301 | — |
| 170 | Zalo | `com.zing.zalo` | 32 | #116 | — |
| 171 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 172 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 32 | #34 | — |
| 173 | Aloha Browser (Beta) | `com.alohamobile.browser` | 31 | #453 | — |
| 174 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 175 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 31 | #331 | — |
| 176 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 177 | MAPS.ME: Offline maps GPS Nav | `com.mapswithme.maps.pro` | 31 | #349 | — |
| 178 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 179 | ChatGPT | `com.openai.chatgpt` | 30 | #428 | — |
| 180 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 30 | #492 | — |
| 181 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 30 | #350 | — |
| 182 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 30 | #370 | — |
| 183 | Airbrush: Face & Photo Editor | `com.magicv.airbrush` | 29 | #537 | — |
| 184 | Any.do - To do list & Calendar | `com.anydo` | 29 | #585 | — |
| 185 | lares 4.0 | `it.kseniasecurity.lares4` | 29 | #41 | — |
| 186 | Radio Garden | `com.jonathanpuckey.radiogarden` | 29 | #160 | — |
| 187 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 29 | #122 | — |
| 188 | Simply Piano: Learn Piano Fast | `com.joytunes.simplypiano` | 29 | #173 | — |
| 189 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 29 | #418 | — |
| 190 | Health Connect | `com.google.android.apps.healthdata` | 28 | #246 | — |
| 191 | LightElf | `com.canwin.lightelf` | 28 | #40 | — |
| 192 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 28 | #146 | — |
| 193 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 28 | #147 | — |
| 194 | Shopee Indonesia | `com.shopee.id` | 28 | #505 | — |
| 195 | StoryGraph | `com.thestorygraph.thestorygraph` | 28 | #159 | — |
| 196 | Vice 6 Companion | `com.vice6.companion` | 28 | #298 | — |
| 197 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 28 | #238 | — |
| 198 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 27 | #520 | — |
| 199 | Forum, a Facebook app | `com.facebook.ember` | 27 | #317 | — |
| 200 | Google Chat | `com.google.android.apps.dynamite` | 27 | #239 | — |
| 201 | Loklok：HD Movie&TV | `com.risa.umbra` | 27 | #486 | — |
| 202 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 203 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 27 | #489 | — |
| 204 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 205 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 27 | #302 | — |
| 206 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 27 | #632 | — |
| 207 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 27 | #221 | — |
| 208 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 27 | #644 | — |
| 209 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 27 | #510 | — |
| 210 | Google Go | `com.google.android.apps.searchlite` | 26 | #236 | — |
| 211 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 25 | #469 | — |
| 212 | Bingers: TV & Movie Tracker | `app.bingers` | 25 | #636 | — |
| 213 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 25 | #464 | — |
| 214 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 25 | #496 | — |
| 215 | Google Slides | `com.google.android.apps.docs.editors.slides` | 25 | #244 | — |
| 216 | JioHotstar | `in.startv.hotstar` | 25 | #291 | — |
| 217 | Nintendo Switch App | `com.nintendo.znca` | 25 | #184 | — |
| 218 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 25 | #254 | — |
| 219 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 25 | #174 | ran |
| 220 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 24 | #606 | — |
| 221 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 222 | Fable: Track & Discuss Books | `co.fable.fable` | 24 | #203 | — |
| 223 | MovieBox | `com.community.oneroom` | 24 | #1331 | — |
| 224 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 24 | #590 | — |
| 225 | OldRoll - Vintage Film Camera | `com.accordion.analogcam` | 24 | #602 | — |
| 226 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 24 | #515 | — |
| 227 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 24 | #516 | — |
| 228 | V380 Pro | `com.macrovideo.v380pro` | 24 | #488 | — |
| 229 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 24 | #229 | — |
| 230 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 23 | #401 | — |
| 231 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 23 | #501 | — |
| 232 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 233 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 23 | #307 | — |
| 234 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 23 | #92 | — |
| 235 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 22 | #511 | — |
| 236 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 237 | Link to Windows | `com.microsoft.appmanager` | 22 | #125 | — |
| 238 | Samsung Members | `com.samsung.android.voc` | 22 | #228 | — |
| 239 | Starbucks | `com.starbucks.mobilecard` | 22 | #616 | — |
| 240 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 21 | #414 | — |
| 241 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 21 | #383 | — |
| 242 | Mango Languages Learning | `com.mango.android` | 21 | #410 | — |
| 243 | Microsoft Authenticator | `com.azure.authenticator` | 21 | #133 | — |
| 244 | Microsoft Translator | `com.microsoft.translator` | 21 | #188 | — |
| 245 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 21 | #526 | — |
| 246 | Plato: Fun Multiplayer Games | `com.plato.android` | 21 | #530 | — |
| 247 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 21 | #225 | — |
| 248 | Shopee: Mua Sắm Online | `com.shopee.vn` | 21 | #303 | — |
| 249 | Zero Cleaner: clear cache | `com.redsoft.zerocleaner` | 21 | #452 | — |
| 250 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 20 | #485 | — |
| 251 | eFHUB™ 27 | `com.nova.peshub22` | 20 | #543 | — |
| 252 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 20 | #434 | — |
| 253 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 20 | #470 | — |
| 254 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 20 | #260 | — |
| 255 | Google Family Link | `com.google.android.apps.kids.familylink` | 20 | #247 | — |
| 256 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 20 | #237 | — |
| 257 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 20 | #309 | — |
| 258 | mymind | `com.mymind.access` | 20 | #304 | — |
| 259 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 20 | #345 | — |
| 260 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 261 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 262 | Widget Pro | `com.ayman.widget` | 20 | #598 | — |
| 263 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 19 | #509 | — |
| 264 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 265 | UNiDAYS: Student Coupons | `com.myunidays` | 19 | #637 | — |
| 266 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 19 | #14 | — |
| 267 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 19 | #451 | — |
| 268 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 269 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 18 | #330 | — |
| 270 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 18 | #546 | — |
| 271 | Forest: Stay Focused | `cc.forestapp` | 18 | #295 | — |
| 272 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 18 | #224 | — |
| 273 | Homescapes | `com.playrix.homescapes` | 18 | #343 | — |
| 274 | italki: learn any language | `com.italki.app` | 18 | #270 | — |
| 275 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 276 | Moises: The Musician's AI App | `ai.moises` | 18 | #139 | — |
| 277 | Netto plus | `com.valuephone.vpnetto` | 18 | #373 | — |
| 278 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 279 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 280 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 18 | #398 | — |
| 281 | Preply: Language lessons | `com.preply` | 18 | #212 | — |
| 282 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 18 | #32 | — |
| 283 | Carrion | `com.devolverdigital.carrion` | 17 | #497 | — |
| 284 | Chord ai - learn any song | `com.chordai` | 17 | #456 | — |
| 285 | Cookie Clicker | `org.dashnet.cookieclicker` | 17 | #572 | — |
| 286 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 17 | #450 | — |
| 287 | HiNative - Language Learning | `com.lang8.hinative` | 17 | #204 | — |
| 288 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 289 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 17 | #447 | — |
| 290 | Remote Gamepad | `com.remotegamepad` | 17 | #594 | — |
| 291 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 17 | #57 | — |
| 292 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 293 | Falou - Fast language learning | `com.moymer.falou` | 16 | #80 | — |
| 294 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 16 | #332 | — |
| 295 | Kik — Messaging & Chat App | `kik.android` | 16 | #457 | — |
| 296 | SHEIN-Shopping Online | `com.zzkko` | 16 | #392 | — |
| 297 | Stimuler AI: English Fluency | `com.stimuler` | 16 | #478 | — |
| 298 | Whering:Digital Closet Stylist | `com.whering.app` | 16 | #483 | — |
| 299 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 16 | #99 | — |
| 300 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 301 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 302 | Google Messages | `com.google.android.apps.messaging` | 15 | #108 | — |
| 303 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 15 | #381 | — |
| 304 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 15 | #258 | — |
| 305 | Shopee: Black Friday 2026 | `com.shopee.br` | 15 | #468 | — |
| 306 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 15 | #328 | — |
| 307 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 308 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 15 | #518 | — |
| 309 | Too Good To Go: End Food Waste | `com.app.tgtg` | 15 | #158 | — |
| 310 | AlfredCamera Home Security app | `com.ivuu` | 14 | #441 | — |
| 311 | Apple Music | `com.apple.android.music` | 14 | #1334 | — |
| 312 | Atoms - from Atomic Habits | `app.getatoms.android` | 14 | #198 | — |
| 313 | Calculator | `com.miui.calculator` | 14 | #438 | — |
| 314 | DuoCards - Vocabulary Builder | `com.duocards.app` | 14 | #407 | — |
| 315 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 316 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 317 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 318 | Grok | `ai.x.grok` | 14 | #338 | — |
| 319 | Hik-Connect - for End User | `com.connect.enduser` | 14 | #36 | — |
| 320 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 14 | #461 | — |
| 321 | Meta Horizon | `com.oculus.twilight` | 14 | #335 | — |
| 322 | Music Speed Changer | `com.smp.musicspeed` | 14 | #542 | — |
| 323 | Oura | `com.ouraring.oura` | 14 | #163 | — |
| 324 | Samsung Theme Park | `com.samsung.android.themedesigner` | 14 | #54 | — |
| 325 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 326 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 14 | #311 | — |
| 327 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 14 | #318 | — |
| 328 | WEBTOON | `com.naver.linewebtoon` | 14 | #324 | — |
| 329 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 13 | #403 | — |
| 330 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 13 | #69 | — |
| 331 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 332 | Compress Image Size KB MB | `com.iloveimg` | 13 | #321 | — |
| 333 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 334 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 13 | #312 | — |
| 335 | German Dictionary for Learners | `de.verbformen.app` | 13 | #463 | — |
| 336 | Home Connect | `com.bshg.homeconnect.android.release` | 13 | #37 | — |
| 337 | JioGames: Play Cloud Games | `com.jio.jiogames` | 13 | #161 | — |
| 338 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 13 | #614 | — |
| 339 | My Stocks Portfolio | `co.peeksoft.stocks` | 13 | #647 | — |
| 340 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 13 | #432 | — |
| 341 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 342 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 13 | #259 | — |
| 343 | Samsung Sound | `com.sec.android.av.samsungsound` | 13 | #223 | — |
| 344 | SoundCloud | `com.soundcloud.android` | 13 | #111 | — |
| 345 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 13 | #583 | — |
| 346 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 347 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 348 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 12 | #399 | — |
| 349 | Anonymous Chat / AnonChat | `io.anonchat` | 12 | #336 | — |
| 350 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 351 | Bubble Screen Translate | `com.niven.translator` | 12 | #393 | — |
| 352 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 353 | Digital Wellbeing | `com.samsung.android.wellbeing` | 12 | #65 | — |
| 354 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 12 | #33 | — |
| 355 | EWA: Learn Languages | `com.ewa.ewaapp` | 12 | #444 | — |
| 356 | Financial Times: Business News | `com.ft.news` | 12 | #556 | — |
| 357 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 358 | Minecraft | `com.mojang.minecraftpe` | 12 | #102 | — |
| 359 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 360 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 361 | Nice Catch | `com.samsung.android.app.goodcatch` | 12 | #56 | — |
| 362 | Samsung Cloud | `com.samsung.android.scloud` | 12 | #64 | — |
| 363 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 12 | #48 | — |
| 364 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 12 | #55 | — |
| 365 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 12 | #66 | — |
| 366 | Samsung NotiStar | `com.samsung.systemui.notilus` | 12 | #52 | — |
| 367 | Speak: Language Learning | `com.selabs.speak` | 12 | #78 | — |
| 368 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 369 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 370 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 371 | YouTube for Android TV | `com.google.android.youtube.tv` | 12 | #130 | — |
| 372 | AMap Global | `com.autonavi.minimap` | 11 | #310 | — |
| 373 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 374 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 375 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 11 | #605 | — |
| 376 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 11 | #385 | — |
| 377 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 378 | Display Assistant | `com.samsung.android.displayassistant` | 11 | #51 | — |
| 379 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 380 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 11 | #633 | — |
| 381 | HeeSay: LGBTQ+ Community | `com.blued.international` | 11 | #562 | — |
| 382 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 383 | Learn Languages with Music | `com.elasthink.lyricstraining` | 11 | #199 | — |
| 384 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 11 | #540 | — |
| 385 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 386 | Pitch Trainer - Ear Training | `com.eartraining.pitchtrainer` | 11 | #462 | — |
| 387 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 11 | #230 | — |
| 388 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 389 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 390 | Samsung Music | `com.sec.android.app.music` | 11 | #242 | — |
| 391 | Samsung Routines + | `com.samsung.android.app.routineplus` | 11 | #50 | — |
| 392 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 393 | Speak English with Loora AI | `com.loora.app` | 11 | #347 | — |
| 394 | Sprechübung | `ai.englishcoach.intensiv` | 11 | #523 | — |
| 395 | Vigloo - Premier Short Dramas | `com.vigloo` | 11 | #652 | — |
| 396 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 11 | #553 | — |
| 397 | VNeID | `com.vnid` | 11 | #294 | — |
| 398 | Air Explorer | `com.mobile.airexplorer` | 10 | #992 | ran |
| 399 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 10 | #532 | — |
| 400 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 10 | #84 | — |
| 401 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 10 | #53 | — |
| 402 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 10 | #571 | — |
| 403 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 404 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 405 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 406 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 407 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 408 | Glovo: Food & Grocery Delivery | `com.glovo` | 10 | #340 | — |
| 409 | HBO Max | `com.wbd.hbomax` | 10 | #126 | — |
| 410 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 411 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 412 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 10 | #400 | — |
| 413 | Metronome Beats | `com.andymstone.metronome` | 10 | #448 | — |
| 414 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 415 | PS Remote Play | `com.playstation.remoteplay` | 10 | #182 | — |
| 416 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 10 | #180 | — |
| 417 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 10 | #333 | — |
| 418 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 10 | #554 | — |
| 419 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 420 | Samsung News | `com.samsung.android.app.spage` | 10 | #39 | — |
| 421 | Suno | `com.suno.android` | 10 | #123 | — |
| 422 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 10 | #474 | — |
| 423 | Tinder | `com.tinder` | 10 | #1330 | — |
| 424 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 425 | Waze | `com.waze` | 10 | #114 | — |
| 426 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 427 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 428 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 9 | #358 | — |
| 429 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 9 | #390 | — |
| 430 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 431 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 432 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 433 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 434 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 435 | Depop - Buy & Sell Clothes | `com.depop` | 9 | #565 | — |
| 436 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 9 | #623 | — |
| 437 | Ethaf إتحاف | `com.ASC.Ethaaf` | 9 | #202 | — |
| 438 | F-Droid | `org.fdroid.fdroid` | 9 | #35 | — |
| 439 | Govee Home | `com.govee.home` | 9 | #277 | — |
| 440 | Gumtree – Buy & Sell | `com.gumtree.android` | 9 | #216 | — |
| 441 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 442 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 9 | #71 | — |
| 443 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 444 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 445 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 446 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | ran |
| 447 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 448 | PaperKnife Plus - PDF Editor | `paperknife.plus` | 9 | #75 | — |
| 449 | Pentastic | `com.samsung.android.pentastic` | 9 | #67 | — |
| 450 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 451 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 9 | #601 | — |
| 452 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 9 | #179 | — |
| 453 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 9 | #63 | — |
| 454 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 455 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 456 | Root: Community Chat & Voice | `com.rootapp.mobile` | 9 | #422 | — |
| 457 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 458 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 459 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 460 | Shuffles by Pinterest | `com.pinterest.shuffles` | 9 | #420 | — |
| 461 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 9 | #580 | — |
| 462 | Tapas – Comics and Novels | `com.tapastic` | 9 | #83 | — |
| 463 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 464 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 9 | #498 | — |
| 465 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 9 | #667 | ran |
| 466 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 9 | #429 | — |
| 467 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 468 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 469 | Al Quran Indonesia | `com.andi.alquran.id` | 8 | #477 | — |
| 470 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 471 | BandLab | `com.bandlab.bandlab` | 8 | #76 | — |
| 472 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 8 | #371 | — |
| 473 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 474 | Bumble | `com.bumble.app` | 8 | #25 | — |
| 475 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 476 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 8 | #442 | — |
| 477 | Dunk Shot | `com.ketchapp.dunkshot` | 8 | #625 | — |
| 478 | Expressive Island | `app.expressiveisland` | 8 | #1322 | — |
| 479 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 480 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 8 | #255 | — |
| 481 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 482 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 483 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 484 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 8 | #91 | — |
| 485 | Mapy.com | `cz.seznam.mapy` | 8 | #287 | — |
| 486 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 8 | #334 | — |
| 487 | MyJio: For Everything Jio | `com.jio.myjio` | 8 | #325 | — |
| 488 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 8 | #344 | — |
| 489 | Nest | `com.nest.android` | 8 | #279 | — |
| 490 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 491 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 492 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 8 | #73 | — |
| 493 | Randonautica | `com.randonautica.app` | 8 | #296 | — |
| 494 | Samsung Tips | `com.samsung.android.app.tips` | 8 | #59 | — |
| 495 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 496 | TeraBox | `com.dubox.drive` | 8 | #98 | — |
| 497 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 8 | #87 | — |
| 498 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 499 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 8 | #10 | — |
| 500 | Veicolo | `it.talimac.veicolo` | 8 | #1314 | ran |
| 501 | Voidpet Garden: Mental Health | `com.voidpet` | 8 | #90 | — |
| 502 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 8 | #376 | — |
| 503 | Yoga \| Down Dog | `com.downdogapp` | 8 | #618 | — |
| 504 | YouTube TV | `com.google.android.apps.youtube.unplugged` | 8 | #129 | — |
| 505 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 506 | AccuRadio | `com.slipstream.accuradio` | 7 | #86 | — |
| 507 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 7 | #278 | — |
| 508 | Alta Daily: Digital AI Closet | `com.alta` | 7 | #218 | — |
| 509 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 510 | Bluetooth Keyboard & Mouse | `io.appground.blek` | 7 | #134 | — |
| 511 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 512 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 513 | Deezer | `deezer.android.app` | 7 | #8 | — |
| 514 | Disney+ | `com.disney.disneyplus` | 7 | #120 | — |
| 515 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 516 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 517 | Find Me Gluten Free | `com.fmgf.free` | 7 | #454 | — |
| 518 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 7 | #528 | — |
| 519 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 520 | Google Chrome | `com.android.chrome` | 7 | #256 | — |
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
| 532 | MusWall: Music Album Wallpaper | `com.automan.albumwallpaper` | 7 | #1328 | — |
| 533 | NetMirror | `app.netmirror.netmirrornew` | 7 | #359 | — |
| 534 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 535 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 536 | PlayStation Family | `com.playstation.ohana.android` | 7 | #181 | — |
| 537 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 538 | PrinterShare | `com.dynamixsoftware.printershare` | 7 | #136 | — |
| 539 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 7 | #219 | — |
| 540 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 541 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 542 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 543 | Speech Recognition & Synthesis | `com.google.android.tts` | 7 | #121 | — |
| 544 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 545 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 546 | Telegram | `org.telegram.messenger` | 7 | #113 | — |
| 547 | TIDAL | `com.aspiro.tidal` | 7 | #9 | — |
| 548 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 7 | #103 | — |
| 549 | Whicons - White Icon Pack | `com.whicons.iconpack` | 7 | #196 | — |
| 550 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 551 | ZEE5 (Android TV) | `com.graymatrix.did` | 7 | #95 | — |
| 552 | DramaBox | `com.storymatrix.drama` | 6 | #21 | — |
| 553 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 554 | Facebook Lite | `com.facebook.lite` | 6 | #4 | — |
| 555 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 6 | #1083 | ran |
| 556 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 557 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 558 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 559 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 560 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 561 | McDonald's | `com.mcdonalds.mobileapp` | 6 | #209 | — |
| 562 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
| 563 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 564 | Prime Video | `com.amazon.avod.thirdpartyclient` | 6 | #101 | — |
| 565 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 566 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 567 | Save, earn, thrive with TOTUM | `com.totum.student` | 6 | #38 | — |
| 568 | Score! Hero | `com.firsttouchgames.story` | 6 | #665 | — |
| 569 | Skool | `com.skool.skoolcommunities` | 6 | #88 | — |
| 570 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 571 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 572 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 573 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 574 | UNO | `com.matteljv.uno` | 6 | #995 | ran |
| 575 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 576 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 6 | #79 | — |
| 577 | Yandex Music | `ru.yandex.music` | 6 | #16 | — |
| 578 | 1DM+ | `idm.internet.download.manager.plus` | 5 | #7 | — |
| 579 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 580 | APKMirror Installer | `com.apkmirror.helper.prod` | 5 | #140 | — |
| 581 | atvTools | `dev.vodik7.atvtools` | 5 | #1149 | ran |
| 582 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | — |
| 583 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 584 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 585 | CBS Sports: Live Scores & News | `com.handmark.sportcaster` | 5 | #1321 | — |
| 586 | DramaWave | `com.dramawave.app` | 5 | #115 | — |
| 587 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 588 | Emochi: Chat With Character | `com.flow.mobile` | 5 | #1317 | — |
| 589 | Firefox | `org.mozilla.firefox` | 5 | #1324 | — |
| 590 | Gmail | `com.google.android.gm` | 5 | #5 | — |
| 591 | GoodShort - Short Dramas Hub | `com.newreading.goodreels` | 5 | #1326 | — |
| 592 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 593 | Influenster | `com.influenster` | 5 | #267 | — |
| 594 | INSMART Health | `com.lefu.insmart` | 5 | #170 | — |
| 595 | iPusnas | `mam.reader.ipusnas` | 5 | #595 | — |
| 596 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 597 | JBL Headphones | `jbl.stc.com` | 5 | #240 | — |
| 598 | Kick | `com.kick.mobile` | 5 | #1323 | — |
| 599 | LINE | `jp.naver.line.android` | 5 | #20 | — |
| 600 | MX Player Pro | `com.mxtech.videoplayer.pro` | 5 | #19 | — |
| 601 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 5 | #494 | — |
| 602 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 603 | Ninja Arashi 3 | `com.bpg.ninjaarashi3` | 5 | #18 | — |
| 604 | Opera Browser | `com.opera.browser` | 5 | #1266 | ran |
| 605 | Pattern Health | `health.pattern.android` | 5 | #150 | — |
| 606 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 5 | #437 | — |
| 607 | Pinterest | `com.pinterest` | 5 | #758 | — |
| 608 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 609 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 610 | Screen Translate | `com.spaceship.screen.textcopy` | 5 | #297 | — |
| 611 | Shadow Fight 2 | `com.nekki.shadowfight` | 5 | #1329 | — |
| 612 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 613 | SonyLIV (Android TV) | `com.sonyliv` | 5 | #118 | — |
| 614 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 5 | #201 | — |
| 615 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 616 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 617 | Tomb Raider Reloaded | `com.squareenix.oko` | 5 | #1332 | — |
| 618 | TradingView | `com.tradingview.tradingviewapp` | 5 | #854 | — |
| 619 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 5 | #423 | — |
| 620 | VK Video | `com.vk.vkvideo` | 5 | #3 | — |
| 621 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 5 | #6 | — |
| 622 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 623 | Wink | `com.meitu.wink` | 5 | #31 | — |
| 624 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 625 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 626 | Apple TV | `com.apple.atve.androidtv.appletv` | 4 | #1267 | — |
| 627 | Clip Studio Paint | `jp.co.celsys.clipstudiopaint.googleplay` | 4 | #1336 | — |
| 628 | Coddy | `tech.coddy.coddyapp` | 4 | #104 | — |
| 629 | Google | `com.google.android.googlequicksearchbox` | 4 | #364 | — |
| 630 | Life360 | `com.life360.android.safetymapd` | 4 | #106 | — |
| 631 | MEGA | `mega.privacy.android.app` | 4 | #26 | — |
| 632 | Netflix (Android TV) | `com.netflix.ninja` | 4 | #96 | — |
| 633 | Samsung Keyboard | `com.samsung.android.honeyboard` | 4 | #1221 | — |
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
| 659 | Zedge Wallpapers & Ringtones | `net.zedge.android` | 3 | #1333 | — |
| 660 | Zoom Workplace | `us.zoom.videomeetings` | 3 | #1335 | — |
<!-- AI_PATCH_RANKING_END -->