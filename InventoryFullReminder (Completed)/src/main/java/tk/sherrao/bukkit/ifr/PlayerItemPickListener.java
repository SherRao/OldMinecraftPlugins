package tk.sherrao.bukkit.ifr;

import org.bukkit.Sound;
import org.bukkit.craftbukkit.v1_8_R3.CraftServer;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;

import net.minecraft.server.v1_8_R3.IChatBaseComponent.ChatSerializer;
import net.minecraft.server.v1_8_R3.PacketPlayOutChat;
import tk.sherrao.bukkit.utils.plugin.SherTask;

public class PlayerItemPickListener extends SherTask {

	protected Sound fullInventorySound;
	protected PacketPlayOutChat fullInventoryActionBar, emptyActionBar;
	
	public PlayerItemPickListener( InventoryFullReminder pl ) {
		super(pl);
		
		this.fullInventorySound = config.getString( "inventory-full-sound" ).equals( "null" ) ? null : config.getSound( "inventory-full-sound" );
		this.fullInventoryActionBar = new PacketPlayOutChat( ChatSerializer.a( "{\"text\":\"" + config.getString( "inventory-full-message" ) + "\"}" ), (byte) 2 );		
		this.emptyActionBar = new PacketPlayOutChat( ChatSerializer.a( "{\"text\":\"\"}" ), (byte) 2 );		

	}
	
	@Override
	public void fire() {
		for( CraftPlayer player : ((CraftServer) pl.getServer()).getOnlinePlayers() ) {
			if( player.getInventory().firstEmpty() == -1 ) {
				player.getHandle().playerConnection.sendPacket( fullInventoryActionBar );
				if( fullInventorySound != null ) 
					player.playSound( player.getLocation(), fullInventorySound, 1F, 1F );
				
			} else
				player.getHandle().playerConnection.sendPacket( emptyActionBar );
	
		} 
	}
	
}