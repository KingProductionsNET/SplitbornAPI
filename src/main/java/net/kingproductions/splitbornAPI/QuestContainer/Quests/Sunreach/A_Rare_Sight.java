package net.kingproductions.splitbornAPI.QuestContainer.Quests.Sunreach;

import net.kingproductions.splitbornAPI.ItemContainer.Item_ID;
import net.kingproductions.splitbornAPI.LocationsContainer.Locations;
import net.kingproductions.splitbornAPI.Main.SplitbornAPI;
import net.kingproductions.splitbornAPI.NPC.NPC_ID;
import net.kingproductions.splitbornAPI.QuestContainer.QuestCreation.QuestPreset;
import net.kingproductions.splitbornAPI.QuestContainer.QuestCreation.Quests;
import org.bukkit.Material;

import java.util.List;
import java.util.Map;

public class A_Rare_Sight extends QuestPreset {
    @Override
    public boolean isMainQuest() {
        return true;
    }

    @Override
    public Quests questID() {
        return Quests.A_RARE_SIGHT;
    }

    @Override
    public String questDisplayName() {
        return "§eA Rare Sight";
    }

    @Override
    public Locations questLocation() {
        return Locations.Sunreach;
    }

    @Override
    public Material displayMaterial() {
        return Material.GOLD_INGOT;
    }

    @Override
    public List<String> inQuestDescriptionText() {
        return List.of();
    }

    @Override
    public List<String> inventoryDescriptionText() {
        return List.of(
                "§7Wear: " + SplitbornAPI.getHelper().getItemsDisplayName(Item_ID.CHESTPLATE_OF_THE_GOLDEN_FORTUNE)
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
