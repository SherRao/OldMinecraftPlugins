package tk.sherrao.bukkit.customranks.items;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import tk.sherrao.bukkit.customranks.CustomRanks;
import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class MoneyNode extends SherEventListener {
    
    protected ItemStack item;
    protected ItemMeta meta;
    
    public MoneyNode( SherPlugin pl ) {
        super( pl );
    
        this.item = new ItemStack( Material.PAPER );
        this.meta = item.getItemMeta();
        meta.setDisplayName( config.getString( "moneynode.name" ) );
        meta.setLore( config.getStringList( "moneynode.lore" ) );
        item.setItemMeta( meta );
        
    }

    @EventHandler( priority = EventPriority.HIGH )
    public void onPlayerRightClickWithItem( PlayerInteractEvent event ) {
        Player player = event.getPlayer();
        ItemStack item = player.getItemInHand();
        if( item.getItemMeta().getLore().get( 0 ).equalsIgnoreCase( this.item.getItemMeta().getLore().get( 0 ) )) {
            if( event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK ) {
                ((CustomRanks) pl).getEconomy().giveMoneyTo( player, 100000 );
                player.sendMessage( config.getString( "moneynode.message-on-use" ) );
                player.playSound( player.getLocation(), config.getSound( "moneynode.sound-on-use" ), 1.0F, 1.0F );
                player.getInventory().remove( player.getItemInHand() );

            }
        }
    }
        
    public void giveTo( Player player ) {
        player.getInventory().addItem( item );
    
    }
    
}