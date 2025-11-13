package tk.sherrao.bukkit.bpl;

import java.util.List;

import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class BlockPlacementLimiter extends SherPlugin {

	protected List<Integer> blockedYPlacement;
	
	@Override
	public void onLoad() {
		super.onLoad();
		
	}
	
	@Override
	public void onEnable() {
		super.onEnable();

		blockedYPlacement = config.getIntegerList( "block-placement-restricted-at-y" );

		super.registerEventListener( new BlockPlaceListener( this ) );
		super.registerEventListener( new FallingBlockToBlockListener( this ) );
		super.complete();
		
	}
	
	@Override
	public void onDisable() {
		super.onDisable();
		
	}
	
	public List<Integer> getBlockedYLocations() {
		return blockedYPlacement;
		
	}
	
}