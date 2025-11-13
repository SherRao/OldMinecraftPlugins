package tk.sherrao.bukkit.lvlpref.listener;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import be.maximvdw.placeholderapi.PlaceholderAPI;
import net.milkbowl.vault.chat.Chat;
import tk.sherrao.bukkit.lvlpref.LevelPrefixes;
import tk.sherrao.bukkit.lvlpref.SQLData;
import tk.sherrao.bukkit.utils.plugin.SherEventListener;

public class PlayerChatListener extends SherEventListener {

	protected SQLData sql;
	protected Chat chatHook;
	
	public PlayerChatListener( LevelPrefixes pl ) {
		super(pl);
		
		this.sql = pl.getSQLAccess();
		this.chatHook = pl.getChatHook();
		
	}
	
	@EventHandler( priority = EventPriority.HIGH )
	public void onPlayerChat( AsyncPlayerChatEvent event ) {
		String message = event.getMessage();
		Player player = event.getPlayer();
		if( !message.startsWith( "/" ) ) {
			String prefix = sql.getPrefix( player.getUniqueId() );
			if( prefix != null ) {
				String newPrefix = PlaceholderAPI.replacePlaceholders( player, prefix );
				chatHook.setPlayerPrefix( player, newPrefix );
				
			} else
				return;
			
		} else
			return;
		
	}

}