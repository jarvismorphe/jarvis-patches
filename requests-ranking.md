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
| 2 | AdGuard VPN — private proxy | `com.adguard.vpn` | 425 | #646 | — |
| 3 | 8 Ball Pool | `com.miniclip.eightballpool` | 277 | #482 | — |
| 4 | Balatro | `com.playstack.balatro.android` | 250 | #570 | ran |
| 5 | FL Studio Mobile | `com.imageline.FLM` | 241 | #568 | — |
| 6 | DeepL Translate | `com.deepl.mobiletranslator` | 239 | #387 | — |
| 7 | Geometry Dash | `com.robtopx.geometryjump` | 219 | #551 | ran |
| 8 | Steam | `com.valvesoftware.android.steam.community` | 197 | #283 | — |
| 9 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 187 | #487 | — |
| 10 | Google Drive | `com.google.android.apps.docs` | 180 | #273 | — |
| 11 | Signal Private Messenger | `org.thoughtcrime.securesms` | 176 | #379 | — |
| 12 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 174 | #274 | — |
| 13 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 173 | #525 | ran |
| 14 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 170 | #262 | — |
| 15 | TP-Link Tapo | `com.tplink.iot` | 166 | #620 | ran |
| 16 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 161 | #413 | — |
| 17 | Google Translate | `com.google.android.apps.translate` | 158 | #337 | — |
| 18 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 148 | #427 | — |
| 19 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 146 | #560 | — |
| 20 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 146 | #440 | ran |
| 21 | Truecaller | `com.truecaller` | 144 | #369 | — |
| 22 | WhatsApp | `com.whatsapp` | 139 | #500 | — |
| 23 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 138 | #490 | — |
| 24 | Google Lens | `com.google.ar.lens` | 134 | #248 | — |
| 25 | BitLife - Life Simulator | `com.candywriter.bitlife` | 133 | #512 | — |
| 26 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 132 | #355 | — |
| 27 | Snapseed | `com.niksoftware.snapseed` | 132 | #299 | — |
| 28 | Grindr - Gay Dating & Chat | `com.grindrapp.android` | 130 | #588 | — |
| 29 | Blinkit: Groceries & more | `com.grofers.customerapp` | 128 | #630 | — |
| 30 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 117 | #631 | — |
| 31 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 116 | #574 | — |
| 32 | AdGuard Mail & Temp Mail | `com.adguard.email` | 115 | #613 | — |
| 33 | Files by Google | `com.google.android.apps.nbu.files` | 111 | #360 | — |
| 34 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 108 | #402 | — |
| 35 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 107 | #439 | — |
| 36 | Snapchat | `com.snapchat.android` | 104 | #128 | — |
| 37 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 101 | #519 | — |
| 38 | Notion: AI Workspace | `notion.id` | 100 | #290 | — |
| 39 | YouTube Studio | `com.google.android.apps.youtube.creator` | 100 | #391 | — |
| 40 | Dead Cells | `com.playdigious.deadcells.mobile` | 99 | #435 | — |
| 41 | Character AI: Chat, Talk, Text | `ai.character.app` | 97 | #507 | — |
| 42 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 96 | #397 | — |
| 43 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 94 | #241 | — |
| 44 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 93 | #189 | ran |
| 45 | Google Assistant | `com.google.android.apps.googleassistant` | 88 | #233 | — |
| 46 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 88 | #626 | — |
| 47 | Readest: EPUB & PDF Reader | `com.bilingify.readest` | 87 | #412 | ran |
| 48 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 87 | #491 | ran |
| 49 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 85 | #495 | ran |
| 50 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 85 | #479 | ran |
| 51 | Wallpaper Engine | `io.wallpaperengine.weclient` | 84 | #185 | ran |
| 52 | Google Keep - Notes and lists | `com.google.android.keep` | 81 | #272 | — |
| 53 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 80 | #576 | — |
| 54 | Udemy - Online Courses | `com.udemy.android` | 79 | #168 | — |
| 55 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | ran |
| 56 | Wallpapers | `com.google.android.apps.wallpaper` | 76 | #416 | — |
| 57 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 76 | #597 | — |
| 58 | Zomato: Food Delivery & Dining | `com.application.zomato` | 76 | #628 | — |
| 59 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 74 | #577 | — |
| 60 | Brawl Stars | `com.supercell.brawlstars` | 73 | #425 | — |
| 61 | Google Docs | `com.google.android.apps.docs.editors.docs` | 73 | #252 | — |
| 62 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 73 | #587 | — |
| 63 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 64 | Ludo King® | `com.ludo.king` | 70 | #377 | — |
| 65 | Photoroom: AI Photo & Video | `com.photoroom.app` | 69 | #539 | — |
| 66 | Uber: Rides, eats, hotels | `com.ubercab` | 69 | #346 | — |
| 67 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 68 | #608 | — |
| 68 | Google Meet | `com.google.android.apps.tachyon` | 66 | #596 | — |
| 69 | addy.io | `host.stjin.anonaddy` | 64 | #323 | — |
| 70 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 64 | #538 | — |
| 71 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 64 | #314 | — |
| 72 | Automatic Tag Editor | `com.fillobotto.mp3tagger` | 61 | #372 | — |
| 73 | Getcontact | `app.source.getcontact` | 61 | #634 | — |
| 74 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 60 | #481 | — |
| 75 | Kagi | `com.kagi.search` | 60 | #322 | — |
| 76 | Stumble Guys | `com.kitkagames.fallbuddies` | 60 | #367 | — |
| 77 | Shopee MY: No Shipping Fee | `com.shopee.my` | 59 | #611 | — |
| 78 | Gallery | `com.google.android.apps.photosgo` | 58 | #235 | — |
| 79 | Google Earth | `com.google.earth` | 58 | #245 | — |
| 80 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 58 | #599 | — |
| 81 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 57 | #593 | — |
| 82 | Xiaomi Home | `com.xiaomi.smarthome` | 57 | #380 | — |
| 83 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 56 | #629 | — |
| 84 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 85 | Mobolist: Phone Prices & Specs | `com.mobolist` | 54 | #586 | — |
| 86 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 54 | #514 | — |
| 87 | BALL x PIT | `com.devolverdigital.ballxpit` | 53 | #522 | — |
| 88 | Coursera: Grow your career | `org.coursera.android` | 53 | #176 | — |
| 89 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 53 | #285 | — |
| 90 | Steam Link | `com.valvesoftware.steamlink` | 53 | #284 | — |
| 91 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 52 | #433 | — |
| 92 | Canva | `com.canva.editor` | 51 | #471 | — |
| 93 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 50 | #210 | — |
| 94 | Google Tasks | `com.google.android.apps.tasks` | 50 | #243 | — |
| 95 | KMPlayer - All Video Player | `com.kmplayer` | 50 | #615 | — |
| 96 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 50 | #591 | — |
| 97 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 49 | #524 | — |
| 98 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 49 | #506 | — |
| 99 | Oxford Dictionary & Thesaurus | `com.mobisystems.msdict.embedded.wireless.oxford.dictionaryofenglish` | 49 | #502 | — |
| 100 | Vinted: Shop & sell pre-loved | `fr.vinted` | 48 | #426 | ran |
| 101 | Blitzer.de PRO | `de.blitzer.plus` | 47 | #465 | — |
| 102 | Google Cloud | `com.google.android.apps.cloudconsole` | 47 | #232 | — |
| 103 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 47 | #635 | — |
| 104 | Amazon Kindle: Reading App | `com.amazon.kindle` | 46 | #220 | — |
| 105 | Anker soundcore | `com.oceanwing.soundcore` | 46 | #430 | — |
| 106 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 107 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 45 | #567 | — |
| 108 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 45 | #513 | — |
| 109 | Felicity Music Player (Trial) | `app.simple.felicity` | 44 | #627 | — |
| 110 | Google’s Find Hub | `com.google.android.apps.adm` | 44 | #251 | — |
| 111 | Qobuz: Music & Editorial | `com.qobuz.music` | 44 | #419 | — |
| 112 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 43 | #386 | — |
| 113 | Calculator | `com.google.android.calculator` | 43 | #234 | — |
| 114 | Instant Mail - disposable mail | `com.temporary.email.pro` | 43 | #643 | — |
| 115 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 43 | #499 | — |
| 116 | Evo Pop | `com.zeptolab.evopop` | 41 | #110 | — |
| 117 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 41 | #622 | — |
| 118 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 41 | #342 | — |
| 119 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 41 | #555 | — |
| 120 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 41 | #624 | — |
| 121 | rednote | `com.xingin.xhs` | 41 | #378 | — |
| 122 | Aurora Store (gitlab version) | `com.aurora.store` | 40 | #68 | — |
| 123 | Crunchyroll | `com.crunchyroll.crunchyroid` | 40 | #253 | — |
| 124 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 40 | #353 | — |
| 125 | 魔法使いの夜 | `com.aniplex.mahoyo` | 40 | #293 | — |
| 126 | Locus Map Outdoor Navigation | `menion.android.locus` | 39 | #446 | — |
| 127 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 39 | #155 | — |
| 128 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 38 | #589 | — |
| 129 | Clock | `com.google.android.deskclock` | 38 | #362 | — |
| 130 | Google Classroom | `com.google.android.apps.classroom` | 38 | #249 | — |
| 131 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 38 | #250 | — |
| 132 | METROV Launcher | `com.tuzkituan.metrov` | 38 | #473 | — |
| 133 | Poweramp | `com.maxmpz.audioplayer` | 38 | #28 | — |
| 134 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 38 | #384 | — |
| 135 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 37 | #529 | — |
| 136 | Grow Empire: Rome | `com.empire.grow.rome` | 37 | #143 | — |
| 137 | HoYoLAB | `com.mihoyo.hoyolab` | 37 | #316 | — |
| 138 | Last.fm | `fm.last.android` | 37 | #308 | — |
| 139 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 37 | #149 | — |
| 140 | Readle: Learn Languages Daily | `com.langster.languages` | 37 | #480 | — |
| 141 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 142 | The Catapult | `com.byv.TheCatapult` | 37 | #141 | — |
| 143 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 36 | #45 | — |
| 144 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 36 | #648 | — |
| 145 | Indeed Job Search | `com.indeed.android.jobsearch` | 36 | #206 | — |
| 146 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 36 | #406 | — |
| 147 | stats.fm for Spotify | `dev.netlob.spotistats` | 36 | #167 | — |
| 148 | Brain Out®: Can you pass it? | `com.mind.quiz.brain.out` | 35 | #547 | — |
| 149 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 35 | #404 | — |
| 150 | Electrical Calculations | `it.Ettore.calcolielettrici` | 35 | #288 | — |
| 151 | Friday Night Funkin' | `me.funkin.fnf` | 35 | #559 | — |
| 152 | Electrical Cost | `it.Ettore.spesaelettrica` | 34 | #47 | — |
| 153 | VSCO | `com.vsco.cam` | 34 | #29 | — |
| 154 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 33 | #443 | — |
| 155 | MovieBox TV | `com.community.mbox.tv` | 33 | #22 | — |
| 156 | RaiPlay | `it.rainet` | 33 | #459 | — |
| 157 | RaspController | `it.Ettore.raspcontroller` | 33 | #44 | — |
| 158 | Slice & Dice | `com.com.tann.dice` | 33 | #503 | — |
| 159 | SonarFace | `it.ettoregallina.sonarface` | 33 | #42 | — |
| 160 | zFont 3 - Emoji & Font Changer | `com.htetznaing.zfont2` | 33 | #341 | — |
| 161 | ArduController | `it.Ettore.arducontroller` | 32 | #43 | — |
| 162 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 32 | #557 | — |
| 163 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 32 | #175 | — |
| 164 | HelloTalk - Learn Languages | `com.hellotalk` | 32 | #409 | — |
| 165 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 32 | #46 | — |
| 166 | Meta AI | `com.facebook.stella` | 32 | #109 | — |
| 167 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 32 | #289 | — |
| 168 | Redact: Delete Tweets & Posts | `dev.redact.app` | 32 | #431 | — |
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
| 182 | Radio Garden | `com.jonathanpuckey.radiogarden` | 30 | #160 | — |
| 183 | StoryGraph | `com.thestorygraph.thestorygraph` | 30 | #159 | — |
| 184 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 30 | #370 | — |
| 185 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 30 | #510 | — |
| 186 | Airbrush: Face & Photo Editor | `com.magicv.airbrush` | 29 | #537 | — |
| 187 | Any.do - To do list & Calendar | `com.anydo` | 29 | #585 | — |
| 188 | lares 4.0 | `it.kseniasecurity.lares4` | 29 | #41 | — |
| 189 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 29 | #146 | — |
| 190 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 29 | #147 | — |
| 191 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 29 | #122 | — |
| 192 | Simply Piano: Learn Piano Fast | `com.joytunes.simplypiano` | 29 | #173 | — |
| 193 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 29 | #418 | — |
| 194 | Vice 6 Companion | `com.vice6.companion` | 29 | #298 | — |
| 195 | Health Connect | `com.google.android.apps.healthdata` | 28 | #246 | — |
| 196 | LightElf | `com.canwin.lightelf` | 28 | #40 | — |
| 197 | Shopee Indonesia | `com.shopee.id` | 28 | #505 | — |
| 198 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 28 | #238 | — |
| 199 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 27 | #520 | — |
| 200 | Forum, a Facebook app | `com.facebook.ember` | 27 | #317 | — |
| 201 | Google Chat | `com.google.android.apps.dynamite` | 27 | #239 | — |
| 202 | Loklok：HD Movie&TV | `com.risa.umbra` | 27 | #486 | — |
| 203 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 204 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 27 | #489 | — |
| 205 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 27 | #579 | — |
| 206 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 27 | #302 | — |
| 207 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 27 | #632 | — |
| 208 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 27 | #221 | — |
| 209 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 27 | #644 | — |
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
| 220 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 25 | #516 | — |
| 221 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 24 | #606 | — |
| 222 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 223 | Fable: Track & Discuss Books | `co.fable.fable` | 24 | #203 | — |
| 224 | MovieBox | `com.community.oneroom` | 24 | #1331 | — |
| 225 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 24 | #590 | — |
| 226 | OldRoll - Vintage Film Camera | `com.accordion.analogcam` | 24 | #602 | — |
| 227 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 24 | #515 | — |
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
| 238 | Microsoft Authenticator | `com.azure.authenticator` | 22 | #133 | — |
| 239 | Microsoft Translator | `com.microsoft.translator` | 22 | #188 | — |
| 240 | Samsung Members | `com.samsung.android.voc` | 22 | #228 | — |
| 241 | Starbucks | `com.starbucks.mobilecard` | 22 | #616 | — |
| 242 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 21 | #414 | — |
| 243 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 21 | #383 | — |
| 244 | Mango Languages Learning | `com.mango.android` | 21 | #410 | — |
| 245 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 21 | #526 | — |
| 246 | Plato: Fun Multiplayer Games | `com.plato.android` | 21 | #530 | — |
| 247 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 21 | #225 | — |
| 248 | Shopee: Mua Sắm Online | `com.shopee.vn` | 21 | #303 | — |
| 249 | Widget Pro | `com.ayman.widget` | 21 | #598 | — |
| 250 | Zero Cleaner: clear cache | `com.redsoft.zerocleaner` | 21 | #452 | — |
| 251 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 20 | #485 | — |
| 252 | eFHUB™ 27 | `com.nova.peshub22` | 20 | #543 | — |
| 253 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 20 | #434 | — |
| 254 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 20 | #470 | — |
| 255 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 20 | #260 | — |
| 256 | Google Family Link | `com.google.android.apps.kids.familylink` | 20 | #247 | — |
| 257 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 20 | #237 | — |
| 258 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 20 | #509 | — |
| 259 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 20 | #309 | — |
| 260 | mymind | `com.mymind.access` | 20 | #304 | — |
| 261 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 20 | #345 | — |
| 262 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 263 | Twilio Authy Authenticator | `com.authy.authy` | 20 | #214 | — |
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
| 301 | Apple Music | `com.apple.android.music` | 15 | #1334 | — |
| 302 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 303 | Google Messages | `com.google.android.apps.messaging` | 15 | #108 | — |
| 304 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 15 | #381 | — |
| 305 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 15 | #258 | — |
| 306 | Shopee: Black Friday 2026 | `com.shopee.br` | 15 | #468 | — |
| 307 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 15 | #328 | — |
| 308 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 309 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 15 | #518 | — |
| 310 | Too Good To Go: End Food Waste | `com.app.tgtg` | 15 | #158 | — |
| 311 | AlfredCamera Home Security app | `com.ivuu` | 14 | #441 | — |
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
| 398 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 10 | #390 | — |
| 399 | Air Explorer | `com.mobile.airexplorer` | 10 | #992 | ran |
| 400 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 10 | #532 | — |
| 401 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 10 | #84 | — |
| 402 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 10 | #53 | — |
| 403 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 10 | #571 | — |
| 404 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 405 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 406 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 407 | Ethaf إتحاف | `com.ASC.Ethaaf` | 10 | #202 | — |
| 408 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 409 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 410 | Glovo: Food & Grocery Delivery | `com.glovo` | 10 | #340 | — |
| 411 | HBO Max | `com.wbd.hbomax` | 10 | #126 | — |
| 412 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 10 | #475 | — |
| 413 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 414 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 10 | #400 | — |
| 415 | Metronome Beats | `com.andymstone.metronome` | 10 | #448 | — |
| 416 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 417 | PS Remote Play | `com.playstation.remoteplay` | 10 | #182 | — |
| 418 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 10 | #180 | — |
| 419 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 10 | #333 | — |
| 420 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 10 | #554 | — |
| 421 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 422 | Samsung News | `com.samsung.android.app.spage` | 10 | #39 | — |
| 423 | Suno | `com.suno.android` | 10 | #123 | — |
| 424 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 10 | #474 | — |
| 425 | Tinder | `com.tinder` | 10 | #1330 | — |
| 426 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 427 | Waze | `com.waze` | 10 | #114 | — |
| 428 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 10 | #668 | ran |
| 429 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 430 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 9 | #358 | — |
| 431 | Al Quran Indonesia | `com.andi.alquran.id` | 9 | #477 | — |
| 432 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 433 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 434 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 435 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 436 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 437 | Depop - Buy & Sell Clothes | `com.depop` | 9 | #565 | — |
| 438 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 9 | #623 | — |
| 439 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 9 | #442 | — |
| 440 | Expressive Island | `app.expressiveisland` | 9 | #1322 | — |
| 441 | F-Droid | `org.fdroid.fdroid` | 9 | #35 | — |
| 442 | Govee Home | `com.govee.home` | 9 | #277 | — |
| 443 | Gumtree – Buy & Sell | `com.gumtree.android` | 9 | #216 | — |
| 444 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 445 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 9 | #71 | — |
| 446 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 447 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 448 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 449 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | ran |
| 450 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 451 | PaperKnife Plus - PDF Editor | `paperknife.plus` | 9 | #75 | — |
| 452 | Pentastic | `com.samsung.android.pentastic` | 9 | #67 | — |
| 453 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 454 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 9 | #601 | — |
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
| 465 | Tapas – Comics and Novels | `com.tapastic` | 9 | #83 | — |
| 466 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 467 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 9 | #498 | — |
| 468 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 9 | #667 | ran |
| 469 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 9 | #429 | — |
| 470 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 9 | #124 | — |
| 471 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 472 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 8 | #278 | — |
| 473 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 474 | BandLab | `com.bandlab.bandlab` | 8 | #76 | — |
| 475 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 8 | #371 | — |
| 476 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 477 | Bumble | `com.bumble.app` | 8 | #25 | — |
| 478 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 479 | Dunk Shot | `com.ketchapp.dunkshot` | 8 | #625 | — |
| 480 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 481 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 8 | #255 | — |
| 482 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 483 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 484 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 485 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 8 | #263 | — |
| 486 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 8 | #91 | — |
| 487 | Mapy.com | `cz.seznam.mapy` | 8 | #287 | — |
| 488 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 8 | #334 | — |
| 489 | MyJio: For Everything Jio | `com.jio.myjio` | 8 | #325 | — |
| 490 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 8 | #344 | — |
| 491 | Nest | `com.nest.android` | 8 | #279 | — |
| 492 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 493 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 494 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 8 | #73 | — |
| 495 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 8 | #219 | — |
| 496 | Randonautica | `com.randonautica.app` | 8 | #296 | — |
| 497 | Samsung Tips | `com.samsung.android.app.tips` | 8 | #59 | — |
| 498 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 499 | Telegram | `org.telegram.messenger` | 8 | #113 | — |
| 500 | TeraBox | `com.dubox.drive` | 8 | #98 | — |
| 501 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 8 | #87 | — |
| 502 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 503 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 8 | #10 | — |
| 504 | Veicolo | `it.talimac.veicolo` | 8 | #1314 | ran |
| 505 | Voidpet Garden: Mental Health | `com.voidpet` | 8 | #90 | — |
| 506 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 8 | #376 | — |
| 507 | Yoga \| Down Dog | `com.downdogapp` | 8 | #618 | — |
| 508 | YouTube TV | `com.google.android.apps.youtube.unplugged` | 8 | #129 | — |
| 509 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 510 | AccuRadio | `com.slipstream.accuradio` | 7 | #86 | — |
| 511 | Alta Daily: Digital AI Closet | `com.alta` | 7 | #218 | — |
| 512 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 513 | Bluetooth Keyboard & Mouse | `io.appground.blek` | 7 | #134 | — |
| 514 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 7 | #484 | — |
| 515 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 7 | #82 | — |
| 516 | Deezer | `deezer.android.app` | 7 | #8 | — |
| 517 | Disney+ | `com.disney.disneyplus` | 7 | #120 | — |
| 518 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 519 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 520 | Find Me Gluten Free | `com.fmgf.free` | 7 | #454 | — |
| 521 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 7 | #528 | — |
| 522 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 523 | Google Chrome | `com.android.chrome` | 7 | #256 | — |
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
| 534 | MusWall: Music Album Wallpaper | `com.automan.albumwallpaper` | 7 | #1328 | — |
| 535 | NetMirror | `app.netmirror.netmirrornew` | 7 | #359 | — |
| 536 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 537 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 7 | #81 | — |
| 538 | PlayStation Family | `com.playstation.ohana.android` | 7 | #181 | — |
| 539 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 540 | PrinterShare | `com.dynamixsoftware.printershare` | 7 | #136 | — |
| 541 | Samsung Kids | `com.sec.android.app.kidshome` | 7 | #49 | — |
| 542 | Score! Hero | `com.firsttouchgames.story` | 7 | #665 | — |
| 543 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 7 | #132 | — |
| 544 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 545 | Speech Recognition & Synthesis | `com.google.android.tts` | 7 | #121 | — |
| 546 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 547 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 548 | TIDAL | `com.aspiro.tidal` | 7 | #9 | — |
| 549 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 7 | #103 | — |
| 550 | Whicons - White Icon Pack | `com.whicons.iconpack` | 7 | #196 | — |
| 551 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 552 | ZEE5 (Android TV) | `com.graymatrix.did` | 7 | #95 | — |
| 553 | DramaBox | `com.storymatrix.drama` | 6 | #21 | — |
| 554 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 555 | Facebook Lite | `com.facebook.lite` | 6 | #4 | — |
| 556 | Fuji Recipes | `com.bechir.fujifilmrecipes` | 6 | #1083 | ran |
| 557 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 558 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 559 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 560 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 561 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 562 | McDonald's | `com.mcdonalds.mobileapp` | 6 | #209 | — |
| 563 | Northern train tickets & times | `org.northernrail.android` | 6 | #271 | — |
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