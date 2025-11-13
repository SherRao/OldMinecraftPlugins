package tk.sherrao.discord.pebblebot.client;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import net.dv8tion.jda.core.entities.TextChannel;
import net.dv8tion.jda.core.entities.User;
import net.dv8tion.jda.core.events.message.guild.GuildMessageReceivedEvent;
import net.dv8tion.jda.core.hooks.ListenerAdapter;
import tk.sherrao.discord.pebblebot.wrapper.ClientWrapper;

public class ChatManager extends ListenerAdapter {
	
	protected Client client;
	
	protected File file;
	protected BufferedWriter out;
	protected SimpleDateFormat format;
	
	public ChatManager( Client client ) {
		this.client = client;

		try {
			this.file = new File( new File( URLDecoder.decode( ClientWrapper.class.getProtectionDomain().getCodeSource().getLocation().getPath(), "UTF-8" ) ).getParent(), "messages.log" );
			this.out = new BufferedWriter( new FileWriter( file, true ) );
			this.format = new SimpleDateFormat( "[zzz [yyyy/mm/dd HH:mm:ss]" );
			
		} catch ( IOException e ) {
			e.printStackTrace();
		}
		
	}
	
	@Override
	public void onGuildMessageReceived( GuildMessageReceivedEvent event ) {
		User user = event.getAuthor();
		TextChannel channel = event.getChannel();
		String message = event.getMessage().getRawContent();
		if( channel.getName().contains( "ticket" ) ) {
			try {
				out.write( new StringBuilder()
						.append( format.format( Calendar.getInstance().getTime() ) )
						.append( " [" )
						.append( channel.getName() )
						.append( "] " )
						.append( user.getName() )
						.append( ": " )
						.append( message )
						.toString() );
				out.newLine();
				out.flush();

			} catch ( IOException e ) {
				e.printStackTrace();
			}
			
		} else
			return;
		
	}
	
	public void finish()
			throws IOException {
		out.close();
		
	}
	
}