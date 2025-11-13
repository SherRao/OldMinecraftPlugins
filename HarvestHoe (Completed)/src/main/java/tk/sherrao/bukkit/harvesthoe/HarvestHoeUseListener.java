package tk.sherrao.bukkit.harvesthoe;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.utils.plugin.SherEventListener;

public class HarvestHoeUseListener extends SherEventListener {

	protected Material itemType;
	protected String itemName;
	protected List<String> itemLore;
	protected int xp;
	
	protected List<Material> farmBlockTypes;
	
	public HarvestHoeUseListener( HarvestHoe pl ) {
		super( pl );
		
		this.itemType = config.getMaterial( "item.type" );
		this.itemName = config.getString( "item.name" );
		this.itemLore = config.getStringList( "item.lore" );
		this.xp = config.getInt( "xp-drop" );
		
		this.farmBlockTypes = new ArrayList<Material>() {
			private static final long serialVersionUID = -7948990623482046569L;
			{ 
				add( Material.CROPS ); 
				add( Material.CARROT );
				add( Material.POTATO );
				
			} };
		
	}
	
	@EventHandler( priority = EventPriority.HIGHEST )
	public void onHarvestHoeUse( BlockBreakEvent event ) {
		Player player = event.getPlayer();
		Block block = event.getBlock();
		if( compareItem( player.getItemInHand() ) && compareBlock( block ) ) 
			event.setExpToDrop( xp );

		else
			return;
		
		
	}
	
	private boolean compareItem( ItemStack item ) {
		return item.getType().equals( itemType ) && item.hasItemMeta() && 
				item.getItemMeta().hasDisplayName() && item.getItemMeta().getDisplayName().equals( itemName ) &&
				item.getItemMeta().hasLore() && item.getItemMeta().getLore().equals( itemLore );
		
	}
	
	private boolean compareBlock( Block plant ) {
		return plant.getRelative( BlockFace.DOWN ).getType() == Material.SOIL && 
				farmBlockTypes.contains( plant.getType() );
		
	}

}
