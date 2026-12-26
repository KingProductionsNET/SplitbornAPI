package net.kingproductions.splitbornAPI.RewardContainer;

import net.kingproductions.splitbornAPI.EssenceContainer.Essence_ID;
import net.kingproductions.splitbornAPI.ItemContainer.Item_ID;
import net.kingproductions.splitbornAPI.NPC.NPC_ID;
import net.kingproductions.splitbornAPI.QuestContainer.QuestCreation.Quests;
import net.kingproductions.splitbornAPI.StatContainer.Stat;

import java.util.HashMap;
import java.util.Map;

public class QUEST_REWARDS_DATA {

    public static int getGleamReward(Quests quest){
        int gleamReward = 0;

        if (quest.equals(Quests.CHUP_HUNTER)) gleamReward = 20;
        if (quest.equals(Quests.DEFEAT_ROTMAW)) gleamReward = 60;
        if (quest.equals(Quests.ELIMINATE_THE_CREATURE)) gleamReward = 20;
        if (quest.equals(Quests.THE_LOST_CARAVAN)) gleamReward = 150;
        if (quest.equals(Quests.LAZY_FISHER)) gleamReward = 20;
        if (quest.equals(Quests.ITS_GETTING_HOT_IN_HERE)) gleamReward = 20;
        if (quest.equals(Quests.COOLING_CORE)) gleamReward = 300;
        if (quest.equals(Quests.HEAT_CORE)) gleamReward = 300;
        if (quest.equals(Quests.SCRAP_FOR_PIP)) gleamReward = 300;
        if (quest.equals(Quests.THE_GOBLINS_HUSTLE)) gleamReward = 20;
        if (quest.equals(Quests.JERNIKS_LEDGER)) gleamReward = 500;
        if (quest.equals(Quests.CRUSHING_THE_NESTS)) gleamReward = 30;
        if (quest.equals(Quests.THE_VEILED_ECHO)) gleamReward = 500;
        if (quest.equals(Quests.UNWANTED_GUESTS)) gleamReward = 100;
        if (quest.equals(Quests.THE_LAKE_RUN)) gleamReward = 20;
        if (quest.equals(Quests.THE_HIDDEN_VAULT)) gleamReward = 50;
        if (quest.equals(Quests.BIG_CHUP_HUNTER)) gleamReward = 20;
        if (quest.equals(Quests.KING_OF_CHUPS)) gleamReward = 200;
        if (quest.equals(Quests.FIRST_TALENT)) gleamReward = 20;
        if (quest.equals(Quests.REACTION_TIME)) gleamReward = 20;
        if (quest.equals(Quests.A_FISHER)) gleamReward = 20;
        if (quest.equals(Quests.A_MINER)) gleamReward = 20;
        if (quest.equals(Quests.MANY_SUPPLIES)) gleamReward = 20;
        if (quest.equals(Quests.AREOS_GUIDANCE)) gleamReward = 20;
        if (quest.equals(Quests.BRING_DOOM_TO_UMBRAL)) gleamReward = 20;
        if (quest.equals(Quests.GIVE_REST_TO_CRAWLERS)) gleamReward = 20;
        if (quest.equals(Quests.NESTBREAKER)) gleamReward = 20;
        if (quest.equals(Quests.FRACTURE_TOUCHER)) gleamReward = 20;
        if (quest.equals(Quests.BE_LIGHTWORK)) gleamReward = 20;
        if (quest.equals(Quests.COOL_FOOTDANCER)) gleamReward = 40;
        if (quest.equals(Quests.FAST_TORNADO_KICK)) gleamReward = 60;
        if (quest.equals(Quests.GREAT_THUNDERFEET)) gleamReward = 80;
        if (quest.equals(Quests.THE_IMMOVABLE_LEGS)) gleamReward = 100;
        if (quest.equals(Quests.AFTER_PRACTICE)) gleamReward = 20;
        if (quest.equals(Quests.ANGLERFISH)) gleamReward = 20;
        if (quest.equals(Quests.BRINES)) gleamReward = 20;
        if (quest.equals(Quests.GLOOMFINS)) gleamReward = 20;
        if (quest.equals(Quests.OLD_MANS_WAY)) gleamReward = 20;
        if (quest.equals(Quests.KISS_THE_FROG)) gleamReward = 20;
        if (quest.equals(Quests.FISHING_LICENSE)) gleamReward = 20;
        if (quest.equals(Quests.RECYCLER)) gleamReward = 20;
        if (quest.equals(Quests.CHOSNI_KILLER)) gleamReward = 20;
        if (quest.equals(Quests.SO_BIG)) gleamReward = 20;
        if (quest.equals(Quests.BOSS_TME)) gleamReward = 20;
        if (quest.equals(Quests.NITRILE_FOAM_GLOVE)) gleamReward = 20;
        if (quest.equals(Quests.CAVE_VISIT)) gleamReward = 20;
        if (quest.equals(Quests.CLEAR_THE_MOLD)) gleamReward = 20;
        if (quest.equals(Quests.COLD_MINER)) gleamReward = 20;
        if (quest.equals(Quests.VERY_COLD_MINER)) gleamReward = 20;
        if (quest.equals(Quests.EXTENDED_DIG_GUIDE)) gleamReward = 20;
        if (quest.equals(Quests.WASHING_THE_SPORES)) gleamReward = 20;
        if (quest.equals(Quests.WORST_ARMOR)) gleamReward = 20;
        if (quest.equals(Quests.VAMPIRE_COSPLAY)) gleamReward = 20;
        if (quest.equals(Quests.GARDENING_NIGHTMARE)) gleamReward = 20;
        if (quest.equals(Quests.SHINY_STONE)) gleamReward = 20;
        if (quest.equals(Quests.RADIOACTIVE_GROUND)) gleamReward = 20;
        if (quest.equals(Quests.GET_THE_CHUNKY)) gleamReward = 20;
        if (quest.equals(Quests.BYSTANDER)) gleamReward = 20;
        if (quest.equals(Quests.CAPPED_SUPPORT_ARCHETYPE)) gleamReward = 20;
        if (quest.equals(Quests.DEAL_ONE_FOR_ALL)) gleamReward = 20;
        if (quest.equals(Quests.FLAMES_OF_THE_COLOSSUS)) gleamReward = 20;
        if (quest.equals(Quests.MOLTASOS_SHADOW)) gleamReward = 20;
        if (quest.equals(Quests.ADVENTURER)) gleamReward = 20;
        if (quest.equals(Quests.CASINO_DEAL)) gleamReward = 20;
        if (quest.equals(Quests.CHUBBY)) gleamReward = 20;
        if (quest.equals(Quests.DUST_OFF)) gleamReward = 20;
        if (quest.equals(Quests.HUNGRY)) gleamReward = 20;
        if (quest.equals(Quests.NEW_BALANCE)) gleamReward = 20;
        if (quest.equals(Quests.RED_CROSS)) gleamReward = 20;
        if (quest.equals(Quests.TEAM_TREES)) gleamReward = 20;
        if (quest.equals(Quests.TAKE_OUT_THE_TRASH)) gleamReward = 20;
        if (quest.equals(Quests.REFLEX)) gleamReward = 20;
        if (quest.equals(Quests.RACOON_ACTIVITIES)) gleamReward = 20;
        if (quest.equals(Quests.INSTINCT)) gleamReward = 20;
        if (quest.equals(Quests.DUMPSTER_DIVING)) gleamReward = 20;
        if (quest.equals(Quests.AUTOMATION)) gleamReward = 20;
        if (quest.equals(Quests.HUNDRED_METER_SPRINT)) gleamReward = 20;
        if (quest.equals(Quests.CLEVER_CAT)) gleamReward = 20;
        if (quest.equals(Quests.IT_IS_BLUE)) gleamReward = 20;
        if (quest.equals(Quests.SUSHI_RESTARAUNT)) gleamReward = 20;
        if (quest.equals(Quests.WATERBED)) gleamReward = 20;
        if (quest.equals(Quests.OH_SHINY)) gleamReward = 20;
        if (quest.equals(Quests.HOT_ONES)) gleamReward = 20;
        if (quest.equals(Quests.GREENWASHING)) gleamReward = 20;
        if (quest.equals(Quests.MINE_FOR_FUN)) gleamReward = 20;
        if (quest.equals(Quests.SMALL_THREAT)) gleamReward = 20;
        if (quest.equals(Quests.DUSTY_CAVES)) gleamReward = 20;
        if (quest.equals(Quests.CRACKLING_DEPTHS)) gleamReward = 20;
        if (quest.equals(Quests.OIL_RIGS)) gleamReward = 20;
        if (quest.equals(Quests.RING_THE_BELL)) gleamReward = 20;
        if (quest.equals(Quests.FIRST_BABY_STEPS)) gleamReward = 20;
        if (quest.equals(Quests.CONQUER_BRITANNIA)) gleamReward = 20;
        if (quest.equals(Quests.S_RANK_HUNTER)) gleamReward = 20;
        if (quest.equals(Quests.YA_LIKE_JAZZ)) gleamReward = 20;
        if (quest.equals(Quests.KOBOLDS_AND_CATACOMBS)) gleamReward = 20;
        if (quest.equals(Quests.INFORM_GRUG)) gleamReward = 20;
        if (quest.equals(Quests.WHISPERS_FROM_BELOW)) gleamReward = 20;
        if (quest.equals(Quests.A_RARE_SIGHT)) gleamReward = 20;
        if (quest.equals(Quests.A_BREATH_OF_FREEDOM)) gleamReward = 20;
        if (quest.equals(Quests.SHADES_OF_MYSTERY)) gleamReward = 50;

        return gleamReward;
    }

