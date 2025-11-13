package tk.sherrao.bukkit.mhv.events;

import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.mhv.MineHavocKits;
import tk.sherrao.bukkit.mhv.UserDataManager;
import tk.sherrao.bukkit.utils.plugin.SherEventListener;

public class PlayerDeathListener extends SherEventListener {

	protected UserDataManager udm;
	protected ItemStack myKitsItem, shopItem;
	
	public PlayerDeathListener( MineHavocKits pl ) {
		super(pl);
		
		this.udm = pl.getUDM();
		this.myKitsItem = pl.getMyKitsItem();
		this.shopItem = pl.getShopItem();
		
	}
	
	@EventHandler( priority = EventPriority.HIGH )
	public void onPlayerDeath( PlayerDeathEvent event ) {
		Bukkit.getScheduler().runTaskLater( pl, () -> {
			event.getEntity().getInventory().clear();
			event.getEntity().getInventory().addItem( myKitsItem, shopItem );		
		
		}, 0 );
	}
	
}