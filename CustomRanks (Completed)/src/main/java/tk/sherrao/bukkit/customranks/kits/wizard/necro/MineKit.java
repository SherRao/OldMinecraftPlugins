package tk.sherrao.bukkit.customranks.kits.wizard.necro;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;

import tk.sherrao.bukkit.customranks.kits.Kit;
import tk.sherrao.bukkit.utils.ItemBuilder;

public class MineKit extends Kit {
    
    //Gets /kit mine which gives an efficiency 5 U3 Haste 3 pickaxe. Once every 3 days    
    public MineKit() {
        super( 0 * 3 );
        
        add( new ItemBuilder( Material.DIAMOND_PICKAXE )
                .addEnchant( Enchantment.DIG_SPEED, 5 )
                .addEnchant( Enchantment.DURABILITY, 3 )
                .toItemStack() );
        
    }
    
}
