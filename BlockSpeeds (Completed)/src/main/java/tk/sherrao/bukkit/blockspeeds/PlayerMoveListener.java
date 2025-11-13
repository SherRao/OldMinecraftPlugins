package tk.sherrao.bukkit.blockspeeds;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.material.MaterialData;

import java.util.ArrayList;
import java.util.List;

import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class PlayerMoveListener extends SherEventListener {   
    
    protected List<MaterialData> blocks;
    protected List<Float> speeds;
    protected MaterialData lastBlock;
    
    @SuppressWarnings( { "deprecation" } )
    public PlayerMoveListener( SherPlugin pl ) {
        super( pl );
        
        this.blocks = new ArrayList<MaterialData>();
        this.speeds = new ArrayList<Float>();
        config.getStringList( "speed.blocks" ).forEach( blockID -> {  
            String item = blockID;
            byte data = 0;
            if( blockID.contains( ":" ) ) {
                item = blockID.split( ":" )[0];
                data = Byte.parseByte( blockID.split( ":" )[1] );
           
            }
            
            MaterialData material = new MaterialData( Material.matchMaterial( item ) );
            if( Material.matchMaterial( item ) == null )
                material = new MaterialData( Material.getMaterial( item ) ); //search by item name
            
            if( Material.getMaterial( item ) == null )
                material = new MaterialData( Material.getMaterial( Integer.parseInt( item ) ) ); //search with item id (numberical)
                
            if( Material.getMaterial( Integer.parseInt( item ) ) == null ) 
                log.warning( "The Block ID: " + blockID + " cannot be recognized a block or doesn't exist, ignoring..." );
            
            else {
                material.setData( data );
                blocks.add( material );
                speeds.add( (float) config.getDoubleList( "speed.speeds" ).get( blocks.indexOf( material ) ).doubleValue() );
            
            }
            
            
        } );
               
    }
    
    
    @EventHandler( priority = EventPriority.HIGHEST ) 
    public void onPlayerMove( PlayerMoveEvent event ) {
        Player player = event.getPlayer();
        Location location = player.getLocation().subtract( 0.0F, 1.0F, 0.0F );
        Block block = location.getBlock();
        @SuppressWarnings( "deprecation" )
        MaterialData material = new MaterialData( block.getType(), block.getData()  );
        if( material == lastBlock || (material.getItemType() == Material.AIR && !player.isFlying() ) ) {
            return;
        
        } else if( blocks.contains( material ) ) {
            float speed = speeds.get( blocks.indexOf( material ) );
            if( speed > 1 ) speed = 1;
            
            if( speed < -1 ) speed = -1;
           
            player.setWalkSpeed( speed );
        
        } else if( !blocks.contains( material ) ) {
            player.setWalkSpeed( 0.2F );
    
        }
        
        lastBlock = material;
        
    }
       
}