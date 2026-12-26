package net.kingproductions.splitbornAPI.ProfileContainer;

import net.kingproductions.splitbornAPI.EmblemContainer.EmblemID;
import net.kingproductions.splitbornAPI.EssenceContainer.Essence_ID;
import net.kingproductions.splitbornAPI.GleamContainer.GleamGainEvent;
import net.kingproductions.splitbornAPI.ItemContainer.Item_ID;
import net.kingproductions.splitbornAPI.RankContainer.Ranks;
import net.kingproductions.splitbornAPI.StatContainer.Stat;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.UUID;

public interface Profile {

    UUID getUUID();
    int getXP();
    void setXP(int xp);

    int getGleams();

    int getLevel();
    int getClaimedSupplies();
    int getSupplyLevel();
    double getSupplyBonusChance();
    int getQuickTravelPoints();
    int getAmethysts();

    int getTotalCatches();
    int getFishingLevel();

    void setTotalCatches(int amount);
    void setFishingLevel(int level);

    int getStars();
    void setStars(int Amount);

    void setGleams(int amount);
    void setGleams(int amount, GleamGainEvent.Source source);

    void addArrows(int Amount);
    void removeArrows(int Amount);
    int getArrows();
    int getMaxArrows();
    void setMaxArrows(int MaxArrows);

    void setIsLinkedWithDiscord(boolean b);
    boolean isLinkedWithDiscord();

    void setMAX_HEALTH(int amount);
    void setSPEED(int amount);
    void setMAX_STAMINA(int amount);
    void setSupplyLevel(int i);
    void setSupplyBonusChance(double i);
    void setClaimedSupplies(int i);
    void setRange(int i);
    void setReelSpeed(int i);
    void setLeap(int i);
    void setHeat(int i);
    void setExcavationSpeed(int i);
    void setExcavationFortune(int i);
    void setQuickTravelPoints(int i);
    void setLevel(int level);

    void setAmethysts(int i);
    void setStat(Stat stat, int i);

    void setRank(Ranks rank);

    void setBoolean(String path, boolean b);
    void setString(String path, String s);
    void setInteger(String path, int i);
    void setLong(String path, long l);

    boolean getBoolean(String Path);
    String getString(String Path);
    int getInteger(String Path);
    long getLong(String path);

    Ranks getRank();

    void setEmblem(String emblemID);
    EmblemID getEmblem();

    void addUnclaimedItem(Item_ID itemId, int Amount, String reason);
    default void addUnclaimedItem(Item_ID itemId, int amount) {
        addUnclaimedItem(itemId, amount, null);
    }
    boolean getSetting_Drop_Announcement(int tier);

    String getPlayersRankAsString();

    void addEssence(Essence_ID essence, int amount);
    void removeEssence(Essence_ID essenceId, int Amount);

    void addSplitbornXP(int Amount);

    int getEssence(Essence_ID essenceId);
    int getBaseStatValue(Stat stat);
    int getFullStatValue(Stat stat);

    List<String> getStringList(String key);
    List<UUID> getUUIDList(String key);

    void setStringListSavingMap(String key, List<String> list);
    void setUUIDListSavingMap(String key, List<UUID> list);

    void setFlexPassExpireMillis(long millis);
    boolean hasFlexPass();
    void activateFlexPass(int Days);
    void deactivateFlexPass();
    long getFlexPassDeactivationMillis();
    String getRemainingFlexPassTimeAsViewableString();

    boolean completedTutorial();

}