package net.kingproductions.splitbornAPI.VoidGateContainer;

import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.Map;

public interface voidGateSystem {

    void start(VOID_GATE_ID voidGateId, Player player_1, Player player_2, Player player_3);
    boolean isInVoid(Player player);
    Map<Integer, String> getPlayersVoidGateScoreboard(Player player);
    void markBouncyBlock(Player player, Location targetLocation);

}
