package tk.sherrao.bukkit.lvlpref;

import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;

import net.milkbowl.vault.chat.Chat;
import tk.sherrao.bukkit.lvlpref.commands.PrefixCommand;
import tk.sherrao.bukkit.lvlpref.listener.PlayerChatListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class LevelPrefixes extends SherPlugin {

	protected SQLData sql;
	protected Chat chatHook;
	
	@Override
	public void onLoad() {
		super.onLoad();
	
	} 
	
	@Override
	public void onEnable() {
		super.onEnable();
		
		if( Bukkit.getPluginManager().getPlugin( "MVdWPlaceholderAPI" ) == null && !Bukkit.getPluginManager().isPluginEnabled( "PlaceholderAPI" ) ) 
			throw new RuntimeException( "Could not find PlaceholderAPI to hook onto!" );
		
		sql = new SQLData( this );
		sql.load();
		RegisteredServiceProvider<Chat> provider = super.getServer().getServicesManager().getRegistration( Chat.class );
		if( provider != null ) {
			this.chatHook = provider.getProvider();
	        log.info( "Hooked onto Vault for Chat..." );
	            
		} else {
			log.severe( "Vault could not be detected for hooking onto Chat, disabling...", new RuntimeException() );
	            
		}   
		
		super.registerCommand( "prefix", new PrefixCommand( this ) );
		//super.registerCommand( "nickname", new NicknameCommand( this ) );
		super.registerEventListener( new PlayerChatListener( this ) );
		super.complete();
		
	}

	@Override
	public void onDisable() {
		sql.close();
		super.onDisable();
		
	}
	
	public SQLData getSQLAccess() {
		return sql;
		
	}
	
	public Chat getChatHook() {
		return chatHook;
		
	}
	
}