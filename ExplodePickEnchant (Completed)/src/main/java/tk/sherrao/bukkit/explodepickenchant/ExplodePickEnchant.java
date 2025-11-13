package tk.sherrao.bukkit.explodepickenchant;

import com.rit.sucy.EnchantPlugin;
import com.rit.sucy.EnchantmentAPI;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.Arrays;
import java.util.List;
import java.util.StringJoiner;
import java.util.logging.Level;

import tk.sherrao.bukkit.utils.logging.ColoredLogger;


public class ExplodePickEnchant extends EnchantPlugin {
    
    protected ColoredLogger log;
    protected FileConfiguration config;
    
    protected List< String > onTabComplete;
    
    protected String name, description;
    protected Material[] materials;
    protected int rarity;
    
    protected Enchantment enchant;
    protected Notifier notifier;
    
    public ExplodePickEnchant() {
    }
    
    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents( notifier, this );    
       
    }
    
    @Override
    public void onDisable() {                
        enchant.unregister();        
        
    }
    
    @Override
    public void registerEnchantments() {            
        super.saveDefaultConfig();
        super.getLogger().setLevel( Level.INFO );
        
        this.log = new ColoredLogger( this );
        this.config = super.getConfig();
        
        this.onTabComplete = Arrays.asList( "enable", "disable" );
        
        logTitle();
        
        log.info( ChatColor.GREEN + "Loading enchantment related information from config" );        
        this.name = config.getString( "display.name" );
        this.description = config.getString( "display.description" );
        this.materials = new Material[] { Material.DIAMOND_PICKAXE, Material.GOLD_PICKAXE, Material.IRON_PICKAXE, 
                Material.STONE_PICKAXE, Material.WOOD_PICKAXE };
        this.rarity = config.getInt( "values.rarity" );

        logEnchantInfo();
        
        this.enchant = new Enchantment( this, log, config, name, description, materials, rarity );
        if( !EnchantmentAPI.isRegistered( enchant.name() ) )
            enchant.register();
        
        this.notifier = new Notifier( this, log );    
    
    }
    
    @Override
    public boolean onCommand( CommandSender sender, Command cmd, String alias, String[] args ) {
        if( cmd.getName().equalsIgnoreCase( "explosivepickaxeenchant" ) && sender.hasPermission( "epe.toggle" ) ) {
            if( args.length != 0 ) {
                if( args[0].equalsIgnoreCase( "enable" ) ) {
                    if( !EnchantmentAPI.isRegistered( name ) ) {
                        enchant.register();
                        sender.sendMessage( ChatColor.GREEN + "ExplosivePickEnchant enabled!" );
                        
                    } else 
                        sender.sendMessage( ChatColor.RED + "ExplosivePickEnchant is already enabled!" );
                    
                    return true;
                    
                } else if( args[0].equalsIgnoreCase( "disable" ) ) {
                    if( EnchantmentAPI.isRegistered( name ) ) {
                        enchant.unregister();
                        sender.sendMessage( ChatColor.GREEN + "ExplosivePickEnchant disabled!" );

                    } else
                        sender.sendMessage( ChatColor.RED + "ExplosivePickEnchant is already disabled!" );
                    
                    return true;
                    
                }
            } 
        }
        
        return false;
        
    }
    
    @Override
    public List< String > onTabComplete( CommandSender sender, Command cmd, String alias, String[] args ) {
        if( cmd.getName().equalsIgnoreCase( "epe" ) && args.length == 0 ) return onTabComplete;
        
        return null;
        
    }
    
    private void logTitle() {
        log.special( "" );
        log.special( ChatColor.DARK_RED + "#############################################" );
        log.special( ChatColor.DARK_RED + "#                                           " + ChatColor.DARK_RED + "#" );
        log.special( ChatColor.DARK_RED + "#    " + ChatColor.AQUA + "ExplodePickEnchant - Version 1.0.11    " + ChatColor.DARK_RED + "#" );
        log.special( ChatColor.DARK_RED + "#                                           " + ChatColor.DARK_RED + "#" ); 
        log.special( ChatColor.DARK_RED + "#           " + ChatColor.AQUA + "Developed by SherRao            " + ChatColor.DARK_RED + "#" ); 
        log.special( ChatColor.DARK_RED + "#       " + ChatColor.AQUA + "Commissioned by MCSetupSupport      " + ChatColor.DARK_RED + "#" ); 
        log.special( ChatColor.DARK_RED + "#                                           " + ChatColor.DARK_RED + "#" );
        log.special( ChatColor.DARK_RED + "#############################################" );
        log.special( "" );
        
    }
    
    private void logEnchantInfo() {
        log.info( ChatColor.AQUA + "Enchant Info: " );
        log.info( ChatColor.GREEN + "  Name: ".concat( name ) );
        log.info( ChatColor.GREEN + "  Description: ".concat( description ) );
        log.info( ChatColor.GREEN + "  Materials:" );
        
        StringJoiner sj = new StringJoiner( ", ", "[ ", " ]" );
        for( Material m : materials ) sj.add( m.name() );
        
        log.info( ChatColor.GREEN + "   ".concat( sj.toString() ) );
        log.info( ChatColor.GREEN + "  Rarity: " + rarity );
        
    }
    
}