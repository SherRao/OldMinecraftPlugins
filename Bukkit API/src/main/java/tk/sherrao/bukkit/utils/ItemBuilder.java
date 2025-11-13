package tk.sherrao.bukkit.utils;

import org.bukkit.Color;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.meta.SkullMeta;

import java.util.Arrays;
import java.util.List;

public class ItemBuilder implements Cloneable {
    
   protected ItemStack is;
   protected StringBuilder toString;
   
   public ItemBuilder( Material material ) {
       this( material, 1 );

   }
   
   public ItemBuilder( ItemStack is ) {
       this.is = is;
       this.toString = new StringBuilder();
       
   }
   
   public ItemBuilder( Material material, int amount ) {
       this.is = new ItemStack( material, amount );
       this.toString = new StringBuilder();

   }
   
   public ItemBuilder setDurability( short durability ) {
       is.setDurability( durability );
       return this;
     
   }
   
   public ItemBuilder setName( String name ) {
       ItemMeta im = is.getItemMeta();
       im.setDisplayName(name);
       is.setItemMeta(im);
     
       return this;
   
   }
   
   public ItemBuilder addUnsafeEnchantment( Enchantment enchantment, int level ) {
       is.addUnsafeEnchantment( enchantment, level );
       return this;
   
   }
   
   public ItemBuilder removeEnchantment( Enchantment enchantment ) {
       is.removeEnchantment( enchantment );
       return this;
   
   }
   
   public ItemBuilder setSkullOwner( String owner ) {
       try {
           SkullMeta im = (SkullMeta) is.getItemMeta();
           im.setOwner( owner );
           is.setItemMeta(im); 
           
       } catch( ClassCastException expected ) {  }
     
       return this;
   
   }
   
   public ItemBuilder addEnchant( Enchantment enchantment, int level ) {
       ItemMeta im = is.getItemMeta();
       im.addEnchant( enchantment, level, true );
       is.setItemMeta(im);
     
       return this;
   
   }
   
   public ItemBuilder setInfinityDurability() {
       is.setDurability( Short.MAX_VALUE );
       return this;
   
   }
   
   public ItemBuilder setLore( String... lore ) {
       return setLore( Arrays.asList( lore ) );
       
   }
   
   public ItemBuilder setLore( List<String> lore ) {
       ItemMeta im = is.getItemMeta();
       im.setLore( lore );
       is.setItemMeta( im );
       
       return this;
       
   }
   
   @SuppressWarnings( "deprecation" )
   public ItemBuilder setWoolColor( DyeColor color ) {
       if( !is.getType().equals( Material.WOOL ) )
           throw new UnsupportedOperationException( "ItemBuilder is not initialized for item-type: wool" );
     
       is.setDurability( color.getData() );
       return this;
   
   }
   
   public ItemBuilder setLeatherArmorColor( Color color ) {
       try { 
           LeatherArmorMeta im = (LeatherArmorMeta)is.getItemMeta();
           im.setColor( color );
           is.setItemMeta( im );
     
       } catch( ClassCastException expected ){ }
       
     return this;
   
   }
   
   public ItemStack toItemStack() {
       return is;
 
   }
   
   @Override
   public ItemBuilder clone() {
       return new ItemBuilder(is);
   
   }
   
   @Override
   public String toString() {
       toString.setLength(0);
       return toString.append( "ItemBuilder for type: " )
               .append( is.getType() )
               .append( " [" )
               .append( is.toString() )
               .append( "]" )
               .toString();
       
   }

}