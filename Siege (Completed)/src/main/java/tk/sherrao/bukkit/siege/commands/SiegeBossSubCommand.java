package tk.sherrao.bukkit.siege.commands;

import org.bukkit.Sound;

import tk.sherrao.bukkit.siege.Siege;
import tk.sherrao.bukkit.siege.base.BaseManager;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class SiegeBossSubCommand extends SherSubCommand {

	protected BaseManager baseMgr;
	protected String successMsg;
	protected Sound successSound;
	
	public SiegeBossSubCommand( Siege pl ) {
		super( "boss", pl );
		
	}

	@Override
	public void onExecute( CommandBundle bundle ) {
		
	}

}
