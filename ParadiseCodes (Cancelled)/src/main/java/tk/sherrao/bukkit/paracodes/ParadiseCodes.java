package tk.sherrao.bukkit.paracodes;

import tk.sherrao.bukkit.paracodes.code.CodeManager;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class ParadiseCodes extends SherPlugin {

	protected CodeManager cm;
	
	@Override
	public void onLoad() {
		super.onLoad();
		
	}
	
	@Override
	public void onEnable() {
		super.onEnable();
	
		cm = new CodeManager( this );
		cm.loadData();
		
		super.registerAsyncRepeatingTask( cm, 1L, 1L );
		//super.registerCommand( "code", new CodeCommand( this ) );
		
		super.complete();
		
	}
	
	@Override
	public void onDisable() {
		cm.dumpData();
		super.onDisable();
		
	}
	
	public CodeManager getCodeManager() {
		return cm;
		
	}
	
}