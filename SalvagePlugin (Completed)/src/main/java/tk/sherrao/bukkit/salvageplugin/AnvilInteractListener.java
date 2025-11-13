package tk.sherrao.bukkit.salvageplugin;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.utils.plugin.SherEventListener;

public class AnvilInteractListener extends SherEventListener {

	protected SalvageDataManager data;
	protected String successMsg, invalidItemTypeMsg, incompatibleMsg;
	protected Sound successSound, invalidItemTypeSound, incompatibleSound;
	
	public AnvilInteractListener( SalvagePlugin pl ) {
		super( pl );
		
		this.successMsg = config.getString( "messages.salvage-success" );
		this.invalidItemTypeMsg = config.getString( "messages.invalid-item-type" );
		this.incompatibleMsg = config.getString( "messages.incompatible-item" );
		
		this.successSound = config.getSound( "sounds.salvage-success" );
		this.invalidItemTypeSound = config.getSound( "sounds.invalid-item-type" );
		this.incompatibleSound = config.getSound( "sounds.incompatible-item" );

	}
	
	@EventHandler
	public void onAnvilInteractListener( PlayerInteractEvent event ) {
		Player player = event.getPlayer();
		Block block = event.getClickedBlock();
		if( event.getAction() == Action.RIGHT_CLICK_BLOCK && block.getType() != Material.AIR ) {
			Location itemSpawn = block.getLocation().add( 0, 1, 0 );
			for( int x = -1; x < 2; x++ ) {
				for( int y = -1; y < 2; y++ ) {
					for( int z = -1; z < 2; z++ ) {
						if( x == 0 && y == 0 && z == 0 )
							continue;
						
						else {						
							Block b = block.getRelative( x, y, z );
							ToolGrade grade = ToolGrade.get( b.getType() );
							if( grade != null ) {
								trySalvage( player, grade, itemSpawn );
								event.setCancelled( true );
								return;
								
							} else
								continue;
						
						}
					}
				}
			}
			
		} else
			return;

	}
	
	private void trySalvage( Player player, ToolGrade grade, Location itemSpawn ) {
		ItemStack item = player.getInventory().getItemInHand();
		if( ToolGrade.isTool( item.getType() ) ) {
			if( ToolGrade.isUsableWith( grade, ToolGrade.get( item ) ) ) {
				itemSpawn.getWorld().dropItemNaturally( itemSpawn, new ItemStack( ToolGrade.getMaterial( item ), getSalvageAmount( item ) ) );
				player.getInventory().getItemInHand().setAmount( item.getAmount() - 1 );
				player.sendMessage( successMsg );
				pl.playSound( player, successSound );
				
			} else {
				player.sendMessage( incompatibleMsg );
				pl.playSound( player, incompatibleSound );

			}
			
			
		} else {
			player.sendMessage( invalidItemTypeMsg );
			pl.playSound( player, invalidItemTypeSound );
			
		}
	}
	
	private int getSalvageAmount( ItemStack item ) {
		String name = item.getType().toString();
		int mod = 1;
		
		if( name.contains( "SWORD" ) || name.contains( "HOE" ) ) { //2
			mod = 2;
			
		} else if( name.contains( "PICKAXE" ) || name.contains( "AXE" ) ) { //3
			mod = 3;
			
		} else if( name.contains( "HELMET" ) ) { //5
			mod = 5;
			
		} else if( name.contains( "CHESTPLATE" ) ) { //8
			mod = 8;
			
		} else if( name.contains( "LEGGINGS" ) ) { //7
			mod = 7;
			
		} else if( name.contains( "BOOTS" ) ) { //4
			mod = 4;
			
		} else 
			throw new RuntimeException( "Invalid itemtype: " + name );
		
		double denom = item.getType().getMaxDurability();
		double num = denom - item.getDurability();
		return (int) Math.ceil( (mod * (num/denom)) );
		
		
	}
	
	
}
