package tk.sherrao.bukkit.salvageplugin;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public enum ToolGrade {

	IRON( Material.IRON_BLOCK.toString() ), DIAMOND( Material.DIAMOND_BLOCK.toString() );
	
	private String toString;
	
	ToolGrade( String toString ) {
		this.toString = toString;
		
	}
	
	@Override
	public String toString() { return toString; }
	
	public static boolean isTool( Material type ) {
		String name = type.toString();
		return name.contains( "SWORD" ) || name.contains( "PICK" ) || name.contains( "AXE" ) || name.contains( "SPADE" ) || name.contains( "HOE" )
				|| name.contains( "HELMET" ) || name.contains( "BOOTS" ) || name.contains( "LEGGINGS" ) || name.contains( "CHESTPLATE" );
		
	} 
	
	public static boolean isUsableWith( ToolGrade block, ToolGrade tool ) { 
		if( block == ToolGrade.DIAMOND )
			return true;
		
		else if( block == ToolGrade.IRON ) 
			return tool != ToolGrade.DIAMOND;
		
		else
			throw new RuntimeException( "Invalid ToolGrade for block: " + block );
		
	}

	
	public static boolean isUsableWith1( Material block, Material tool ) {
		String name = tool.toString();
		if( isTool( tool ) ) {
			if( block == Material.DIAMOND ) 
				return true;
			
			else if( block == Material.DIAMOND ) {
				return !name.contains( "DIAMOND" );
				
			} else
				throw new RuntimeException( "Invalid block type:" + block.toString() );
				
			
		} else
			throw new RuntimeException( "Item not a tool: " + name );
		
	}
	
	public static Material getMaterial( ItemStack item ) {
		String name = item.getType().toString();
		if( name.contains( "DIAMOND" ) ) 
			return Material.DIAMOND;
		
		else if( name.contains( "IRON" ) )
			return Material.IRON_INGOT;
		
		else if( name.contains( "GOLD" ) )
			return Material.GOLD_INGOT;
		
		else if( name.contains( "STONE" ) )
			return Material.COBBLESTONE;
		
		else if( name.contains( "WOOD" ) ) 
			return Material.WOOD;
		
		else
			throw new RuntimeException( "Invalid item type: " + name );
		
	}
	
	public static ToolGrade get( Material type ) {
		if( type == Material.DIAMOND_BLOCK ) 
			return ToolGrade.DIAMOND;
		
		else if( type == Material.IRON_BLOCK )
			return ToolGrade.IRON;
		
		else
			return null;
		
	}
	
	public static ToolGrade get( ItemStack type ) {
		if( type.getType().toString().contains( "DIAMOND" ) ) 
			return ToolGrade.DIAMOND;
		
		else if( type.getType().toString().contains( "IRON" ) )
			return ToolGrade.IRON;
		
		else
			return null;
		
	}
	
	public static ToolGrade get( String type ) {
		if( type.equals( Material.DIAMOND_BLOCK.toString() ) ) 
			return ToolGrade.DIAMOND;
		
		if( type.equals( Material.IRON_BLOCK.toString() ) ) 
			return ToolGrade.IRON;
		
		else
			return null;
		
	}
	
}