package net.kingproductions.splitbornAPI.CustomMiscEventsContainer;

import net.kingproductions.splitbornAPI.ItemContainer.Item_ID;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Triggers after a player successfully claimed a daily reward.
 */
public class SageDailyRewardClaimEvent extends Event {

    private static final HandlerList handlers = new HandlerList();

    private final Player player;
    private final int day;

    public SageDailyRewardClaimEvent(Player player, int day){
        this.player = player;
        this.day = day;
    }

    public Player getPlayer(){
        return player;
    }
    public int getDay(){
        return day;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

}
