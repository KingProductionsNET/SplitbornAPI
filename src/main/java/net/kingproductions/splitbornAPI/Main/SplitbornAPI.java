package net.kingproductions.splitbornAPI.Main;

import net.kingproductions.splitbornAPI.AuctionHouseContainer.AuctionHouseProvider;
import net.kingproductions.splitbornAPI.BanContainer.PunishProvider;
import net.kingproductions.splitbornAPI.BlockInteractionContainer.BlockInteraction;
import net.kingproductions.splitbornAPI.CommandBlockContainer.CommandBlockProvider;
import net.kingproductions.splitbornAPI.CosmeticTourContainer.CosmeticTour;
import net.kingproductions.splitbornAPI.Cutscene.Cutscene;
import net.kingproductions.splitbornAPI.FishingContainer.FishingProvider;
import net.kingproductions.splitbornAPI.HelperContainer.HelperProvider;
import net.kingproductions.splitbornAPI.HideManagerContainer.HideManager;
import net.kingproductions.splitbornAPI.ItemContainer.Item_ID;
import net.kingproductions.splitbornAPI.ItemContainer.SplitbornItemProvider;
import net.kingproductions.splitbornAPI.LocationsContainer.LocationSpawnPoints;
import net.kingproductions.splitbornAPI.MiningContainer.MiningManagerProvider;
import net.kingproductions.splitbornAPI.MobContainer.RPGMobProvider;
import net.kingproductions.splitbornAPI.NPC.NPCProvider;
import net.kingproductions.splitbornAPI.NPC.SplitbornNPC;
import net.kingproductions.splitbornAPI.OneTimeRewardInventory.One_Time_Reward_Inventory;
import net.kingproductions.splitbornAPI.ProfileContainer.Profile;
import net.kingproductions.splitbornAPI.ProfileContainer.ProfileProvider;
import net.kingproductions.splitbornAPI.QuestContainer.QuestCreation.QuestCreator;
import net.kingproductions.splitbornAPI.QuestContainer.QuestCreation.QuestProvider;
import net.kingproductions.splitbornAPI.SupplyContainer.SupplySystemProvider;
import net.kingproductions.splitbornAPI.Util.UtilProvider;
import net.kingproductions.splitbornAPI.VoidGateContainer.voidGateSystem;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public final class SplitbornAPI extends JavaPlugin {
    public static Plugin plugin;
    public static Random random = new Random();
    public static World world_splitborn = null;

    private static final String API_NOT_FOUND_STRING = "Splitborn API not found!";

    private static ProfileProvider profileProvider;
    private static NPCProvider npcProvider;
    private static HelperProvider helperProvider;
    private static QuestProvider questProvider;
    private static CommandBlockProvider commandBlockProvider;
    private static UtilProvider utilProvider;
    private static RPGMobProvider rpgMobProvider;
    private static AuctionHouseProvider auctionHouseProvider;
    private static MiningManagerProvider miningManagerProvider;
    private static PunishProvider punishProvider;
    private static SupplySystemProvider supplySystemProvider;
    private static FishingProvider fishingProvider;
    private static voidGateSystem voidGateSystem;

    private static final List<SplitbornItemProvider> itemProviders = new ArrayList<>();

    public SplitbornAPI() {}

    public static void init(ProfileProvider p, SplitbornItemProvider i, NPCProvider n, HelperProvider h, QuestProvider q, CommandBlockProvider c, UtilProvider u) {
        profileProvider = p;
        itemProviders.add(i);
        npcProvider = n;
        helperProvider = h;
        questProvider = q;
        commandBlockProvider = c;
        utilProvider = u;
    }
    public static void initRPGMobs(RPGMobProvider r){
        rpgMobProvider = r;
    }
    public static void initAuctionHouse(AuctionHouseProvider a){
        auctionHouseProvider = a;
    }
    public static void addItemProvider(SplitbornItemProvider s){
        itemProviders.add(s);
    }
    public static void initMiningSystem(MiningManagerProvider m){
        miningManagerProvider = m;
    }
    public static void initBanSystem(PunishProvider p){
        punishProvider = p;
    }
    public static void initSupplySystem(SupplySystemProvider s){supplySystemProvider = s;}
    public static void initFishingSystem(FishingProvider f){
        fishingProvider = f;
    }
    public static void initVoidGateSystem(voidGateSystem v){
        voidGateSystem = v;
    }

    public static Profile getProfile(UUID uuid) {
        if (profileProvider == null) {throw new API_NOT_FOUND(API_NOT_FOUND_STRING);}
        return profileProvider.getProfile(uuid);
    }
    public static ItemStack getItem(Item_ID itemId){
        for (SplitbornItemProvider provider : itemProviders){
            ItemStack item = provider.getItem(itemId);

            if (item != null){
                return item;
            }
        }
        throw new API_NOT_FOUND("Item not found: " + itemId);
    }
    public static List<String> getHowToGet(Item_ID itemId){
        for (SplitbornItemProvider provider : itemProviders){
            List<String> howTo = provider.getHowToGet(itemId);

            if (howTo != null && !howTo.isEmpty()){
                return howTo;
            }
        }
        throw new API_NOT_FOUND("Item not found: " + itemId);
    }
    public static SplitbornNPC spawnNPC(SplitbornNPC id) {
        if (npcProvider == null) {throw new API_NOT_FOUND(API_NOT_FOUND_STRING);}
        return npcProvider.spawnNPC(id);
    }
    public static NPCProvider getNpcProvider(){
        if (npcProvider == null) {throw new API_NOT_FOUND(API_NOT_FOUND_STRING);}
        return npcProvider;
    }
    public static HelperProvider getHelper() {
        if (helperProvider == null) {throw new API_NOT_FOUND(API_NOT_FOUND_STRING);}
        return helperProvider;
    }
    public static QuestProvider QuestManager(){
        if (questProvider == null) {throw new API_NOT_FOUND(API_NOT_FOUND_STRING);}
        return questProvider;
    }
    public static CommandBlockProvider BlockCommand(){
        if (commandBlockProvider == null) {throw new API_NOT_FOUND(API_NOT_FOUND_STRING);}
        return commandBlockProvider;
    }
    public static UtilProvider getUtil(){
        if (utilProvider == null) {throw new API_NOT_FOUND(API_NOT_FOUND_STRING);}
        return utilProvider;
    }
    public static RPGMobProvider getMobSystem(){
        if (rpgMobProvider == null) {throw new API_NOT_FOUND(API_NOT_FOUND_STRING);}
        return rpgMobProvider;
    }
    public static AuctionHouseProvider getAuctionHouse(){
        if (auctionHouseProvider == null) {throw new API_NOT_FOUND(API_NOT_FOUND_STRING);}
        return auctionHouseProvider;
    }
    public static MiningManagerProvider MiningManager(){
        if (miningManagerProvider == null){
            throw new API_NOT_FOUND(API_NOT_FOUND_STRING);
        }

        return miningManagerProvider;
    }
    public static PunishProvider getPunishSystem(){
        if (punishProvider == null){
            throw new API_NOT_FOUND(API_NOT_FOUND_STRING);
        }

        return punishProvider;
    }
    public static SupplySystemProvider getSupplySystem(){
        if (supplySystemProvider == null){
            throw new API_NOT_FOUND(API_NOT_FOUND_STRING);
        }

        return supplySystemProvider;
    }
    public static FishingProvider getFishingSystem(){
        if (fishingProvider == null){
            throw new API_NOT_FOUND(API_NOT_FOUND_STRING);
        }

        return fishingProvider;
    }
    public static voidGateSystem voidGateSys(){
        if (voidGateSystem == null){
            throw new API_NOT_FOUND(API_NOT_FOUND_STRING);
        }

        return voidGateSystem;
    }


    @Override
    public void onEnable() {
        plugin = this;

        world_splitborn = Bukkit.getWorld("world");

        Bukkit.getPluginManager().registerEvents(new HideManager(), this);
        Bukkit.getPluginManager().registerEvents(new BlockInteraction(), this);
        Bukkit.getPluginManager().registerEvents(new One_Time_Reward_Inventory(), this);
        Bukkit.getPluginManager().registerEvents(new CosmeticTour(), this);

        Cutscene.init(this);

        QuestCreator.sendDataToCore();

        Bukkit.getScheduler().runTask(plugin, () ->{
            LocationSpawnPoints.InitializeLocations();
            HideManager.orderHiddenEntities();
        });
    }

    @Override
    public void onDisable() {
        Cutscene.shutdown();
    }
}