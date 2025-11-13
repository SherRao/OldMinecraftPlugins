package tk.sherrao.spigot.betterdispenser;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockDispenseEvent;

import tk.sherrao.bukkit.utils.plugin.SherEventListener;

public class DispenserSeedListener extends SherEventListener {

    public DispenserSeedListener( BetterDispenser pl ) {
        super( pl );
        
    }
    
    @EventHandler( priority = EventPriority.HIGH ) 
    public void onSeedDispense( BlockDispenseEvent event ) {
        if( event.getBlock().getType() == Material.DISPENSER ) {
            org.bukkit.block.Dispenser block = (org.bukkit.block.Dispenser) event.getBlock().getState();
            org.bukkit.material.Dispenser data = (org.bukkit.material.Dispenser) block.getData();
            Block facing = block.getBlock().getRelative( data.getFacing() );
            System.out.println( "hey" );
            switch( event.getItem().getType() ) {
                case SEEDS:
                    if( facing.getType() == Material.SOIL ) {
                        event.setCancelled( true );
                        facing.getRelative( 0, 1, 0 ).setType( Material.CROPS );
                    
                    }
                    
                    break;
                    
                case CARROT_ITEM:
                    if( facing.getType() == Material.SOIL ) {
                        event.setCancelled( true );
                        facing.getRelative( 0, 1, 0 ).setType( Material.CARROT );
                    
                    }
                    
                    break;
                    
                case POTATO_ITEM:
                    if( facing.getType() == Material.SOIL ) {
                        event.setCancelled( true );
                        facing.getRelative( 0, 1, 0 ).setType( Material.POTATO );
                    
                    }
                    
                    break;
                    
                case MELON_SEEDS:
                    if( facing.getType() == Material.SOIL ) {
                        event.setCancelled( true );
                        facing.getRelative( 0, 1, 0 ).setType( Material.MELON_STEM );
                    
                    }
                    
                    break;
                    
                case PUMPKIN_SEEDS:
                    if( facing.getType() == Material.SOIL ) {
                        event.setCancelled( true );
                        facing.getRelative( 0, 1, 0 ).setType( Material.PUMPKIN_STEM );
                    
                    }
                    
                    break;
                
                case SAPLING:
                    if( facing.getType() == Material.DIRT || facing.getType() == Material.GRASS ) {
                        event.setCancelled( true );
                        facing.getRelative( 0, 1, 0 ).setType( Material.SAPLING );
                    
                    }
                    
                    break;
                
                default:
                    return;
                    
                }
                
            
            
        }
        
    }
     
    

}
