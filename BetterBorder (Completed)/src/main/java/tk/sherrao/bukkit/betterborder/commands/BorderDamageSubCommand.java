package tk.sherrao.bukkit.betterborder.commands;

import org.bukkit.Sound;
import org.bukkit.WorldBorder;
import org.bukkit.entity.Player;

import tk.sherrao.bukkit.betterborder.BetterBorder;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class BorderDamageSubCommand extends SherSubCommand {

	protected String invalidNumberMsg, sameDmgMsg, dmgChangedMsg;
	protected Sound invalidNumberSound, sameDmgSound, dmgChangedSound;
	
	public BorderDamageSubCommand( BetterBorder pl ) {
		super( "damage", pl );

		this.invalidNumberMsg = config.getString( "messages.set_damage.not-a-number" );
		this.sameDmgMsg = config.getString( "messages.set_damage.dmg-unchanged" );
		this.dmgChangedMsg = config.getString( "messages.set_damage.dmg-changed" );
		this.invalidNumberSound = config.getSound( "sounds.set_damage.not-a-number" );
		this.sameDmgSound = config.getSound( "sounds.set_damage.dmg-unchanged" );
		this.dmgChangedSound = config.getSound( "sounds.set_damage.dmg-changed" );
		
	}
	
	@Override
	public void onExecute( CommandBundle bundle ) {
		WorldBorder border = ((Player) bundle.sender).getWorld().getWorldBorder();
		double damage;
		try {
			damage = Double.valueOf( bundle.argAt(1) );
		
		} catch( NumberFormatException | IndexOutOfBoundsException e ) { 
			bundle.messageSound( invalidNumberMsg.replace( "[input]", bundle.argsMoreThan(1) ? bundle.argAt(1) : "__" )
					.replace( "[command]", bundle.alias ), invalidNumberSound ); 
			return;
			
		} 

		if( damage == border.getDamageAmount() ) 
			bundle.messageSound( sameDmgMsg.replace( "[dmg]", Double.toString( damage ) ), sameDmgSound );
			
		else {
			bundle.messageSound( dmgChangedMsg.replace( "[old-dmg]", Double.toString( border.getDamageAmount() ) )
					.replace( "[new-dmg]", Double.toString( damage ) ), dmgChangedSound );
			border.setDamageAmount( damage );
			
		}
	}
	
}