package net.kingproductions.splitbornAPI.QuestContainer.QuestCreation;

import net.kingproductions.splitbornAPI.LocationsContainer.Locations;
import net.kingproductions.splitbornAPI.Main.SplitbornAPI;
import net.kingproductions.splitbornAPI.NPC.NPC_ID;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.AshveinMines.*;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Auralith.Oh_Shiny;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Brinehollow.*;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Darkshaft.Automation;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Darkshaft.Instinct;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Darkshaft.Reflex;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Dojo.*;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Doomrest.*;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Dryoak.*;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Hearthgrove.*;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Hollowdeep.Greenwashing;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Hollowdeep.Mine_for_Fun;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Hollowdeep.Small_Threat;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Junkyard.Dumpster_Diving;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Junkyard.Racoon_Activities;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Junkyard.Scrap_For_Pip;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Junkyard.Take_out_the_Trash;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.MoltenRing.*;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Ochrefall.Crackling_Depths;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Ochrefall.Dusty_Caves;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Sporewood.*;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.SunkenTrenches.Cave_Visit;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Sunreach.A_Rare_Sight;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Sunreach.Get_the_Chunky;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Sunreach.Radioactive_Ground;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.Sunreach.Shiny_Stone;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.The_Fold.*;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.The_Folds_Secret.A_Breath_Of_Freedom;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.The_Folds_Secret.Whispers_From_Below;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.The_Unfound.Oil_Rigs;
import net.kingproductions.splitbornAPI.QuestContainer.Quests.The_Unfound.Shades_Of_Mystery;
import org.bukkit.Bukkit;
import org.bukkit.Material;

import java.util.*;

import static net.kingproductions.splitbornAPI.Main.SplitbornAPI.plugin;

public class QuestCreator {

    public static Set<QuestData> getQuestData(){
        Set<QuestData> set = new HashSet<>();
        set.add(new Defeat_Rotmaw().build());
        set.add(new Eliminate_The_Creature().build());
        set.add(new Find_Andrews_Toy().build());
        set.add(new Grugs_Request().build());
        set.add(new Its_Getting_Hot_In_Here().build());
        set.add(new Lazy_Fisher().build());
        set.add(new Meet_Bonsai().build());
        set.add(new Scrap_For_Pip().build());
        set.add(new Talk_To_Bonsai().build());
        set.add(new The_Lost_Caravan().build());
        set.add(new Meet_Grug().build());
        set.add(new The_Hidden_Vault().build());
        set.add(new Chup_Hunter().build());
        set.add(new Jerniks_Ledger().build());
        set.add(new The_Goblins_Hustle().build());
        set.add(new The_Veiled_Echo().build());
        set.add(new Crushing_The_Nests().build());
        set.add(new The_Lake_Run().build());
        set.add(new Unwanted_Guests().build());
        set.add(new Heat_Core().build());
        set.add(new Big_Chup_Hunter().build());
        set.add(new King_of_Chups().build());
        set.add(new First_Talent().build());
        set.add(new A_Fisher().build());
        set.add(new A_Miner().build());
        set.add(new Reaction_Time().build());
        set.add(new Many_Supplies().build());
        set.add(new Check_Journey().build());
        set.add(new Areos_Guidance().build());
        set.add(new Bring_Doom_To_Umbral().build());
        set.add(new Give_Rest_to_Crawlers().build());
        set.add(new Fracture_Toucher().build());
        set.add(new Nestbreaker().build());
        set.add(new Lightwork().build());
        set.add(new Footdancer().build());
        set.add(new Tornado_Kick().build());
        set.add(new Thunderfeet().build());
        set.add(new Immovable_Legs().build());
        set.add(new Practice().build());
        set.add(new Anglerfish().build());
        set.add(new Brines().build());
        set.add(new Fishing_License().build());
        set.add(new Gloomfins().build());
        set.add(new Kiss_the_Frog().build());
        set.add(new Old_Mans_Way().build());
        set.add(new Recycler().build());
        set.add(new Chosni_Killer().build());
        set.add(new So_Big().build());
        set.add(new Nitrile_Foam_Glove().build());
        set.add(new Boss_Time().build());
        set.add(new Cave_Visit().build());
        set.add(new Clear_the_Mold().build());
        set.add(new Cold_Miner().build());
        set.add(new Very_Cold_Miner().build());
        set.add(new Extended_Dig_Guide().build());
        set.add(new Washing_the_Spores().build());
        set.add(new Worst_Armor().build());
        set.add(new Radioactive_Ground().build());
        set.add(new Shiny_Stone().build());
        set.add(new Gardening_Nightmare().build());
        set.add(new Get_the_Chunky().build());
        set.add(new Vampire_Cosplay().build());
        set.add(new Bystander().build());
        set.add(new Capped_Support_Archetype().build());
        set.add(new DEAL_ONE_FOR_ALL().build());
        set.add(new Flames_of_the_Colossus().build());
        set.add(new Moltasos_Shadow().build());
        set.add(new Casino_Deal().build());
        set.add(new Adventurer().build());
        set.add(new Chubby().build());
        set.add(new Dust_Off().build());
        set.add(new Hungry().build());
        set.add(new New_Balance().build());
        set.add(new Red_Cross().build());
        set.add(new Team_Trees().build());
        set.add(new Automation().build());
        set.add(new Dumpster_Diving().build());
        set.add(new Instinct().build());
        set.add(new Racoon_Activities().build());
        set.add(new Reflex().build());
        set.add(new Take_out_the_Trash().build());
        set.add(new Hot_Ones().build());
        set.add(new Oh_Shiny().build());
        set.add(new Dusty_Caves().build());
        set.add(new Crackling_Depths().build());
        set.add(new Small_Threat().build());
        set.add(new Oil_Rigs().build());
        set.add(new Greenwashing().build());
        set.add(new Mine_for_Fun().build());
        set.add(new Clever_Cat().build());
        set.add(new Waterbed().build());
        set.add(new Sushi_Restaraunt().build());
        set.add(new Hundred_Meter_Sprint().build());
        set.add(new It_Is_Blue().build());
        set.add(new First_Baby_Steps().build());
        set.add(new S_Rank_Hunter().build());
        set.add(new Conquer_Britannia().build());
        set.add(new Ring_The_Bell().build());
        set.add(new Ya_like_Jazz().build());
        set.add(new Kobolds_and_Catacombs().build());
        set.add(new Inform_Grug().build());
        set.add(new Whispers_From_Below().build());
        set.add(new A_Breath_Of_Freedom().build());
        set.add(new A_Rare_Sight().build());
        set.add(new Shades_Of_Mystery().build());

        return set;
    }









