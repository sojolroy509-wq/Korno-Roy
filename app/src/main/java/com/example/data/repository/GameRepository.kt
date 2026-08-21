package com.example.data.repository

import com.example.data.model.Game
import com.example.data.model.GameCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class GameRepository {

    private val gamesList: List<Game> = listOf(
        Game(
            id = "genshin_impact",
            title = "Genshin Impact",
            developer = "COGNOSPHERE PTE. LTD.",
            genre = "Open-World Action RPG",
            category = "Action",
            rating = 4.3f,
            reviewCount = "4.2M reviews",
            downloads = "100M+ Downloads",
            coverUrl = "https://images.unsplash.com/photo-1542751371-adc38448a05e?w=800&auto=format&fit=crop&q=80",
            bannerUrl = "https://images.unsplash.com/photo-1511512578047-dfb367046420?w=1200&auto=format&fit=crop&q=80",
            description = "Step into Teyvat, a vast world teeming with life and flowing with elemental energy. You and your sibling arrived here from another world. Separated by an unknown god, stripped of your powers, and cast into a deep slumber, you now awake to a world very different from when you first arrived.",
            extendedDescription = "Embark on a journey across Teyvat to seek answers from The Seven — the gods of each element. Throughout this wondrous world, explore every inch of the land, join forces with a diverse range of playable characters, and unravel the countless mysteries that Teyvat holds.\n\nClimb any mountain, swim across rivers, and glide over the world below, taking in the jaw-dropping scenery every step of the way. Harness the seven elements to unleash elemental reactions. Anemo, Electro, Hydro, Pyro, Cryo, Dendro, and Geo interact in all sorts of ways, and Vision wielders have the power to turn this to their advantage.",
            features = listOf(
                "Massive Open World to explore across 7 nations",
                "Elemental combat system with dynamic reactions",
                "Stunning anime visuals and orchestrated soundtrack",
                "Co-op multiplayer with cross-platform progression"
            ),
            screenshots = listOf(
                "https://images.unsplash.com/photo-1542751371-adc38448a05e?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1511512578047-dfb367046420?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1579373903781-fd5c0c30c4cd?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1550745165-9bc0b252726f?w=800&auto=format&fit=crop&q=80"
            ),
            size = "3.2 GB",
            version = "v5.1.0",
            contentRating = "Teen (12+)",
            platform = "Android • Cross-Platform",
            playStorePackage = "com.miHoYo.GenshinImpact",
            officialStoreUrl = "https://play.google.com/store/apps/details?id=com.miHoYo.GenshinImpact",
            officialStoreName = "Google Play",
            isOfflineSupported = false,
            isTrending = true,
            tags = listOf("Anime", "RPG", "Open World", "Multiplayer")
        ),
        Game(
            id = "cod_mobile",
            title = "Call of Duty: Mobile",
            developer = "Activision Publishing, Inc.",
            genre = "First-Person Shooter",
            category = "Action",
            rating = 4.4f,
            reviewCount = "15.8M reviews",
            downloads = "500M+ Downloads",
            coverUrl = "https://images.unsplash.com/photo-1538481199705-c710c4e965fc?w=800&auto=format&fit=crop&q=80",
            bannerUrl = "https://images.unsplash.com/photo-1550745165-9bc0b252726f?w=1200&auto=format&fit=crop&q=80",
            description = "Call of Duty: Mobile brings the iconic FPS gaming experience to your fingertips. Play classic multiplayer maps and modes anytime, anywhere. 100-player Battle Royale battleground? Fast 5v5 team deathmatch? Sniper vs sniper battle?",
            extendedDescription = "Experience console quality HD gaming on your phone with customizable and intuitive controls, voice and text chat with your friends, and thrilling 3D graphics and sound. Experience the thrill of the world's most beloved shooter game, now on your phone for easy on-the-go fun.\n\nWhether in Multiplayer mode such as Team Deathmatch, Domination, and Kill-Confirmed on iconic maps like Shipment, Raid, and Standoff, or in the massive 100-player Battle Royale, Call of Duty: Mobile has it all!",
            features = listOf(
                "Console quality HD gaming on mobile with customizable controls",
                "Beloved multiplayer game modes and iconic maps",
                "Massive 100-player Battle Royale mode with vehicles",
                "Deep loadout personalization and weapon customization"
            ),
            screenshots = listOf(
                "https://images.unsplash.com/photo-1538481199705-c710c4e965fc?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1550745165-9bc0b252726f?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1511512578047-dfb367046420?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1563089145-599997674d42?w=800&auto=format&fit=crop&q=80"
            ),
            size = "2.8 GB",
            version = "v1.0.45",
            contentRating = "Mature 17+",
            platform = "Android • Mobile",
            playStorePackage = "com.activision.callofduty.shooter",
            officialStoreUrl = "https://play.google.com/store/apps/details?id=com.activision.callofduty.shooter",
            officialStoreName = "Google Play",
            isOfflineSupported = false,
            isTrending = true,
            tags = listOf("FPS", "Battle Royale", "Multiplayer", "Competitive")
        ),
        Game(
            id = "asphalt_legends",
            title = "Asphalt Legends Unite",
            developer = "Gameloft SE",
            genre = "Arcade Racing",
            category = "Racing",
            rating = 4.5f,
            reviewCount = "2.6M reviews",
            downloads = "100M+ Downloads",
            coverUrl = "https://images.unsplash.com/photo-1511919884226-fd3cad34687c?w=800&auto=format&fit=crop&q=80",
            bannerUrl = "https://images.unsplash.com/photo-1568605117036-5fe5e7bab0b7?w=1200&auto=format&fit=crop&q=80",
            description = "Spark your competitive soul with Asphalt Legends Unite. Join forces with other players to speed through intense arcade races, perform jaw-dropping stunts, and charge toward victory while driving hypercars from Ferrari, Porsche, and Lamborghini.",
            extendedDescription = "Take the wheel of hypercars by world-renowned manufacturers like Ferrari, Porsche, Lamborghini, and W Motors. Drive, boost, and perform stunts across dynamic real-world locations in single-player or multiplayer modes.\n\nExperience TouchDrive, an innovative driving control scheme that streamlines steering to let you focus on racing strategy, nitro management, and high-speed cornering stunts.",
            features = listOf(
                "Over 250 licensed hypercars meticulously detailed",
                "Cross-play multiplayer across all platforms",
                "TouchDrive innovative racing control mechanics",
                "Thrilling high-speed tracks in breathtaking locations worldwide"
            ),
            screenshots = listOf(
                "https://images.unsplash.com/photo-1511919884226-fd3cad34687c?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1568605117036-5fe5e7bab0b7?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1508098682722-e99c43a406b2?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1542751371-adc38448a05e?w=800&auto=format&fit=crop&q=80"
            ),
            size = "2.9 GB",
            version = "v4.2.1a",
            contentRating = "Everyone 10+",
            platform = "Android • Cross-Platform",
            playStorePackage = "com.gameloft.android.ANMP.GloftA9HM",
            officialStoreUrl = "https://play.google.com/store/apps/details?id=com.gameloft.android.ANMP.GloftA9HM",
            officialStoreName = "Google Play",
            isOfflineSupported = true,
            isTrending = true,
            tags = listOf("Racing", "Supercars", "Arcade", "High Graphics")
        ),
        Game(
            id = "dead_cells",
            title = "Dead Cells",
            developer = "Playdigious",
            genre = "Roguevania Action",
            category = "Adventure",
            rating = 4.7f,
            reviewCount = "180K reviews",
            downloads = "5M+ Downloads",
            coverUrl = "https://images.unsplash.com/photo-1579373903781-fd5c0c30c4cd?w=800&auto=format&fit=crop&q=80",
            bannerUrl = "https://images.unsplash.com/photo-1518709268805-4e9042af9f23?w=1200&auto=format&fit=crop&q=80",
            description = "Death is not the end. Play as a failed alchemical experiment and explore the sprawling, ever-changing castle to find out what happened on this gloomy island! Roguevania combat with permadeath and frenetic 2D action.",
            extendedDescription = "Dead Cells is a roguevania action platformer that requires you to master frantic 2D combat with a wide variety of weapons and skills against merciless minions and bosses. Kill. Die. Learn. Repeat.\n\nExplore interconnected levels with branching paths, unlock permanent upgrades, and discover secret areas tucked away in the deepest dungeons of the cursed island.",
            features = listOf(
                "Roguevania progressive exploration with replayability",
                "Frantic and dynamic 2D combat with dozens of weapons and spells",
                "Nonlinear progression with secret rooms and hidden paths",
                "Custom controls with full Bluetooth gamepad support"
            ),
            screenshots = listOf(
                "https://images.unsplash.com/photo-1579373903781-fd5c0c30c4cd?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1518709268805-4e9042af9f23?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1538481199705-c710c4e965fc?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1509198397868-475647b2a1e5?w=800&auto=format&fit=crop&q=80"
            ),
            size = "1.8 GB",
            version = "v3.3.16",
            contentRating = "Teen (12+)",
            platform = "Android • Offline Premium",
            playStorePackage = "com.playdigious.deadcells.mobile",
            officialStoreUrl = "https://play.google.com/store/apps/details?id=com.playdigious.deadcells.mobile",
            officialStoreName = "Google Play",
            isOfflineSupported = true,
            isTrending = false,
            tags = listOf("Roguelike", "Offline", "Action", "Indie Masterpiece")
        ),
        Game(
            id = "monument_valley",
            title = "Monument Valley",
            developer = "ustwo games",
            genre = "Geometric Puzzle Adventure",
            category = "Puzzle",
            rating = 4.8f,
            reviewCount = "250K reviews",
            downloads = "10M+ Downloads",
            coverUrl = "https://images.unsplash.com/photo-1618005182384-a83a8bd57fbe?w=800&auto=format&fit=crop&q=80",
            bannerUrl = "https://images.unsplash.com/photo-1509198397868-475647b2a1e5?w=1200&auto=format&fit=crop&q=80",
            description = "In Monument Valley you will manipulate impossible architecture and guide a silent princess through a stunningly beautiful world. Monument Valley is a surreal exploration through fantastical architecture and impossible geometry.",
            extendedDescription = "Guide the silent princess Ida through mysterious monuments, uncovering hidden paths, unfolding optical illusions, and outsmarting the enigmatic Crow People.\n\nEvery building is a handcrafted palace of optical puzzles, designed with serene minimalist geometry and accompanied by reactive ambient sound design that resonates with your movements.",
            features = listOf(
                "Inspired by M.C. Escher prints and minimalist 3D design",
                "Twist and drag to reshape the world and help Ida explore",
                "Bespoke audio reactive soundscapes tailored to world shifts",
                "Award-winning artistic direction and serene puzzle solving"
            ),
            screenshots = listOf(
                "https://images.unsplash.com/photo-1618005182384-a83a8bd57fbe?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1509198397868-475647b2a1e5?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1607604276583-eef5d076aa5f?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1560253023-3ec5d502959f?w=800&auto=format&fit=crop&q=80"
            ),
            size = "580 MB",
            version = "v3.4.92",
            contentRating = "Everyone",
            platform = "Android • Offline Premium",
            playStorePackage = "com.ustwo.monumentvalley",
            officialStoreUrl = "https://play.google.com/store/apps/details?id=com.ustwo.monumentvalley",
            officialStoreName = "Google Play",
            isOfflineSupported = true,
            isTrending = false,
            tags = listOf("Puzzle", "Artistic", "Relaxing", "Offline")
        ),
        Game(
            id = "minecraft",
            title = "Minecraft",
            developer = "Mojang",
            genre = "Sandbox Survival & Crafting",
            category = "Simulation",
            rating = 4.6f,
            reviewCount = "5.1M reviews",
            downloads = "50M+ Downloads",
            coverUrl = "https://images.unsplash.com/photo-1587614382346-4ec70e388b28?w=800&auto=format&fit=crop&q=80",
            bannerUrl = "https://images.unsplash.com/photo-1607604276583-eef5d076aa5f?w=1200&auto=format&fit=crop&q=80",
            description = "Create, explore and survive alone or with friends on mobile devices. Build anything you can imagine in Creative mode, or go on grand expeditions in Survival journeying across mysterious lands and into the depths of your own infinite worlds.",
            extendedDescription = "Explore randomly generated worlds and build amazing things from the simplest of homes to the grandest of castles. Play in creative mode with unlimited resources or mine deep into the world in survival mode, crafting weapons and armor to fend off dangerous mobs.\n\nDiscover the latest community creations in the marketplace! Get unique maps, skins, and texture packs from your favorite creators, or tweak how the game plays with slash commands and add-on packs.",
            features = listOf(
                "Infinite voxel worlds with endless creative possibilities",
                "Cross-play with friends across PC, console, and mobile",
                "Community creations in the official Marketplace",
                "Slash commands, add-ons, and deep redstone machinery"
            ),
            screenshots = listOf(
                "https://images.unsplash.com/photo-1587614382346-4ec70e388b28?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1607604276583-eef5d076aa5f?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1563089145-599997674d42?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1542751371-adc38448a05e?w=800&auto=format&fit=crop&q=80"
            ),
            size = "1.2 GB",
            version = "v1.21.30",
            contentRating = "Everyone 10+",
            platform = "Android • Cross-Platform",
            playStorePackage = "com.mojang.minecraftpe",
            officialStoreUrl = "https://play.google.com/store/apps/details?id=com.mojang.minecraftpe",
            officialStoreName = "Google Play",
            isOfflineSupported = true,
            isTrending = true,
            tags = listOf("Sandbox", "Multiplayer", "Crafting", "Open World")
        ),
        Game(
            id = "brawl_stars",
            title = "Brawl Stars",
            developer = "Supercell",
            genre = "3v3 Multiplayer & Battle Royale",
            category = "Action",
            rating = 4.4f,
            reviewCount = "24M reviews",
            downloads = "500M+ Downloads",
            coverUrl = "https://images.unsplash.com/photo-1563089145-599997674d42?w=800&auto=format&fit=crop&q=80",
            bannerUrl = "https://images.unsplash.com/photo-1518709268805-4e9042af9f23?w=1200&auto=format&fit=crop&q=80",
            description = "Fast-paced 3v3 multiplayer and battle royale made for mobile! Play with friends or solo across a variety of game modes in under three minutes. Unlock and upgrade dozens of Brawlers with powerful Super abilities.",
            extendedDescription = "Battle in multiple exhilarating game modes: Gem Grab (3v3), Showdown (Solo/Duo battle royale), Brawl Ball (3v3 soccer action), Bounty (3v3 score duel), and Heist (protect or crack the safe).\n\nCollect and upgrade a variety of Brawlers with signature Super abilities, Star Powers, and Gadgets! Level them up and collect unique skins to stand out in the arena.",
            features = listOf(
                "Multiple game modes: Gem Grab, Showdown, Brawl Ball, Bounty, Heist",
                "Dozens of unique Brawlers with Star Powers and Gadgets",
                "Special events and championship challenges",
                "Constantly evolving with new maps and seasons"
            ),
            screenshots = listOf(
                "https://images.unsplash.com/photo-1563089145-599997674d42?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1518709268805-4e9042af9f23?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1538481199705-c710c4e965fc?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1550745165-9bc0b252726f?w=800&auto=format&fit=crop&q=80"
            ),
            size = "850 MB",
            version = "v56.274",
            contentRating = "Everyone 10+",
            platform = "Android • Mobile",
            playStorePackage = "com.supercell.brawlstars",
            officialStoreUrl = "https://play.google.com/store/apps/details?id=com.supercell.brawlstars",
            officialStoreName = "Google Play",
            isOfflineSupported = false,
            isTrending = true,
            tags = listOf("Fast Action", "Multiplayer", "Esports", "Hero Brawler")
        ),
        Game(
            id = "ea_sports_fc",
            title = "EA SPORTS FC™ Mobile Soccer",
            developer = "Electronic Arts",
            genre = "Sports Simulation",
            category = "Sports",
            rating = 4.3f,
            reviewCount = "13M reviews",
            downloads = "100M+ Downloads",
            coverUrl = "https://images.unsplash.com/photo-1508098682722-e99c43a406b2?w=800&auto=format&fit=crop&q=80",
            bannerUrl = "https://images.unsplash.com/photo-1517649763962-0c623266ddc0?w=1200&auto=format&fit=crop&q=80",
            description = "EA SPORTS FC™ MOBILE Soccer brings the World's Game to your device with over 15,000 fully licensed players, 650+ teams, and 30+ leagues including UEFA Champions League, Premier League, and LALIGA.",
            extendedDescription = "Score big with football legends and superstar icons. Level up your Ultimate Team™ with true player personality, authentic team kits, broadcast presentation, and intense PvP modes.\n\nMaster the new Impact Controls: unleash devastating Power Shots, burst past defenders with Knock On, and shut down counter-attacks with authoritative Hard Tackles.",
            features = listOf(
                "True Player Personality reflecting real-world player attributes",
                "Dynamic Game Speed and Elite Shooting System",
                "Impact Controls like Power Shot, Knock On, and Hard Tackle",
                "Authentic UEFA Champions League tournament mode"
            ),
            screenshots = listOf(
                "https://images.unsplash.com/photo-1508098682722-e99c43a406b2?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1517649763962-0c623266ddc0?w=1200&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1511919884226-fd3cad34687c?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1568605117036-5fe5e7bab0b7?w=800&auto=format&fit=crop&q=80"
            ),
            size = "2.1 GB",
            version = "v24.0.03",
            contentRating = "Everyone",
            platform = "Android • Mobile",
            playStorePackage = "com.ea.gp.fifamobile",
            officialStoreUrl = "https://play.google.com/store/apps/details?id=com.ea.gp.fifamobile",
            officialStoreName = "Google Play",
            isOfflineSupported = false,
            isTrending = false,
            tags = listOf("Football", "Sports", "Multiplayer", "Official License")
        ),
        Game(
            id = "clash_of_clans",
            title = "Clash of Clans",
            developer = "Supercell",
            genre = "Strategy Combat",
            category = "Strategy",
            rating = 4.5f,
            reviewCount = "60M reviews",
            downloads = "500M+ Downloads",
            coverUrl = "https://images.unsplash.com/photo-1560253023-3ec5d502959f?w=800&auto=format&fit=crop&q=80",
            bannerUrl = "https://images.unsplash.com/photo-1550745165-9bc0b252726f?w=1200&auto=format&fit=crop&q=80",
            description = "Join millions of players worldwide as you build your village, raise a clan, and compete in epic Clan Wars! Mustachioed Barbarians, fire wielding Wizards, and other unique troops are waiting for you.",
            extendedDescription = "Journey to the Builder Base and discover new buildings and characters in a mysterious world. Defend your village with a multitude of Cannons, Bombs, Traps, Mortars, and Walls.\n\nPlan unique battle strategies with countless combinations of Spells, Troops, and Heroes! Team up with Clanmates in Friendly Wars, Clan Games, and high-stakes Clan War Leagues.",
            features = listOf(
                "Build your village into an unbeatable fortress",
                "Raise your own army of Barbarians, Archers, Hog Riders, and Dragons",
                "Battle with players worldwide and take their Trophies",
                "Team up in Clan Wars and Clan War Leagues for glory"
            ),
            screenshots = listOf(
                "https://images.unsplash.com/photo-1560253023-3ec5d502959f?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1550745165-9bc0b252726f?w=1200&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1563089145-599997674d42?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1542751371-adc38448a05e?w=800&auto=format&fit=crop&q=80"
            ),
            size = "620 MB",
            version = "v16.350.1",
            contentRating = "Everyone 10+",
            platform = "Android • Mobile",
            playStorePackage = "com.supercell.clashofclans",
            officialStoreUrl = "https://play.google.com/store/apps/details?id=com.supercell.clashofclans",
            officialStoreName = "Google Play",
            isOfflineSupported = false,
            isTrending = false,
            tags = listOf("Strategy", "Base Building", "Clan Wars", "Multiplayer")
        ),
        Game(
            id = "subway_surfers",
            title = "Subway Surfers",
            developer = "SYBO Games",
            genre = "Endless Runner",
            category = "Casual",
            rating = 4.6f,
            reviewCount = "40M reviews",
            downloads = "1B+ Downloads",
            coverUrl = "https://images.unsplash.com/photo-1551103782-8ab07afd45c1?w=800&auto=format&fit=crop&q=80",
            bannerUrl = "https://images.unsplash.com/photo-1509198397868-475647b2a1e5?w=1200&auto=format&fit=crop&q=80",
            description = "DASH as fast as you can! DODGE the oncoming trains! Help Jake, Tricky & Fresh escape from the grumpy Inspector and his dog in the most popular endless runner of all time.",
            extendedDescription = "Run along the subway tracks with colorful and vivid HD graphics! Hoverboard Surfing with paint powered jetpacks and lightning fast swipe acrobatics.\n\nChallenge and help your friends in the top endless runner. Travel to new cities around the world every season with the World Tour updates!",
            features = listOf(
                "Grind trains with your cool crew and hoverboards",
                "Lightning fast swipe acrobatics and power-ups",
                "World Tour visiting different iconic cities each month",
                "Paint powered jetpack and magnet coin collectors"
            ),
            screenshots = listOf(
                "https://images.unsplash.com/photo-1551103782-8ab07afd45c1?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1509198397868-475647b2a1e5?w=1200&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1579373903781-fd5c0c30c4cd?w=800&auto=format&fit=crop&q=80",
                "https://images.unsplash.com/photo-1511919884226-fd3cad34687c?w=800&auto=format&fit=crop&q=80"
            ),
            size = "340 MB",
            version = "v3.31.0",
            contentRating = "Everyone",
            platform = "Android • Offline Friendly",
            playStorePackage = "com.kiloo.subwaysurf",
            officialStoreUrl = "https://play.google.com/store/apps/details?id=com.kiloo.subwaysurf",
            officialStoreName = "Google Play",
            isOfflineSupported = true,
            isTrending = true,
            tags = listOf("Casual", "Runner", "Offline", "All Ages")
        )
    )

    fun getAllGames(): List<Game> = gamesList

    fun getTrendingGames(): List<Game> = gamesList.filter { it.isTrending }

    fun getGamesByCategory(category: String): List<Game> {
        if (category.equals("All", ignoreCase = true)) return gamesList
        if (category.equals("Offline", ignoreCase = true)) return gamesList.filter { it.isOfflineSupported }
        return gamesList.filter { it.category.equals(category, ignoreCase = true) }
    }

    fun getGameById(id: String): Game? = gamesList.find { it.id == id }

    fun searchGames(query: String): List<Game> {
        val clean = query.trim().lowercase()
        if (clean.isEmpty()) return gamesList
        return gamesList.filter {
            it.title.lowercase().contains(clean) ||
            it.developer.lowercase().contains(clean) ||
            it.genre.lowercase().contains(clean) ||
            it.category.lowercase().contains(clean) ||
            it.tags.any { tag -> tag.lowercase().contains(clean) }
        }
    }
}
