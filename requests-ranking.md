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
| 1 | AdGuard VPN — private proxy | `com.adguard.vpn` | 382 | #646 | — |
| 2 | Spotify | `com.spotify.music` | 291 | #757 | — |
| 3 | 8 Ball Pool | `com.miniclip.eightballpool` | 250 | #482 | — |
| 4 | Obsidian | `md.obsidian` | 245 | #183 | — |
| 5 | Balatro | `com.playstack.balatro.android` | 236 | #570 | — |
| 6 | VPhoneOS: Android Emulator | `com.yoyo.snake.rush` | 223 | #563 | — |
| 7 | DeepL Translate | `com.deepl.mobiletranslator` | 216 | #387 | — |
| 8 | FL Studio Mobile | `com.imageline.FLM` | 213 | #568 | — |
| 9 | Geometry Dash | `com.robtopx.geometryjump` | 194 | #551 | — |
| 10 | Instagram Lite | `com.instagram.lite` | 192 | #436 | — |
| 11 | MediaFire | `com.mediafire.android` | 175 | #389 | — |
| 12 | Steam | `com.valvesoftware.android.steam.community` | 173 | #283 | — |
| 13 | Glassify: Widgets & Themes | `com.mahmoudzadah.glassifywidgets` | 167 | #600 | — |
| 14 | App Cloner Premium & Add-ons | `com.applisto.appcloner.premium` | 161 | #487 | — |
| 15 | Google Drive | `com.google.android.apps.docs` | 160 | #273 | — |
| 16 | TP-Link Tapo | `com.tplink.iot` | 154 | #620 | — |
| 17 | KWGT Kustom Widget Pro Key | `org.kustom.widget.pro` | 152 | #525 | — |
| 18 | Signal Private Messenger | `org.thoughtcrime.securesms` | 152 | #379 | — |
| 19 | SimpleLogin \| Anti-spam | `io.simplelogin.android` | 150 | #413 | — |
| 20 | LocalSend: Transfer Files | `org.localsend.localsend_app` | 142 | #262 | — |
| 21 | DSeek - Your AI Assistant | `com.deepseek.chat.nov` | 139 | #274 | — |
| 22 | Grammarly-AI Writing Assistant | `com.grammarly.android.keyboard` | 136 | #427 | — |
| 23 | Temp Mail - Temporary Email | `com.tempmail` | 135 | #352 | — |
| 24 | Call of Duty®: Mobile | `com.activision.callofduty.shooter` | 134 | #560 | — |
| 25 | Google Translate | `com.google.android.apps.translate` | 130 | #337 | — |
| 26 | Thunderbird: Free Your Inbox | `net.thunderbird.android` | 129 | #440 | — |
| 27 | Blinkit: Groceries & more | `com.grofers.customerapp` | 126 | #630 | — |
| 28 | Soul Knight | `com.ChillyRoom.DungeonShooter` | 126 | #490 | — |
| 29 | BitLife - Life Simulator | `com.candywriter.bitlife` | 123 | #512 | — |
| 30 | Google Lens | `com.google.ar.lens` | 120 | #248 | — |
| 31 | Grindr - Gay Dating & Chat | `com.grindrapp.android` | 117 | #588 | — |
| 32 | Microsoft Copilot | `com.microsoft.office.officehubrow` | 116 | #355 | — |
| 33 | Swiggy: Food Instamart Dineout | `in.swiggy.android` | 115 | #631 | — |
| 34 | Temu: Shop Like a Billionaire | `com.einnovation.temu` | 113 | #574 | — |
| 35 | Snapseed | `com.niksoftware.snapseed` | 110 | #299 | — |
| 36 | Subway Surfers City | `com.sybogames.subway.surfers.game` | 103 | #402 | — |
| 37 | AdGuard Mail & Temp Mail | `com.adguard.email` | 100 | #613 | — |
| 38 | Files by Google | `com.google.android.apps.nbu.files` | 98 | #360 | — |
| 39 | AnyDesk Remote Desktop | `com.anydesk.anydeskandroid` | 97 | #439 | — |
| 40 | YouTube Studio | `com.google.android.apps.youtube.creator` | 94 | #391 | — |
| 41 | Microsoft PowerPoint | `com.microsoft.office.powerpoint` | 93 | #519 | — |
| 42 | Dead Cells | `com.playdigious.deadcells.mobile` | 92 | #435 | — |
| 43 | bilibili - Anime · Video HD | `com.bilibili.app.in` | 89 | #397 | — |
| 44 | Notion: AI Workspace | `notion.id` | 89 | #290 | — |
| 45 | Character AI: Chat, Talk, Text | `ai.character.app` | 85 | #507 | — |
| 46 | Lemur Browser: Web Extensions | `com.lemurbrowser.exts` | 83 | #626 | — |
| 47 | Google Assistant | `com.google.android.apps.googleassistant` | 82 | #233 | — |
| 48 | Google Opinion Rewards | `com.google.android.apps.paidtasks` | 79 | #241 | — |
| 49 | Readest: EPUB & PDF Reader | `com.bilingify.readest` | 78 | #412 | — |
| 50 | USB Audio Player PRO | `com.extreamsd.usbaudioplayerpro` | 78 | #491 | — |
| 51 | Bike Indoor, Corrida, Pilates | `com.weflowoficial.weflowapp` | 77 | #315 | — |
| 52 | TuneIn Radio: Music & Sports | `tunein.player` | 77 | #455 | — |
| 53 | Virtual Master - Android Clone | `com.clone.android.dual.space` | 77 | #189 | — |
| 54 | Google Keep - Notes and lists | `com.google.android.keep` | 76 | #272 | — |
| 55 | Wallpaper Engine | `io.wallpaperengine.weclient` | 75 | #185 | — |
| 56 | WorldBox - Sandbox God Sim | `com.mkarpenko.worldbox` | 75 | #479 | — |
| 57 | ElevenReader: Read Books Aloud | `io.elevenlabs.readerapp` | 74 | #576 | — |
| 58 | VSCodroid: Code Editor & IDE | `com.vscodroid` | 74 | #495 | — |
| 59 | Zomato: Food Delivery & Dining | `com.application.zomato` | 74 | #628 | — |
| 60 | PDLUP - Padel Matchmaker | `com.pdlup.app` | 73 | #545 | — |
| 61 | Udemy - Online Courses | `com.udemy.android` | 72 | #168 | — |
| 62 | Japanese Kanji Study - 漢字学習 | `com.mindtwisted.kanjistudy` | 70 | #587 | — |
| 63 | Macrorify - Image Auto Clicker | `com.kok_emm.mobile` | 70 | #577 | — |
| 64 | Aloha Browser - Private VPN | `com.aloha.browser` | 69 | #619 | — |
| 65 | Google Docs | `com.google.android.apps.docs.editors.docs` | 69 | #252 | — |
| 66 | Wallpapers | `com.google.android.apps.wallpaper` | 67 | #416 | — |
| 67 | WhatsApp | `com.whatsapp` | 67 | #755 | — |
| 68 | Brawl Stars | `com.supercell.brawlstars` | 66 | #425 | — |
| 69 | Uber: Rides, eats, hotels | `com.ubercab` | 66 | #346 | — |
| 70 | JioSaavn - Music & Podcasts | `com.jio.media.jiobeats` | 65 | #608 | — |
| 71 | Ludo King® | `com.ludo.king` | 63 | #377 | — |
| 72 | Yahoo Mail: Your Email & Inbox | `com.yahoo.mobile.client.android.mail` | 63 | #597 | — |
| 73 | Photoroom: AI Photo & Video | `com.photoroom.app` | 62 | #539 | — |
| 74 | Google Meet | `com.google.android.apps.tachyon` | 61 | #596 | — |
| 75 | ELSA Speak: English Learning | `us.nobarriers.elsa` | 58 | #481 | — |
| 76 | Getcontact | `app.source.getcontact` | 58 | #634 | — |
| 77 | TDM: Files Download Manager | `com.tdm.manager` | 57 | #582 | — |
| 78 | addy.io | `host.stjin.anonaddy` | 56 | #323 | — |
| 79 | eFootBase: DB & Community | `com.wildpluto.efbase` | 55 | #592 | — |
| 80 | Notewise - AI Notes, PDF, Docs | `com.yygg.note.app` | 55 | #538 | — |
| 81 | PREQUEL: Photo Editor, Filters | `com.prequel.app` | 55 | #599 | — |
| 82 | Shopee MY: No Shipping Fee | `com.shopee.my` | 55 | #611 | — |
| 83 | Automatic Tag Editor | `com.fillobotto.mp3tagger` | 54 | #372 | — |
| 84 | Enter the Gungeon DEMO | `com.devolverdigital.enterthegungeon` | 54 | #593 | — |
| 85 | Google Earth | `com.google.earth` | 54 | #245 | — |
| 86 | Stumble Guys | `com.kitkagames.fallbuddies` | 54 | #367 | — |
| 87 | Zepto: Groceries in minutes | `com.zeptoconsumerapp` | 54 | #629 | — |
| 88 | Gallery | `com.google.android.apps.photosgo` | 53 | #235 | — |
| 89 | Mobolist: Phone Prices & Specs | `com.mobolist` | 53 | #586 | — |
| 90 | Web Video Cast \| Browser to TV | `com.instantbits.cast.webvideo` | 53 | #314 | — |
| 91 | Piano Tiles 2™ - Piano Game | `com.kooapps.pianotiles2gp` | 51 | #514 | — |
| 92 | BALL x PIT | `com.devolverdigital.ballxpit` | 50 | #522 | — |
| 93 | Coursera: Grow your career | `org.coursera.android` | 50 | #176 | — |
| 94 | Kagi | `com.kagi.search` | 50 | #322 | — |
| 95 | Xiaomi Home | `com.xiaomi.smarthome` | 50 | #380 | — |
| 96 | Quillbot: AI Writing Assistant | `com.quillbot.mobile` | 48 | #591 | — |
| 97 | Google Home | `com.google.android.apps.chromecast.app` | 47 | #286 | — |
| 98 | Alien: Isolation | `com.feralinteractive.alienisolation_android` | 46 | #524 | — |
| 99 | Bumble For Friends: Meet IRL | `com.bumblebff.app` | 46 | #210 | — |
| 100 | The Catapult 2 : bone masters | `com.byv.TheCatapult2` | 46 | #142 | — |
| 101 | Vinted: Shop & sell pre-loved | `fr.vinted` | 46 | #426 | — |
| 102 | Google Tasks | `com.google.android.apps.tasks` | 45 | #243 | — |
| 103 | Oxford Dictionary & Thesaurus | `com.mobisystems.msdict.embedded.wireless.oxford.dictionaryofenglish` | 45 | #502 | — |
| 104 | PW - India's Learning Platform | `xyz.penpencil.physicswala` | 45 | #433 | — |
| 105 | Steam Chat | `com.valvesoftware.android.steam.friendsui` | 45 | #285 | — |
| 106 | Steam Link | `com.valvesoftware.steamlink` | 45 | #284 | — |
| 107 | Anker soundcore | `com.oceanwing.soundcore` | 44 | #430 | — |
| 108 | MCPEDL for Minecraft | `com.overwolf.mcpedl` | 44 | #506 | — |
| 109 | Google Cloud | `com.google.android.apps.cloudconsole` | 43 | #232 | — |
| 110 | KMPlayer - All Video Player | `com.kmplayer` | 43 | #615 | — |
| 111 | Netflix | `com.netflix.mediaclient` | 43 | #753 | — |
| 112 | YPT - Study Timer & Tracker | `com.pallo.passiontimerscoped` | 43 | #635 | — |
| 113 | AppBlock - Block Apps & Sites | `cz.mobilesoft.appblock` | 42 | #386 | — |
| 114 | Evo Pop | `com.zeptolab.evopop` | 42 | #110 | — |
| 115 | Simkl Lists: TV, Anime, Movies | `com.simkl.lists` | 41 | #567 | — |
| 116 | SpyFall: Who is the Spy? | `io.github.maxcriser.spyfall` | 41 | #513 | — |
| 117 | Blitzer.de PRO | `de.blitzer.plus` | 40 | #465 | — |
| 118 | Calculator | `com.google.android.calculator` | 40 | #234 | — |
| 119 | Qobuz: Music & Editorial | `com.qobuz.music` | 40 | #419 | — |
| 120 | Instant Mail - disposable mail | `com.temporary.email.pro` | 39 | #643 | — |
| 121 | Migii JLPT: JLPT test N5-N1 | `com.eup.mytest` | 39 | #499 | — |
| 122 | Nawgati: Fuel, CNG, EV & More | `in.cng.ecoconnect` | 39 | #353 | — |
| 123 | PikPak-Safe Cloud, Video Saver | `com.pikcloud.pikpak` | 39 | #624 | — |
| 124 | Wear OS by Google Smartwatch | `com.google.android.wearable.app` | 39 | #155 | — |
| 125 | Amazon Kindle: Reading App | `com.amazon.kindle` | 38 | #220 | — |
| 126 | Google’s Find Hub | `com.google.android.apps.adm` | 38 | #251 | — |
| 127 | rednote | `com.xingin.xhs` | 38 | #378 | — |
| 128 | The Catapult | `com.byv.TheCatapult` | 38 | #141 | — |
| 129 | 魔法使いの夜 | `com.aniplex.mahoyo` | 38 | #293 | — |
| 130 | Grow Empire: Rome | `com.empire.grow.rome` | 37 | #143 | — |
| 131 | Slay the Spire | `com.humble.SlayTheSpire` | 37 | #569 | — |
| 132 | Felicity Music Player (Trial) | `app.simple.felicity` | 36 | #627 | — |
| 133 | Google Sheets | `com.google.android.apps.docs.editors.sheets` | 36 | #250 | — |
| 134 | HoYoLAB | `com.mihoyo.hoyolab` | 36 | #316 | — |
| 135 | Scientific calculator plus 991 | `advanced.scientific.calculator.calc991.plus` | 36 | #384 | — |
| 136 | Babbel - Learn Languages | `com.babbel.mobile.android.en` | 35 | #589 | — |
| 137 | Clock | `com.google.android.deskclock` | 35 | #362 | — |
| 138 | MovieBox | `com.community.oneroom` | 35 | #756 | — |
| 139 | Readle: Learn Languages Daily | `com.langster.languages` | 35 | #480 | — |
| 140 | Tap To Translate Screen | `com.tap_to_translate.snap_translate` | 35 | #365 | — |
| 141 | Candy Crush Jelly Saga | `com.king.candycrushjellysaga` | 34 | #404 | — |
| 142 | Freenotes - Notes Taking & PDF | `ai.note.notepad.memo.journal.freenote` | 34 | #648 | — |
| 143 | Gaia GPS: Offline Trail Maps | `com.trailbehind.android.gaiagps.pro` | 34 | #622 | — |
| 144 | Last.fm | `fm.last.android` | 34 | #308 | — |
| 145 | Friday Night Funkin' | `me.funkin.fnf` | 33 | #559 | — |
| 146 | Google Classroom | `com.google.android.apps.classroom` | 33 | #249 | — |
| 147 | Locus Map Outdoor Navigation | `menion.android.locus` | 33 | #446 | — |
| 148 | stats.fm for Spotify | `dev.netlob.spotistats` | 33 | #167 | — |
| 149 | Aurora Store (gitlab version) | `com.aurora.store` | 32 | #68 | — |
| 150 | Drops: Language Learning Games | `com.languagedrops.drops.international` | 32 | #557 | — |
| 151 | Indeed Job Search | `com.indeed.android.jobsearch` | 32 | #206 | — |
| 152 | KLWP Live Wallpaper Maker | `org.kustom.wallpaper` | 32 | #342 | — |
| 153 | OBDeleven – OBD2 car scanner | `com.voltasit.obdeleven.basic` | 32 | #555 | — |
| 154 | Slice & Dice | `com.com.tann.dice` | 32 | #503 | — |
| 155 | Zepp | `com.huami.watch.hmwatchmanager` | 32 | #458 | — |
| 156 | Arivihan:10th-12th Board, NEET | `arivihan.technologies.doubtbuzzter2` | 31 | #13 | — |
| 157 | Beelinguapp Language Learning | `com.david.android.languageswitch` | 31 | #443 | — |
| 158 | Brain Out®: Can you pass it? | `com.mind.quiz.brain.out` | 31 | #547 | — |
| 159 | BuzzKill Notification Manager | `com.samruston.buzzkill` | 31 | #445 | — |
| 160 | Fabulous Daily Routine Planner | `co.thefabulous.app` | 31 | #175 | — |
| 161 | HelloTalk - Learn Languages | `com.hellotalk` | 31 | #409 | — |
| 162 | RaiPlay | `it.rainet` | 31 | #459 | — |
| 163 | Redact: Delete Tweets & Posts | `dev.redact.app` | 31 | #431 | — |
| 164 | Windy.app - Enhanced forecast | `co.windyapp.android` | 31 | #610 | — |
| 165 | com.pandavpn.androidproxy | `com.pandavpn.androidproxy` | 30 | #17 | — |
| 166 | ISS Detector Satellite Tracker | `com.runar.issdetector` | 30 | #406 | — |
| 167 | MAPS.ME: Offline maps GPS Nav | `com.mapswithme.maps.pro` | 30 | #349 | — |
| 168 | METROV Launcher | `com.tuzkituan.metrov` | 30 | #473 | — |
| 169 | Sniper 3D：Gun Shooting Games | `com.fungames.sniper3d` | 30 | #301 | — |
| 170 | AOL: Email News Weather | `com.aol.mobile.aolapp` | 29 | #529 | — |
| 171 | zFont 3 - Emoji & Font Changer | `com.htetznaing.zfont2` | 29 | #341 | — |
| 172 | Aloha Browser (Beta) | `com.alohamobile.browser` | 28 | #453 | — |
| 173 | Any.do - To do list & Calendar | `com.anydo` | 28 | #585 | — |
| 174 | Concepts: Sketch, Note, Draw | `com.tophatch.concepts` | 28 | #492 | — |
| 175 | Grab - Taxi & Food Delivery | `com.grabtaxi.passenger` | 28 | #350 | — |
| 176 | MiXplorer Silver File Manager | `com.mixplorer.silver` | 28 | #149 | — |
| 177 | Spark Mail: AI Email, Calendar | `com.readdle.spark` | 28 | #418 | — |
| 178 | TheoTown: City Builder | `info.flowersoft.theotown.theotown` | 28 | #370 | — |
| 179 | Truecaller | `com.truecaller` | 28 | #752 | — |
| 180 | Meta AI | `com.facebook.stella` | 27 | #109 | — |
| 181 | Mondly: Learn 41 Languages | `com.atistudios.mondly.languages` | 27 | #374 | — |
| 182 | Yomu Yomu: Read&Learn Japanese | `org.sinamon.yomuyomu` | 27 | #510 | — |
| 183 | YouTube Create: Video editor | `com.google.android.apps.youtube.producer` | 27 | #238 | — |
| 184 | Airbrush: Face & Photo Editor | `com.magicv.airbrush` | 26 | #537 | — |
| 185 | CleverType AI Keyboard | `com.clevertype.ai.keyboard` | 26 | #520 | — |
| 186 | Google Chat | `com.google.android.apps.dynamite` | 26 | #239 | — |
| 187 | MuseScore: Music Chords & Tabs | `com.musescore.playerlite` | 26 | #489 | — |
| 188 | Pano Scrobbler for LastFM | `com.arn.scrobble` | 26 | #579 | — |
| 189 | pCloud: Cloud Storage | `com.pcloud.pcloud` | 26 | #302 | — |
| 190 | Samsung Smart Keyboard | `com.samsung.android.smartkeyboardmanager` | 26 | #221 | — |
| 191 | StoryGraph | `com.thestorygraph.thestorygraph` | 26 | #159 | — |
| 192 | DailyArt - Daily Dose of Art | `com.moiseum.dailyart2` | 25 | #464 | — |
| 193 | Forum, a Facebook app | `com.facebook.ember` | 25 | #317 | — |
| 194 | MemeOS Enhancer: for HyperOS | `en.hyperosdownloader` | 25 | #604 | — |
| 195 | PW Books NCERT Books Solutions | `ai.ncert.physicswala` | 25 | #632 | — |
| 196 | Simply Piano: Learn Piano Fast | `com.joytunes.simplypiano` | 25 | #173 | — |
| 197 | Tarteel: AI Quran Memorization | `com.mmmoussa.iqra` | 25 | #644 | — |
| 198 | Vidio: Sports, Movies, Series | `com.vidio.android` | 25 | #527 | — |
| 199 | Asphalt Legends - Racing Game | `com.gameloft.android.ANMP.GloftA9HM` | 24 | #331 | — |
| 200 | ChatGPT | `com.openai.chatgpt` | 24 | #428 | — |
| 201 | Day R Survival: Last Survivor | `com.gm_shaber.dayr` | 24 | #300 | — |
| 202 | Google Go | `com.google.android.apps.searchlite` | 24 | #236 | — |
| 203 | Google Slides | `com.google.android.apps.docs.editors.slides` | 24 | #244 | — |
| 204 | Health Connect | `com.google.android.apps.healthdata` | 24 | #246 | — |
| 205 | Shopee Indonesia | `com.shopee.id` | 24 | #505 | — |
| 206 | Tadoku: Learn Japanese Reading | `com.brilliantcorp.japanesetube` | 24 | #516 | — |
| 207 | Vice 6 Companion | `com.vice6.companion` | 24 | #298 | — |
| 208 | 抖音 Douyin | `com.ss.android.ugc.aweme.mobile` | 24 | #34 | — |
| 209 | @Voice: Text to Speech Reader | `com.hyperionics.avar` | 23 | #469 | — |
| 210 | Bingers: TV & Movie Tracker | `app.bingers` | 23 | #636 | — |
| 211 | HITV - Drama, Movie, Series | `com.captha.didymoi` | 23 | #501 | — |
| 212 | ITVX | `air.ITVMobilePlayer` | 23 | #640 | — |
| 213 | Loklok：HD Movie&TV | `com.risa.umbra` | 23 | #486 | — |
| 214 | Nintendo Switch App | `com.nintendo.znca` | 23 | #184 | — |
| 215 | Notability: AI & PDF Notes | `com.gingerlabs.notability` | 23 | #254 | — |
| 216 | Piano Tiles ™ - Tap Music Game | `com.kooapps.pianotilesgp` | 23 | #515 | — |
| 217 | Rdio Scanner | `solutions.saubeo.rdioScanner` | 23 | #122 | — |
| 218 | V380 Pro | `com.macrovideo.v380pro` | 23 | #488 | — |
| 219 | Chai: Chat AI Platform | `com.Beauchamp.Messenger.external` | 22 | #511 | — |
| 220 | Cinexplore: TV & Movie Tracker | `com.fidloo.cinexplore` | 22 | #401 | — |
| 221 | FujiStyle - Film Recipes Frame | `com.fujistylelead.global` | 22 | #496 | — |
| 222 | OldRoll - Vintage Film Camera | `com.accordion.analogcam` | 22 | #602 | — |
| 223 | Pixel Bookmarks | `com.psh.pixel_bookmarks` | 22 | #307 | — |
| 224 | Simply Guitar - Learn Guitar | `com.joytunes.simplyguitar` | 22 | #174 | — |
| 225 | Starbucks | `com.starbucks.mobilecard` | 22 | #616 | — |
| 226 | dataDex - Pokédex for Pokémon | `com.talzz.datadex` | 21 | #606 | — |
| 227 | Fable: Track & Discuss Books | `co.fable.fable` | 21 | #203 | — |
| 228 | Flo Ovulation & Period Tracker | `org.iggymedia.periodtracker` | 21 | #508 | — |
| 229 | Kaufland - Shopping & Offers | `com.kaufland.Kaufland` | 21 | #383 | — |
| 230 | Mango Languages Learning | `com.mango.android` | 21 | #410 | — |
| 231 | NetShort - Popular Dramas & TV | `com.netshort.abroad` | 21 | #590 | — |
| 232 | Plato: Fun Multiplayer Games | `com.plato.android` | 21 | #530 | — |
| 233 | Shopee: Mua Sắm Online | `com.shopee.vn` | 21 | #303 | — |
| 234 | Bookmory - reading tracker | `net.tonysoft.bookmory` | 20 | #485 | — |
| 235 | eFHUB™ 27 | `com.nova.peshub22` | 20 | #543 | — |
| 236 | Facetune: Photo & Video Editor | `com.lightricks.facetune.free` | 20 | #414 | — |
| 237 | My Boy! - GBA Emulator | `com.fastemulator.gba` | 20 | #146 | — |
| 238 | My OldBoy! - GBC Emulator | `com.fastemulator.gbc` | 20 | #147 | — |
| 239 | Notebloc Scanner - Scan to PDF | `com.notebloc.app` | 20 | #526 | — |
| 240 | Samsung Members | `com.samsung.android.voc` | 20 | #228 | — |
| 241 | Snapchat | `com.snapchat.android` | 20 | #742 | — |
| 242 | Trello: Daily Task Tracker | `com.trello` | 20 | #476 | — |
| 243 | Watch Manager | `com.samsung.wearable.watchuniteplugin` | 20 | #229 | — |
| 244 | Zero Cleaner: clear cache | `com.redsoft.zerocleaner` | 20 | #452 | — |
| 245 | EPIK - AI Photo & Video Editor | `com.snowcorp.epik` | 19 | #470 | — |
| 246 | Memento: Database & AI Apps | `com.luckydroid.droidbase` | 19 | #309 | — |
| 247 | Microsoft Translator | `com.microsoft.translator` | 19 | #188 | — |
| 248 | OLX: Compras Online e Vendas | `com.schibsted.bomnegocio.androidApp` | 19 | #466 | — |
| 249 | Rosetta Stone Classic (2024) | `air.com.rosettastone.mobile.CoursePlayer` | 19 | #92 | — |
| 250 | Samsung TV Plus - TV & Movies | `com.samsung.android.tvplus` | 19 | #225 | — |
| 251 | Twilio Authy Authenticator | `com.authy.authy` | 19 | #214 | — |
| 252 | UNiDAYS: Student Coupons | `com.myunidays` | 19 | #637 | — |
| 253 | Whoscall: Caller ID & Block | `gogolook.callgogolook2` | 19 | #451 | — |
| 254 | Widget Pro | `com.ayman.widget` | 19 | #598 | — |
| 255 | Alibaba.com - B2B marketplace | `com.alibaba.intl.android.apps.poseidon` | 18 | #164 | — |
| 256 | ExitLag: Fix Ping Mobile & Lag | `com.exitlag.gamebooster` | 18 | #546 | — |
| 257 | Google Family Link | `com.google.android.apps.kids.familylink` | 18 | #247 | — |
| 258 | Google Fit: Activity Tracking | `com.google.android.apps.fitness` | 18 | #237 | — |
| 259 | Kiwix | `org.kiwix.kiwixmobile` | 18 | #535 | — |
| 260 | Learn German with Seedlang | `com.seedlang.mobile.android.all` | 18 | #509 | — |
| 261 | Link to Windows | `com.microsoft.appmanager` | 18 | #125 | — |
| 262 | Microsoft Authenticator | `com.azure.authenticator` | 18 | #133 | — |
| 263 | mymind | `com.mymind.access` | 18 | #304 | — |
| 264 | Photo Editor - Collage Maker | `photocollage.photoeditor.collagemaker` | 18 | #368 | — |
| 265 | Preply: Language lessons | `com.preply` | 18 | #212 | — |
| 266 | TheNotch - Dynamic Island | `com.dattatech.thenotch` | 18 | #345 | — |
| 267 | Chord ai - learn any song | `com.chordai` | 17 | #456 | — |
| 268 | Cinopsys: Movie & TV Tracker | `com.cinopsys.movieshows` | 17 | #330 | — |
| 269 | Cooking Mama: Let's cook! | `jp.co.ofcr.cm00` | 17 | #450 | — |
| 270 | Galaxy Wearable | `com.samsung.android.app.watchmanager` | 17 | #260 | — |
| 271 | HiNative - Language Learning | `com.lang8.hinative` | 17 | #204 | — |
| 272 | IFTTT.ai: Automation made easy | `com.ifttt.ifttt` | 17 | #187 | — |
| 273 | italki: learn any language | `com.italki.app` | 17 | #270 | — |
| 274 | Period Calendar Period Tracker | `com.popularapp.periodcalendar` | 17 | #361 | — |
| 275 | Pizza Boy A: GBA Emulator | `it.dbtecno.pizzaboygba` | 17 | #398 | — |
| 276 | Radio Garden | `com.jonathanpuckey.radiogarden` | 17 | #160 | — |
| 277 | Remote Gamepad | `com.remotegamepad` | 17 | #594 | — |
| 278 | Carrion | `com.devolverdigital.carrion` | 16 | #497 | — |
| 279 | Cookie Clicker | `org.dashnet.cookieclicker` | 16 | #572 | — |
| 280 | Daily Mail: Breaking News | `com.dailymail.online` | 16 | #561 | — |
| 281 | Endel: Focus, Relax & Sleep | `com.endel.endel` | 16 | #434 | — |
| 282 | Falou - Fast language learning | `com.moymer.falou` | 16 | #80 | — |
| 283 | Galaxy Buds Pro Manager | `com.samsung.accessory.atticmgr` | 16 | #224 | — |
| 284 | Magic Eraser - AI Photo Editor | `com.duygiangdg.magiceraser` | 16 | #447 | — |
| 285 | Netto plus | `com.valuephone.vpnetto` | 16 | #373 | — |
| 286 | SteelSeries Arctis Companion | `com.steelseries.arctiscompanion` | 16 | #32 | — |
| 287 | Stimuler AI: English Fluency | `com.stimuler` | 16 | #478 | — |
| 288 | Whering:Digital Closet Stylist | `com.whering.app` | 16 | #483 | — |
| 289 | 红果短剧 - 好内容多品类随心看 | `com.phoenix.read.oversea.gp` | 16 | #99 | — |
| 290 | Cross Stitch: Color by Number | `com.inapp.cross.stitch` | 15 | #621 | — |
| 291 | Forest: Stay Focused | `cc.forestapp` | 15 | #295 | — |
| 292 | Garmin Connect™ | `com.garmin.android.apps.connectmobile` | 15 | #332 | — |
| 293 | Homescapes | `com.playrix.homescapes` | 15 | #343 | — |
| 294 | Kik — Messaging & Chat App | `kik.android` | 15 | #457 | — |
| 295 | Samsung Secure Folder | `com.samsung.knox.securefolder` | 15 | #57 | — |
| 296 | SHEIN-Shopping Online | `com.zzkko` | 15 | #392 | — |
| 297 | Shopee: Black Friday 2026 | `com.shopee.br` | 15 | #468 | — |
| 298 | Skritter: Write Chinese | `com.inkren.skritter.chinese` | 15 | #328 | — |
| 299 | Snes9x EX+ | `com.explusalpha.Snes9xPlus` | 15 | #151 | — |
| 300 | Squid: Take Notes, Markup PDFs | `com.steadfastinnovation.android.projectpapyrus` | 15 | #518 | — |
| 301 | AppKiller: close apps | `com.redsoft.appkiller` | 14 | #394 | — |
| 302 | Atoms - from Atomic Habits | `app.getatoms.android` | 14 | #198 | — |
| 303 | DuoCards - Vocabulary Builder | `com.duocards.app` | 14 | #407 | — |
| 304 | Farm Heroes Saga | `com.king.farmheroessaga` | 14 | #417 | — |
| 305 | GasBuddy: Find & Pay for Gas | `gbis.gbandroid` | 14 | #388 | — |
| 306 | Hearthstone | `com.blizzard.wtcg.hearthstone` | 14 | #381 | — |
| 307 | Moises: The Musician's AI App | `ai.moises` | 14 | #139 | — |
| 308 | Samsung Flow | `com.samsung.android.galaxycontinuity` | 14 | #258 | — |
| 309 | Sleep Cycle: Sleep Tracker | `com.northcube.sleepcycle` | 14 | #460 | — |
| 310 | Too Good To Go: End Food Waste | `com.app.tgtg` | 14 | #158 | — |
| 311 | Video downloader - Story Saver | `instagram.video.downloader.story.saver.ig` | 14 | #318 | — |
| 312 | AlfredCamera Home Security app | `com.ivuu` | 13 | #441 | — |
| 313 | Calculator | `com.miui.calculator` | 13 | #438 | — |
| 314 | Crunchyroll | `com.crunchyroll.crunchyroid` | 13 | #747 | — |
| 315 | Gaminik: Auto Screen Translate | `com.gaminik.i18n` | 13 | #366 | — |
| 316 | German Dictionary for Learners | `de.verbformen.app` | 13 | #463 | — |
| 317 | Hik-Connect - for End User | `com.connect.enduser` | 13 | #36 | — |
| 318 | Home Connect | `com.bshg.homeconnect.android.release` | 13 | #37 | — |
| 319 | JioGames: Play Cloud Games | `com.jio.jiogames` | 13 | #161 | — |
| 320 | Justin Guitar Lessons & Songs | `net.musopia.fourchordsjustin` | 13 | #461 | — |
| 321 | LoveLust: Sex Diary & Tracker | `works.end.LoveLustR` | 13 | #614 | — |
| 322 | Meta Horizon | `com.oculus.twilight` | 13 | #335 | — |
| 323 | Music Speed Changer | `com.smp.musicspeed` | 13 | #542 | — |
| 324 | My Stocks Portfolio | `co.peeksoft.stocks` | 13 | #647 | — |
| 325 | Oura | `com.ouraring.oura` | 13 | #163 | — |
| 326 | Paprika Recipe Manager 4 | `com.hindsightlabs.paprika.android.v3` | 13 | #432 | — |
| 327 | Truck Manager - 2027 | `com.trophygames.truckmanager` | 13 | #311 | — |
| 328 | U: TV Player, Stream & Watch | `uk.co.uktv.dave` | 13 | #641 | — |
| 329 | YouMail: Spam Call Blocker | `com.youmail.android.vvm` | 13 | #339 | — |
| 330 | 3B Meteo - Weather Forecasts | `com.Meteosolutions.Meteo3b` | 12 | #403 | — |
| 331 | Anonymous Chat / AnonChat | `io.anonchat` | 12 | #336 | — |
| 332 | BimmerCode for BMW and MINI | `de.appomotive.bimmercode` | 12 | #292 | — |
| 333 | Collage Maker \| Photo Editor | `photoeditor.layout.collagemaker` | 12 | #493 | — |
| 334 | Compress Image Size KB MB | `com.iloveimg` | 12 | #321 | — |
| 335 | Educato: Exam Prep & Study | `com.educato.educato` | 12 | #313 | — |
| 336 | INCI Beauty - Cosmetics Scan | `com.incibeauty` | 12 | #617 | — |
| 337 | Monke - Habit Game | `com.kitemasters.monkeandroid` | 12 | #207 | — |
| 338 | Resplash - Wallpapers | `com.b_lam.resplash` | 12 | #415 | — |
| 339 | Samsung Find: Location Sharing | `com.samsung.android.app.find` | 12 | #259 | — |
| 340 | Samsung Theme Park | `com.samsung.android.themedesigner` | 12 | #54 | — |
| 341 | Speakly: Learn Languages Fast | `com.owlab.speakly` | 12 | #583 | — |
| 342 | Stocktwits: Trading Community | `org.stocktwits.android.activity` | 12 | #645 | — |
| 343 | Taobao | `com.taobao.taobao` | 12 | #411 | — |
| 344 | Webull-Trade Stocks & Options​ | `org.dayup.stocks.uk` | 12 | #649 | — |
| 345 | AmpereFlow: Battery Charging | `com.androxus.batterymeter` | 11 | #399 | — |
| 346 | Amplenote | `com.amplenote` | 11 | #327 | — |
| 347 | Any Command: PC Remote Control | `com.polyhistor.remoteme` | 11 | #208 | — |
| 348 | Balance: Meditation & Sleep | `com.elevatelabs.geonosis` | 11 | #605 | — |
| 349 | BBC Weather | `bbc.mobile.weather` | 11 | #171 | — |
| 350 | Cittamobi: Ônibus e Trilhos | `br.com.cittabus` | 11 | #541 | — |
| 351 | Digital Wellbeing | `com.samsung.android.wellbeing` | 11 | #65 | — |
| 352 | Douyin short video (抖音短视频, TikTok) | `com.ss.android.ugc.aweme` | 11 | #33 | — |
| 353 | Evil Hunter Tycoon | `com.superplanet.evilhunter` | 11 | #312 | — |
| 354 | Freebie Alerts: Free Stuff App | `com.rodolfogs.nextdooralerts` | 11 | #382 | — |
| 355 | HeeSay: LGBTQ+ Community | `com.blued.international` | 11 | #562 | — |
| 356 | Kickstarter | `com.kickstarter.kickstarter` | 11 | #266 | — |
| 357 | Learn Languages with Music | `com.elasthink.lyricstraining` | 11 | #199 | — |
| 358 | Mackolik Live Score \| M Scores | `com.kokteyl.mackolik` | 11 | #540 | — |
| 359 | MyTelkomsel – Buy Internet | `com.telkomsel.telkomselcm` | 11 | #517 | — |
| 360 | Pitch Trainer - Ear Training | `com.eartraining.pitchtrainer` | 11 | #462 | — |
| 361 | Riley: Emotion & Mood Tracker | `com.nusretuzman.riley` | 11 | #230 | — |
| 362 | Samsung Cloud | `com.samsung.android.scloud` | 11 | #64 | — |
| 363 | Samsung Sound | `com.sec.android.av.samsungsound` | 11 | #223 | — |
| 364 | Smart Tutor for SAMSUNG Mobile | `com.rsupport.rs.activity.rsupport.aas2` | 11 | #222 | — |
| 365 | Speak English with Loora AI | `com.loora.app` | 11 | #347 | — |
| 366 | Sprechübung | `ai.englishcoach.intensiv` | 11 | #523 | — |
| 367 | Unmatched Air Traffic Control | `com.vector3d.uatc` | 11 | #14 | — |
| 368 | Vigloo - Premier Short Dramas | `com.vigloo` | 11 | #652 | — |
| 369 | YouTube for Android TV | `com.google.android.youtube.tv` | 11 | #744 | — |
| 370 | Action Notch: Touch The Notch | `com.androxus.touchthenotch` | 10 | #69 | — |
| 371 | AMap Global | `com.autonavi.minimap` | 10 | #310 | — |
| 372 | Backrooms Online: Coop Escape | `com.IndieFist.Backrooms.Anomaly` | 10 | #532 | — |
| 373 | Bubble Screen Translate | `com.niven.translator` | 10 | #393 | — |
| 374 | Canva | `com.canva.editor` | 10 | #754 | — |
| 375 | Cell to Singularity: Evolution | `com.computerlunch.evolution` | 10 | #571 | — |
| 376 | Chill Live Wallpaper | `com.chilllive.chillwallpaperproject` | 10 | #603 | — |
| 377 | Computer Science Calculations | `it.Ettore.calcoliinformatici` | 10 | #45 | — |
| 378 | EarGasm: Audio Stories Search | `com.eargasm.search` | 10 | #356 | — |
| 379 | Electrical Calculations | `it.Ettore.calcolielettrici` | 10 | #288 | — |
| 380 | enjoei: compre e venda de tudo | `br.com.enjoei.app` | 10 | #467 | — |
| 381 | EWA: Learn Languages | `com.ewa.ewaapp` | 10 | #444 | — |
| 382 | Fast Notepad | `net.fast_notepad_notes_app.fastnotepad` | 10 | #536 | — |
| 383 | FC Forum: FC Mobile Database | `com.fcmobileforum.com` | 10 | #306 | — |
| 384 | Financial Times: Business News | `com.ft.news` | 10 | #556 | — |
| 385 | Glovo: Food & Grocery Delivery | `com.glovo` | 10 | #340 | — |
| 386 | K MANGA | `com.kodansha.kmanga` | 10 | #504 | — |
| 387 | Lingvano: Sign Language - ASL | `com.lingvano.app` | 10 | #400 | — |
| 388 | Metronome Beats | `com.andymstone.metronome` | 10 | #448 | — |
| 389 | Nice Catch | `com.samsung.android.app.goodcatch` | 10 | #56 | — |
| 390 | Node Motion | `com.shallwaystudio.nodemotion` | 10 | #449 | — |
| 391 | Panorama 360 Camera | `com.vtcreator.android360` | 10 | #320 | — |
| 392 | Remixlive - Make Music & Beats | `com.mixvibes.remixlive` | 10 | #554 | — |
| 393 | Ring - Always Home | `com.ringapp` | 10 | #268 | — |
| 394 | Samsung Accessory Service | `com.samsung.accessory` | 10 | #226 | — |
| 395 | Samsung Digital Wellbeing &amp; Parental Controls | `com.samsung.android.forest` | 10 | #48 | — |
| 396 | Samsung NotiStar | `com.samsung.systemui.notilus` | 10 | #52 | — |
| 397 | Speak: Language Learning | `com.selabs.speak` | 10 | #78 | — |
| 398 | Trailforks | `com.pinkbike.trailforks` | 10 | #534 | — |
| 399 | 2048 | `com.tpcstld.twozerogame` | 9 | #405 | — |
| 400 | Addons for Minecraft | `com.kayenworks.mcpeaddons` | 9 | #390 | — |
| 401 | AlifBee - Learn Arabic Easily | `tr.com.arabeeworld.arabee` | 9 | #193 | — |
| 402 | Amazing Marvin: ADHD Planner | `com.amazingmarvin.marvin` | 9 | #186 | — |
| 403 | Apple Music | `com.apple.android.music` | 9 | #745 | — |
| 404 | Block Out! - Color Sort Puzzle | `com.grandgames.catblockjam` | 9 | #385 | — |
| 405 | Bugjaeger Mobile ADB - USB OTG | `eu.sisik.hackendebug` | 9 | #84 | — |
| 406 | Careem: Taxi, Food & Delivery | `com.careem.acma` | 9 | #177 | — |
| 407 | DailyBean: Simplest Journal | `com.bluesignum.bluediary` | 9 | #169 | — |
| 408 | Decibel X - Pro Sound Meter | `com.skypaw.decibel` | 9 | #550 | — |
| 409 | Display Assistant | `com.samsung.android.displayassistant` | 9 | #51 | — |
| 410 | GD Vashist - AstroScience | `com.wAstroscience_14514232` | 9 | #633 | — |
| 411 | HappyScribe: AI Notetaker | `com.happyscribe.mobile` | 9 | #319 | — |
| 412 | Iceraven Browser | `io.github.forkmaintainers.iceraven` | 9 | #71 | — |
| 413 | Islam360: Quran, Hadith, Qibla | `com.islam360` | 9 | #475 | — |
| 414 | Meb : หนังสือดี นิยายดัง | `com.askmedia.meb` | 9 | #326 | — |
| 415 | Medito: Meditation & Sleep | `meditofoundation.medito` | 9 | #281 | — |
| 416 | Musicboard: Letterbox of Music | `com.musicboard` | 9 | #549 | — |
| 417 | NetWall - No VPN/ROOT Firewall | `com.ysy.app.firewall` | 9 | #94 | — |
| 418 | Nike Training Club | `com.nike.ntc` | 9 | #166 | — |
| 419 | PENUP – Drawing-sharing SNS | `com.sec.penup` | 9 | #227 | — |
| 420 | PS Remote Play | `com.playstation.remoteplay` | 9 | #182 | — |
| 421 | PS Remote Play for TV | `com.playstation.remoteplay.tv` | 9 | #180 | — |
| 422 | PS4 Second Screen | `com.playstation.mobile2ndscreen` | 9 | #179 | — |
| 423 | Rabit: Habit Tracker & Planner | `com.blu.rabito` | 9 | #145 | — |
| 424 | Rapido: Bike-Taxi, Auto & Cabs | `com.rapido.passenger` | 9 | #333 | — |
| 425 | RenderZ: FC Mobile Database | `com.fifarenderz.fifarenderzapp` | 9 | #305 | — |
| 426 | Root: Community Chat & Voice | `com.rootapp.mobile` | 9 | #422 | — |
| 427 | Samsung EdgeTouch | `com.samsung.android.app.edgetouch` | 9 | #55 | — |
| 428 | Samsung Food: Meal Planner | `com.foodient.whisk` | 9 | #354 | — |
| 429 | Samsung Keys Cafe | `com.samsung.android.keyscafe` | 9 | #66 | — |
| 430 | Samsung Level | `com.sec.samsungsoundphone` | 9 | #61 | — |
| 431 | Samsung Routines + | `com.samsung.android.app.routineplus` | 9 | #50 | — |
| 432 | Samsung Shop: Black Friday | `com.samsung.ecomm.global.gbr` | 9 | #231 | — |
| 433 | Satori Reader | `com.braksoftware.SatoriReader` | 9 | #531 | — |
| 434 | Tamasha: Live TV, Movies | `com.spbtv.mobilinktv` | 9 | #580 | — |
| 435 | Tapas – Comics and Novels | `com.tapastic` | 9 | #83 | — |
| 436 | tapmad: Live Sports | `com.tapmad.tapmadtv` | 9 | #578 | — |
| 437 | The Abandoned Planet | `com.snapbreak.theabandonedplanet` | 9 | #498 | — |
| 438 | The Weather Network | `com.pelmorex.WeatherEyeAndroid` | 9 | #474 | — |
| 439 | TV Listings Italy - CisanaTV+ | `com.cisana.guidatv` | 9 | #429 | — |
| 440 | uTalk - Learn 150+ Languages | `com.eurotalk.uTalk` | 9 | #77 | — |
| 441 | Virtual Scoreboard: Keep Score | `com.leonardobortolotti.virtualscoreboard` | 9 | #553 | — |
| 442 | VNeID | `com.vnid` | 9 | #294 | — |
| 443 | Widgetable: Besties & Couples | `com.widgetable.theme.android` | 9 | #668 | — |
| 444 | 5G Only Network Mode | `com.hunteralex.fivegonly` | 8 | #358 | — |
| 445 | Al Quran Indonesia | `com.andi.alquran.id` | 8 | #477 | — |
| 446 | ArduController | `it.Ettore.arducontroller` | 8 | #43 | — |
| 447 | Audio Remote | `com.samsung.samsungband` | 8 | #60 | — |
| 448 | Bring! Grocery Shopping List | `ch.publisheria.bring` | 8 | #371 | — |
| 449 | BritBox: Home of British TV | `com.britbox.us` | 8 | #85 | — |
| 450 | Camera Assistant | `com.samsung.android.app.cameraassistant` | 8 | #53 | — |
| 451 | Capybara Go! | `com.habby.capybara` | 8 | #548 | — |
| 452 | Depop - Buy & Sell Clothes | `com.depop` | 8 | #565 | — |
| 453 | Disney+ | `com.disney.disneyplus` | 8 | #739 | — |
| 454 | Dunk Shot | `com.ketchapp.dunkshot` | 8 | #625 | — |
| 455 | Electrical Cost | `it.Ettore.spesaelettrica` | 8 | #47 | — |
| 456 | Fortelling - Story Writing | `app.fortelling` | 8 | #144 | — |
| 457 | Govee Home | `com.govee.home` | 8 | #277 | — |
| 458 | Gumtree – Buy & Sell | `com.gumtree.android` | 8 | #216 | — |
| 459 | Hadith Encyclopedia | `com.saltanera.hadits` | 8 | #575 | — |
| 460 | IMAIOS vet-Anatomy | `net.imaios.vetanatomy` | 8 | #612 | — |
| 461 | Infinite Arabic | `com.jernung.infinite.ara` | 8 | #156 | — |
| 462 | Learn Urdu - Beginners | `com.breboucas.urduparaviajar` | 8 | #91 | — |
| 463 | Mapy.com | `cz.seznam.mapy` | 8 | #287 | — |
| 464 | MyJio: For Everything Jio | `com.jio.myjio` | 8 | #325 | — |
| 465 | Navionics® Boating | `it.navionics.singleAppMarineLakesHD` | 8 | #344 | — |
| 466 | Nest | `com.nest.android` | 8 | #279 | — |
| 467 | Nine - Email & Calendar | `com.ninefolders.hd3` | 8 | #408 | — |
| 468 | PaperKnife Plus - PDF Editor | `paperknife.plus` | 8 | #75 | — |
| 469 | Photovoltaic Calculations | `it.ettoregallina.calcolifotovoltaici` | 8 | #289 | — |
| 470 | PlayStation Messages - Check your online friends | `com.playstation.mobilemessenger` | 8 | #70 | — |
| 471 | Pocket: Save. Read. Grow. | `com.ideashower.readitlater.pro` | 8 | #73 | — |
| 472 | ProCCD - Digital Film Camera | `com.cerdillac.proccd` | 8 | #601 | — |
| 473 | Proton VPN | `ch.protonvpn.android` | 8 | #117 | — |
| 474 | QuickLyric - Instant Lyrics | `com.geecko.QuickLyric` | 8 | #63 | — |
| 475 | RaspController | `it.Ettore.raspcontroller` | 8 | #44 | — |
| 476 | Samsung News | `com.samsung.android.app.spage` | 8 | #39 | — |
| 477 | Shuffles by Pinterest | `com.pinterest.shuffles` | 8 | #420 | — |
| 478 | SonarFace | `it.ettoregallina.sonarface` | 8 | #42 | — |
| 479 | StepUp Pedometer Step Counter | `com.thestepupapp.stepup` | 8 | #533 | — |
| 480 | TeraBox | `com.dubox.drive` | 8 | #98 | — |
| 481 | Ticketmaster－Buy, Sell Tickets | `com.ticketmaster.mobile.android.na` | 8 | #87 | — |
| 482 | Tinder | `com.tinder` | 8 | #748 | — |
| 483 | Tiny Decisions | `com.nixwang.tinydecisions` | 8 | #93 | — |
| 484 | Waze | `com.waze` | 8 | #114 | — |
| 485 | Wikiloc - Trails of the World | `com.wikiloc.wikilocandroid` | 8 | #376 | — |
| 486 | Yoga \| Down Dog | `com.downdogapp` | 8 | #618 | — |
| 487 | Zalo | `com.zing.zalo` | 8 | #737 | — |
| 488 | 멜론(Melon) | `com.iloen.melon` | 8 | #552 | — |
| 489 | Al Quran (Tafsir & by Word) | `com.greentech.quran` | 7 | #278 | — |
| 490 | Blackbook: SSC English Vocab+ | `in.qmaths.blackbook` | 7 | #329 | — |
| 491 | Bluetooth Keyboard & Mouse | `io.appground.blek` | 7 | #134 | — |
| 492 | DI.FM: Electronic Music Radio | `com.audioaddict.di` | 7 | #623 | — |
| 493 | Dividend Tracker: Stock Market | `com.divtracker.stockapp` | 7 | #442 | — |
| 494 | DraStic | `com.dsemu.drastic` | 7 | #74 | — |
| 495 | Ethaf إتحاف | `com.ASC.Ethaaf` | 7 | #202 | — |
| 496 | Eventbrite App | `com.eventbrite.attendee` | 7 | #215 | — |
| 497 | Find Me Gluten Free | `com.fmgf.free` | 7 | #454 | — |
| 498 | Fuelmeter - AI Fuel Tracker | `com.yurani.fuelmeter` | 7 | #528 | — |
| 499 | Gauth: AI Study Companion | `com.education.android.h.intelligence` | 7 | #375 | — |
| 500 | Goodnotes: AI Notes, Docs, PDF | `com.goodnotes.android.app` | 7 | #255 | — |
| 501 | Jibreel: Learn Islam App | `com.jibreel.jibreel` | 7 | #263 | — |
| 502 | JKUpdates Jobs, JK News, Mocks | `in.jkupdates.JKUpdates` | 7 | #651 | — |
| 503 | Jolt : Phone App | `com.icubeaccess.phoneapp` | 7 | #642 | — |
| 504 | Just Eat: Food and Shops | `com.justeat.app.uk` | 7 | #264 | — |
| 505 | KFC UKI – Order and Delivery | `com.yum.colonelsclub` | 7 | #639 | — |
| 506 | Lean: AI Macro Tracker | `ai.calorie.tracker` | 7 | #265 | — |
| 507 | Learn Arabic. Speak Arabic | `com.atistudios.italk.ar` | 7 | #194 | — |
| 508 | Lighting Calculations | `it.Ettore.calcoliilluminotecnici` | 7 | #46 | — |
| 509 | Lojong: Meditation & Sleep | `br.com.lojong` | 7 | #357 | — |
| 510 | ManaBox MTG | `skilldevs.com.manabox` | 7 | #609 | — |
| 511 | Masterstrap | `com.masterstrap.app` | 7 | #666 | — |
| 512 | Mealbird: Macro Meal Planner | `app.mealbird` | 7 | #395 | — |
| 513 | MyDramaList - Asian Drama DB | `com.mydramalist.app` | 7 | #334 | — |
| 514 | Nuki Smart Lock | `io.nuki` | 7 | #217 | — |
| 515 | Pentastic | `com.samsung.android.pentastic` | 7 | #67 | — |
| 516 | PlayStation Family | `com.playstation.ohana.android` | 7 | #181 | — |
| 517 | Postman Mini- API Testing Tool | `com.ace.minipostman` | 7 | #148 | — |
| 518 | Prime Video | `com.amazon.avod.thirdpartyclient` | 7 | #730 | — |
| 519 | PrinterShare | `com.dynamixsoftware.printershare` | 7 | #136 | — |
| 520 | Quran for Android - Quran.com | `com.quran.labs.androidquran` | 7 | #219 | — |
| 521 | Randonautica | `com.randonautica.app` | 7 | #296 | — |
| 522 | Samsung Tips | `com.samsung.android.app.tips` | 7 | #59 | — |
| 523 | Silq - Learn Languages Now | `com.ios.dari.app` | 7 | #157 | — |
| 524 | Spoke Route Planner | `com.underwood.route_optimiser` | 7 | #584 | — |
| 525 | Subway - UK & I | `com.subway.mobile.emea.tuki` | 7 | #638 | — |
| 526 | Tile Club - Match Puzzle Games | `com.gamovation.tileclub` | 7 | #103 | — |
| 527 | Tuta Mail: Secure Email | `de.tutao.tutanota` | 7 | #667 | — |
| 528 | Unfold: Story & Reels Maker | `com.moonlab.unfold` | 7 | #124 | — |
| 529 | Voidpet Garden: Mental Health | `com.voidpet` | 7 | #90 | — |
| 530 | WorkingHours Time Tracker | `partl.workinghours` | 7 | #137 | — |
| 531 | AccuRadio | `com.slipstream.accuradio` | 6 | #86 | — |
| 532 | Alta Daily: Digital AI Closet | `com.alta` | 6 | #218 | — |
| 533 | Bobble AI Keyboard Memes, Gifs | `com.touchtalent.bobbleapp` | 6 | #484 | — |
| 534 | DataBody: Weight Tracker | `com.dencreak.weightwar` | 6 | #82 | — |
| 535 | EMO Pet | `com.livingai.emopet` | 6 | #275 | — |
| 536 | F-Droid | `org.fdroid.fdroid` | 6 | #35 | — |
| 537 | Gamers GLTool with Game Tuner | `inc.trilokia.gfxtool.free` | 6 | #348 | — |
| 538 | Google Chrome | `com.android.chrome` | 6 | #256 | — |
| 539 | Grok | `ai.x.grok` | 6 | #751 | — |
| 540 | Hamdoku: Sudoku Logic Puzzle | `com.mobirix.hamdoku` | 6 | #650 | — |
| 541 | HBO Max | `com.wbd.hbomax` | 6 | #741 | — |
| 542 | Kalaam - Learn Quranic Arabic | `com.areebb.Kalaam` | 6 | #573 | — |
| 543 | Krakio: Daily Trivia Dive | `com.krillion.app` | 6 | #424 | — |
| 544 | lares 4.0 | `it.kseniasecurity.lares4` | 6 | #41 | — |
| 545 | Lemonlet Water Tracker | `com.lemonpiggy.drinkwater` | 6 | #192 | — |
| 546 | LightElf | `com.canwin.lightelf` | 6 | #40 | — |
| 547 | McDonald's | `com.mcdonalds.mobileapp` | 6 | #209 | — |
| 548 | NetMirror | `app.netmirror.netmirrornew` | 6 | #359 | — |
| 549 | Pillars: Prayer Times & Qibla | `com.pillars.pillars` | 6 | #421 | — |
| 550 | Poweramp | `com.maxmpz.audioplayer` | 6 | #724 | — |
| 551 | Rain Alarm | `de.mdiener.rain.usa` | 6 | #581 | — |
| 552 | Rise Up: Balloon Game | `com.riseup.game` | 6 | #138 | — |
| 553 | Samsung Kids | `com.sec.android.app.kidshome` | 6 | #49 | — |
| 554 | SET: Card Game & Brain Puzzle | `com.zigdonliad.Sets` | 6 | #132 | — |
| 555 | Skool | `com.skool.skoolcommunities` | 6 | #88 | — |
| 556 | Songkick Concerts | `com.songkick` | 6 | #89 | — |
| 557 | Train App: Easy Ticket Booking | `com.railyatri.in.mobile` | 6 | #607 | — |
| 558 | TrainPal - Cheap Train Tickets | `com.pal.train` | 6 | #153 | — |
| 559 | Valorant Tracker - Valking.gg | `www.valking.gg` | 6 | #558 | — |
| 560 | WEBTOON | `com.naver.linewebtoon` | 6 | #750 | — |
| 561 | Whicons - White Icon Pack | `com.whicons.iconpack` | 6 | #196 | — |
| 562 | Allocate Loop | `com.allocatesoftware.loop` | 5 | #282 | — |
| 563 | Bleach Bypass | `com.bleachbypass.app` | 5 | #664 | — |
| 564 | Blue Light Card: NHS Discounts | `com.bluelightcard.user` | 5 | #261 | — |
| 565 | BNF + BNFC | `com.pharmpress.bnf` | 5 | #195 | — |
| 566 | Bumble | `com.bumble.app` | 5 | #25 | — |
| 567 | Dua & Ruqyah (Hisnul Muslim) | `com.ihadis.dua` | 5 | #200 | — |
| 568 | Google Messages | `com.google.android.apps.messaging` | 5 | #733 | — |
| 569 | Home Tester Club | `com.brandpower.htc` | 5 | #280 | — |
| 570 | Influenster | `com.influenster` | 5 | #267 | — |
| 571 | INSMART Health | `com.lefu.insmart` | 5 | #170 | — |
| 572 | iSmartgate Access | `com.ismartgate.app` | 5 | #276 | — |
| 573 | JBL Headphones | `jbl.stc.com` | 5 | #240 | — |
| 574 | JioHotstar | `in.startv.hotstar` | 5 | #749 | — |
| 575 | MYTVOnline+ IPTV Player | `m.formuler.mol.plus` | 5 | #494 | — |
| 576 | NHS App | `com.nhs.online.nhsonline` | 5 | #191 | — |
| 577 | Ninja Arashi 3 | `com.bpg.ninjaarashi3` | 5 | #18 | — |
| 578 | Northern train tickets & times | `org.northernrail.android` | 5 | #271 | — |
| 579 | OLED Control: LG TV Remote | `com.tully.ohledcontrol` | 5 | #81 | — |
| 580 | Pattern Health | `health.pattern.android` | 5 | #150 | — |
| 581 | PerfectSwing:Rally Highlights | `com.perfectswing.tennis` | 5 | #437 | — |
| 582 | RingGo: Mobile Car Parking App | `co.uk.ringgo.android` | 5 | #152 | — |
| 583 | Samsung Global Goals | `com.samsung.sree` | 5 | #211 | — |
| 584 | Samsung Music | `com.sec.android.app.music` | 5 | #746 | — |
| 585 | Save, earn, thrive with TOTUM | `com.totum.student` | 5 | #38 | — |
| 586 | Score! Hero | `com.firsttouchgames.story` | 5 | #665 | — |
| 587 | Simply Learn Urdu | `simply.learn.urdu` | 5 | #205 | — |
| 588 | SoundCloud | `com.soundcloud.android` | 5 | #734 | — |
| 589 | Speech Recognition & Synthesis | `com.google.android.tts` | 5 | #121 | — |
| 590 | Student Beans: College Deals | `com.studentbeans.studentbeans` | 5 | #201 | — |
| 591 | Telegram | `org.telegram.messenger` | 5 | #735 | — |
| 592 | TfL Go: Plan, Pay, Travel | `uk.gov.tfl.gotfl` | 5 | #154 | — |
| 593 | The Arsenal: Official App | `com.arsenal.official` | 5 | #165 | — |
| 594 | The Hindu: India & World News | `com.mobstac.thehindu` | 5 | #351 | — |
| 595 | Vaporgram Photo & Video Editor | `maa.vaporwave_editor_glitch_vhs_trippy` | 5 | #10 | — |
| 596 | Virtual Shuffle - Truly Random | `org.virock.virtualshufflev2` | 5 | #423 | — |
| 597 | VR Player – 3D 360 & SBS Video | `app.ellipse.vrplayer` | 5 | #6 | — |
| 598 | Whatnot: Shop, Sell, Connect | `com.whatnot_mobile` | 5 | #79 | — |
| 599 | Whitebook: Decisão Médica | `com.medprescricao` | 5 | #521 | — |
| 600 | Wink | `com.meitu.wink` | 5 | #31 | — |
| 601 | Zwart - Black Icon Pack | `com.blackiconpack.zwart` | 5 | #213 | — |
| 602 | بلال \| Bilal | `com.arabiait.belal` | 5 | #172 | — |
| 603 | AdGuard | `com.adguard.android` | 4 | #23 | — |
| 604 | APKMirror Installer | `com.apkmirror.helper.prod` | 4 | #140 | — |
| 605 | DramaBox | `com.storymatrix.drama` | 4 | #722 | — |
| 606 | Google | `com.google.android.googlequicksearchbox` | 4 | #364 | — |
| 607 | iPusnas | `mam.reader.ipusnas` | 4 | #595 | — |
| 608 | LINE | `jp.naver.line.android` | 4 | #20 | — |
| 609 | Screen Translate | `com.spaceship.screen.textcopy` | 4 | #297 | — |
| 610 | ScreenZen | `com.screenzen` | 4 | #127 | — |
| 611 | Shadow Fight 2 | `com.nekki.shadowfight` | 4 | #729 | — |
| 612 | Suno | `com.suno.android` | 4 | #740 | — |
| 613 | VK Video | `com.vk.vkvideo` | 4 | #3 | — |
| 614 | YouTube TV | `com.google.android.apps.youtube.unplugged` | 4 | #743 | — |
| 615 | ZEE5 (Android TV) | `com.graymatrix.did` | 4 | #727 | — |
| 616 | 1DM+ | `idm.internet.download.manager.plus` | 3 | #7 | — |
| 617 | Android Auto | `com.google.android.projection.gearhead` | 3 | #15 | — |
| 618 | Anghami | `com.anghami` | 3 | #131 | — |
| 619 | atvTools | `dev.vodik7.atvtools` | 3 | #723 | — |
| 620 | BandLab | `com.bandlab.bandlab` | 3 | #726 | — |
| 621 | CamScanner | `com.intsig.camscanner` | 3 | #100 | — |
| 622 | Coddy | `tech.coddy.coddyapp` | 3 | #104 | — |
| 623 | Cronometer | `com.cronometer.android.gold` | 3 | #30 | — |
| 624 | Deezer | `deezer.android.app` | 3 | #718 | — |
| 625 | DramaWave | `com.dramawave.app` | 3 | #736 | — |
| 626 | Facebook Lite | `com.facebook.lite` | 3 | #716 | — |
| 627 | Flipkart | `com.flipkart.android` | 3 | #363 | — |
| 628 | Gmail | `com.google.android.gm` | 3 | #717 | — |
| 629 | Life360 | `com.life360.android.safetymapd` | 3 | #106 | — |
| 630 | MEGA | `mega.privacy.android.app` | 3 | #26 | — |
| 631 | Minecraft | `com.mojang.minecraftpe` | 3 | #731 | — |
| 632 | MovieBox TV | `com.community.mbox.tv` | 3 | #714 | — |
| 633 | MX Player Pro | `com.mxtech.videoplayer.pro` | 3 | #19 | — |
| 634 | My Talking Tom 2 | `com.outfit7.mytalkingtom2` | 3 | #720 | — |
| 635 | Netflix (Android TV) | `com.netflix.ninja` | 3 | #728 | — |
| 636 | Pdb | `pdb.app` | 3 | #11 | — |
| 637 | ReadEra | `org.readera` | 3 | #119 | — |
| 638 | Samsung Notes | `com.samsung.android.app.notes` | 3 | #107 | — |
| 639 | SonyLIV (Android TV) | `com.sonyliv` | 3 | #738 | — |
| 640 | Spotify (TV) | `com.spotify.tv.android` | 3 | #112 | — |
| 641 | Stremio Android TV | `com.stremio.one` | 3 | #732 | — |
| 642 | TIDAL | `com.aspiro.tidal` | 3 | #719 | — |
| 643 | UNO | `com.matteljv.uno` | 3 | #715 | — |
| 644 | VSCO | `com.vsco.cam` | 3 | #725 | — |
| 645 | Yandex Music | `ru.yandex.music` | 3 | #721 | — |
| 646 | YouTube VR | `com.google.android.apps.youtube.vr.oculus` | 3 | #27 | — |
| 647 | Zedge Wallpapers & Ringtones | `net.zedge.android` | 3 | #663 | — |
<!-- AI_PATCH_RANKING_END -->