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
| 1 | Spotify | `com.spotify.music` | 672 | #566 | — |
| 2 | AdGuard VPN — private proxy | `com.adguard.vpn` | 427 | #646 | — |
| 3 | Balatro | `com.playstack.balatro.android` | 254 | #570 | ran |
| 4 | FL Studio Mobile | `com.imageline.FLM` | 244 | #568 | — |
| 5 | DeepL Translate | `com.deepl.mobiletranslator` | 241 | #387 | — |
| 6 | Geometry Dash | `com.robtopx.geometryjump` | 221 | #551 | ran |
| 7 | Steam | `com.valvesoftware.android.steam.community` | 198 | #283 | — |
| 8 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 187 | #487 | — |
| 9 | Google Drive | `com.google.android.apps.docs` | 182 | #273 | — |
| 10 | Signal Private Messenger | `org.thoughtcrime.securesms` | 179 | #379 | — |
| 11 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 175 | #274 | — |
| 12 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 174 | #525 | ran |
| 13 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 170 | #262 | — |
| 14 | TP-Link Tapo | `com.tplink.iot` | 166 | #620 | ran |
| 15 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 161 | #413 | — |
| 16 | Google Translate | `com.google.android.apps.translate` | 158 | #337 | — |
| 17 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 148 | #560 | — |
| 18 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 148 | #427 | — |
| 19 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 147 | #440 | ran |
| 20 | Truecaller | `com.truecaller` | 144 | #369 | — |
| 21 | WhatsApp | `com.whatsapp` | 142 | #500 | — |
| 22 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 139 | #490 | — |
| 23 | Google Lens | `com.google.ar.lens` | 136 | #248 | — |
| 24 | Grindr - Gay Dating & Chat | `com.grindrapp.android` | 133 | #588 | — |
| 25 | Snapseed | `com.niksoftware.snapseed` | 133 | #299 | — |
| 26 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 132 | #355 | — |
| 27 | Blinkit: Groceries & more | `com.grofers.customerapp` | 128 | #630 | — |
| 28 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 118 | #574 | — |
| 29 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 117 | #631 | — |
| 30 | AdGuard Mail & Temp Mail | `com.adguard.email` | 115 | #613 | — |
| 31 | Files by Google | `com.google.android.apps.nbu.files` | 112 | #360 | — |
| 32 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 108 | #402 | — |
| 33 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 107 | #439 | — |
| 34 | Snapchat | `com.snapchat.android` | 104 | #128 | — |
| 35 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 101 | #519 | — |
| 36 | Notion: AI Workspace | `notion.id` | 101 | #290 | — |
| 37 | YouTube Studio | `com.google.android.apps.youtube.creator` | 100 | #391 | — |
| 38 | Dead Cells | `com.playdigious.deadcells.mobile` | 99 | #435 | — |
| 39 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 97 | #397 | — |
| 40 | Character AI: Chat, Talk, Text | `ai.character.app` | 97 | #507 | — |
| 41 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 94 | #241 | — |
| 42 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 93 | #189 | ran |
| 43 | Readest: EPUB & PDF Reader | `com.bilingify.readest` | 91 | #412 | ran |
| 44 | Google Assistant | `com.google.android.apps.googleassistant` | 88 | #233 | — |
| 45 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 88 | #626 | — |
| 46 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 88 | #479 | ran |
| 47 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 87 | #491 | ran |
| 48 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 85 | #495 | ran |
| 49 | Wallpaper Engine | `io.wallpaperengine.weclient` | 84 | #185 | ran |
| 50 | Google Keep - Notes and lists | `com.google.android.keep` | 82 | #272 | — |
| 51 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 81 | #576 | — |
| 52 | Udemy - Online Courses | `com.udemy.android` | 80 | #168 | — |
| 53 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 54 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 76 | #587 | — |
| 55 | Wallpapers | `com.google.android.apps.wallpaper` | 76 | #416 | — |
| 56 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 76 | #597 | — |
| 57 | Zomato: Food Delivery & Dining | `com.application.zomato` | 76 | #628 | — |
| 58 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 74 | #577 | — |
| 59 | Brawl Stars | `com.supercell.brawlstars` | 73 | #425 | — |
| 60 | Google Docs | `com.google.android.apps.docs.editors.docs` | 73 | #252 | — |
| 61 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 62 | Ludo King® | `com.ludo.king` | 71 | #377 | — |
| 63 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 70 | #608 | — |
| 64 | Photoroom: AI Photo & Video | `com.photoroom.app` | 69 | #539 | — |
| 65 | Uber: Rides, eats, hotels | `com.ubercab` | 69 | #346 | — |
| 66 | Google Meet | `com.google.android.apps.tachyon` | 66 | #596 | — |
| 67 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 65 | #314 | — |
| 68 | addy.io | `host.stjin.anonaddy` | 64 | #323 | — |
| 69 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 64 | #538 | — |
| 70 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 63 | #481 | — |
| 71 | Automatic Tag Editor | `com.fillobotto.mp3tagger` | 61 | #372 | — |
| 72 | Getcontact | `app.source.getcontact` | 61 | #634 | — |
| 73 | Kagi | `com.kagi.search` | 61 | #322 | — |
| 74 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 60 | #593 | — |
| 75 | Stumble Guys | `com.kitkagames.fallbuddies` | 60 | #367 | — |
| 76 | Shopee MY: No Shipping Fee | `com.shopee.my` | 59 | #611 | — |
| 77 | Gallery | `com.google.android.apps.photosgo` | 58 | #235 | — |
| 78 | Google Earth | `com.google.earth` | 58 | #245 | — |
| 79 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 58 | #599 | — |
| 80 | Xiaomi Home | `com.xiaomi.smarthome` | 58 | #380 | — |
| 81 | BALL x PIT | `com.devolverdigital.ballxpit` | 56 | #522 | — |
| 82 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 56 | #629 | — |
| 83 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 84 | Coursera: Grow your career | `org.coursera.android` | 54 | #176 | — |
| 85 | Mobolist: Phone Prices & Specs | `com.mobolist` | 54 | #586 | — |
| 86 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 54 | #514 | — |
| 87 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 53 | #433 | — |
| 88 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 53 | #285 | — |
| 89 | Steam Link | `com.valvesoftware.steamlink` | 53 | #284 | — |
| 90 | Canva | `com.canva.editor` | 51 | #471 | — |
| 91 | Google Tasks | `com.google.android.apps.tasks` | 51 | #243 | — |
| 92 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 50 | #524 | — |
| 93 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 50 | #210 | — |
| 94 | KMPlayer - All Video Player | `com.kmplayer` | 50 | #615 | — |
| 95 | Oxford Dictionary & Thesaurus | `com.mobisystems.msdict.embedded.wireless.oxford.dictionaryofenglish` | 50 | #502 | — |
| 96 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 50 | #591 | — |
| 97 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 49 | #506 | — |
| 98 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 48 | #513 | — |
| 99 | Vinted: Shop & sell pre-loved | `fr.vinted` | 48 | #426 | ran |
| 100 | Blitzer.de PRO | `de.blitzer.plus` | 47 | #465 | — |
| 101 | Google Cloud | `com.google.android.apps.cloudconsole` | 47 | #232 | — |
| 102 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 47 | #635 | — |
| 103 | Amazon Kindle: Reading App | `com.amazon.kindle` | 46 | #220 | — |
| 104 | Anker soundcore | `com.oceanwing.soundcore` | 46 | #430 | — |
| 105 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 46 | #499 | — |
| 106 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 107 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 45 | #567 | — |
| 108 | Felicity Music Player (Trial) | `app.simple.felicity` | 44 | #627 | — |
| 109 | Qobuz: Music & Editorial | `com.qobuz.music` | 44 | #419 | — |
| 110 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 43 | #386 | — |
| 111 | Calculator | `com.google.android.calculator` | 43 | #234 | — |
| 112 | Google’s Find Hub | `com.google.android.apps.adm` | 43 | #251 | — |
| 113 | Instant Mail - disposable mail | `com.temporary.email.pro` | 43 | #643 | — |
| 114 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 42 | #342 | — |
| 115 | Aurora Store (gitlab version) | `com.aurora.store` | 41 | #68 | — |
| 116 | Crunchyroll | `com.crunchyroll.crunchyroid` | 41 | #253 | — |
| 117 | Evo Pop | `com.zeptolab.evopop` | 41 | #110 | — |
| 118 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 41 | #622 | — |
| 119 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 41 | #555 | — |
| 120 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 41 | #624 | — |
| 121 | rednote | `com.xingin.xhs` | 41 | #378 | — |
| 122 | 魔法使いの夜 | `com.aniplex.mahoyo` | 41 | #293 | — |
| 123 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 40 | #353 | — |
| 124 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 40 | #155 | — |
| 125 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 39 | #589 | — |
| 126 | Clock | `com.google.android.deskclock` | 39 | #362 | — |
| 127 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 39 | #250 | — |
| 128 | Locus Map Outdoor Navigation | `menion.android.locus` | 39 | #446 | — |
| 129 | Readle: Learn Languages Daily | `com.langster.languages` | 39 | #480 | — |
| 130 | Google Classroom | `com.google.android.apps.classroom` | 38 | #249 | — |
| 131 | METROV Launcher | `com.tuzkituan.metrov` | 38 | #473 | — |
| 132 | Poweramp | `com.maxmpz.audioplayer` | 38 | #28 | — |
| 133 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 38 | #384 | — |
| 134 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 37 | #529 | — |
| 135 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 37 | #45 | — |
| 136 | Grow Empire: Rome | `com.empire.grow.rome` | 37 | #143 | — |
| 137 | HoYoLAB | `com.mihoyo.hoyolab` | 37 | #316 | — |
| 138 | Last.fm | `fm.last.android` | 37 | #308 | — |
| 139 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 37 | #149 | — |
| 140 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 141 | The Catapult | `com.byv.TheCatapult` | 37 | #141 | — |
| 142 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 36 | #648 | — |
| 143 | Indeed Job Search | `com.indeed.android.jobsearch` | 36 | #206 | — |
| 144 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 36 | #406 | — |
| 145 | stats.fm for Spotify | `dev.netlob.spotistats` | 36 | #167 | — |
| 146 | Brain Out®: Can you pass it? | `com.mind.quiz.brain.out` | 35 | #547 | — |
| 147 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 35 | #404 | — |
| 148 | Electrical Calculations | `it.Ettore.calcolielettrici` | 35 | #288 | — |
| 149 | Friday Night Funkin' | `me.funkin.fnf` | 35 | #559 | — |
| 150 | Electrical Cost | `it.Ettore.spesaelettrica` | 34 | #47 | — |
| 151 | VSCO | `com.vsco.cam` | 34 | #29 | — |
| 152 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 33 | #443 | — |
| 153 | MovieBox TV | `com.community.mbox.tv` | 33 | #22 | — |
| 154 | RaiPlay | `it.rainet` | 33 | #459 | — |
| 155 | RaspController | `it.Ettore.raspcontroller` | 33 | #44 | — |
| 156 | Slice & Dice | `com.com.tann.dice` | 33 | #503 | — |
| 157 | SonarFace | `it.ettoregallina.sonarface` | 33 | #42 | — |
| 158 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 33 | #510 | — |
| 159 | zFont 3 - Emoji & Font Changer | `com.htetznaing.zfont2` | 33 | #341 | — |
| 160 | ArduController | `it.Ettore.arducontroller` | 32 | #43 | — |
| 161 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 32 | #557 | — |
| 162 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 32 | #175 | — |
| 163 | HelloTalk - Learn Languages | `com.hellotalk` | 32 | #409 | — |
| 164 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 32 | #46 | — |
| 165 | Meta AI | `com.facebook.stella` | 32 | #109 | — |
| 166 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 32 | #289 | — |
| 167 | Redact: Delete Tweets & Posts | `dev.redact.app` | 32 | #431 | — |
| 168 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 32 | #301 | — |
| 169 | StoryGraph | `com.thestorygraph.thestorygraph` | 32 | #159 | — |
| 170 | Zalo | `com.zing.zalo` | 32 | #116 | — |
| 171 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 172 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 32 | #34 | — |
| 173 | Aloha Browser (Beta) | `com.alohamobile.browser` | 31 | #453 | — |
| 174 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 175 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 31 | #331 | — |
| 176 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 177 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 31 | #492 | — |
| 178 | MAPS.ME: Offline maps GPS Nav | `com.mapswithme.maps.pro` | 31 | #349 | — |
| 179 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 180 | Any.do - To do list & Calendar | `com.anydo` | 30 | #585 | — |
| 181 | ChatGPT | `com.openai.chatgpt` | 30 | #428 | — |
| 182 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 30 | #350 | — |
| 183 | Radio Garden | `com.jonathanpuckey.radiogarden` | 30 | #160 | — |
| 184 | Simply Piano: Learn Piano Fast | `com.joytunes.simplypiano` | 30 | #173 | — |
| 185 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 30 | #370 | — |
| 186 | Airbrush: Face & Photo Editor | `com.magicv.airbrush` | 29 | #537 | — |
| 187 | lares 4.0 | `it.kseniasecurity.lares4` | 29 | #41 | — |
| 188 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 29 | #146 | — |
| 189 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 29 | #147 | — |
| 190 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 29 | #122 | — |
| 191 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 29 | #418 | — |
| 192 | Vice 6 Companion | `com.vice6.companion` | 29 | #298 | — |
| 193 | LightElf | `com.canwin.lightelf` | 28 | #40 | — |
| 194 | Shopee Indonesia | `com.shopee.id` | 28 | #505 | — |
| 195 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 28 | #516 | — |
| 196 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 27 | #520 | — |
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
| 208 | Google Chat | `com.google.android.apps.dynamite` | 26 | #239 | — |
| 209 | Google Go | `com.google.android.apps.searchlite` | 26 | #236 | — |
| 210 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 25 | #469 | — |
| 211 | Bingers: TV & Movie Tracker | `app.bingers` | 25 | #636 | — |
| 212 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 25 | #464 | — |
| 213 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 25 | #496 | — |
| 214 | Google Slides | `com.google.android.apps.docs.editors.slides` | 25 | #244 | — |
| 215 | JioHotstar | `in.startv.hotstar` | 25 | #291 | — |
| 216 | Nintendo Switch App | `com.nintendo.znca` | 25 | #184 | — |
| 217 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 25 | #254 | — |
| 218 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 25 | #174 | ran |
| 219 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 24 | #606 | — |
| 220 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 221 | Fable: Track & Discuss Books | `co.fable.fable` | 24 | #203 | — |
| 222 | MovieBox | `com.community.oneroom` | 24 | #1331 | — |
| 223 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 24 | #590 | — |
| 224 | OldRoll - Vintage Film Camera | `com.accordion.analogcam` | 24 | #602 | — |
| 225 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 24 | #515 | — |
| 226 | V380 Pro | `com.macrovideo.v380pro` | 24 | #488 | — |
| 227 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 24 | #229 | — |
| 228 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 23 | #401 | — |
| 229 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 23 | #501 | — |
| 230 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 231 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 23 | #509 | — |
| 232 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 23 | #307 | — |
| 233 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 23 | #92 | — |
| 234 | Starbucks | `com.starbucks.mobilecard` | 23 | #616 | — |
| 235 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 22 | #511 | — |
| 236 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 22 | #508 | — |
| 237 | Link to Windows | `com.microsoft.appmanager` | 22 | #125 | — |
| 238 | Microsoft Authenticator | `com.azure.authenticator` | 22 | #133 | — |
| 239 | Microsoft Translator | `com.microsoft.translator` | 22 | #188 | — |
| 240 | Samsung Members | `com.samsung.android.voc` | 22 | #228 | — |
| 241 | Widget Pro | `com.ayman.widget` | 22 | #598 | — |
| 242 | eFHUB™ 27 | `com.nova.peshub22` | 21 | #543 | — |
| 243 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 21 | #414 | — |
| 244 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 21 | #383 | — |
| 245 | Mango Languages Learning | `com.mango.android` | 21 | #410 | — |
| 246 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 21 | #526 | — |
| 247 | Plato: Fun Multiplayer Games | `com.plato.android` | 21 | #530 | — |
| 248 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 21 | #225 | — |
| 249 | Shopee: Mua Sắm Online | `com.shopee.vn` | 21 | #303 | — |
| 250 | Zero Cleaner: clear cache | `com.redsoft.zerocleaner` | 21 | #452 | — |
| 251 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 20 | #485 | — |
| 252 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 20 | #434 | — |
| 253 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 20 | #470 | — |
| 254 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 20 | #260 | — |
| 255 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 20 | #309 | — |
| 256 | mymind | `com.mymind.access` | 20 | #304 | — |
| 257 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 20 | #345 | — |
| 258 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 259 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
| 260 | Google Family Link | `com.google.android.apps.kids.familylink` | 19 | #247 | — |
| 261 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 19 | #237 | — |
| 262 | Moises: The Musician's AI App | `ai.moises` | 19 | #139 | — |
| 263 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 264 | UNiDAYS: Student Coupons | `com.myunidays` | 19 | #637 | — |
| 265 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 19 | #14 | — |
| 266 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 19 | #451 | — |
| 267 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 268 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 18 | #330 | — |
| 269 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 18 | #546 | — |
| 270 | Forest: Stay Focused | `cc.forestapp` | 18 | #295 | — |
| 271 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 18 | #224 | — |
| 272 | Homescapes | `com.playrix.homescapes` | 18 | #343 | — |
| 273 | italki: learn any language | `com.italki.app` | 18 | #270 | — |
| 274 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 275 | Netto plus | `com.valuephone.vpnetto` | 18 | #373 | — |
| 276 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 18 | #361 | — |
| 277 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 278 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 18 | #398 | — |
| 279 | Preply: Language lessons | `com.preply` | 18 | #212 | — |
| 280 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 18 | #57 | — |
| 281 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 18 | #32 | — |
| 282 | Carrion | `com.devolverdigital.carrion` | 17 | #497 | — |
| 283 | Chord ai - learn any song | `com.chordai` | 17 | #456 | — |
| 284 | Cookie Clicker | `org.dashnet.cookieclicker` | 17 | #572 | — |
| 285 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 17 | #450 | — |
| 286 | HiNative - Language Learning | `com.lang8.hinative` | 17 | #204 | — |
| 287 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 288 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 17 | #447 | — |
| 289 | Remote Gamepad | `com.remotegamepad` | 17 | #594 | — |
| 290 | Apple Music | `com.apple.android.music` | 16 | #1334 | — |
| 291 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 292 | Falou - Fast language learning | `com.moymer.falou` | 16 | #80 | — |
| 293 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 16 | #332 | — |
| 294 | Kik — Messaging & Chat App | `kik.android` | 16 | #457 | — |
| 295 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 16 | #258 | — |
| 296 | SHEIN-Shopping Online | `com.zzkko` | 16 | #392 | — |
| 297 | Stimuler AI: English Fluency | `com.stimuler` | 16 | #478 | — |
| 298 | Too Good To Go: End Food Waste | `com.app.tgtg` | 16 | #158 | — |
| 299 | Whering:Digital Closet Stylist | `com.whering.app` | 16 | #483 | — |
| 300 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 16 | #99 | — |
| 301 | AppKiller: close apps | `com.redsoft.appkiller` | 15 | #394 | — |
| 302 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 303 | Google Messages | `com.google.android.apps.messaging` | 15 | #108 | — |
| 304 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 15 | #381 | — |
| 305 | Shopee: Black Friday 2026 | `com.shopee.br` | 15 | #468 | — |
| 306 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 15 | #328 | — |
| 307 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 308 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 15 | #518 | — |
| 309 | WEBTOON | `com.naver.linewebtoon` | 15 | #324 | — |
| 310 | AlfredCamera Home Security app | `com.ivuu` | 14 | #441 | — |
| 311 | Atoms - from Atomic Habits | `app.getatoms.android` | 14 | #198 | — |
| 312 | Calculator | `com.miui.calculator` | 14 | #438 | — |
| 313 | DuoCards - Vocabulary Builder | `com.duocards.app` | 14 | #407 | — |
| 314 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 315 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 14 | #366 | — |
| 316 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 317 | Grok | `ai.x.grok` | 14 | #338 | — |
| 318 | Hik-Connect - for End User | `com.connect.enduser` | 14 | #36 | — |
| 319 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 14 | #461 | — |
| 320 | Meta Horizon | `com.oculus.twilight` | 14 | #335 | — |
| 321 | Music Speed Changer | `com.smp.musicspeed` | 14 | #542 | — |
| 322 | Oura | `com.ouraring.oura` | 14 | #163 | — |
| 323 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 324 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 14 | #311 | — |
| 325 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 14 | #318 | — |
| 326 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 13 | #403 | — |
| 327 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 13 | #69 | — |
| 328 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 13 | #292 | — |
| 329 | Compress Image Size KB MB | `com.iloveimg` | 13 | #321 | — |
| 330 | Educato: Exam Prep & Study | `com.educato.educato` | 13 | #313 | — |
| 331 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 13 | #312 | — |
| 332 | German Dictionary for Learners | `de.verbformen.app` | 13 | #463 | — |
| 333 | Home Connect | `com.bshg.homeconnect.android.release` | 13 | #37 | — |
| 334 | JioGames: Play Cloud Games | `com.jio.jiogames` | 13 | #161 | — |
| 335 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 13 | #614 | — |
| 336 | My Stocks Portfolio | `co.peeksoft.stocks` | 13 | #647 | — |
| 337 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 13 | #432 | — |
| 338 | Resplash - Wallpapers | `com.b_lam.resplash` | 13 | #415 | — |
| 339 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 13 | #259 | — |
| 340 | Samsung Sound | `com.sec.android.av.samsungsound` | 13 | #223 | — |
| 341 | Samsung Theme Park | `com.samsung.android.themedesigner` | 13 | #54 | — |
| 342 | Speak: Language Learning | `com.selabs.speak` | 13 | #78 | — |
| 343 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 13 | #583 | — |
| 344 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 345 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 346 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 12 | #399 | — |
| 347 | Anonymous Chat / AnonChat | `io.anonchat` | 12 | #336 | — |
| 348 | BBC Weather | `bbc.mobile.weather` | 12 | #171 | — |
| 349 | Bubble Screen Translate | `com.niven.translator` | 12 | #393 | — |
| 350 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 351 | Digital Wellbeing | `com.samsung.android.wellbeing` | 12 | #65 | — |
| 352 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 12 | #33 | — |
| 353 | EWA: Learn Languages | `com.ewa.ewaapp` | 12 | #444 | — |
| 354 | Financial Times: Business News | `com.ft.news` | 12 | #556 | — |
| 355 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 356 | Minecraft | `com.mojang.minecraftpe` | 12 | #102 | — |
| 357 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 358 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 12 | #517 | — |
| 359 | Nice Catch | `com.samsung.android.app.goodcatch` | 12 | #56 | — |
| 360 | Samsung Cloud | `com.samsung.android.scloud` | 12 | #64 | — |
| 361 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 12 | #48 | — |
| 362 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 12 | #66 | — |
| 363 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 364 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 365 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 366 | YouTube for Android TV | `com.google.android.youtube.tv` | 12 | #130 | — |
| 367 | AMap Global | `com.autonavi.minimap` | 11 | #310 | — |
| 368 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 369 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 370 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 11 | #532 | — |
| 371 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 11 | #605 | — |
| 372 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 11 | #385 | — |
| 373 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 374 | Display Assistant | `com.samsung.android.displayassistant` | 11 | #51 | — |
| 375 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 376 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 11 | #633 | — |
| 377 | HeeSay: LGBTQ+ Community | `com.blued.international` | 11 | #562 | — |
| 378 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 379 | Learn Languages with Music | `com.elasthink.lyricstraining` | 11 | #199 | — |
| 380 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 11 | #540 | — |
| 381 | Node Motion | `com.shallwaystudio.nodemotion` | 11 | #449 | — |
| 382 | Pitch Trainer - Ear Training | `com.eartraining.pitchtrainer` | 11 | #462 | — |
| 383 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 11 | #230 | — |
| 384 | Samsung Accessory Service | `com.samsung.accessory` | 11 | #226 | — |
| 385 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 11 | #55 | — |
| 386 | Samsung Food: Meal Planner | `com.foodient.whisk` | 11 | #354 | — |
| 387 | Samsung Music | `com.sec.android.app.music` | 11 | #242 | — |
| 388 | Samsung NotiStar | `com.samsung.systemui.notilus` | 11 | #52 | — |
| 389 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 390 | Speak English with Loora AI | `com.loora.app` | 11 | #347 | — |
| 391 | Sprechübung | `ai.englishcoach.intensiv` | 11 | #523 | — |
| 392 | Vigloo - Premier Short Dramas | `com.vigloo` | 11 | #652 | — |
| 393 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 11 | #553 | — |
| 394 | VNeID | `com.vnid` | 11 | #294 | — |
| 395 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 10 | #390 | — |
| 396 | Air Explorer | `com.mobile.airexplorer` | 10 | #992 | ran |
| 397 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 10 | #84 | — |
| 398 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 10 | #53 | — |
| 399 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 10 | #571 | — |
| 400 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 401 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 402 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 403 | Ethaf إتحاف | `com.ASC.Ethaaf` | 10 | #202 | — |
| 404 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 405 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 406 | Glovo: Food & Grocery Delivery | `com.glovo` | 10 | #340 | — |
| 407 | HBO Max | `com.wbd.hbomax` | 10 | #126 | — |
| 408 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 409 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 410 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 10 | #400 | — |
| 411 | Metronome Beats | `com.andymstone.metronome` | 10 | #448 | — |
| 412 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 413 | PS Remote Play | `com.playstation.remoteplay` | 10 | #182 | — |
| 414 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 10 | #180 | — |
| 415 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 10 | #333 | — |
| 416 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 10 | #554 | — |
| 417 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 418 | Samsung News | `com.samsung.android.app.spage` | 10 | #39 | — |
| 419 | Samsung Routines + | `com.samsung.android.app.routineplus` | 10 | #50 | — |
| 420 | Suno | `com.suno.android` | 10 | #123 | — |
| 421 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 10 | #498 | — |
| 422 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 10 | #474 | — |
| 423 | Tinder | `com.tinder` | 10 | #1330 | — |
| 424 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 425 | Waze | `com.waze` | 10 | #114 | — |
| 426 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 427 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 428 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 9 | #358 | — |
| 429 | Al Quran Indonesia | `com.andi.alquran.id` | 9 | #477 | — |
| 430 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 431 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 432 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 433 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 434 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 435 | Depop - Buy & Sell Clothes | `com.depop` | 9 | #565 | — |
| 436 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 9 | #623 | — |
| 437 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 9 | #442 | — |
| 438 | Expressive Island | `app.expressiveisland` | 9 | #1322 | — |
| 439 | F-Droid | `org.fdroid.fdroid` | 9 | #35 | — |
| 440 | Govee Home | `com.govee.home` | 9 | #277 | — |
| 441 | Gumtree – Buy & Sell | `com.gumtree.android` | 9 | #216 | — |
| 442 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 443 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 9 | #71 | — |
| 444 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 445 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 446 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 447 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | ran |
| 448 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 449 | PaperKnife Plus - PDF Editor | `paperknife.plus` | 9 | #75 | — |
| 450 | Pentastic | `com.samsung.android.pentastic` | 9 | #67 | — |
| 451 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 452 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 9 | #601 | — |
| 453 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 9 | #179 | — |
| 454 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 9 | #63 | — |
| 455 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 456 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 457 | Root: Community Chat & Voice | `com.rootapp.mobile` | 9 | #422 | — |
| 458 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 459 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 460 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 461 | Shuffles by Pinterest | `com.pinterest.shuffles` | 9 | #420 | — |
| 462 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 9 | #580 | — |
| 463 | Tapas – Comics and Novels | `com.tapastic` | 9 | #83 | — |
| 464 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 465 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 9 | #667 | ran |
| 466 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 9 | #429 | — |
| 467 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 468 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 469 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 8 | #278 | — |
| 470 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 471 | BandLab | `com.bandlab.bandlab` | 8 | #76 | — |
| 472 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 8 | #371 | — |
| 473 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 474 | Bumble | `com.bumble.app` | 8 | #25 | — |
| 475 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 476 | Dunk Shot | `com.ketchapp.dunkshot` | 8 | #625 | — |
| 477 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 478 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 8 | #255 | — |
| 479 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 480 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 481 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 482 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 8 | #263 | — |
| 483 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 8 | #91 | — |
| 484 | Mapy.com | `cz.seznam.mapy` | 8 | #287 | — |
| 485 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 8 | #334 | — |
| 486 | MyJio: For Everything Jio | `com.jio.myjio` | 8 | #325 | — |
| 487 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 8 | #344 | — |
| 488 | Nest | `com.nest.android` | 8 | #279 | — |
| 489 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 490 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 491 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 8 | #73 | — |
| 492 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 8 | #219 | — |
| 493 | Randonautica | `com.randonautica.app` | 8 | #296 | — |
| 494 | Samsung Tips | `com.samsung.android.app.tips` | 8 | #59 | — |
| 495 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 496 | Telegram | `org.telegram.messenger` | 8 | #113 | — |
| 497 | TeraBox | `com.dubox.drive` | 8 | #98 | — |
| 498 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 8 | #87 | — |
| 499 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 500 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 8 | #10 | — |
| 501 | Veicolo | `it.talimac.veicolo` | 8 | #1314 | ran |
| 502 | Voidpet Garden: Mental Health | `com.voidpet` | 8 | #90 | — |
| 503 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 8 | #376 | — |
| 504 | Yoga \| Down Dog | `com.downdogapp` | 8 | #618 | — |
| 505 | YouTube TV | `com.google.android.apps.youtube.unplugged` | 8 | #129 | — |
| 506 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 507 | AccuRadio | `com.slipstream.accuradio` | 7 | #86 | — |
| 508 | Alta Daily: Digital AI Closet | `com.alta` | 7 | #218 | — |
| 509 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 510 | Bluetooth Keyboard & Mouse | `io.appground.blek` | 7 | #134 | — |
| 511 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 512 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 513 | Deezer | `deezer.android.app` | 7 | #8 | — |
| 514 | Disney+ | `com.disney.disneyplus` | 7 | #120 | — |
| 515 | DramaBox | `com.storymatrix.drama` | 7 | #21 | — |
| 516 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 517 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 518 | Find Me Gluten Free | `com.fmgf.free` | 7 | #454 | — |
| 519 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 7 | #528 | — |
| 520 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 521 | Google Chrome | `com.android.chrome` | 7 | #256 | — |
| 522 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | — |
| 523 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 7 | #642 | — |
| 524 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 525 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 526 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 527 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 7 | #194 | — |
| 528 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 529 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 530 | Masterstrap | `com.masterstrap.app` | 7 | #666 | — |
| 531 | McDonald's | `com.mcdonalds.mobileapp` | 7 | #209 | — |
| 532 | Mealbird: Macro Meal Planner | `app.mealbird` | 7 | #395 | — |
| 533 | MusWall: Music Album Wallpaper | `com.automan.albumwallpaper` | 7 | #1328 | — |
| 534 | NetMirror | `app.netmirror.netmirrornew` | 7 | #359 | — |
| 535 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 536 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 537 | PlayStation Family | `com.playstation.ohana.android` | 7 | #181 | — |
| 538 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 539 | PrinterShare | `com.dynamixsoftware.printershare` | 7 | #136 | — |
| 540 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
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
| 553 | Facebook Lite | `com.facebook.lite` | 6 | #4 | — |
| 554 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 6 | #1083 | ran |
| 555 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 556 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 557 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 558 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 559 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 560 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
| 561 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 562 | Prime Video | `com.amazon.avod.thirdpartyclient` | 6 | #101 | — |
| 563 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 564 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 565 | Save, earn, thrive with TOTUM | `com.totum.student` | 6 | #38 | — |
| 566 | Skool | `com.skool.skoolcommunities` | 6 | #88 | — |
| 567 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 568 | The Hindu: India & World News | `com.mobstac.thehindu` | 6 | #351 | — |
| 569 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 570 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 571 | UNO | `com.matteljv.uno` | 6 | #995 | ran |
| 572 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 573 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 6 | #79 | — |
| 574 | Yandex Music | `ru.yandex.music` | 6 | #16 | — |
| 575 | 1DM+ | `idm.internet.download.manager.plus` | 5 | #7 | — |
| 576 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 577 | APKMirror Installer | `com.apkmirror.helper.prod` | 5 | #140 | — |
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
| 595 | Kick | `com.kick.mobile` | 5 | #1323 | — |
| 596 | Life360 | `com.life360.android.safetymapd` | 5 | #106 | — |
| 597 | LINE | `jp.naver.line.android` | 5 | #20 | — |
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
| 608 | Screen Translate | `com.spaceship.screen.textcopy` | 5 | #297 | — |
| 609 | Shadow Fight 2 | `com.nekki.shadowfight` | 5 | #1329 | — |
| 610 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 611 | SonyLIV (Android TV) | `com.sonyliv` | 5 | #118 | — |
| 612 | SoundCloud | `com.soundcloud.android` | 5 | #1337 | — |
| 613 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 5 | #201 | — |
| 614 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 615 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 616 | Tomb Raider Reloaded | `com.squareenix.oko` | 5 | #1332 | — |
| 617 | TradingView | `com.tradingview.tradingviewapp` | 5 | #854 | — |
| 618 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 5 | #423 | — |
| 619 | VK Video | `com.vk.vkvideo` | 5 | #3 | — |
| 620 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 5 | #6 | — |
| 621 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 622 | Wink | `com.meitu.wink` | 5 | #31 | — |
| 623 | Yanosik | `pl.neptis.yanosik.mobi.android` | 5 | #1320 | — |
| 624 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 625 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 626 | Apple TV | `com.apple.atve.androidtv.appletv` | 4 | #1267 | — |
| 627 | Clip Studio Paint | `jp.co.celsys.clipstudiopaint.googleplay` | 4 | #1336 | — |
| 628 | Coddy | `tech.coddy.coddyapp` | 4 | #104 | — |
| 629 | Google | `com.google.android.googlequicksearchbox` | 4 | #364 | — |
| 630 | Hinge | `co.hinge.app` | 4 | #1319 | — |
| 631 | MEGA | `mega.privacy.android.app` | 4 | #26 | — |
| 632 | Netflix (Android TV) | `com.netflix.ninja` | 4 | #96 | — |
| 633 | Pdb | `pdb.app` | 4 | #11 | — |
| 634 | Samsung Keyboard | `com.samsung.android.honeyboard` | 4 | #1221 | — |
| 635 | ScreenZen | `com.screenzen` | 4 | #127 | — |
| 636 | Spotify (TV) | `com.spotify.tv.android` | 4 | #112 | — |
| 637 | Stick War: Legacy | `com.maxgames.stickwarlegacy` | 4 | #1313 | ran |
| 638 | Stremio Android TV | `com.stremio.one` | 4 | #105 | — |
| 639 | Video Player All Format | `video.player.videoplayer` | 4 | #1174 | — |
| 640 | All Video Downloader & Ace Player | `videoplayer.videodownloader.downloader` | 3 | #1315 | ran |
| 641 | Android Auto | `com.google.android.projection.gearhead` | 3 | #15 | — |
| 642 | Anghami | `com.anghami` | 3 | #131 | — |
| 643 | Angry Birds 2 | `com.rovio.baba` | 3 | #991 | — |
| 644 | BitLife | `com.candywriter.bitlife` | 3 | #1338 | — |
| 645 | CamScanner | `com.intsig.camscanner` | 3 | #100 | — |
| 646 | Cronometer | `com.cronometer.android.gold` | 3 | #30 | — |
| 647 | Flipkart | `com.flipkart.android` | 3 | #363 | — |
| 648 | LinkedIn | `com.linkedin.android` | 3 | #1325 | — |
| 649 | My Talking Tom 2 | `com.outfit7.mytalkingtom2` | 3 | #1002 | ran |
| 650 | Niagara Launcher | `bitpit.launcher` | 3 | #901 | — |
| 651 | Plague Inc. | `com.miniclip.plagueinc` | 3 | #807 | — |
| 652 | Proton Pass | `proton.android.pass` | 3 | #1318 | — |
| 653 | ReadEra | `org.readera` | 3 | #119 | — |
| 654 | Samsung Notes | `com.samsung.android.app.notes` | 3 | #107 | — |
| 655 | Sensu | `com.piyush.pie` | 3 | #759 | — |
| 656 | VKontakte | `com.vkontakte.android` | 3 | #1327 | — |
| 657 | YouTube VR | `com.google.android.apps.youtube.vr.oculus` | 3 | #27 | — |
| 658 | Zedge Wallpapers & Ringtones | `net.zedge.android` | 3 | #1333 | — |
| 659 | Zoom Workplace | `us.zoom.videomeetings` | 3 | #1335 | — |
<!-- AI_PATCH_RANKING_END -->