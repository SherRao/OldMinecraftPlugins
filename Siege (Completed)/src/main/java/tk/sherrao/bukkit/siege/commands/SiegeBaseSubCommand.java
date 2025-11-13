package tk.sherrao.bukkit.siege.commands;

import org.bukkit.Sound;
import org.bukkit.entity.Player;

import tk.sherrao.bukkit.siege.SchematicManipulator;
import tk.sherrao.bukkit.siege.Siege;
import tk.sherrao.bukkit.siege.base.Base;
import tk.sherrao.bukkit.siege.base.BaseManager;
import tk.sherrao.bukkit.siege.loot.DefaultLootData;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class SiegeBaseSubCommand extends SherSubCommand {

	protected SchematicManipulator schematicMgr;
	protected BaseManager baseMgr;

	protected String successMsg, failMsg;
	protected Sound successSound, failSound;
	
	public SiegeBaseSubCommand( Siege pl ) {
		super( "base", pl );
		
		this.schematicMgr = pl.getSchematicManipulator();
		this.baseMgr = pl.getBaseManager();

		this.successMsg = pl.getMessagesConfig().getString( "commnds.base.success" );
		this.failMsg = pl.getMessagesConfig().getString( "commands.base.failure" );
		this.successSound = pl.getSoundsConfig().getSound( "commands.base.success" );
		this.failSound = pl.getSoundsConfig().getSound( "commands.base.failure" );
		
	}

	@Override
	public void onExecute( CommandBundle bundle ) {
		Player player = (Player) bundle.sender;
		String name = bundle.argAt(1);
		if( schematicMgr.save( player, name ) ) {
			Base base = new Base( (Siege) pl, new DefaultLootData(), name, name + "_schematic" );
			baseMgr.addBase( base );
			bundle.messageSound( successMsg.replace( "[base]", name ), successSound );
			
		} else 
			bundle.messageSound( failMsg, failSound );
		
	}

}
