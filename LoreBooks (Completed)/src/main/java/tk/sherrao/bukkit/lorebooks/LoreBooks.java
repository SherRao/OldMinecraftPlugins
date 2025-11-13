package tk.sherrao.bukkit.lorebooks;

import tk.sherrao.bukkit.lorebooks.commands.LoreCommand;
import tk.sherrao.bukkit.lorebooks.commands.LoreBookCommand;
import tk.sherrao.bukkit.lorebooks.data.LoreBookManager;
import tk.sherrao.bukkit.lorebooks.data.PlayerLoreBooksInventoryManager;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class LoreBooks extends SherPlugin {

	protected LoreBookManager lbm;
	protected PlayerLoreBooksInventoryManager plbm;
	
	public LoreBooks() {
		
	}
	
	@Override
	public void onLoad() {
		super.onLoad();
		
	}
	
	@Override
	public void onEnable() {
		super.onEnable();

		lbm = new LoreBookManager( this );
		plbm = new PlayerLoreBooksInventoryManager( this );
		super.registerCommand( "lorebook", new LoreBookCommand( this ) );
		super.registerCommand( "lore", new LoreCommand( this ) );
		super.complete();
		
	}
	
	@Override
	public void onDisable() {
		super.onDisable();
		
	}
	
	public LoreBookManager getLoreBookManager() {
		return lbm;
		
	}
	
	public PlayerLoreBooksInventoryManager getPlayerLoreBookManager() {
		return plbm;
		
	}
	
}