package net.kingproductions.splitbornAPI.CaliDailyQuests;

import net.kingproductions.splitbornAPI.MiningContainer.Block_ID;
import net.kingproductions.splitbornAPI.MobContainer.Mob_ID;

import java.util.List;

public enum CaliDailyQuest {

    HUNTER50(
            QuestType.KILL,
            "§cMob Hunter I",
            50,
            List.of("§7Kill §a" + 50 + " §7Mobs"),
            null,
            1,
            15
    ),

    HUNTER200(
            QuestType.KILL,
            "§cMob Hunter II",
            200,
            List.of("§7Kill §a" + 200 + " §7Mobs"),
            null,
            16,
            29
    ),
    HUNTER500(
            QuestType.KILL,
            "§cMob Hunter III",
            500,
            List.of("§7Kill §a" + 500 + " §7Mobs"),
            null,
            30,
            200
    ),

    FISHERMAN20(
            QuestType.FISHING,
            "§bFisherman I",
            20,
            List.of("§7Make §a" + 20 + " §7catches"),
            null,
            1,
            18
    ),

    FISHERMAN75(
            QuestType.FISHING,
            "§bFisherman II",
            75,
            List.of("§7Make §a" + 75 + " §7catches"),
            null,
            19,
            35
    ),

    FISHERMAN200(
            QuestType.FISHING,
            "§bFisherman III",
            200,
            List.of("§7Make §a" + 200 + " §7catches"),
            null,
            36,
            200
    ),

    MINER30(
            QuestType.MINING,
            "§aMinerman I",
            30,
            List.of("§7Mine §a" + 30 + " §8Blocks"),
            null,
            1,
            20
    ),

    MINER100(
            QuestType.MINING,
            "§aMinerman II",
            100,
            List.of("§7Mine §a" + 100 + " §8Blocks"),
            null,
            21,
            45
    ),

    MINER250(
            QuestType.MINING,
            "§aMinerman III",
            300,
            List.of("§7Mine §a" + 300 + " §8Blocks"),
            null,
            46,
            200
    ),

    GLEAM_HUNTER(
            QuestType.KILL,
            "§6Gleam Bug Hunter",
            20,
            List.of("§7Kill §a" + 20 + " §6Gleam Bugs"),
            Mob_ID.GLEAM_BUG,
            1,
            25
    ),

    CURSEDBLOOM(
            QuestType.KILL,
            "§6Cursed Bloom",
            20,
            List.of("§7Kill §a" + 20 + " §6Cursed Blooms"),
            Mob_ID.CURSED_BLOOM,
            1,
            25
    ),

    HONEYBEE(
            QuestType.KILL,
            "§eHoney Bee",
            10,
            List.of("§7Kill §a" + 10 + " §eHoney Bee"),
            Mob_ID.HONEY_BEE,
            1,
            15
    ),

    CHUP(
            QuestType.KILL,
            "§eChup",
            20,
            List.of("§7Kill §a" + 20 + " §eChup"),
            Mob_ID.CHUP,
            1,
            15
    ),

    ELDERCHUP(
            QuestType.KILL,
            "§bElder Chup",
            2,
            List.of("§7Kill §a" + 2 + " §bElder Chup"),
            Mob_ID.ELDER_CHUP,
            1,
            25
    ),

    SPEEDYTURTLE(
            QuestType.KILL,
            "§aSpeedy Turtle",
            5,
            List.of("§7Kill §a" + 5 + " §aSpeedy Turtle"),
            Mob_ID.SPEEDY_TURTLE,
            1,
            25
    ),

    MISTFINSALMON(
            QuestType.KILL,
            "§3Mistfin Salmon",
            5,
            List.of("§7Kill §a" + 5 + " §3Mistfin Salmon"),
            Mob_ID.MISTFIN_SALMON,
            1,
            25
    ),

    BLOOMFIN(
            QuestType.KILL,
            "§dBloomfin Axolotl",
            1,
            List.of("§7Kill §a" + 1 + " §dBloomfin Axolotl"),
            Mob_ID.BLOOMFIN_AXOLOTL,
            1,
            25
    ),

    UMBRAL20(
            QuestType.KILL,
            "§cUmbral Killer I",
            20,
            List.of("§7Kill §a" + 20 + " §cUmbral"),
            Mob_ID.UMBRAL,
            15,
            29
    ),

    UMBRAL75(
            QuestType.KILL,
            "§cUmbral Killer II",
            75,
            List.of("§7Kill §a" + 75 + " §cUmbral"),
            Mob_ID.UMBRAL,
            30,
            200
    ),

    CRAWLER20(
            QuestType.KILL,
            "§5Abyss Crawler Killer I",
            20,
            List.of("§7Kill §a" + 20 + " §5Abyss Crawler"),
            Mob_ID.ABYSS_CRAWLER,
            15,
            29
    ),

