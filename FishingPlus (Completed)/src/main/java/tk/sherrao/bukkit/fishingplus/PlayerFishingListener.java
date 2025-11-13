package tk.sherrao.bukkit.fishingplus;

import java.util.List;

import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.inventory.ItemStack;

import com.sk89q.worldguard.bukkit.WorldGuardPlugin;

import tk.sherrao.bukkit.fishingplus.data.PlayerDataManager;
import tk.sherrao.bukkit.fishingplus.data.RegionDataManager;
import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.utils.collections.CollectionUtils;

public class PlayerFishingListener extends SherEventListener {

	protected WorldGuardPlugin wg;
	protected RegionDataManager regionData;
	protected PlayerDataManager playerData;
	
	protected String message;
	protected Sound sound;

	public PlayerFishingListener( final FishingPlus pl ) {
		super(pl);

		this.wg = pl.getWorldGuardPlugin();
		this.regionData = pl.getRegionDataManager();
		this.playerData = pl.getPlayerDataManager();
		
		this.message = config.getString( "messages.on-fish" );
		this.sound = config.getSound( "sounds.on-fish" );
		
	}

	@EventHandler( priority = EventPriority.HIGHEST )
	public void onPlayerFish( final PlayerFishEvent event ) {
		if( event.getState() != PlayerFishEvent.State.CAUGHT_FISH )
			return;
		
		Player player = event.getPlayer();
		List<RewardItem> items = regionData.getRewards( event.getCaught().getLocation() );
		if( items != null && !items.isEmpty() ) {
			RewardItem item = CollectionUtils.randomElement( items );
			playerData.addItem( player, item.getItem() );
			player.sendMessage( message.replace( "[reward]", item.getName() ) );
			((Item) event.getCaught()).setItemStack( new ItemStack( Material.AIR ) );
			
		} else
			return;
		
	}

}