package tk.sherrao.discord.pebblebot.client;

import java.io.IOException;
import java.util.List;

import javax.security.auth.login.LoginException;

import org.apache.commons.logging.impl.SimpleLog;

import net.dv8tion.jda.core.AccountType;
import net.dv8tion.jda.core.EmbedBuilder;
import net.dv8tion.jda.core.JDA;
import net.dv8tion.jda.core.JDABuilder;
import net.dv8tion.jda.core.entities.Guild;
import net.dv8tion.jda.core.entities.Member;
import net.dv8tion.jda.core.entities.MessageEmbed;
import net.dv8tion.jda.core.exceptions.RateLimitedException;
import tk.sherrao.discord.pebblebot.wrapper.ClientWrapper;

public class Client extends Thread implements Runnable {

	protected String[] vargs;
	protected SimpleLog log;
	
	protected JDA jda;
	protected ChatManager chatMgr;
	
	public Client( String[] vargs ) {
		this.vargs = vargs;
		this.log = new SimpleLog( "PebbleBot/Client" );

	}
	
	public void onEnable() 
			throws LoginException, IllegalArgumentException, InterruptedException, RateLimitedException {
		log.info( "Logging onto Discord Auth servers with BotID=" + ClientWrapper.BOT_ID + " and TokenID=" + ClientWrapper.BOT_TOKEN );
		jda = new JDABuilder( AccountType.BOT ).setToken( ClientWrapper.BOT_TOKEN ).buildBlocking();
		chatMgr = new ChatManager( this );
		
		jda.addEventListener( chatMgr );
		
	}
	
	public void onDisable() 
			throws InterruptedException, IOException {
		log.info( "onDisable() called, shutting down main API threads!" );
		chatMgr.finish();
		jda.shutdownNow();
		
		log.info( "Disabled PebbleBot - " + ClientWrapper.BOT_VERSION );
	
	}
	
	public Member getClosestMember( Guild server, String name ) {
		List<Member> first = server.getMembersByEffectiveName( name, true );
		if( first.isEmpty() ) {
			List<Member> second = server.getMembersByName( null, true );
			if( second.isEmpty() ) {
				List<Member> third = server.getMembersByNickname( null, true );
				if( third.isEmpty() ) {
					return null;
					
				} else
					return third.get(0);
				
			} else
				return second.get(0);
			
		} else
			return first.get(0);
		
	}
	
	/**
	 * @param title The Title of the message
	 * @param title The title can hold 256 characters
	 * @param description The description can hold 2048 characters
	 * @param footer The footer can hold 2048 characters
	 * 
	 */
	public MessageEmbed generateMessage( String title, String description, String footer, MessageField... fields ) {
		EmbedBuilder msg = new EmbedBuilder();
		if( title != null )
			msg.setTitle( title );
			
		if( description != null )
			msg.setDescription( description );
			
		if( footer != null )
			msg.setFooter( footer, null );

		if( fields.length != 0 )
			for( MessageField field : fields )
				msg.addField( field.title, field.description, true );
			
		return msg.build();
		
	}
	
	public SimpleLog getLogger() {
		return log;
		
	}
	
}