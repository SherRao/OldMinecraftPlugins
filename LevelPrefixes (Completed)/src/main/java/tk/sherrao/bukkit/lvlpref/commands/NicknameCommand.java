package tk.sherrao.bukkit.lvlpref.commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import net.milkbowl.vault.chat.Chat;
import tk.sherrao.bukkit.lvlpref.LevelPrefixes;
import tk.sherrao.bukkit.lvlpref.SQLData;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;

public class NicknameCommand extends SherCommand {

	protected SQLData sql;
	protected Chat chatHook;
	
	protected String noPermsMsg, usageMsg, noPlayerSpecifiedMsg, invalidPlayerMsg, noNicknameSpecifiedMsg;
	protected Sound noPermsSound, usageSound, noPlayerSpecifiedSound, invalidPlayerSound, noNicknameSpecifiedSound;
	
	public NicknameCommand( LevelPrefixes pl ) {
		super( "nickname", pl );
		
		this.sql = pl.getSQLAccess();
		this.chatHook = pl.getChatHook();
		
	}
	
	@Override
	protected void onExecute( CommandBundle bundle ) {
		if( bundle.hasPermission( "levelprefix.nickname.set" ) ) {
			if( bundle.hasArgs() ) {
				if( bundle.argsMoreThan(0) ) {
					if( bundle.argsMoreThan(1) ) {
						try {
							Player player = Bukkit.matchPlayer( bundle.argAt(0) ).get(0);
							String nickname = replace( player, bundle.argAt(1) );
							sql.setNickname( player.getUniqueId(), nickname );
							
						} catch( IndexOutOfBoundsException | NullPointerException e ) { 
							bundle.messageSound( invalidPlayerMsg, invalidPlayerSound ); 
							
						}
						
					} else 
						bundle.messageSound( noNicknameSpecifiedMsg, noNicknameSpecifiedSound );
					
				} else 
					bundle.messageSound( noPlayerSpecifiedMsg, noPlayerSpecifiedSound );
				
			} else 
				bundle.messageSound( usageMsg, usageSound );
			
		} else
			bundle.messageSound( noPermsMsg, noPermsSound );
		
	}
	
	public String replace( Player player, String str ) {
		for( ChatColor color : ChatColor.values() ) {
			if( str.contains( color.toString() ) ) {
				if( !player.hasPermission( "levelprefix.nicknaame.color." + color.name().toLowerCase().replace( "_", "" ) ) )  
					str = str.replace( color.toString(), "" );	
					
				else
					continue;
				
			} else
				continue;
			
		}
		
		return str;
		
	}	
	
}