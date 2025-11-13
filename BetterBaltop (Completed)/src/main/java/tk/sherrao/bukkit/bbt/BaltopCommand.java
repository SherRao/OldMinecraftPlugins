package tk.sherrao.bukkit.bbt;

import java.util.Arrays;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;

import com.earth2me.essentials.User;

import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.utils.strings.StringMultiJoiner;

public class BaltopCommand extends SherCommand {

	protected BalanceUpdater balUpdater;
	protected List<String> originMsg;
	protected String entryFormat;
	protected StringBuilder baltop;
	protected int itemsPerPage;
	
	protected String noPermMsg, notANumberMsg;
	protected Sound noPermSound, notANumberSound;
	
	public BaltopCommand( BetterBaltop pl ) {
		super( "baltop", pl );
		
		this.balUpdater = pl.getBalanceUpdater();
		this.originMsg = Arrays.asList( new StringMultiJoiner( "\n" ).add( config.getStringList( "baltop-command.format" ) ).toString().split( "\n" ) );
		this.entryFormat = config.getString( "baltop-command.entry-format" );
		this.baltop = new StringBuilder(); 
		this.itemsPerPage = config.getInt( "baltop-command.entries-per-page" );
		
		this.noPermMsg = config.getString( "messages.no-perms" );
		this.notANumberMsg = config.getString( "messages.not-a-number" );
		this.noPermSound = config.getString( "sounds.no-perms" ).equals( "null" ) ? null : config.getSound( "sounds.no-perms" );
		this.notANumberSound = config.getString( "sounds.not-a-number" ).equals( "null" ) ? null : config.getSound( "sounds.not-a-number" );

	}
	
	@Override
	protected void onExecute( CommandBundle bundle ) {
		if( bundle.hasPermission( "baltop.list" ) ) {
			Bukkit.getScheduler().runTaskAsynchronously( pl, () -> {
				baltop.setLength(0);
				balUpdater.tryUpdate();
				if( !bundle.hasArgs() ) {
					list( bundle.sender, 0 );
				
				} else {
					int page;
					try { 
						page = Integer.valueOf( bundle.argAt(0) ); 
						list( bundle.sender, page - 1 );

						
					} catch( NumberFormatException e ) { bundle.messageSound( notANumberMsg, notANumberSound ); }
				}
				
			} );			
			
		} else 
			bundle.messageSound( noPermMsg, noPermSound );
		
	}
	
	private void list( CommandSender sender, int page ) {
		String entries = String.valueOf( balUpdater.getBalances().size() < itemsPerPage ? balUpdater.getBalances().size() : itemsPerPage );
		StringBuilder sb = new StringBuilder();
		for( String str : originMsg ) {
			if( str.contains( "[entries-per-page]" ) )
				str = str.replace( "[entries-per-page]", entries );
		
			if( str.contains( "[page]" ) ) 
				str = str.replace( "[page]", String.valueOf( page + 1 ) );
			
			if( str.contains( "[total-entries]" ) )
				str = str.replace( "[total-entries]", String.valueOf( balUpdater.getBalances().size() ) );
			
			if( str.contains( "[total-server-money]" ) )
				str = str.replace( "[total-server-money]", String.valueOf( balUpdater.getTotalMoney() ) );
			
			if( str.contains( "[entries]" ) ) {
				StringMultiJoiner smj = new StringMultiJoiner( "\n" );
				int lessThan = page * itemsPerPage + itemsPerPage < balUpdater.getBalances().size() ? page * itemsPerPage + itemsPerPage : balUpdater.getBalances().size();
				for( int i = page * itemsPerPage; i < lessThan; ++i ) {
					User user = (User) balUpdater.getBalances().keySet().toArray()[i];
					int bal = balUpdater.getBalances().get( user );
					smj.add( entryFormat.replace( "[username]", user.getName() )
							.replace( "[position]", String.valueOf( i + 1 ) )
							.replace( "[display-name]", user.getDisplayName() )
							.replace( "[balance]", String.valueOf( bal ) ) );
					
				}
				
				str = str.replace( "[entries]", smj.toString() );
				
			}
			
			sb.append( str );
			sb.append( "\n" );
			
		}
		
		sender.sendMessage( sb.toString() );
		
	}
	
}