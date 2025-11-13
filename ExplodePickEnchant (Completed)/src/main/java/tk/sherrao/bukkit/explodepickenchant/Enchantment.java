package tk.sherrao.bukkit.explodepickenchant;

import com.rit.sucy.CustomEnchantment;
import com.rit.sucy.EnchantPlugin;
import com.rit.sucy.EnchantmentAPI;

import org.bukkit.ChatColor;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

import tk.sherrao.bukkit.utils.logging.ColoredLogger;

public class Enchantment extends CustomEnchantment {
    
    protected EnchantPlugin pl;
    protected ColoredLogger log;
    protected FileConfiguration config;
    
    protected List< Material > blacklist;
    
    protected int level;
    protected Player player;
    protected Location location;
    protected Material material;
    protected ArrayList< Location > locs;
    
    protected boolean showExplosiveParticles;
    protected boolean sound, playSoundToMiner, playSoundToEnviro;
    protected Sound soundForMiner, soundForEnviro;
    
    public Enchantment( EnchantPlugin pl, ColoredLogger log, FileConfiguration config, 
            String name, String description, Material[] materials, int rarity ) {
        super( name, description, materials, rarity );
    
        this.pl = pl;
        this.log = log;
        this.config = config;
        super.setMaxLevel( config.getInt( "values.max_level" ) );
        super.setTableEnabled( config.getBoolean( "values.enchant_table" ) );
        
        this.blacklist = new ArrayList< Material >();
        config.getStringList( "blacklist" ).forEach( (m) -> {
            if( Material.matchMaterial( m ) != null ) {
                blacklist.add( Material.matchMaterial( m ) );
            }
            
        } );
        
        StringJoiner sj = new StringJoiner( ", ", "[ ", " ]" );
        for( Material m : blacklist ) 
            sj.add( m.name() );
        
        log.info( "" );
        log.info( String.format( ChatColor.GREEN + "Block-breaking blacklist loaded with %d entries: ", blacklist.size() ) );
        log.info( ChatColor.GREEN + "   ".concat( sj.toString() ) );
        this.locs = new ArrayList< Location >();
        log.info( "" );
        this.showExplosiveParticles = config.getBoolean( "displayExplosiveParticles" );
        log.info( ChatColor.AQUA + "Show explosive particles: " + showExplosiveParticles );
        log.info( ChatColor.AQUA + "Sound properties:" );
        this.sound = config.getBoolean( "sounds.enabled" );
        log.info( ChatColor.GREEN + "  playSounds: " + sound );
        this.playSoundToMiner = config.getBoolean( "sounds.playSoundToMiner" );
        this.soundForMiner = Sound.valueOf( config.getString( "sounds.soundPlayedToMiner" ) );
        log.info( ChatColor.GREEN + "  playSoundToMiner: " + playSoundToMiner );
        this.playSoundToEnviro = config.getBoolean( "sounds.playSoundToSurrounding" );
        this.soundForEnviro = Sound.valueOf( config.getString( "sounds.soundPlayerToSurrounding" ) );
        log.info( ChatColor.GREEN + "  playSoundToEnviro: " + playSoundToEnviro );
        log.info( "" );
        
    }
    
    @Override
    public void applyToolEffect( Player player, Block block, int level, BlockEvent event ) {
        log.fine( ChatColor.GREEN + player.getName().concat( " has broken a block using a tool... applyToolEffect() called!" ) );
        this.level = level;
        this.player = player;
        this.location = block.getLocation();
        this.material = this.location.getBlock().getType();
        this.updateLocations();
        this.breakBlocks();
        this.level = 0;
        this.player = null;
        this.location = null;
        this.material = null;
        this.locs.clear();
        
    }
    
    public void register() {
        log.info( ChatColor.GREEN + "Trying to register ExplodePickEnchant with the EnchantmentAPI..." );
        if( !EnchantmentAPI.isRegistered( super.name() ) ) {
            log.info( ChatColor.GREEN + "Registering ExplodePickEnchant..." );
            EnchantmentAPI.registerCustomEnchantment( this );
            log.info( ChatColor.GOLD + "Registered!" );

        } else {
            log.warning( ChatColor.GOLD + "ExplodePickEnchant has already been registered!" );
            
        }

    }

    public void unregister() {
        log.info( ChatColor.GREEN + "Trying to unregister ExplodePickEnchant with the EnchantmentAPI..." );
        if( EnchantmentAPI.isRegistered( super.name() ) ) {
            log.info( ChatColor.GREEN + "Unregistering ExplodePickEnchant..." );
            EnchantmentAPI.unregisterCustomEnchantment( super.name() );
            log.info( ChatColor.GOLD + "Unregistered!" );
            
        } else {
            log.warning( ChatColor.GOLD + "ExplodePickEnchant has already been registered!" );
            
        }
    
    }
 