    CRAWLER75(
            QuestType.KILL,
            "§5Abyss Crawler Killer II",
            75,
            List.of("§7Kill §a" + 75 + " §5Abyss Crawler"),
            Mob_ID.UMBRAL,
            30,
            200
    ),

    VOID1(
            QuestType.KILL,
            "§9Voidscarred Champion dethrone",
            1,
            List.of("§7Kill §a" + 1 + " §9Voidscarred Champion"),
            Mob_ID.VOIDSCARRED_CHAMPION,
            15,
            200
    ),

    RIFT3(
            QuestType.KILL,
            "§5Riftwatcher Watching",
            3,
            List.of("§7Kill §a" + 3 + " §5Riftwatcher"),
            Mob_ID.VOIDSCARRED_CHAMPION,
            15,
            200
    ),

    PRACTICE_DUMMY_HUNTER1(
            QuestType.KILL,
            "§ePractice Dummy Hunter I",
            100,
            List.of("§7Kill §a" + 100 + " §ePractice Dummies"),
            Mob_ID.PRACTICE_DUMMY,
            1,
            29
    ),

    PRACTICE_DUMMY_HUNTER2(
            QuestType.KILL,
            "§ePractice Dummy Hunter II",
            300,
            List.of("§7Kill §a" + 300 + " §ePractice Dummies"),
            Mob_ID.PRACTICE_DUMMY,
            30,
            200
    ),

    CROAKLE(
            QuestType.KILL,
            "§2Croakle",
            50,
            List.of("§7Kill §a" + 50 + " §2Croakle"),
            Mob_ID.PRACTICE_DUMMY,
            19,
            200
    ),

    BRINECRAWLER(
            QuestType.KILL,
            "§eBrinecrawler",
            3,
            List.of("§7Kill §a" + 3 + " §eBrinecrawler"),
            Mob_ID.BRINECRAWLER,
            19,
            29
    ),

    GLOOMFIN(
            QuestType.KILL,
            "§bGloomfin",
            3,
            List.of("§7Kill §a" + 3 + " §bGloomfin"),
            Mob_ID.GLOOMFIN,
            19,
            29
    ),

    ABYSSALANGLER(
            QuestType.KILL,
            "§dAbyssal Angler",
            1,
            List.of("§7Kill §a" + 1 + " §dAbyssal Angler"),
            Mob_ID.ABYSSAL_ANGLER,
            19,
            29
    ),

    EMBERORE30(
            QuestType.MINING,
            "§4Ember Ore I",
            30,
            List.of("§7Mine §a" + 30 + " §4Ember Ore"),
            Block_ID.SUNSTONE,
            21,
            29
    ),

    EMBERORE100(
            QuestType.MINING,
            "§4Ember Ore II",
            100,
            List.of("§7Mine §a" + 100 + " §4Ember Ore"),
            Block_ID.EMBER_ORE,
            30,
            200
    ),

    CHOSNI20(
            QuestType.KILL,
            "§cChosni I",
            20,
            List.of("§7Kill §a" + 20 + " §cChosni"),
            Mob_ID.CHOSNI,
            21,
            29
    ),

    CHOSNI100(
            QuestType.KILL,
            "§cChosni II",
            100,
            List.of("§7Kill §a" + 100 + " §cChosni"),
            Mob_ID.CHOSNI,
            30,
            200
    ),

    NABY5(
            QuestType.KILL,
            "§eNaby I",
            5,
            List.of("§7Kill §a" + 5 + " §eNaby"),
            Mob_ID.NABY,
            21,
            29
    ),

    NABY20(
            QuestType.KILL,
            "§eNaby II",
            20,
            List.of("§7Kill §a" + 20 + " §eNaby"),
            Mob_ID.NABY,
            30,
            200
    ),

    HOTKRESS1(
            QuestType.KILL,
            "§6Hot Kress I",
            1,
            List.of("§7Kill §a" + 1 + " §6Hot Kress"),
            Mob_ID.HOT_KRESS,
            21,
            29
    ),

    HOTKRESS4(
            QuestType.KILL,
            "§6Hot Kress II",
            4,
            List.of("§7Kill §a" + 4 + " §6Hot Kress"),
            Mob_ID.HOT_KRESS,
            30,
            200
    ),

    KOSWER1(
            QuestType.KILL,
            "§4Colossal Koswer I",
            1,
            List.of("§7Kill §a" + 1 + " §4Colossal Koswer"),
            Mob_ID.COLOSSAL_KOSWER,
            21,
            29
    ),

