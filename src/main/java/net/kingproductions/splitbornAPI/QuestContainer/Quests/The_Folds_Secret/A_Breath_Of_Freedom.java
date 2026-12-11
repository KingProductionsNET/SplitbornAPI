package net.kingproductions.splitbornAPI.QuestContainer.Quests.The_Folds_Secret;

import net.kingproductions.splitbornAPI.ItemContainer.Item_ID;
import net.kingproductions.splitbornAPI.LocationsContainer.Locations;
import net.kingproductions.splitbornAPI.Main.SplitbornAPI;
import net.kingproductions.splitbornAPI.NPC.NPC_ID;
import net.kingproductions.splitbornAPI.QuestContainer.QuestCreation.QuestPreset;
import net.kingproductions.splitbornAPI.QuestContainer.QuestCreation.Quests;
import org.bukkit.Material;

import java.util.List;
import java.util.Map;

public class A_Breath_Of_Freedom extends QuestPreset {
    @Override
    public boolean isMainQuest() {
        return true;
    }

    @Override
    public Quests questID() {
        return Quests.A_BREATH_OF_FREEDOM;
    }

    @Override
    public String questDisplayName() {
        return "§bA Breath Of Freedom";
    }

    @Override
    public Locations questLocation() {
        return Locations.The_Folds_Secret;
    }

    @Override
    public Material displayMaterial() {
        return Material.WIND_CHARGE;
    }

    @Override
    public List<String> inQuestDescriptionText() {
        return List.of();
    }

    @Override
    public List<String> inventoryDescriptionText() {
        return List.of(
                "§7Breathe in §3The Fold's Secret",
                "§7without wearing a " + SplitbornAPI.getHelper().getItemsDisplayName(Item_ID.FUMEVEIL_MASK) + "§7."
        );
    }

    @Override
    public Map<String, Object> questRelatedValues() {
        return Map.of();
    }

    @Override
    public List<NPC_ID> whitelistedNPCsWhileQuestIsActive() {
        return List.of();
    }
}
