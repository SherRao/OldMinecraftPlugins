package tk.sherrao.bukkit.paracodes.commands;

import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.PlayerInventory;

import tk.sherrao.bukkit.paracodes.ParadiseCodes;
import tk.sherrao.bukkit.paracodes.code.CodeManager;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class CodeCreateSubCommand extends SherSubCommand {

	protected CodeManager cm;
	
	protected String noNameSpecifiedMsg, noCodeSpecifiedMsg, noNumericArgSpecifiedMsg, argNotNumberMsg, 
		wrongCommandUsageMsg, invalidArgMsg, codeCreatedMsg, codeExistsMsg;
	protected Sound noNameSpecifiedSound, noCodeSpecifiedSound, noNumericArgSpecifiedSound, argNotNumberSound, 
		wrongCommandUsageSound, invalidArgSound, codeCreatedSound, codeExistsSound;
	
	public CodeCreateSubCommand( ParadiseCodes pl ) {
		super( "create",  pl );
		
		this.cm = pl.getCodeManager();;
		
	}

	@Override
	public void onExecute( CommandBundle bundle ) {
		Player player = (Player) bundle.sender;
		String name, code;
		int expiry = -1, useLimit = -1;
		
		try { name = bundle.argAt(1); } catch( IndexOutOfBoundsException e ) {
			bundle.messageSound( noNameSpecifiedMsg, noNameSpecifiedSound );
			return;

		}

		try { code = bundle.argAt(2); } catch( IndexOutOfBoundsException e ) {
			bundle.messageSound( noCodeSpecifiedMsg, noCodeSpecifiedSound );
			return;

		}
		
		if( bundle.argsLessThan(4) ) 
			createCode( name, code, player.getInventory(), expiry, useLimit );
			
		else if ( bundle.argsLessThan(5) ) 
			bundle.messageSound( noNumericArgSpecifiedMsg, noNumericArgSpecifiedSound );
			
		else if( bundle.argsEqualTo(6) ) {
			switch( bundle.argAt(4).toLowerCase() ) {
				case "-t":
					try { expiry = Integer.valueOf( bundle.argAt(5) ); }
					catch( NumberFormatException e ) { 
						bundle.messageSound( argNotNumberMsg, argNotNumberSound );
						break;
	
					} 
										
				case "-p":
					try { useLimit = Integer.valueOf( bundle.argAt(5) ); }
					catch( NumberFormatException e ) { 
						bundle.messageSound( argNotNumberMsg, argNotNumberSound );
						break;

					} 
					
				default:
					bundle.messageSound( invalidArgMsg, invalidArgSound );
					break;
			}
			
			createCode( name, code, player.getInventory(), expiry, useLimit );
			
		} else if( bundle.argsEqualTo(7) ) {
			switch( bundle.argAt(4).toLowerCase() ) {
				case "-tp":
					try { 
						expiry = Integer.valueOf( bundle.argAt(5) ); 
						useLimit = Integer.valueOf( bundle.argAt(6) ); 

					} catch( NumberFormatException e ) { 
						bundle.messageSound( argNotNumberMsg, argNotNumberSound );
						break;
	
					} 
										
				case "-pt":
					try { 
						useLimit = Integer.valueOf( bundle.argAt(5) ); 
						expiry = Integer.valueOf( bundle.argAt(6) );
						
					} catch( NumberFormatException e ) { 
						bundle.messageSound( argNotNumberMsg, argNotNumberSound );
						break;

					} 
					
				default:
					bundle.messageSound( invalidArgMsg, invalidArgSound );
					break;
			
			}
			
			createCode( name, code, player.getInventory(), expiry, useLimit );
			
		} else 
			bundle.messageSound( wrongCommandUsageMsg, wrongCommandUsageSound );
		
	}

	private void createCode( String name, String code, PlayerInventory inv, int expiry, int useLimit ) {
		Player player = (Player) inv.getHolder();
		if( cm.containsCode( name ) ) {
			player.sendMessage( codeExistsMsg );
			player.playSound( player.getLocation(), codeExistsSound, 1F, 1F );
			
		} else {
			cm.addCode( name, code, inv, expiry, useLimit );
			player.sendMessage( codeCreatedMsg );
			player.playSound( player.getLocation(), codeCreatedSound, 1F, 1F );
			
		}
	}
	
}