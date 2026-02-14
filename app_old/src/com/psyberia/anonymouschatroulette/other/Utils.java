package com.psyberia.anonymouschatroulette.other;
import org.json.JSONException;
import org.json.JSONObject;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
 
public class Utils {
	
	
 
    private Context context;
    private SharedPreferences sharedPref;
 
    private static final String KEY_SHARED_PREF = "ANDROID_WEB_CHAT";
    private static final int KEY_MODE_PRIVATE = 0;
    private static final String KEY_SESSION_ID = "sessionId",
            FLAG_MESSAGE = "message";
 
    public Utils(Context context) {
        this.context = context;
        sharedPref = this.context.getSharedPreferences(KEY_SHARED_PREF,
                KEY_MODE_PRIVATE);
    }
 
    public void storeSessionId(String sessionId) {
        Editor editor = sharedPref.edit();
        editor.putString(KEY_SESSION_ID, sessionId);
        editor.commit();
    }
 
    public String getSessionId() {
        return sharedPref.getString(KEY_SESSION_ID, null);
    }
 
    //sendMessageToServer({action:"send_message",uid:ss_uid,chat:ss_chat,message:message});
    ////{action:"send_message",uid:ss_uid,chat:ss_chat,message:message}
    public String getSendMessageJSON(String ss_uid, String ss_chat, String message) {
        String json = null;
 
        try {
            JSONObject jObj = new JSONObject();
            jObj.put("action", "send_message");
            jObj.put("uid", ss_uid);
            jObj.put("chat", ss_chat);
            
            
            //jObj.put("flag", FLAG_MESSAGE);
            //jObj.put("sessionId", getSessionId());
            jObj.put("message", message);
 
            json = jObj.toString();
        } catch (JSONException e) {
            e.printStackTrace();
        }
 
        return json;
    }
    
    public static String CN(String m){
    	if(m == null){
    		return "null";
    	}else
    	return "\"" + m + "\"";
    }
}