    public static int getXPReward(Quests quest){
        int xpReward = 0;

        if (quest.equals(Quests.CHUP_HUNTER)) xpReward = 300;
        if (quest.equals(Quests.DEFEAT_ROTMAW)) xpReward = 300;
        if (quest.equals(Quests.ELIMINATE_THE_CREATURE)) xpReward = 300;
        if (quest.equals(Quests.THE_LOST_CARAVAN)) xpReward = 300;
        if (quest.equals(Quests.LAZY_FISHER)) xpReward = 300;
        if (quest.equals(Quests.ITS_GETTING_HOT_IN_HERE)) xpReward = 300;
        if (quest.equals(Quests.COOLING_CORE)) xpReward = 300;
        if (quest.equals(Quests.HEAT_CORE)) xpReward = 300;
        if (quest.equals(Quests.SCRAP_FOR_PIP)) xpReward = 300;
        if (quest.equals(Quests.THE_GOBLINS_HUSTLE)) xpReward = 300;
        if (quest.equals(Quests.JERNIKS_LEDGER)) xpReward = 300;
        if (quest.equals(Quests.CRUSHING_THE_NESTS)) xpReward = 300;
        if (quest.equals(Quests.THE_VEILED_ECHO)) xpReward = 300;
        if (quest.equals(Quests.UNWANTED_GUESTS)) xpReward = 300;
        if (quest.equals(Quests.THE_LAKE_RUN)) xpReward = 300;
        if (quest.equals(Quests.THE_HIDDEN_VAULT)) xpReward = 300;
        if (quest.equals(Quests.BIG_CHUP_HUNTER)) xpReward = 300;
        if (quest.equals(Quests.KING_OF_CHUPS)) xpReward = 300;
        if (quest.equals(Quests.A_FISHER)) xpReward = 300;
        if (quest.equals(Quests.A_MINER)) xpReward = 300;
        if (quest.equals(Quests.REACTION_TIME)) xpReward = 300;
        if (quest.equals(Quests.MANY_SUPPLIES)) xpReward = 300;
        if (quest.equals(Quests.FIRST_TALENT)) xpReward = 300;
        if (quest.equals(Quests.AREOS_GUIDANCE)) xpReward = 300;
        if (quest.equals(Quests.GIVE_REST_TO_CRAWLERS)) xpReward = 300;
        if (quest.equals(Quests.BRING_DOOM_TO_UMBRAL)) xpReward = 300;
        if (quest.equals(Quests.NESTBREAKER)) xpReward = 300;
        if (quest.equals(Quests.FRACTURE_TOUCHER)) xpReward = 300;
        if (quest.equals(Quests.BE_LIGHTWORK)) xpReward = 300;
        if (quest.equals(Quests.COOL_FOOTDANCER)) xpReward = 300;
        if (quest.equals(Quests.FAST_TORNADO_KICK)) xpReward = 600;
        if (quest.equals(Quests.GREAT_THUNDERFEET)) xpReward = 1000;
        if (quest.equals(Quests.THE_IMMOVABLE_LEGS)) xpReward = 1000;
        if (quest.equals(Quests.AFTER_PRACTICE)) xpReward = 300;
        if (quest.equals(Quests.ANGLERFISH)) xpReward = 300;
        if (quest.equals(Quests.BRINES)) xpReward = 300;
        if (quest.equals(Quests.GLOOMFINS)) xpReward = 300;
        if (quest.equals(Quests.KISS_THE_FROG)) xpReward = 300;
        if (quest.equals(Quests.OLD_MANS_WAY)) xpReward = 300;
        if (quest.equals(Quests.FISHING_LICENSE)) xpReward = 300;
        if (quest.equals(Quests.RECYCLER)) xpReward = 300;
        if (quest.equals(Quests.CHOSNI_KILLER)) xpReward = 300;
        if (quest.equals(Quests.SO_BIG)) xpReward = 300;
        if (quest.equals(Quests.BOSS_TME)) xpReward = 300;
        if (quest.equals(Quests.NITRILE_FOAM_GLOVE)) xpReward = 300;
        if (quest.equals(Quests.WORST_ARMOR)) xpReward = 1000;
        if (quest.equals(Quests.WASHING_THE_SPORES)) xpReward = 300;
        if (quest.equals(Quests.VERY_COLD_MINER)) xpReward = 300;
        if (quest.equals(Quests.COLD_MINER)) xpReward = 300;
        if (quest.equals(Quests.EXTENDED_DIG_GUIDE)) xpReward = 300;
        if (quest.equals(Quests.CLEAR_THE_MOLD)) xpReward = 300;
        if (quest.equals(Quests.CAVE_VISIT)) xpReward = 300;
        if (quest.equals(Quests.VAMPIRE_COSPLAY)) xpReward = 300;
        if (quest.equals(Quests.GARDENING_NIGHTMARE)) xpReward = 300;
        if (quest.equals(Quests.SHINY_STONE)) xpReward = 300;
        if (quest.equals(Quests.RADIOACTIVE_GROUND)) xpReward = 300;
        if (quest.equals(Quests.GET_THE_CHUNKY)) xpReward = 300;
        if (quest.equals(Quests.BYSTANDER)) xpReward = 300;
        if (quest.equals(Quests.CAPPED_SUPPORT_ARCHETYPE)) xpReward = 600;
        if (quest.equals(Quests.DEAL_ONE_FOR_ALL)) xpReward = 1000;
        if (quest.equals(Quests.FLAMES_OF_THE_COLOSSUS)) xpReward = 300;
        if (quest.equals(Quests.MOLTASOS_SHADOW)) xpReward = 300;
        if (quest.equals(Quests.TEAM_TREES)) xpReward = 300;
        if (quest.equals(Quests.RED_CROSS)) xpReward = 300;
        if (quest.equals(Quests.NEW_BALANCE)) xpReward = 300;
        if (quest.equals(Quests.HUNGRY)) xpReward = 300;
        if (quest.equals(Quests.DUST_OFF)) xpReward = 300;
        if (quest.equals(Quests.CASINO_DEAL)) xpReward = 300;
        if (quest.equals(Quests.CHUBBY)) xpReward = 300;
        if (quest.equals(Quests.ADVENTURER)) xpReward = 300;
        if (quest.equals(Quests.AUTOMATION)) xpReward = 300;
        if (quest.equals(Quests.DUMPSTER_DIVING)) xpReward = 300;
        if (quest.equals(Quests.INSTINCT)) xpReward = 300;
        if (quest.equals(Quests.RACOON_ACTIVITIES)) xpReward = 300;
        if (quest.equals(Quests.REFLEX)) xpReward = 300;
        if (quest.equals(Quests.TAKE_OUT_THE_TRASH)) xpReward = 300;
        if (quest.equals(Quests.SUSHI_RESTARAUNT)) xpReward = 300;
        if (quest.equals(Quests.WATERBED)) xpReward = 300;
        if (quest.equals(Quests.IT_IS_BLUE)) xpReward = 300;
        if (quest.equals(Quests.HUNDRED_METER_SPRINT)) xpReward = 300;
        if (quest.equals(Quests.CLEVER_CAT)) xpReward = 300;
        if (quest.equals(Quests.OIL_RIGS)) xpReward = 300;
        if (quest.equals(Quests.CRACKLING_DEPTHS)) xpReward = 300;
        if (quest.equals(Quests.DUSTY_CAVES)) xpReward = 300;
        if (quest.equals(Quests.GREENWASHING)) xpReward = 300;
        if (quest.equals(Quests.MINE_FOR_FUN)) xpReward = 300;
        if (quest.equals(Quests.SMALL_THREAT)) xpReward = 300;
        if (quest.equals(Quests.HOT_ONES)) xpReward = 300;
        if (quest.equals(Quests.OH_SHINY)) xpReward = 300;
        if (quest.equals(Quests.FIRST_BABY_STEPS)) xpReward = 300;
        if (quest.equals(Quests.CONQUER_BRITANNIA)) xpReward = 300;
        if (quest.equals(Quests.S_RANK_HUNTER)) xpReward = 300;
        if (quest.equals(Quests.RING_THE_BELL)) xpReward = 300;
        if (quest.equals(Quests.YA_LIKE_JAZZ)) xpReward = 300;
        if (quest.equals(Quests.KOBOLDS_AND_CATACOMBS)) xpReward = 300;
        if (quest.equals(Quests.INFORM_GRUG)) xpReward = 300;
        if (quest.equals(Quests.WHISPERS_FROM_BELOW)) xpReward = 300;
        if (quest.equals(Quests.A_RARE_SIGHT)) xpReward = 1000;
        if (quest.equals(Quests.A_BREATH_OF_FREEDOM)) xpReward = 300;
        if (quest.equals(Quests.SHADES_OF_MYSTERY)) xpReward = 500;

        return xpReward;
    }

    public static Map<Essence_ID, Integer> getEssenceRewards(Quests quests){
        Map<Essence_ID, Integer> map = new HashMap<>();

        return map;
    }

    public static Map<Item_ID, Integer> getExtraRewards(Quests quest){
        Map<Item_ID, Integer> map = new HashMap<>();

        if (quest.equals(Quests.CHUP_HUNTER)){
            map.put(Item_ID.SWEEPIS_MASK, 1);
        }

        return map;
    }

    public static Map<Stat, Integer> getStatReward(Quests quests){
        Map<Stat, Integer> map = new HashMap<>();
        return map;
    }

}
