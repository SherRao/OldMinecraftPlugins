package tk.sherrao.bukkit.asc;

import org.bukkit.entity.Player;

import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;

public class ASGuiCommand extends SherCommand {
	
	protected Gui gui;
	
	public ASGuiCommand( AutoSellGui pl ) {
		super( "autosellgui", pl );
		
		this.gui = pl.getGuiContainer();
		
	}

	protected void onExecute( CommandBundle bundle ) {
		if( bundle.isPlayer() ) {
			if( bundle.hasOpPermission( "autosellgui.use" ) ) {
				gui.open( (Player) bundle.sender );
				
			} else
				bundle.messageSound( "", null );
			
		} else 
			bundle.message( "" );
		
	}
	

}