    private void updateLocations() { 
        if( level == 1 ) {            
            addLocation( +1, 0, 0 );
            addLocation( -1, 0, 0);
            addLocation( 0, 0, +1 );
            addLocation( 0, 0, -1 );
            
            log.finest( ChatColor.GOLD + "Level I enchant loaded..." );

        }
        
        if( level == 2 ) {
            addLocation( +1, 0, 0 );
            addLocation( -1, 0, 0);
            addLocation( 0, 0, +1 );
            addLocation( 0, 0, -1 );
            
            addLocation( 0, +1, 0 );
            addLocation( 0, -1, 0 );

            log.finest( ChatColor.GOLD + "Level II enchant loaded..." );
        
        }
        
        if( level == 3 ) {
            addLocation( +1, 0, 0 );
            addLocation( -1, 0, 0);
            addLocation( 0, 0, +1 );
            addLocation( 0, 0, -1 );
            
            addLocation( +1, 0, +1 );
            addLocation( +1, 0, -1 );
            addLocation( -1, 0, +1 );
            addLocation( -1, 0, -1 );
        
            log.finest( ChatColor.GOLD + "Level III enchant loaded..." );

        }
        
        if( level == 4 ) {
            addLocation( +1, 0, 0 );
            addLocation( -1, 0, 0);
            addLocation( 0, 0, +1 );
            addLocation( 0, 0, -1 );
            
            addLocation( +1, 0, +1 );
            addLocation( +1, 0, -1 );
            addLocation( -1, 0, +1 );
            addLocation( -1, 0, -1 ); 
        
            addLocation( 0, +1, 0 );
            addLocation( 0, -1, 0 );
            
            log.finest( ChatColor.GOLD + "Level IV enchant loaded..." );

        } 
        
        if( level == 5 ) {
            addLocation( +1, 0, 0 );
            addLocation( -1, 0, 0);
            addLocation( 0, 0, +1 );
            addLocation( 0, 0, -1 );
            
            addLocation( +1, 0, +1 );
            addLocation( +1, 0, -1 );
            addLocation( -1, 0, +1 );
            addLocation( -1, 0, -1 );

            addLocation( 0, +1, 0);
            addLocation( 0, -1, 0);
            
            addLocation( +1, +1, 0 );
            addLocation( -1, +1, 0);
            addLocation( 0, +1, +1 );
            addLocation( 0, +1, -1 );
            
            addLocation( +1, +1, +1 );
            addLocation( +1, +1, -1 );
            addLocation( -1, +1, +1 );
            addLocation( -1, +1, -1 );
            
            addLocation( +1, -1, 0 );
            addLocation( -1, -1, 0);
            addLocation( 0, -1, +1 );
            addLocation( 0, -1, -1 );
            
            addLocation( +1, -1, +1 );
            addLocation( +1, -1, -1 );
            addLocation( -1, -1, +1 );
            addLocation( -1, -1, -1 );
            
            log.finest( ChatColor.GOLD + "Level V enchant loaded..." );

        }
        
        if( level > 5 ) {
            addLocation( +1, 0, 0 );
            addLocation( -1, 0, 0);
            addLocation( 0, 0, +1 );
            addLocation( 0, 0, -1 );
            
            addLocation( +1, 0, +1 );
            addLocation( +1, 0, -1 );
            addLocation( -1, 0, +1 );
            addLocation( -1, 0, -1 );

            addLocation( 0, +1, 0);
            addLocation( 0, -1, 0);
            
            addLocation( +1, +1, 0 );
            addLocation( -1, +1, 0);
            addLocation( 0, +1, +1 );
            addLocation( 0, +1, -1 );
            
            addLocation( +1, +1, +1 );
            addLocation( +1, +1, -1 );
            addLocation( -1, +1, +1 );
            addLocation( -1, +1, -1 );
            
            addLocation( +1, -1, 0 );
            addLocation( -1, -1, 0);
            addLocation( 0, -1, +1 );
            addLocation( 0, -1, -1 );
            
            addLocation( +1, -1, +1 );
            addLocation( +1, -1, -1 );
            addLocation( -1, -1, +1 );
            addLocation( -1, -1, -1 );
            
            log.finest( ChatColor.GOLD + "Unknown enchant level called, loading enchant level V..." );

        }
         
    }
    
    private void breakBlocks() {
        locs.add( location );
        
        locs.forEach( ( iterateLoc ) -> { 
            Block iterateBlock = iterateLoc.getBlock();
            Material iterateMaterial = iterateLoc.getBlock().getType();

            if( blacklist.contains( iterateMaterial ) ) return;
            else
                iterateBlock.breakNaturally( player.getItemInHand() );
            
            
        } );
        
        if( showExplosiveParticles ) player.getWorld().playEffect( location, Effect.SMOKE, 31 );
        if( playSoundToEnviro ) player.getWorld().playSound( location, soundForEnviro, 1.0F, 1.0F );
        if( playSoundToMiner ) player.playSound( player.getLocation(), soundForMiner, 1.0F, 1.0F );
        
    }
    
    private void addLocation( int x, int y, int z ) {
        locs.add( new Location( 
                location.getWorld(), location.getX() + x, location.getY() + y, location.getZ() + z ) );

    }
    
}