    KOSWER2(
            QuestType.KILL,
            "§4Colossal Koswer II",
            2,
            List.of("§7Kill §a" + 2 + " §4Colossal Koswer"),
            Mob_ID.COLOSSAL_KOSWER,
            30,
            200
    ),

    JUNKCHEST(
            QuestType.MISC,
            "§eJunk Chests",
            20,
            List.of("§7Loot §a" + 20 + " §eJunk Chests"),
            null,
            21,
            200
    ),

    SUNSTONE_MINER20(
            QuestType.MINING,
            "§aSunstone Miner I",
            20,
            List.of("§7Mine §a" + 20 + " §eSunstones"),
            Block_ID.SUNSTONE,
            26,
            45
    ),

    SUNSTONE_MINER100(
            QuestType.MINING,
            "§aSunstone Miner II",
            100,
            List.of("§7Mine §a" + 100 + " §eSunstones"),
            Block_ID.SUNSTONE,
            46,
            200
    ),

    SUNSHARD_MINER50(
            QuestType.MINING,
            "§aSunshard Miner I",
            50,
            List.of("§7Mine §a" + 50 + " §eSunshard"),
            Block_ID.SUNSHARD,
            26,
            45
    ),

    SUNSHARD_MINER200(
            QuestType.MINING,
            "§aSunshard Miner II",
            200,
            List.of("§7Mine §a" + 200 + " §eSunshard"),
            Block_ID.SUNSHARD,
            46,
            200
    ),

    SUNSTONE_SENTINEL(
            QuestType.KILL,
            "§eSunstone Sentinel I",
            20,
            List.of("§7Kill §a" + 20 + " §eSunstone Sentinel"),
            Mob_ID.SUNSTONE_SENTINEL,
            26,
            39
    ),

    SUNSTONE_SENTINEL75(
            QuestType.KILL,
            "§eSunstone Sentinel II",
            75,
            List.of("§7Kill §a" + 75 + " §eSunstone Sentinel"),
            Mob_ID.SUNSTONE_SENTINEL,
            40,
            200
    ),

    SPORELING(
            QuestType.KILL,
            "§cSporeling",
            30,
            List.of("§7Kill §a" + 30 + " §cSporeling"),
            Mob_ID.SPORELING,
            30,
            200
    ),

    SPOREBRUTE(
            QuestType.KILL,
            "§5Sporebrute",
            10,
            List.of("§7Kill §a" + 10 + " §5Sporebrute"),
            Mob_ID.SPORELING,
            30,
            200
    ),

    FROSTED_ICE50(
            QuestType.MINING,
            "§3Frosted Ice Miner I",
            50,
            List.of("§7Mine §a" + 50 + " §3Frosted Ice"),
            Block_ID.FROSTED_ICE,
            30,
            45
    ),

    FROSTED_ICE200(
            QuestType.MINING,
            "§3Frosted Ice Miner II",
            200,
            List.of("§7Mine §a" + 200 + " §3Frosted Ice"),
            Block_ID.FROSTED_ICE,
            46,
            200
    ),

    GLACIAL_ICE50(
            QuestType.MINING,
            "§3Glacial Ice Miner I",
            50,
            List.of("§7Mine §a" + 50 + " §3Frosted Ice"),
            Block_ID.GLACIAL_ICE,
            30,
            45
    ),

    GLACIAL_ICE200(
            QuestType.MINING,
            "§3Glacial Ice Miner II",
            200,
            List.of("§7Mine §a" + 200 + " §3Frosted Ice"),
            Block_ID.GLACIAL_ICE,
            46,
            200
    ),

    CHAMADA_VINES20(
            QuestType.MINING,
            "§3Chamada Vines Garden I",
            20,
            List.of("§7Mine §a" + 20 + " §3Chamada Vines"),
            Block_ID.CHAMADA_VINES,
            30,
            39
    ),

    CHAMADA_VINES75(
            QuestType.MINING,
            "§3Chamada Vines Garden II",
            75,
            List.of("§7Mine §a" + 75 + " §3Chamada Vines"),
            Block_ID.CHAMADA_VINES,
            40,
            200
    ),

    MOSIER_SLAYER(
            QuestType.KILL,
            "§1Mosier",
            1,
            List.of("§7Kill §1Mosier"),
            Mob_ID.MOSIER,
            36,
            200
    ),

    MOLTASO_SLAYER(
            QuestType.KILL,
            "§4Moltaso Slayer",
            1,
            List.of("§7Kill §4Moltaso"),
            Mob_ID.MOLTASO,
            39,
            200
    ),

    DROP_OF_HOPE(
            QuestType.MISC,
            "§bDrop Of Hope",
            10,
            List.of("§7Water " + 10 + " §aSappling §7in §eDryoak"),
            null,
            40,
            200
    ),

