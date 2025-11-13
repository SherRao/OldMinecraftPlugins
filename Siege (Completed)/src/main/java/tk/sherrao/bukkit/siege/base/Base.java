package tk.sherrao.bukkit.siege.base;

import org.bukkit.Location;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.massivecraft.factions.Board;
import com.massivecraft.factions.FLocation;
import com.massivecraft.factions.FPlayer;
import com.massivecraft.factions.Faction;
import com.massivecraft.factions.Factions;

import tk.sherrao.bukkit.siege.Siege;
import tk.sherrao.bukkit.siege.loot.LootData;
import tk.sherrao.bukkit.siege.loot.LootItem;
import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;

public class Base extends SherPluginFeature {

	protected BaseManager baseMgr;
	protected LootData loot;
	protected String name, schematic;
	protected BaseCore core;
	protected boolean eventStarted;
	protected Location location;

	private static Siege sPl;
	private static JsonParser parser;
	
	public Base( Siege pl, LootData loot, String name, String schematic ) {
		super( pl );
		
		this.baseMgr = pl.getBaseManager();
		this.loot = loot;
		this.name = name;
		this.schematic = schematic;
	
		sPl = pl;
		parser = new JsonParser();
		
	}
	
	public void setBoss( BaseCore core ) {
		this.core = core;
		
	}
	
	public void startEvent( Location startLocation ) {
		if( !isEventStarted() ) {
			location = startLocation;
			eventStarted = !eventStarted;
			baseMgr.schematicMgr.paste( schematic, startLocation );
			Board.getInstance().setFactionAt( Factions.getInstance().getSafeZone(), new FLocation( startLocation ) );
			System.out.println( "hey" );
			
		} else 
			return;
		
	    
	}
	
	public void endEvent( FPlayer player, Faction faction ) {
		if( isEventStarted() ) {
			
			eventStarted = !eventStarted;
			
		} else
			return;
		
	}
	
	public LootData getLootData() {
		return loot;
		
	}
	
	public String getName() {
		return name;
		
	}
	
	public String getSchematicName() {
		return schematic;
		
	}
	
	public boolean isEventStarted() {
		return eventStarted;
		
	}
	
	
	public static final String serialise( Base deserialised ) {
		JsonObject json = new JsonObject();
		JsonArray loot = new JsonArray();
		for( LootItem item : deserialised.getLootData().getLoot() )
			loot.add( LootItem.serialize( item ) );
			
		json.addProperty( "name", deserialised.getName() );
		json.addProperty( "schematic", deserialised.getSchematicName() );
		json.add( "loot", loot );
		
		return json.toString();
		
	}
	
	public static final Base deserialise( String serialised ) {
		JsonObject json = (JsonObject) parser.parse( serialised );
		LootData loot = new LootData();
		for( JsonElement element : json.get( "loot" ).getAsJsonArray() ) 
			loot.add( LootItem.deserialize( element.getAsString() ) );
		
		String name = json.get( "name" ).getAsString();
		String schematic = json.get( "schematic" ).getAsString();
		
		return new Base( sPl, loot, name, schematic );
		
	}
	

}