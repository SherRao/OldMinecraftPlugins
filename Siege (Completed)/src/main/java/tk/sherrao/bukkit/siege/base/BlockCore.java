package tk.sherrao.bukkit.siege.base;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Zombie;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import com.massivecraft.factions.FPlayer;
import com.massivecraft.factions.FPlayers;

import de.tr7zw.itemnbtapi.NBTEntity;
import tk.sherrao.bukkit.siege.Siege;
import tk.sherrao.bukkit.utils.plugin.SherEventListener;

public class BlockCore extends SherEventListener implements BaseCore {

	protected Base base;
	protected Block block;
	protected int health;
	
	protected Location entityLoc;
	protected Zombie entity;
	
	public BlockCore( Siege pl, Base base, Block block, int health ) {
		super( pl );
		
		this.block = block;
		this.health = health;
		
		this.entityLoc = block.getLocation().add( 0, 2, 0 );
		
	} 
	
	@Override
	@SuppressWarnings( "deprecation" )
	public void spawn() {
		if( entity == null || entity.isDead() )
			entity = entityLoc.getWorld().spawn( entityLoc, Zombie.class );
		
		entity.addPotionEffect( new PotionEffect( PotionEffectType.INVISIBILITY, Integer.MAX_VALUE, 1, true, false ) );
		entity.getEquipment().setHelmet( new ItemStack( Material.BARRIER ) );
		entity.setBaby( false );
		entity.setMaxHealth( health );
		entity.setHealth( health );
		entity.setRemoveWhenFarAway( false );
		
		NBTEntity nbtEntity = new NBTEntity( entity );
		nbtEntity.setByte( "NoAI", (byte) 1 );
		nbtEntity.setByte( "NoGravity", (byte) 1 );
		nbtEntity.setByte( "Silent", (byte) 1 );
	}
	
	@EventHandler( priority = EventPriority.HIGHEST )
	public void onBossDeath( EntityDeathEvent event ) {
		LivingEntity entity = event.getEntity();
		if( entity.getUniqueId().equals( this.entity.getUniqueId() ) ) {
			Player player = event.getEntity().getKiller();
			FPlayer fplayer = FPlayers.getInstance().getByPlayer( player );
			base.endEvent( fplayer, fplayer.getFaction() );
			
		} else
			return;
		
	}
	
}