    GOAT(
            QuestType.KILL,
            "§eGoat",
            20,
            List.of("§7Kill §a" + 20 + " §eGoat"),
            Mob_ID.GOAT,
            40,
            200
    ),

    FLURBY(
            QuestType.KILL,
            "§aFlurby",
            20,
            List.of("§7Kill §a" + 20 + " §aFlurby"),
            Mob_ID.FLURBY,
            40,
            200
    ),

    QUIESSER(
            QuestType.KILL,
            "§5Quiesser",
            20,
            List.of("§7Kill §a" + 20 + " §5Quiesser"),
            Mob_ID.QUIESSER,
            40,
            200
    ),

    DUNER(
            QuestType.KILL,
            "§cDuner",
            20,
            List.of("§7Kill §a" + 20 + " §5Quiesser"),
            Mob_ID.DUNER,
            40,
            200
    ),

    OSHADOW_SLAYER(
            QuestType.KILL,
            "§cO'Shadow Slayer",
            1,
            List.of("§7Kill §cO'Shadow"),
            Mob_ID.O_SHADOW,
            43,
            200
    ),

    SCRAP_MINER(
            QuestType.MINING,
            "§aScrap Miner",
            100,
            List.of("§7Mine §a" + 100 + " §eScrap Ores"),
            Block_ID.SCRAP_ORE,
            46,
            200
    ),

    SPARK_MINER(
            QuestType.MINING,
            "§aSpark Miner",
            100,
            List.of("§7Mine §a" + 100 + " §eSpark Ores"),
            Block_ID.SPARK_ORE,
            46,
            200
    ),

    JUNKFLY(
            QuestType.KILL,
            "§2Junk Fly",
            25,
            List.of("§7Kill §a" + 25 + " §2Junk Fly"),
            Mob_ID.JUNK_FLY,
            46,
            200
    ),

    ROCKMAW(
            QuestType.KILL,
            "§3Rockmaw",
            25,
            List.of("§7Kill §a" + 25 + " §3Rockmaw"),
            Mob_ID.ROCKMAW,
            49,
            200
    ),

    DEPTH_SOUL(
            QuestType.KILL,
            "§5Depth Soul",
            20,
            List.of("§7Kill §a" + 20 + " §5Depth Soul"),
            Mob_ID.DEPTH_SOUL,
            49,
            200
    ),

    GLOOMSTONE(
            QuestType.MINING,
            "§8Gloomstone",
            100,
            List.of("§7Mine §a" + 100 + " §8Gloomstone"),
            Block_ID.GLOOMSTONE,
            49,
            200
    ),

    VERDANTBLOOM(
            QuestType.MINING,
            "§aVerdant Bloom",
            100,
            List.of("§7Mine §a" + 100 + " §aVerdant Bloom"),
            Block_ID.VERDANT_BLOOM,
            49,
            200
    ),

    PALE_AMETHYST(
            QuestType.MINING,
            "§5Pale Amethyst",
            100,
            List.of("§7Mine §a" + 100 + " §5Pale Amethyst"),
            Block_ID.PALE_AMETHYST,
            51,
            200
    ),

    RUSTVEINORE(
            QuestType.MINING,
            "§6Rustvein Ore",
            100,
            List.of("§7Mine §a" + 100 + " §6Rustvein Ore"),
            Block_ID.RUSTVEIN_ORE,
            53,
            200
    ),

    OCHRE_CLAY(
            QuestType.MINING,
            "§6Ochre Clay",
            100,
            List.of("§7Mine §a" + 100 + " §6Ochre Clay"),
            Block_ID.OCHRE_CLAY,
            53,
            200
    ),

    PROSPECTOR_EMERALD(
            QuestType.MINING,
            "§aProspector Emerald",
            100,
            List.of("§7Mine §a" + 100 + " §aProspector Emerald"),
            Block_ID.PROSPECTORS_EMERALD,
            55,
            200
    );

    private final List<String> description;
    private final String displayName;
    private final int Amount;
    private final QuestType questType;
    private final Object object;
    private final int maxLevel;
    private final int minLevel;

    CaliDailyQuest(QuestType questType, String DisplayName, int Amount, List<String> list, Object o, int minLevel, int maxLevel){
        this.description = list;
        this.displayName = DisplayName;
        this.Amount = Amount;
        this.questType = questType;
        this.object = o;
        this.maxLevel = maxLevel;
        this.minLevel = minLevel;
    }

    public String getDisplayName(){
        return displayName;
    }
    public int getAmount(){
        return Amount;
    }
    public List<String> getDescription(){
        return description;
    }
    public QuestType getQuestType(){
        return questType;
    }
    public Object getObject(){
        return object;
    }
    public int getMaxLevel() {
        return maxLevel;
    }
    public int getMinLevel() {
        return minLevel;
    }
}
