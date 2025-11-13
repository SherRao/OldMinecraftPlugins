package tk.sherrao.bukkit.customranks;

import java.util.concurrent.TimeUnit;

import tk.sherrao.bukkit.customranks.commands.BlockCommand;
import tk.sherrao.bukkit.customranks.commands.EatCommand;
import tk.sherrao.bukkit.customranks.commands.InfoCommand;
import tk.sherrao.bukkit.customranks.commands.JumpCommand;
import tk.sherrao.bukkit.customranks.commands.KitCommand;
import tk.sherrao.bukkit.customranks.commands.KitsCommand;
import tk.sherrao.bukkit.customranks.commands.RankCommand;
import tk.sherrao.bukkit.customranks.commands.RankupCommand;
import tk.sherrao.bukkit.customranks.commands.ResetCommand;
import tk.sherrao.bukkit.customranks.commands.SpeedCommand;
import tk.sherrao.bukkit.customranks.commands.StrengthCommand;
import tk.sherrao.bukkit.customranks.hooks.ChatHook;
import tk.sherrao.bukkit.customranks.hooks.EconomyHook;
import tk.sherrao.bukkit.customranks.hooks.PermissionsHook;
import tk.sherrao.bukkit.customranks.items.MoneyNode;
import tk.sherrao.bukkit.customranks.kits.KitManager;
import tk.sherrao.bukkit.customranks.listeners.SpawnerPlaceListener;
import tk.sherrao.bukkit.customranks.ranks.RankUpdater;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class CustomRanks extends SherPlugin {
       
    protected PermissionInjector permInjector;
    
    protected PermissionsHook permHook;
    protected EconomyHook econHook;
    protected ChatHook chatHook;
    
    protected DataWatcher data;
    protected RankUpdater rankUpdater;
    protected KitManager kitManager;
    
    protected MoneyNode node;
    
    public CustomRanks() {      
        
    }
    
    @Override
    public void onLoad() {
        super.onLoad();
        
    }
    
    @Override
    public void onEnable() {
        super.onEnable();
        
        permInjector = new PermissionInjector( this );
        permInjector.load();
        permInjector.inject();
        
        permHook = new PermissionsHook( this );
        econHook = new EconomyHook( this );
        chatHook = new ChatHook( this );
       
        data = new DataWatcher( this );
        rankUpdater = new RankUpdater( this );
        kitManager = new KitManager( this );
        node = new MoneyNode( this );
        
        super.registerCommand( "rank", new RankCommand( this ) );
        super.registerCommand( "rankup", new RankupCommand( this ) );
        super.registerCommand( "rankreset", new ResetCommand( this ) );
        super.registerCommand( "rankinfo", new InfoCommand( this ) );
        super.registerCommand( "kit", new KitCommand( this ) );
        super.registerCommand( "kits", new KitsCommand( this ) );
        super.registerCommand( "block", new BlockCommand( this ) );
        super.registerCommand( "jump", new JumpCommand( this ) );
        super.registerCommand( "strength", new StrengthCommand( this ) );
        super.registerCommand( "speed", new SpeedCommand( this ) );
        super.registerCommand( "eat", new EatCommand( this ) );
        super.registerEventListener( "spawnerplace", new SpawnerPlaceListener( this ) );
        super.registerEventListener( "item_moneynode", node );   
        super.complete();
                
    }
    
    @Override
    public void onDisable() {
        super.onDisable();
        
    }
    
    public String formatKitCooldown( long timeLeft ) {
        String msg = config.getString( "messages.kit.cooldown-still-active" );
        long days = TimeUnit.MILLISECONDS.toDays( timeLeft );
        timeLeft -= TimeUnit.DAYS.toMillis( days );
        long hours = TimeUnit.MILLISECONDS.toHours( timeLeft );
        timeLeft -= TimeUnit.HOURS.toMillis( hours );
        long minutes = TimeUnit.MILLISECONDS.toMinutes( timeLeft );
        timeLeft -= TimeUnit.MINUTES.toMillis( minutes );
        long seconds = TimeUnit.MILLISECONDS.toSeconds( timeLeft );
        
        StringBuilder sb = new StringBuilder();
        sb.append( days );
        sb.append(" Day(s), ");
        sb.append( hours );
        sb.append(" Hour(s), ");
        sb.append( minutes);
        sb.append(" Minute(s), ");
        sb.append( seconds );
        sb.append(" Second(s)");
        return msg = msg.replace( "[cooldown]", sb.toString() );
        
    }
    
    public String formatEffectCooldown( long timeLeft ) {
        String msg = config.getString( "messages.effect.cooldown-still-active" );
        long days = TimeUnit.MILLISECONDS.toDays( timeLeft );
        timeLeft -= TimeUnit.DAYS.toMillis( days );
        long hours = TimeUnit.MILLISECONDS.toHours( timeLeft );
        timeLeft -= TimeUnit.HOURS.toMillis( hours );
        long minutes = TimeUnit.MILLISECONDS.toMinutes( timeLeft );
        timeLeft -= TimeUnit.MINUTES.toMillis( minutes );
        long seconds = TimeUnit.MILLISECONDS.toSeconds( timeLeft );
        
        StringBuilder sb = new StringBuilder();
        sb.append( days );
        sb.append(" Day(s), ");
        sb.append( hours );
        sb.append(" Hour(s), ");
        sb.append( minutes);
        sb.append(" Minute(s), ");
        sb.append( seconds );
        sb.append(" Second(s)");
        return msg = msg.replace( "[cooldown]", sb.toString() );
        
    }
    
    public PermissionsHook getPermissions() { return permHook; }
    
    public EconomyHook getEconomy() { return econHook; }
        
    public ChatHook getChat() { return chatHook; }
    
    public DataWatcher getDataWatcher() { return data; }
    
    public RankUpdater getRankUpdater() { return rankUpdater; }
    
    public KitManager getKitManager() { return kitManager; }
    
    public MoneyNode getMoneyNodeItem() { return node; }
    
    public static CustomRanks getInstance() { return new CustomRanks(); }
    
}