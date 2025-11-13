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

public class PrefixCommand extends SherCommand {

	protected SQLData sql;
	protected Chat chatHook;
	
	protected String noPermsMsg, usageMsg, noPlayerSpecifiedMsg, invalidPlayerMsg, noPrefixSpecifiedMsg, successMsg;
	protected Sound noPermsSound, usageSound, noPlayerSpecifiedSound, invalidPlayerSound, noPrefixSpecifiedSound, successSound;
	
	public PrefixCommand( LevelPrefixes pl ) {
		super( "prefix", pl );
		
		this.sql = pl.getSQLAccess();
		this.chatHook = pl.getChatHook();
	
		this.noPermsMsg = config.getString( "messages.no-perms" );
		this.usageMsg = config.getString( "messages.command-usage" );
		this.noPlayerSpecifiedMsg = config.getString( "messages.no-player-specified" );
		this.invalidPlayerMsg = config.getString( "messages.invalid-player-specified" );
		this.noPrefixSpecifiedMsg = config.getString( "messages.invalid-prefix-specified" );
		this.successMsg = config.getString( "messages.success" );
		
		this.noPermsSound = config.getSound( "sounds.no-perms" );
		this.usageSound = config.getSound( "sounds.command-usage" );
		this.noPlayerSpecifiedSound = config.getSound( "sounds.no-player-specified" );
		this.invalidPlayerSound = config.getSound( "sounds.invalid-player-specified" );
		this.noPrefixSpecifiedSound = config.getSound( "sounds.invalid-prefix-specified" );
		this.successSound = config.getSound( "sounds.success" );

	}

	@Override
	protected void onExecute( CommandBundle bundle ) {
		if( bundle.hasPermission( "levelprefix.prefix.set" ) ) {
			if( bundle.hasArgs() ) {
				if( bundle.argsMoreThan(0) ) {
					if( bundle.argsMoreThan(1) ) {
						try {
							Player player = Bukkit.matchPlayer( bundle.argAt(0) ).get(0);
							String prefix = replace( player, bundle.argAt(1) );
							sql.setPrefix( player.getUniqueId(), prefix );
							bundle.messageSound( successMsg.replace( "[player]", player.getName() ) 
									.replace( "[prefix]", prefix ), successSound );
							
						} catch( IndexOutOfBoundsException | NullPointerException e ) { 
							bundle.messageSound( invalidPlayerMsg, invalidPlayerSound ); 
							
						}
						
					} else 
						bundle.messageSound( noPrefixSpecifiedMsg, noPrefixSpecifiedSound );
					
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
				if( !player.hasPermission( "levelprefix.prefix.color." + color.name().toLowerCase().replace( "_", "" ) ) )  
					str = str.replace( color.toString(), "" );	
					
				else
					continue;
				
			} else
				continue;
			
		}
		
		return str;
		
	}	
	
}