    public static void sendDataToCore(){
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () ->{
            final String collectionName = "quest_container";

            for (QuestData questData : getQuestData()){
                final Quests questID = questData.getQuestID();

                final boolean isMainQuest = questData.getIsMainQuest();
                final Locations questLocation = questData.getQuestLocation();
                final Material material = questData.getDisplayMaterial();
                final List<String> inQuestDescriptionText = questData.getInQuestDescriptionText();
                final List<String> inventoryDescriptionText = questData.getInventoryDescriptionText();
                final Map<String, Object> questRelatedValues = questData.getQuestRelatedValues();
                final List<NPC_ID> whitelistedNPCs = questData.getWhitelistedNPCsWhileQuestIsActive();
                final String displayName = questData.getDisplayName();
                final boolean isAreaKeyQuest = questData.getIsAreaKey();

                if (questID != null) SplitbornAPI.getUtil().setObjectIntoDB(collectionName, questID.toString(), "ID", questID.toString(), true);
                SplitbornAPI.getUtil().setObjectIntoDB(collectionName, questID.toString(), "isMainQuest", isMainQuest, true);
                if (questLocation != null) SplitbornAPI.getUtil().setObjectIntoDB(collectionName, questID.toString(), "location", questLocation.toString(), true);
                if (material != null)  SplitbornAPI.getUtil().setObjectIntoDB(collectionName, questID.toString(), "displayMaterial", material.toString(), true);
                SplitbornAPI.getUtil().setObjectIntoDB(collectionName, questID.toString(), "inQuestDescriptionText", inQuestDescriptionText, true);
                SplitbornAPI.getUtil().setObjectIntoDB(collectionName, questID.toString(), "inventoryDescriptionText", inventoryDescriptionText, true);
                SplitbornAPI.getUtil().setObjectIntoDB(collectionName, questID.toString(), "questRelatedValues", questRelatedValues, true);
                SplitbornAPI.getUtil().setObjectIntoDB(collectionName, questID.toString(), "whitelistedNPCs", whitelistedNPCs, true);
                SplitbornAPI.getUtil().setObjectIntoDB(collectionName, questID.toString(), "displayName", displayName, true);
                SplitbornAPI.getUtil().setObjectIntoDB(collectionName, questID.toString(), "isAreaKeyQuest", isAreaKeyQuest, true);
            }
        });
    }
}
