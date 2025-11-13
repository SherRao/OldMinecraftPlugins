package tk.sherrao.bukkit.asc;

import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class AutoSellGui extends SherPlugin {

	protected String shopName1, shopName2, shopName3, shopName4, shopName5;
	protected Shops shops;
	protected Gui gui;
	
	public AutoSellGui() {
		super();
		
	}
	
	@Override
	public void onLoad() {
		super.onLoad();
	
	}
	
	@Override
	public void onEnable() {
		super.onEnable();
		
		shopName1 = config.getString( "shops.first" );
		shopName2 = config.getString( "shops.second" );
		shopName3 = config.getString( "shops.third" );
		shopName4 = config.getString( "shops.fourth" );
		shopName5 = config.getString( "shops.fifth" );

		shops = new Shops( this );
		shops.load();
		
		gui = new Gui( this );
		
		super.registerCommand( "autosellgui", new ASGuiCommand( this ) );
		super.complete();
		
	}
	
	@Override
	public void onDisable() {
		super.onDisable();
		
	}

	public String getShopName1() {
		return shopName1;
	
	}
	
	public String getShopName2() {
		return shopName2;
	
	}
	
	public String getShopName3() {
		return shopName3;
	
	}
	
	public String getShopName4() {
		return shopName4;
	
	}
	
	public String getShopName5() {
		return shopName5;
	
	}
	
	public Gui getGuiContainer() {
		return gui;
		
	}
	
	public Shops getShopsContainer() {
		return shops;
		
	}
	
}