package com.psyberia.anonymouschatroulette;

import java.net.URI;
import java.util.List;

import org.apache.http.message.BasicNameValuePair;

import com.codebutler.android_websockets.WebSocketClient;

public class ChatSocket extends WebSocketClient {

	public ChatSocket(URI uri, Listener listener, List<BasicNameValuePair> extraHeaders) {
		super(uri, listener, extraHeaders);
		// TODO Auto-generated constructor stub
		
		
	}

}
