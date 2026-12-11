package net.kingproductions.splitbornAPI.QuestContainer.Quests.The_Folds_Secret;

import net.kingproductions.splitbornAPI.LocationsContainer.Locations;
import net.kingproductions.splitbornAPI.NPC.NPC_ID;
import net.kingproductions.splitbornAPI.QuestContainer.QuestCreation.QuestPreset;
import net.kingproductions.splitbornAPI.QuestContainer.QuestCreation.Quests;
import org.bukkit.Material;

import java.util.List;
import java.util.Map;

public class Whispers_From_Below extends QuestPreset {
    @Override
    public boolean isMainQuest() {
        return true;
    }

    @Override
    public Quests questID() {
        return Quests.WHISPERS_FROM_BELOW;
    }

    @Override
    public String questDisplayName() {
        return "§5Whispers From Below";
    }

    @Override
    public Locations questLocation() {
        return Locations.The_Folds_Secret;
    }

    @Override
    public Material displayMaterial() {
        return Material.GREEN_DYE;
    }

    @Override
    public List<String> inQuestDescriptionText() {
        return List.of();
    }

    @Override
    public List<String> inventoryDescriptionText() {
        return List.of(
                "§7Enter §3The Fold's Secret"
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
