package net.kingproductions.splitbornAPI.QuestContainer.Quests.The_Fold;

import net.kingproductions.splitbornAPI.LocationsContainer.Locations;
import net.kingproductions.splitbornAPI.NPC.NPC_ID;
import net.kingproductions.splitbornAPI.QuestContainer.QuestCreation.QuestPreset;
import net.kingproductions.splitbornAPI.QuestContainer.QuestCreation.Quests;
import org.bukkit.Material;

import java.util.List;
import java.util.Map;

public class Inform_Grug extends QuestPreset {
    @Override
    public boolean isMainQuest() {
        return true;
    }

    @Override
    public Quests questID() {
        return Quests.INFORM_GRUG;
    }

    @Override
    public String questDisplayName() {
        return "§aInform Grug";
    }

    @Override
    public Locations questLocation() {
        return Locations.The_Fold;
    }

    @Override
    public Material displayMaterial() {
        return Material.EMERALD;
    }

    @Override
    public List<String> inQuestDescriptionText() {
        return List.of(
                "§7Talk to §cGrug"
        );
    }

    @Override
    public List<String> inventoryDescriptionText() {
        return List.of(
                "§7Tell §cGrug §7about a crack near Gurg."
        );
    }

    @Override
    public Map<String, Object> questRelatedValues() {
        return Map.of();
    }

    @Override
    public List<NPC_ID> whitelistedNPCsWhileQuestIsActive() {
        return List.of(
                NPC_ID.GRUG
        );
    }
}
