package tk.sherrao.bukkit.mhv.events;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.mhv.MineHavocKits;
import tk.sherrao.bukkit.mhv.UserDataManager;
import tk.sherrao.bukkit.utils.plugin.SherEventListener;

public class PlayerJoinListener extends SherEventListener {

	protected UserDataManager udm;
	protected ItemStack myKitsItem, shopItem;
	
	public PlayerJoinListener( MineHavocKits pl ) {
		super(pl);
		
		this.udm = pl.getUDM();
		this.myKitsItem = pl.getMyKitsItem();
		this.shopItem = pl.getShopItem();
		
	}
	
	@EventHandler( priority = EventPriority.HIGH )
	public void onPlayerJoin( PlayerJoinEvent event ) {
		Player player = event.getPlayer();
		if( player.getLastPlayed() == 0L ) 
			udm.unlockKit( player, "pvp" );
			
		Bukkit.getScheduler().runTaskLater( pl, () -> {
			player.getInventory().clear();
			player.getInventory().addItem( myKitsItem, shopItem );		
		
		}, 0 );
	}
	
}