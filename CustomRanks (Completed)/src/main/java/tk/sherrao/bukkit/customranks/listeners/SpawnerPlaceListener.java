package tk.sherrao.bukkit.customranks.listeners;

import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.CreatureSpawner;
import org.bukkit.entity.CreatureType;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

@SuppressWarnings( "deprecation" )
public class SpawnerPlaceListener extends SherEventListener {
    
    public SpawnerPlaceListener( SherPlugin pl ) {
        super( pl );
    
    }
    
    @EventHandler( priority = EventPriority.HIGHEST )
    public void onBlockPlace( BlockPlaceEvent event ) {
        Player player = event.getPlayer();
        ItemStack hand = player.getItemInHand();
        if( hand.getType() == Material.MOB_SPAWNER ) {
            CreatureSpawner spawner = (CreatureSpawner) event.getBlock().getState();
            Sound sound = null;
            if( spawner.getCreatureType() == CreatureType.BLAZE )
                sound = config.getSound( "sounds.spawner.blaze" );
            
            else if( spawner.getCreatureType() == CreatureType.SKELETON )
                sound = config.getSound( "sounds.spawner.skeleton" );
            
            else if( spawner.getCreatureType() == CreatureType.fromEntityType( EntityType.IRON_GOLEM ) )
                sound = config.getSound( "sounds.spawner.iron-golem" );
            
            spawner.setSpawnedType( EntityType.fromId( (int) hand.getDurability() ));
            if( sound != null )
                player.playSound( player.getLocation(), sound, 1.0F, 1.0F );
            
        }
        
    }     

}