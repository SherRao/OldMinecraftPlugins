package tk.sherrao.bukkit.lorebooks.commands;

import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.lorebooks.LoreBooks;
import tk.sherrao.bukkit.lorebooks.data.LoreBookManager;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class LoreBookCreateSubCommand extends SherSubCommand {

	protected LoreBookManager lbm;
	
	protected String notEnoughArgsMsg, invalidBookCreationMsg, bookSavedMsg, bookExistsMsg;
	protected Sound notEnoughArgsSound, invalidBookCreationSound, bookSavedSound, bookExistsSound;
	
	public LoreBookCreateSubCommand( LoreBooks pl ) {
		super( "create", pl );
		
		this.lbm = pl.getLoreBookManager();
		
		this.notEnoughArgsMsg = config.getString( "messages.wrong-cmd-usage-lorebook" );
		this.invalidBookCreationMsg = config.getString( "messages.books.invalid-book-creation" );
		this.bookSavedMsg = config.getString( "messages.books.saved-successfully" );
		this.bookExistsMsg = config.getString( "messages.books.already-a-book" );
		this.notEnoughArgsSound = config.getSound( "sounds.wrong-cmd-usage-lorebook" );
		this.invalidBookCreationSound = config.getSound( "sounds.books.invalid-book-creation" );
		this.bookSavedSound = config.getSound( "sounds.books.saved-successfully" );
		this.bookExistsSound = config.getSound( "sounds.books.already-a-book" );
		
	}

	@Override
	public void onExecute( CommandBundle bundle ) {
		if( !bundle.argsLessThan(2) ) {
			Player player = (Player) bundle.sender;
			String id = bundle.argAt(1);
			ItemStack is = player.getInventory().getItemInMainHand();
			if( is == null || is.getType() != Material.WRITTEN_BOOK ) 
				bundle.messageSound( invalidBookCreationMsg, invalidBookCreationSound );
				
			else if( lbm.isLoreBook(id) ) 
				bundle.messageSound( "That's already a book!", Sound.BLOCK_ANVIL_BREAK );
				
			else {
				lbm.saveLoreBook( player, is, id );
				bundle.messageSound( bookSavedMsg.replace( "[name]", bundle.argAt(1) ), bookSavedSound );

			}
			
		} else
			bundle.messageSound( notEnoughArgsMsg.replace( "[cmd]", bundle.alias ), notEnoughArgsSound );

	}

}