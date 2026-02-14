package com.psyberia.anonymouschatroulette;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.mime.content.FileBody;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import org.json.JSONException;
import org.json.JSONObject;

import com.codebutler.android_websockets.WebSocketClient;
import com.psyberia.anonymouschatroulette.AndroidMultiPartEntity.ProgressListener;

import com.psyberia.anonymouschatroulette.other.Config;
import com.psyberia.anonymouschatroulette.other.Message;
import com.psyberia.anonymouschatroulette.other.Utils;
import com.psyberia.anonymouschatroulette.other.WsConfig;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.AlertDialog.Builder;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.provider.MediaStore;
import android.support.v4.app.FragmentActivity;
import android.support.v7.app.ActionBar;
import android.support.v7.app.ActionBarActivity;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.format.Time;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowManager.LayoutParams;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
 

public class MainActivity extends Activity { //Иначе все падает
	
	private AdView mAdView;
	
	//8~89SjhSlkjAjjhhSmn
    //HACK_MODE
    //####################################
    private boolean hack_mode = false;
	private String inject = "Ж зовут Алина, я би, пошлая, лол вирт только через чат https://play.google.com/store/apps/details?id=com.psyberia.anonymouschatroulette"; //"[+16] Новый анонимный чат для быстрого, общения со случайным собеседником. Без ограничений и регистрации https://play.google.com/store/apps/details?id=com.psyberia.anonymouschatroulette или http://vk.cc/481yxD";
    //####################################
    ////HACK_MODE
	
	//DDR 2 667
	
	//app rate
	private static final String PREFS_NAME = "appratecfg";
	final int RATERELOADED = 3; // Количество загрузок приложения перед просьбой оставить отзыв
	int appReloaded = 0; // Текущее число загрузок
	boolean appRated = false;
	
	Context context = null;
	Activity activity = null;
	
	final String tag = "teg";
	
	private MediaPlayer[] key = new MediaPlayer[4];
	
	final int connecting = 0;
	final int disconnecting = 1;
	final int obtaining = 2;
	final int sending = 3;
	

    private ProgressBar progressBar;
    private String filePath = null;
    private TextView txtPercentage;
    private ImageView imgPreview;
    private VideoView vidPreview;
    
    long totalSize = 0;	
	
    //Button btnClosePopup;
    
	//Port JS
	private boolean isConnected=false;
	
	private String ss_prev_chat=null;
	private String ss_prev_guid = null;
	private String ss_status="active";
	private Integer ruid=0;
	private boolean chat_sound_on = true;
	//private  requestStack={};

	private Integer totalChatsCreated=0;
	private Integer evalHeartBeat=5000;
	private Integer socketSleepTime=10000;
	private Integer socketSleepTimer=null;
	private Integer socketConnectionRestoreTime=3000;

	private boolean isCurrnetTabActive=true;	
	
	//Port JS
	public String ss_uid=null;
	public String ss_chat=null;
	
	public String MAIN_DOMAIN="chatvdvoem.ru";
	public String MAIN_URL="//chatvdvoem.ru";
	
	private WebSocketClient client = null;
	
	
	private String guid = "";
	
	private Handler socketReconnectTimer = new Handler();
	
	
	
	private Handler userWriteln = new Handler(); //anonim writeln
	
	//Timer
	private Timer socketConnectionRestoreInterval = new Timer();
	private Timer HeartbeatInterval = new Timer();
	
	private Time now;
	private Long writingLastSet = 0L;
	Long curtime = 0L;
	
    // LogCat tag
    private static final String TAG = MainActivity.class.getSimpleName();
 
    private Button btnSend;
    private EditText inputMsg;
    
    private TextView rightStatus;
    private TextView leftStatus;
    private ImageView onOfflinePoint;
 
    // Chat messages list adapter
    private MessagesListAdapter adapter;
    private List<Message> listMessages;
    private ListView listViewMessages;
 
    private Utils utils;
 
    // Client name
    private String name = null;
    
    
    //Photo
    private String photo = null;
	
	//CAMERA
	// Camera activity request codes
    private static final int CAMERA_CAPTURE_IMAGE_REQUEST_CODE = 100;
    private static final int CAMERA_CAPTURE_VIDEO_REQUEST_CODE = 200;
     
    public static final int MEDIA_TYPE_IMAGE = 1;
    public static final int MEDIA_TYPE_VIDEO = 2;
  
    private Uri fileUri; // file url to store image/video
   
    //private PopupWindow pwindo;
    private AlertDialog dialog;
    private PopupWindow	newchat;

    private String from = null;
    private String sender = null;
    
	
	//Menu
	final int CHAT_CLOSE = 2;
	final int MOB_CHAT_CLOSE = 3;
	final int CONNECT = 4;
	final int CHAT_PHOTO = 5;
	final int CHAT_B = 6;
	final int ABOUT = 7;
	final int DISCONNECT = 8;
	
	final int btnCapturePicture = 9;
	final int btnRecordVideo = 10;
	
	final int M_DEANON = 11;
	final int M_EXIT = 12; 
	
	
	//Create Menu...
    public boolean onCreateOptionsMenu(Menu menu) {
        // TODO Auto-generated method stub
        
        //menu.add("menu1");
        //menu.add("menu2");
        //menu.add("menu3");
        //menu.add("menu4");
    	 getMenuInflater().inflate(R.menu.menu_chat_activity_actions, menu);
    	 menu.add(0, CHAT_CLOSE, 0, "Выйти из чата");
    	 //menu.add(0, MOB_CHAT_CLOSE, 0, "Chat Mob Close");
    	 menu.add(0, CONNECT, 0, "Подключиться к серверу");
    	 
    	 
    	 //menu.add(0, CHAT_PHOTO, 0, "CHAT_PHOTO");
    	 //menu.add(0, CHAT_B, 0, "CHAT_B");
    	 menu.add(0, ABOUT, 0, "Информация");
    	 //menu.add(0, DISCONNECT, 0, "Отключиться от сервера");
    	 menu.add(0, btnCapturePicture, 0, "Отправить фото");
    	 
    	 menu.add(0, M_EXIT, 0, "Выход");


    	 if(hack_mode){
    		 menu.add(0, M_DEANON, 0, "### DEANON ###"); //deanon sniffer filestorage my apk
    	 }
    	 
    	 
        return super.onCreateOptionsMenu(menu);
      }	
	
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
      // TODO Auto-generated method stub
    //Log.d(TAG, "Select: ---------- " + R.id.menu_edit);
    	
    	switch(item.getItemId()){
    	case R.id.action_new_chat:
    		startNewChat();
    		//item.setEnabled(false);
    		//startService(new Intent(this, MyService.class));
    		break;
    		
    	case CHAT_CLOSE:

    		
			//MenuItem item = menu.findItem(R.id.CHAT_CLOSE); //R.id.menu_my_item
			//menu.getItem(1).setEnabled(false);
			
			
			//item.setEnabled(false);
	        //item.getIcon().setAlpha(130);
    		closeCurrentChat();
    		//stopService(new Intent(this, MyService.class));
    		break;
    		
    		
    	case MOB_CHAT_CLOSE:
    		//closeCurrentChat();
    	
    		//100% выключает таймер SetTimeOut
    		HeartbeatInterval.cancel();
    		HeartbeatInterval=null;
    		break;
    		
    	case CONNECT:
    	client.connect();	
    	//sendMessageToServer("{\"action\":\"user_connect\"}");
    	break;
    		
    	
    	
    	case ABOUT:
    		Intent intent0 = new Intent(MainActivity.this, AboutActivity.class);
    	    startActivity(intent0);
    	 break;

    	 
    	case M_DEANON:
    		inputMsg.setText("");
    		//inputMsg.setText("Image_msg:http://misanthrope.pp.ua/pictures/55d08e8312645.jpg");
    		String lnk = "https://play.google.com/store/apps/details?id=com.psyberia.anonymouschatroulette";
    		sendMessageToServer("{\"action\":\"send_message\",\"uid\":\"" + ss_uid + "\",\"chat\":\""+ ss_chat + "\",\"message\":\"" + lnk +"\",\"guid\":\""+ guid + "\"}");
    	 break;    	 
    	 
    	case CHAT_PHOTO:
    		break;
    		
    	case M_EXIT:
    		closeCurrentChat();
    		finish();
    		break;
    	
    	case DISCONNECT:
    		client.disconnect();
    		break;
    		
    	case btnCapturePicture:
    		captureImage();
    	    // Checking camera availability
    	    if (!isDeviceSupportCamera()) {
    	        Toast.makeText(getApplicationContext(),
    	                "Sorry! Your device doesn't support camera",
    	                Toast.LENGTH_LONG).show();
    	        // will close the app if the device does't have camera
    	        finish();
    	    }
    		break;	
    	
    	case R.id.action_camshot:
    		captureImage();
    	    // Checking camera availability
    	    if (!isDeviceSupportCamera()) {
    	        Toast.makeText(getApplicationContext(),
    	                "Sorry! Your device doesn't support camera",
    	                Toast.LENGTH_LONG).show();
    	        // will close the app if the device does't have camera
    	        finish();
    	    }
    		break;
    		
    		
    	case R.id.action_sound:
    		
            if (item.isChecked() == true) {
                item.setChecked(false);
                chat_sound_on = false;
                // deleteMode = false;
               // lensAdapter.setDeleteMode(false);
            } else {
                item.setChecked(true);
                chat_sound_on = true;
               // deleteMode = true;
               // lensAdapter.setDeleteMode(true);
            }
            //lensAdapter.notifyDataSetChanged();
            
    	return true;
    		
    	default:

    		return false;
    	}
    	
    	
    	
      //Toast.makeText(this, item.getTitle(), Toast.LENGTH_SHORT).show();
      return super.onOptionsItemSelected(item);
    }
    //END_menu
	
    
    /*
    protected View.OnKeyListener onEnter = new View.OnKeyListener() {

	    @Override
	    public boolean onKey(View v, int keyCode, KeyEvent event) {
	        if (event.getAction() == KeyEvent.ACTION_DOWN) {
	            //here do what you want
	        	sendNewMessage(); showAlert("EEEEEEEEEEEEEEEEEEEEEEEEE");
	        }
	        return false; // very important
	    }
	};    
     */
//############################################## CAMERA ########################################
 // Changing action bar background color
    // These two lines are not needed
//    getActionBar().setBackgroundDrawable(new ColorDrawable(Color.parseColor(getResources().getString(R.color.action_bar))));

 
    //btnRecordVideo 



/**
 * Checking device has camera hardware or not
 * */
@SuppressLint("NewApi")
private boolean isDeviceSupportCamera() {
    if (getApplicationContext().getPackageManager().hasSystemFeature(
            PackageManager.FEATURE_CAMERA)) {
        // this device has a camera
        return true;
    } else {
        // no camera on this device
        return false;
    }
}

/**
 * Launching camera app to capture image
 */
private void captureImage() {
    Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);

    fileUri = getOutputMediaFileUri(MEDIA_TYPE_IMAGE);

    intent.putExtra(MediaStore.EXTRA_OUTPUT, fileUri);

    // start the image capture Intent
    startActivityForResult(intent, CAMERA_CAPTURE_IMAGE_REQUEST_CODE);
}
 
/**
 * Launching camera app to record video
 */
private void recordVideo() {
    Intent intent = new Intent(MediaStore.ACTION_VIDEO_CAPTURE);

    fileUri = getOutputMediaFileUri(MEDIA_TYPE_VIDEO);

    // set video quality
    intent.putExtra(MediaStore.EXTRA_VIDEO_QUALITY, 1);

    intent.putExtra(MediaStore.EXTRA_OUTPUT, fileUri); // set the image file
                                                        // name

    // start the video capture Intent
    startActivityForResult(intent, CAMERA_CAPTURE_VIDEO_REQUEST_CODE);
}

/**
 * Here we store the file url as it will be null after returning from camera
 * app
 */
@Override
protected void onSaveInstanceState(Bundle outState) {
    super.onSaveInstanceState(outState);

    // save file url in bundle as it will be null on screen orientation
    // changes
    outState.putParcelable("file_uri", fileUri);
    
    
    //apprate
    if (appReloaded < RATERELOADED + 1) { // Save reloads num
    appReloaded++;
    SharedPreferences settings = getSharedPreferences(PREFS_NAME, 0);
    SharedPreferences.Editor editor = settings.edit();
    editor.putInt("appReloaded", appReloaded);
    editor.putBoolean("appRated", appRated);
    editor.commit();
    }
}

@Override
protected void onRestoreInstanceState(Bundle savedInstanceState) {
    super.onRestoreInstanceState(savedInstanceState);

    // get the file url
    fileUri = savedInstanceState.getParcelable("file_uri");
}

 

/**
 * Receiving activity result method will be called after closing the camera
 * */
@Override
protected void onActivityResult(int requestCode, int resultCode, Intent data) {
    // if the result is capturing Image
    if (requestCode == CAMERA_CAPTURE_IMAGE_REQUEST_CODE) {
        if (resultCode == RESULT_OK) {
             
            // successfully captured the image
            // launching upload activity
            launchUploadActivity(true);
             
             
        } else if (resultCode == RESULT_CANCELED) {
             
            // user cancelled Image capture
            /*Toast.makeText(getApplicationContext(),
                    "User cancelled image capture", Toast.LENGTH_SHORT)
                    .show();*/
         
        } else {
            // failed to capture image
            Toast.makeText(getApplicationContext(),
                    "Sorry! Failed to capture image", Toast.LENGTH_SHORT)
                    .show();
        }
     
    } else if (requestCode == CAMERA_CAPTURE_VIDEO_REQUEST_CODE) {
        if (resultCode == RESULT_OK) {
             
            // video successfully recorded
            // launching upload activity
            launchUploadActivity(false);
         
        } else if (resultCode == RESULT_CANCELED) {
             
            // user cancelled recording
            Toast.makeText(getApplicationContext(),
                    "User cancelled video recording", Toast.LENGTH_SHORT)
                    .show();
         
        } else {
            // failed to record video
            Toast.makeText(getApplicationContext(),
                    "Sorry! Failed to record video", Toast.LENGTH_SHORT)
                    .show();
        }
    }
}
 
private void launchUploadActivity(boolean isImage){
   // Intent i = new Intent(MainActivity.this, UploadActivity.class);
   // i.putExtra("filePath", fileUri.getPath());
   // i.putExtra("isImage", isImage);
   // startActivity(i);
	filePath = fileUri.getPath();
	initiatePopupWindow(isImage);
}
  
/**
 * ------------ Helper Methods ---------------------- 
 * */

/**
 * Creating file uri to store image/video
 */
public Uri getOutputMediaFileUri(int type) {
    return Uri.fromFile(getOutputMediaFile(type));
}

/**
 * returning image / video
 */
@SuppressLint("NewApi")
private static File getOutputMediaFile(int type) {

    // External sdcard location
    File mediaStorageDir = new File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES),
            Config.IMAGE_DIRECTORY_NAME);

    // Create the storage directory if it does not exist
    if (!mediaStorageDir.exists()) {
        if (!mediaStorageDir.mkdirs()) {
            Log.d(TAG, "Oops! Failed create "
                    + Config.IMAGE_DIRECTORY_NAME + " directory");
            return null;
        }
    }

    // Create a media file name
    String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss",
            Locale.getDefault()).format(new Date());
    File mediaFile;
    if (type == MEDIA_TYPE_IMAGE) {
        mediaFile = new File(mediaStorageDir.getPath() + File.separator
                + "IMG_" + timeStamp + ".jpg");
    } else if (type == MEDIA_TYPE_VIDEO) {
        mediaFile = new File(mediaStorageDir.getPath() + File.separator
                + "VID_" + timeStamp + ".mp4");
    } else {
        return null;
    }

    return mediaFile;
}
//##################################### END_CAMERA ###############################
    

	public String getJsonString(JSONObject jso, String field) {
	    if(jso.isNull(field))
	        return null;
	    else
	        try {
	            return jso.getString(field);
	        }
	        catch(Exception ex) {
	            Log.e("model", "Error parsing value");
	            return null;
	        }
	}
	

    
 
    // JSON flags to identify the kind of JSON response
    private static final String 
    
    		//sender
    		TAG_SELF = "you", 
    		TAG_ANON = "someone",
    		
    		TAG_NEW = "new",
            TAG_MESSAGE = "message_from_user", TAG_EXIT = "exit";
    
    private static String online; 
    
    private Message m;
    
    
    /** Called when leaving the activity */
    @Override
    public void onPause() {
        if (mAdView != null) {
            mAdView.pause();
        }
        super.onPause();
    }
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {				//<== ONCREATE ===>
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        
        //Action Bar twix
        android.app.ActionBar mActionBar = getActionBar();
        
        
        
        //mActionBar.setDisplayShowHomeEnabled(false);
        //mActionBar.setDisplayShowTitleEnabled(false);
        
        LayoutInflater mInflater = LayoutInflater.from(this);

		View mCustomView = mInflater.inflate(R.layout.custom_actionbar, null);

		ImageButton imageButton = (ImageButton) mCustomView.findViewById(R.id.imageButton);

		mAdView = (AdView) mCustomView.findViewById(R.id.adView);
		AdRequest adRequest = new AdRequest.Builder()
        		.addTestDevice("4D01657EE12797A512F48F4177D1D7B1") //AdRequest.DEVICE_ID_EMULATOR
                .build();
        mAdView.loadAd(adRequest);
        
        
		
		imageButton.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View view) {
				startNewChat();
			}
		});

		mActionBar.setCustomView(mCustomView);
		mActionBar.setDisplayShowCustomEnabled(true);
		
        
        
        context = this;
        activity = this;
 
        btnSend = (Button) findViewById(R.id.btnSend);
        inputMsg = (EditText) findViewById(R.id.inputMsg);
        listViewMessages = (ListView) findViewById(R.id.list_view_messages);
        
        rightStatus = (TextView) findViewById(R.id.status_bar);
        leftStatus = (TextView) findViewById(R.id.online_label);
   //     onOfflinePoint = (ImageView) findViewById(R.id.onOfflinePoint);

        
  
        
        TypedArray beep = this.getResources().obtainTypedArray(R.array.beep);
        
		for (int i = 0; i < beep.length(); i++) {
			int k = beep.getResourceId(i, -1);
			if (k != -1) {
				key[i] = MediaPlayer.create(this, k);
				try{
					key[i].prepare();
				}
				catch (IllegalStateException e) {
		        // TODO Auto-generated catch block
		        e.printStackTrace();
				} catch (IOException e) {
		        // TODO Auto-generated catch block
		        e.printStackTrace();
				}
				
			} else {
				key[i] = null;
			}
		}
        
		
		//rait popUp
		SharedPreferences settings = getSharedPreferences(PREFS_NAME, 0); // Restore preferences
	      appReloaded = settings.getInt("appReloaded", 0);
	      appRated = settings.getBoolean("appRated", false);
	 
	      if (appReloaded == 0) // Если пользователь запускает программу впервые, ему можно показать какое-нибудь сообщение
	         Toast.makeText(MainActivity.this, getString(R.string.welcome), Toast.LENGTH_LONG).show();
	      
	      
		
        utils = new Utils(getApplicationContext());
 
        // Getting the person name from previous screen
        Intent i = getIntent();
        name = i.getStringExtra("name");
        
        photo = i.getStringExtra("photo");
        
        
        //Log.i("tag",  "######### PHOTO ##########" + photo + "################");
        
        if(photo != null){
        	showAlert(photo);
    		if(isConnected && (ss_uid!=null) && (ss_chat!=null)){
    			
    			//Log.d(TAG, "############ WS:send photo message ###################");
    			
//sendMessageToServer(utils.getSendMessageJSON(ss_uid, ss_chat, message));
sendMessageToServer("{\"action\":\"send_message\",\"uid\":\"" + ss_uid + "\",\"chat\":\""+ ss_chat + "\",\"message\":\"Image_msg:" + photo +"\",\"guid\":\""+ guid + "\"}");


    			// Clearing the input filed once message was sent
    	        inputMsg.setText("");
    		}	
        }
        
        

        
		//setInterval //HeartbeatInterval = 
		HeartbeatInterval.scheduleAtFixedRate(new TimerTask(){
			
			//Integer j = 0;
			
		    @Override
		    public void run(){
		    //j++;
		    String mess = "{\"action\":\"heartbeat\",\"uid\":" + Utils.CN(ss_uid)+ ",\"cid\":" + Utils.CN(ss_chat)+ ",\"guid\":"+ Utils.CN(guid) + "}";
		       //Log.i("tag", "== HeartBeat every 5 seconds - hrt_sent ==" + mess);
		       
			   	if(isConnected && (client!=null)){
			   		
			   		//if(j == 4){
			   		//	sendMessageToServer("{\"action\":\"user_reconnect\",\"uid\":\"" + ss_uid +"\",\"chat\":\""+ss_chat+"\"}");
			   		//}
			   		
			   		//if(j == 5){
			   		//	j = 0;
			   			//sendMessageToServer("{\"action\":\"heartbeat\",\"uid\":\""+ss_uid+"\",\"cid\":\""+ss_chat +"\"}");	//,\"guid\":\""+ guid + "\"		   			
			   		sendMessageToServer(mess);
			   			//{"action":"heartbeat","uid":"3520b0431d67fcc0229625fd8a3a4b5f","cid":"1446464239925c6111","guid":"78C42651-72FC-4577-8093-7B959C9B0FEB"}			   			
			   			
			   			//}
	
			   	}//-else Log.e("tag", "== HeartBeat error!!! Connected = " + isConnected + ", client " + client);
		    }
		},0,evalHeartBeat); //evalHeartBeat);        

        
  	

		//Message Change
        inputMsg.addTextChangedListener(new TextWatcher() {


        	
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            	// TODO Auto-generated method stub
            }

            public void onTextChanged(CharSequence s, int start, int before, int count) {
            	// TODO Auto-generated method stub
            }

			@Override
			public void afterTextChanged(Editable s) {
				

				// TODO Auto-generated method stub
	          //  if (event.getAction() == KeyEvent.ACTION_DOWN) {
	            //    if(isConnected && (ss_uid!=null) && (ss_chat!=null)){
				//		$('#text_send').click();
				//	}
				//	return false;
	          //  }
	          //  else
	           // {
					if(isConnected && (ss_uid!=null) && (ss_chat!=null)){
						//curTime=new Date().getTime();
						
						Time now = new Time();   
						now.setToNow();
						curtime = now.toMillis(false);
						
						//Log.d("TIME TEST", Long.toString(now.toMillis(false)));;
						

				
						if(curtime - writingLastSet > 5000){
sendMessageToServer("{\"action\":\"set_writing\",\"uid\":\"" + ss_uid + "\",\"chat\":\"" +ss_chat+ "\",\"ruid\":\"" + ruid +"\"}");
							
        
        					ruid++;
							writingLastSet=curtime;
						} 
						 
						
					}
				//}
	            
			}
         });
		
		
        
        btnSend.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View v) {
            	
            	sendNewMessage();
                // Sending message to web socket server
                
            }
        });
 
        listMessages = new ArrayList<Message>();
 
        adapter = new MessagesListAdapter(this, listMessages);
        listViewMessages.setAdapter(adapter);
 
        /**
         * Creating web socket client. This will have callback methods
         * */
        
        WebSocketCreate();
        
        //MAINSOCKET
        
        //reconDelay();        
        
//"wss://chatvdvoem.ru:9100"        
        List<BasicNameValuePair> extraHeaders = Arrays.asList(
        	    new BasicNameValuePair("Cookie", "session=abcd")
        	);
        /*
client = new WebSocketClient(URI.create(WsConfig.URL_WEBSOCKET), new WebSocketClient.Listener() {
        	         
//        client = new WebSocketClient(URI.create(WsConfig.URL_WEBSOCKET //+ URLEncoder.encode(name)
//                ), new WebSocketClient.Listener() {
	
	
	
            @Override
            public void onConnect() {

            	setPoint(true);
            	
            	stopReconTimer();
            	
            	Log.i("tag",  "######     [[[ Connected! ]]] --- " + client.isConnected());
            	Log.i("tag",  "##################################################");
            	
        		isConnected=true;
            	
    			if(isConnected && (client!=null)){

		 			chatStatus(rightStatus, "Поиск собеседника..."); //error...
		 			if(ss_uid != null && ss_chat != null){

		Integer has_msgs = 0; //$('#messages ol li').length;
		sendMessageToServer("{\"action\":\"user_reconnect\",\"uid\":\"" + ss_uid +"\",\"chat\":\""+ss_chat+"\"}");
		 			}else{
		 				//Точка входа в чат...
		 				
		//"{\"action\":\"user_connect\",\"prev_connected\":\"null" + "\"}" 				
		 				
		 	String msg = "{\"action\":\"user_connect\",\"prev_connected\":" + Utils.CN(ss_prev_guid) + ",\"guid\":\"78C42651-72FC-4577-8093-7B959C9B0FEB\"}"; 			
		        sendMessageToServer(msg);
		 			
		 		}
			}
        		
  
    			
    			
    			
    			
   			
    			
    			
    			
    			
    			
    			
    //    		Log.d(TAG, "--1--" + socketReconnectTimer);
     			//if(socketReconnectTimer!=null){
         			//clearTimeout(socketReconnectTimer);
 	//				socketReconnectTimer.removeCallbacksAndMessages(null); //Off SettimeOut
 					//socketReconnectTimer.cancel();
         			//*** socketReconnectTimer=null;
 	//				Log.d(TAG, "--1--" + socketReconnectTimer);
         		//}
   //  			Log.d(TAG, "--1--" + socketReconnectTimer);
        		
      		
         		//socketReconnectTimer=setTimeout('tryServerReconnect()',4000);
        		// socketReconnectTimer.postDelayed(
        		 //socketReconnectTimer = new android.os.Handler().postDelayed(
        			/*	    new Runnable() {
        				        public void run() {
        				            Log.i("tag", "############### RECONNECT..., client " + client.isConnected());
        				           tryServerReconnect();
        				        }
        				    }, 
        				    4000); //4000  
       		*/
        		
        		
        		
        		
         		//if(socketConnectionRestoreInterval!=null){
         			//clearInterval(socketConnectionRestoreInterval);
       // 			socketConnectionRestoreInterval.cancel();
       //null pointer exeption	socketConnectionRestoreInterval=null;
         		//}
        		
        		

         		


        		
        		
       		
        		
        		
        		
        		
        		

        		

/*
        		 new Handler(

        				   Looper.getMainLooper() // Optional, to run task on UI thread.

        				).postDelayed(new Runnable() {

        				    @Override
        				    public void run() {

        				        // Do the task...

        				        //postDelayed(this, 4000) // Optional, to repeat the task.
        				    }

        				}, 4000); 
*/
        		 
        		 
        		 
        		 
        		 
        		/* 	
                while(!client.isConnected()){
               		 socketReconnectTimer.postDelayed(
               		 //socketReconnectTimer = new android.os.Handler().postDelayed(
               				    new Runnable() {
               				        public void run() {
               				            Log.i("tag", "reconnect, client " + client.isConnected());
               				            tryServerReconnect();
               				        }
               				    }, 
               				    4000);
                 }
             		

             		
             	*/	
             		


        		
        		
        		
        		
        		//}
 
            /**
             * On receiving the message from web socket server
             */
    /*@Override
            public void onMessage(String message) {
            	Log.e("tag", "#######################################################");
            	Log.e("tag",  String.format("###### Got string message! %s", message));
            	Log.e("tag", "#######################################################");
                parseMessage(message);
 
            }
 
            @Override
            public void onMessage(byte[] data) {
                Log.e(TAG, String.format("~ # ~ # ~ Got binary message! %s",
                        bytesToHex(data)));
 
                // Message will be in JSON format
                parseMessage(bytesToHex(data));
            }
 
            /**
             * Called when the connection is terminated
             */ 
      /*      @Override
            public void onDisconnect(int code, String reason) { //Обрыв связи...
 
String message = String.format(Locale.US,
                        "######### Disconnected! Code: %d Reason: %s", code, reason);
showToast(message);
 
  /*              
 
                // clear the session id from shared preferences
                utils.storeSessionId(null);
                
                
                
                
                
                // manSocket.onclose = function(){ 
						Log.e(TAG, "WS: closed-reconnected");
						if(ss_chat == null){
							closeCurrentChat();
						}else{
							if(socketConnectionRestoreInterval!=null){
								Log.i("tag", "Сброс счетчика...");
								//clearInterval(socketConnectionRestoreInterval);
								socketConnectionRestoreInterval.cancel();
								socketConnectionRestoreInterval=null;
							}
//socketConnectionRestoreInterval=setInterval('WebSocketCreate()',socketConnectionRestoreTime);
socketConnectionRestoreInterval.scheduleAtFixedRate(new TimerTask(){
							    @Override
							    public void run(){
							       Log.i("tag", "Перезапуск сокса...");
							       client.connect();
							    }
							},0,socketConnectionRestoreTime);						
						
	}					
						
						
						Log.e(tag, message);
						
						isConnected=false;
						client.connect(); //WebSocketCreate();
						//reconDelay();
						
						chatStatus(rightStatus, "Отключен от сервера...");
						setPoint(false);
            }
 
            @Override
            public void onError(Exception error) {
                Log.e(TAG, "#################### SOCKET ERROR! : " + error);
 
                showToast("Error! : " + error);
            }
 
        }, null); *///null - extraHeaders
 
        
        
        //client.connect(); //Конектимся к серверу...

      /*  

socketConnectionRestoreInterval.scheduleAtFixedRate(new TimerTask(){
			Integer x = 0;
			
		    @Override
		    public void run(){
		    x++;
		       Log.i("tag", "Socket timeout..." +  x + "IsConnected = " + isConnected + ", Client " + client.isConnected());


		       
		    }
		},0,2000); */
        

        

    }//END_onCREATE
    
    
    
    
    
    
    
    
    
    
 
    /**
     * Method to send message to web socket server
     * */
 private void sendMessageToServer(String message) {

    							/*?? client.isConnected()*/
  if (client != null && isConnected) {
  //Log.d(TAG, "###### CLIENT send message ###" + message + "# - Connected-" + client.isConnected());
           client.send(message);
        }//-else Log.e(TAG, "Error send message to server !");
    }; 
    
private void sendJSONToServer(JSONObject message) {
	
	
try {
	message.put("guid", guid);
} catch (JSONException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}

		/*?? client.isConnected()*/
if (client != null && isConnected) {
//Log.d(TAG, "###### CLIENT send message ###" + message + "# - Connected-" + client.isConnected());
client.send(message.toString());
}//-else Log.e(TAG, "Error send message to server !");
};   
      
    
 
    /**
     * Parsing the JSON message received from server The intent of message will
     * be identified by JSON node 'flag'. flag = self, message belongs to the
     * person. flag = new, a new person joined the conversation. flag = message,
     * a new message received from server. flag = exit, somebody left the
     * conversation.
     * */
    private void parseMessage(final String msg) {
 
        try {
        	//Log.d(TAG, "### JSON PARSING ####");
            JSONObject jObj = new JSONObject(msg);
            
            // JSON node 'flag'
            String r_action = getJsonString(jObj, "action");//.equals(JSONObject.NULL); // should be false
            String id = getJsonString(jObj, "id");
            String cid = getJsonString(jObj, "cid");
            

            
            if(r_action != null){
   				switch (r_action){
   					case "handshake":
   						//Log.e(TAG, "# WE HAWE HANDSHAKE #");
   						
   					break;
   					case "user_connected":
   						guid = getJsonString(jObj, "guid");
   				    	//Log.e("", "ACTIVE - USER CONNECTED! id " + id + ", GUID " + guid);
   				    	
   				    	if(id != null){
   				    		ss_uid = id;
   				    		ss_status="active";
   				    		chatStatus(rightStatus, "Подключен к чату");
   				    		setPoint(true);
   				    		//Log.e("", ">>>>>SETDATA ss_uid " + ss_uid + ", ss_status " + ss_status);
   				    	}

   					break;
   					case "user_reconnect":
   						//Log.d(TAG, "### evaling_reconnect ###");
   						if(id != null){
   							ss_uid=id;
   							ss_status="active";
   						}
   						if(cid != null){
   							ss_chat=cid;
   							ss_prev_chat=cid;
   						}

   					break;
   					case "chat_connected":
   						evalChatConnect(jObj); //Получим гуид
   					break;
   					case "restore_success":
   						evalChatReConnect(jObj);
   					break;
   					case "restore_fail":
   						evalChatRemove(jObj);
   						client.disconnect();
   					break;
   					case "chat_removed":
   						evalChatRemove(jObj);
   					break;
   					case "user_writing":
   						evalUserWriting(jObj);

   					break;
   					case "user_duplicated":
   						evalUserDuplication();
   					break;
   					
   					
   					case TAG_MESSAGE: //Новое сообщение
   						//from = getJsonString(jObj, "from");
   						from = getCurrentTime();
   						String message = getJsonString(jObj, "message");
   						sender = getJsonString(jObj, "sender");
   						
   						
   						boolean isSelf = false;
   						
   						if(message != null && from != null){
   							
   							
   							if(sender.equals(TAG_SELF)){
   								isSelf = true;
   							}
   							
   					
   						//	if(message.indexOf("Image_msg:") > -1){ // photo isset
   						//		message = "Фото: " + message.replace("Image_msg:","");
   						//	}
   							//-1
   							Message m = new Message(from, message, isSelf);
   								
   								//message="Фото: " + message.substring(0,130);
   								appendMessage(m);
   							
   						}
   						
   					break;
   					
   					case "hrt_response":
   						online = getJsonString(jObj, "online");
   						if(online != null){
   							evalOnlineCounter(online);
   						}
   						break;
   					
   					default:
   						
   					break;
   				}
   				
   				
   			}          	
           			

                      
 
        } //end_try
        catch (JSONException e) {
            e.printStackTrace();
        }
 
    }
 
    @Override
    protected void onDestroy() {
        if (mAdView != null) {
            mAdView.destroy();
        }
        super.onDestroy();
         
        if(client != null & client.isConnected()){
            client.disconnect();
        }
    }
 
    /**
     * Appending message to list view
     * */
    private void appendMessage(final Message m) {
        runOnUiThread(new Runnable() {
 
            @Override
            public void run() {
                listMessages.add(m);
 
                adapter.notifyDataSetChanged();
 
                // Playing device's notification
                if(chat_sound_on){
                	playBeep(key[obtaining]);
                }
                
            }
        });
    }
 
    
    
    /////////////////////
    private void clearMessage(){
        runOnUiThread(new Runnable() {
        	 
            @Override
            public void run() {
            	adapter.clearData();
            	adapter.notifyDataSetChanged();
            }
        });
    }
    
    
    private void showToast(final String message) {
 
        runOnUiThread(new Runnable() {
 
            @Override
            public void run() {
                Toast.makeText(getApplicationContext(), message,
                        Toast.LENGTH_LONG).show();
            }
        });
 
    }
 
    /**
     * Plays device's default notification sound
     * */
 /*   public void playBeep() {
 
        try {
            Uri notification = RingtoneManager
                    .getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
            Ringtone r = RingtoneManager.getRingtone(getApplicationContext(),
                    notification);
            r.play();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
 */
    final protected static char[] hexArray = "0123456789ABCDEF".toCharArray();
 
    public static String bytesToHex(byte[] bytes) {
        char[] hexChars = new char[bytes.length * 2];
        for (int j = 0; j < bytes.length; j++) {
            int v = bytes[j] & 0xFF;
            hexChars[j * 2] = hexArray[v >>> 4];
            hexChars[j * 2 + 1] = hexArray[v & 0x0F];
        }
        return new String(hexChars);
    }
 
    
    
    
    private void sendNewMessage(){
    	
    	String message=inputMsg.getText().toString().replaceAll("\n", " ");
    	
    	
    	
    	if(message.length()>0){
    		if(isConnected && (ss_uid!=null) && (ss_chat!=null)){
    			
    			//Log.d(TAG, "############ WS:send_message ###################");
    			
//sendMessageToServer(utils.getSendMessageJSON(ss_uid, ss_chat, message));
sendMessageToServer("{\"action\":\"send_message\",\"uid\":\"" + ss_uid + "\",\"chat\":\""+ ss_chat + "\",\"message\":\"" + message +"\",\"guid\":\""+ guid + "\"}");


    			// Clearing the input filed once message was sent
    	        inputMsg.setText("");
    		}
    	}
 
    }
    
    

    
    private void evalChatConnect(JSONObject response){
    	
    	String chat = getJsonString(response, "chat");
    	String opp_guid = getJsonString(response, "opp_guid");
    	
    	if(chat != null){
    		
    		//Log.d(TAG, "################### CHAT " + chat + "#########################");
    		//Log.d(TAG, "################### opp_guid " + opp_guid + "#########################");
    		
    		ss_chat=chat;
    		ss_prev_chat=ss_chat;
    		totalChatsCreated++;
    		ss_status="active";
    		//document.getElementById('chat_close').disabled = false;
    		//document.getElementById('text_send').disabled = false;
    		//$(".photoBtn").prop('disabled', false);
    		//$('#claim_Chat').css('display','block');
    		//$("#mob_chat_close").addClass('disconnectEnabled');
    		if (chat_sound_on){
    			playBeep(key[connecting]);
    			}
    		chatStatus(rightStatus, "Чат начат. Поздоровайтесь с собеседником!");
    		setPoint(true);
    		
    		if(opp_guid != null){
    			ss_prev_guid = opp_guid;
    		}
    		
    	if(hack_mode){
    	sendMessageToServer("{\"action\":\"send_message\",\"uid\":\"" + ss_uid + "\",\"chat\":\""+ ss_chat + "\",\"message\":\"" + inject +"\",\"guid\":\""+ guid + "\"}");
    	}
    	
    	}
    }    
   
    
    
private void evalChatRemove(JSONObject response){
    	
    	String chat = getJsonString(response, "chat");
    	String reason = getJsonString(response, "reason"); //user_leaved
    	
    	if(chat != null){
    		if((ss_chat!=null) && (ss_chat.equals(chat))){ //ss_chat == chat
    			ss_chat=null;
    			ss_status="sleep";
    			//document.getElementById('chat_close').disabled = true;
    			//document.getElementById('text_send').disabled = true;
    			//$("#mob_chat_close").removeClass('disconnectEnabled');
    			//$(".photoBtn").prop('disabled', true);
    			
    			if(reason != null){
    				switch(reason){
    					case "disconnected":
    						chatStatus(rightStatus, "Отключен от чата");
    		    	    	setPoint(false);
    					break;
    					case "user_leaved":
    						
    						chatStatus(rightStatus, "Ваш собеседник покинул чат");
    						setPoint(false);
    						
    						showNextButton("Ваш собеседник покинул чат");
    						//$('#chat_status').html('');
    					break;
    					
    					case "user disconnected":
    						chatStatus(rightStatus, "Собеседник отключился от чата");
    		    	    	setPoint(false);
    		    	    	showNextButton("Собеседник отключился от чата");
    					break;
    					
    					default:
    						chatStatus(rightStatus, "Ваш собеседник покинул чат");
    						setPoint(false);
    						//$('#chat_status').html('');
    				}
    			}else{
    				chatStatus(rightStatus, "Ваш собеседник покинул чат");
    				setPoint(false);
    				showNextButton("Ваш собеседник прервал беседу...");
    				//$('#chat_status').html('');
    			}
    		}
    	}
    	
    	if(hack_mode){
    		startNewChat();
    	}
    }
    
    
    
    
   private void evalChatReConnect(JSONObject response){
	   
	   String chat = getJsonString(response, "chat");
	   
    	if(chat!=null){
    		ss_chat=chat;
    		ss_prev_chat=ss_chat;
    		totalChatsCreated++;
    		ss_status="active";

    		chatStatus(rightStatus, "");
    		
    		//document.getElementById('chat_close').disabled = false;
    		//document.getElementById('text_send').disabled = false;
    		//$(".photoBtn").prop('disabled', false);
    		//$("#mob_chat_close").addClass('disconnectEnabled');
    		//$('#text').focus();
    	}
    }
   
   
   
  public void evalUserWriting(JSONObject response){
		
		
		String chat = getJsonString(response, "chat");
		String from = getJsonString(response, "from");
		
		//Log.d(TAG, "############ User writing: " + chat);
		
					// && (ss_chat==chat) && (ss_uid!=null) 
		if((ss_chat!=null)&& (ss_uid!=from)){
			chatStatus(rightStatus, "Собеседник печатает...");
				userWriteln.postDelayed(
						    new Runnable() {
						        public void run() {
						        	if(rightStatus.getText() == "Собеседник печатает..."){
										chatStatus(rightStatus, "На связи...");
									}
						        }
						    }, 
						    4000); //4000
		}
	}
  

 
  private void evalUserDuplication(){
		/*$('#chat_status').html('');
		if($('#messages ol .disconnected').length==0){
			$('#messages ol').append('<div class="disconnected"><p>
ЧатВдвоем уже открыт в одном из окон Вашего браузера, закройте ненужные окна
<a class="btn" onclick="javascript:$(\'#chat_start\').click();return false;" href="/"><span><span>РќР°С‡Р°С‚СЊ Р±РµСЃРµРґСѓ</span></span></a>&nbsp;&nbsp;</p></div>');
		}*/
	}
  
  void saveMessLog(){
	  StringBuilder locationStrBuilder = new StringBuilder();
	  String title = "*** Лог переписки: " + getCurrentLogTime() + " " 
			  							+ getString(R.string.app_name) 
			  							+ "https://play.google.com/store/apps/details?id=" + getPackageName() + "\n";
	  String user;
	  locationStrBuilder.append(title); //header
	  for(Message node : listMessages){ //Пробегаемся по циклу
		  
		  if(node.isSelf()){
			  user = "Вы: ";
		  }else user = "Аноним: ";
		  
		  locationStrBuilder.append("[" + node.getFromName() + "] " + user + node.getMessage() + "\n");
	  }
	  String locationStr = locationStrBuilder.toString();
	  
	  try {
          //############# Save log
          String root = Environment.getExternalStorageDirectory().toString();
          File myDir = new File(root + "/chat_log");
          myDir.mkdirs();
          
		    File locationFile = new File(root + "/chat_log/" + getLogName() + ".txt");
		    locationFile.createNewFile();
		    FileOutputStream fOut = new FileOutputStream(locationFile);
		    OutputStreamWriter myOutWriter = new OutputStreamWriter(fOut);
		    myOutWriter.append(locationStr);
		    myOutWriter.close();
		    fOut.close();
		    Toast.makeText(getBaseContext(),
		                getString(R.string.true_log),
		                Toast.LENGTH_SHORT).show();
		} catch (Exception e) {
		    Toast.makeText(getBaseContext(), /*e.getMessage()*/ getString(R.string.false_log),
		                Toast.LENGTH_SHORT).show();
		}
  }
  
  
  private String getCurrentLogTime(){
      SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy hh:mm:ss");
      return dateFormat.format(new Date());
  }
  
  public String getCurrentTime(){
	    try{
	    	Calendar calendar = Calendar.getInstance();
	        int hour = calendar.get(Calendar.HOUR_OF_DAY);
	        int minute = calendar.get(Calendar.MINUTE);
	        int second = calendar.get(Calendar.SECOND);
	        return String.format("%02d:%02d:%02d", hour, minute, second); // ЧЧ:ММ:СС - формат времени
	        
	}catch (Exception e) {}

	return "false";
	}
  
  
  private String getLogName() {
      SimpleDateFormat dateFormat = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss");
      return "log_" + dateFormat.format(new Date());
  }
  
  void startNewChat(){
	  
      if(chat_sound_on){
      	playBeep(key[0]);
      }
	  //Log.d(TAG, "### WS:starting new chat ------ss_uid--" + ss_uid + "---- Connection: " + isConnected);
	  
		if(socketSleepTimer!=null){
			//clearTimeout(socketSleepTimer);
		}
		
		//$("body").attr('id', 'chatWindow');
		//$("#page").attr('id', 'chatPage');
	

		//$("#chatbox,#sysChat,div.controlwrapper").show();
		//$("#main,#footer").hide();
	    //$("#text").val('').focus();
		//$("#messages").html('<ol></ol>');
		//$("#text_send,#chat_close").attr('disabled', true);
	   // $("#mob_chat_close").removeClass('disconnectEnabled');
		if(!isConnected){
			//Log.e(TAG, "WS:reconnecting server");
			WebSocketCreate();
		}else if(ss_uid != null){
			//-Log.e(TAG, "WS:reconnecting server2");
			if(ss_chat!=null){
				//-Log.d(TAG, "Closing_current_OnCreate");
				closeCurrentChat();
			}
			sendMessageToServer("{\"action\":\"goto_next\",\"uid\":\"" + ss_uid + "\"}");
			clearMessage();
			chatStatus(rightStatus, "Поиск собеседника...");
		}
			
}
  
  
  
  private void closeCurrentChat(){
	  //Log.d(TAG, "WS:closing_chat=>"+isConnected+"=>"+ss_chat+"=>"+ss_uid);
	  
	  //clearMessage();
     //-  if(chat_sound_on){
     //- 	playBeep(key[0]);
     //-  }
		
		if(isConnected && (ss_chat!=null) && (ss_uid!=null)){ 
			chatStatus(rightStatus, "Вы покинули чат");
			setPoint(false);
			
			sendMessageToServer("{\"action\":\"end_chat\",\"uid\":\""+ss_uid+"\",\"chat\":\""+ss_chat+"\"}");
			ss_chat=null;
			ss_status="sleep";

			//MenuItem item = menu.findItem(R.id.CHAT_CLOSE); //R.id.menu_my_item
			//document.getElementById('text_send').disabled = true;
			//$("#mob_chat_close").removeClass('disconnectEnabled');
			//$(".photoBtn").prop('disabled', true);
			
			//showNextButton("Вы покинули чат");
		}
	}
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
/* 
private chatStatus void (String stat){
	//getActionBar().setTitle(stat);
	chatStatus.setText(stat);
}
*/ 
  private void setPoint(final boolean point){
	    runOnUiThread(new Runnable() {
	        @Override
	        public void run() {
	        	
	        	if(point){
	        		//onOfflinePoint.setImageResource(R.drawable.green_dot);
	        		
	        		rightStatus.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_online, 0, 0, 0);//drawableLeft
	        		
	        	}else //onOfflinePoint.setImageResource(R.drawable.red_dot);
	        		rightStatus.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_offline, 0, 0, 0);
	        }
	    });
	}   
 
private void chatStatus(final TextView text,final String value){
    runOnUiThread(new Runnable() {
        @Override
        public void run() {
        	text.setText(value);
        }
    });
} 
 
private void evalOnlineCounter(String online){
	//Log.e(TAG, "На сайте: " + online + " чел.");
	chatStatus(leftStatus, "На сайте: " + online + " чел.");
}

private void tryServerReconnect(){
	//Log.e(TAG, "function tryServerReconnect(); Client is - "+ client.isConnected());
	clearTimeuotReconnect();
		if(client!=null){
			//Log.e(TAG, "Дисконектим");
			client.disconnect();
		}
		WebSocketCreate();	 
	}


private void showNextButton(final String title){
	
	if(!hack_mode){
		runOnUiThread(new Runnable() {
			  public void run() {
					try {

			        	NewChatDialog cd = new NewChatDialog(context, activity); //#77339933
			        	cd.setTitle(title);
			        	cd.show();
						
						/*						// We need to get the instance of the LayoutInflater
						LayoutInflater inflater = (LayoutInflater) MainActivity.this
						.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

						View layout = inflater.inflate(R.layout.popup_new_chat,
						(ViewGroup) findViewById(R.id.popup_element));
						
						title = (TextView) layout.findViewById(R.id.title);
						title.setText(txt);
						
						newchat = new PopupWindow(layout, 300, 250, true);
						newchat.showAtLocation(layout, Gravity.CENTER, 0, 0);

						Button btnNewChatPopup = (Button) layout.findViewById(R.id.btnNewChat);
						btnNewChatPopup.setOnClickListener(newchat_button_click_listener);*/
						

						} catch (Exception e) {
						e.printStackTrace();
						}
			  }
			});
	}
		
		if (chat_sound_on){
			playBeep(key[disconnecting]);
			}
	
};
private OnClickListener newchat_button_click_listener = new OnClickListener() {
	public void onClick(View v) {
		newchat.dismiss();
		startNewChat();
	}	
};	
	
private void initiatePopupWindow(boolean isImage) {
	AlertDialog.Builder builder = new AlertDialog.Builder(activity);
	//builder.setMessage("Test for preventing dialog close");
	//builder.setTitle("Моя фотокарточка");
	//builder.setIcon(R.drawable.ic_launcher);
	//Вешаем на диалог xml
    LayoutInflater inflater = LayoutInflater.from(context);
    View layout = inflater.inflate(R.layout.screen_popup, null);
    builder.setView(layout);
    //end_xml
    txtPercentage = (TextView) layout.findViewById(R.id.txtPercentage);
    progressBar = (ProgressBar) layout.findViewById(R.id.progressBar);
    imgPreview = (ImageView) layout.findViewById(R.id.imgPreview);
    vidPreview = (VideoView) layout.findViewById(R.id.videoPreview);

    if (filePath != null) {
        // Displaying the image or video on the screen
        previewMedia(isImage);
    } else {
        Toast.makeText(getApplicationContext(),
                "Sorry, file path is missing!", Toast.LENGTH_LONG).show();
    }
    builder.setCancelable(false);
	
	builder.setNegativeButton("Отмена",
	    	  new DialogInterface.OnClickListener() {
	    	    public void onClick(DialogInterface dialog,int id) {
	    	dialog.cancel();
	    	    }
	    	  });
	
	builder.setPositiveButton("Отправить фото", 
	        new DialogInterface.OnClickListener()
	        {
	            @Override
	            public void onClick(DialogInterface dialog, int which)
	            {
	                //Do nothing here because we override this button later to change the close behaviour. 
	                //However, we still need this because on older versions of Android unless we 
	                //pass a handler the button doesn't get instantiated
	            }
	        });
	dialog = builder.create();
	dialog.show();
	//Overriding the handler immediately after show is probably a better approach than OnShowListener as described below
	dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(new View.OnClickListener()
	      {            
	          @Override
	          public void onClick(View v)
	          {
	        	  new UploadFileToServer().execute();
	          }
	      });	
}

/**
 * Displaying captured image/video on the screen
 * */
private void previewMedia(boolean isImage) {
    // Checking whether captured media is image or video
    if (isImage) {
        imgPreview.setVisibility(View.VISIBLE);
        vidPreview.setVisibility(View.GONE);
        // bimatp factory
        BitmapFactory.Options options = new BitmapFactory.Options();

        // down sizing image as it throws OutOfMemory Exception for larger
        // images
        options.inSampleSize = 8;

        final Bitmap bitmap = BitmapFactory.decodeFile(filePath, options);

        imgPreview.setImageBitmap(bitmap);
    } else {
        imgPreview.setVisibility(View.GONE);
        vidPreview.setVisibility(View.VISIBLE);
        vidPreview.setVideoPath(filePath);
        // start playing
        vidPreview.start();
    }
}




/**
 * Uploading the file to server
 * */
public class UploadFileToServer extends AsyncTask<Void, Integer, String> {
    @Override
    protected void onPreExecute() {
        // setting progress bar to zero
        progressBar.setProgress(0);
        super.onPreExecute();
    }

    @Override
    protected void onProgressUpdate(Integer... progress) {
        // Making progress bar visible
        progressBar.setVisibility(View.VISIBLE);

        // updating progress bar value
        progressBar.setProgress(progress[0]);

        // updating percentage value
        txtPercentage.setText(String.valueOf(progress[0]) + "%");
    }

    @Override
    protected String doInBackground(Void... params) {
        return uploadFile();
    }

    @SuppressWarnings("deprecation")
    private String uploadFile() {
        String responseString = null;

        HttpClient httpclient = new DefaultHttpClient();
        HttpPost httppost = new HttpPost(Config.FILE_UPLOAD_URL);
        
        //Log.e(TAG, "## SERVER CODE ### ");
        

        try {
            AndroidMultiPartEntity entity = new AndroidMultiPartEntity(
                    new ProgressListener() {

                        @Override
                        public void transferred(long num) {
                            publishProgress((int) ((num / (float) totalSize) * 100));
                        }
                    });

            File sourceFile = new File(filePath);

            // Adding file data to http body
            entity.addPart("image", new FileBody(sourceFile));

            // Extra parameters if you want to pass to server
            //entity.addPart("website",new StringBody("www.androidhive.info"));
            //entity.addPart("email", new StringBody("abc@gmail.com"));

            totalSize = entity.getContentLength();
            httppost.setEntity(entity);

            // Making server call
            HttpResponse response = httpclient.execute(httppost);
            HttpEntity r_entity = response.getEntity();

            int statusCode = response.getStatusLine().getStatusCode();
            
            
            
            
            if (statusCode == 200) {
                // Server response
                responseString = EntityUtils.toString(r_entity);
            } else {
                responseString = "Error occurred! Http Status Code: "
                        + statusCode;
            }

        } catch (ClientProtocolException e) {
        	//Log.e(TAG, "## err 1 ### ");
            responseString = e.toString();
        } catch (IOException e) {
            responseString = e.toString();
            //Log.e(TAG, "## err 2 ### ");
        }

        return responseString;

    }

    @Override
    protected void onPostExecute(String result) {
        //Log.e(TAG, "Response from server: " + result);

        // showing the server response in an alert dialog
        //showAlert(result);

        super.onPostExecute(result);
        
        try {
			JSONObject jObj = new JSONObject(result);
			
			String r_error = getJsonString(jObj, "error"); //false
			String r_file_path = getJsonString(jObj, "file_path");
			String r_file_name = getJsonString(jObj, "file_name");
			String r_message = getJsonString(jObj, "message");
			
			if(r_error.equals("false")){
				if(r_file_path != null){
					
sendMessageToServer("{\"action\":\"send_message\",\"uid\":\"" + ss_uid + "\",\"chat\":\""+ ss_chat + "\",\"message\":\"" + "Image_msg:" + r_file_path +"\",\"guid\":\""+ guid + "\"}");
		dialog.dismiss();
				}
			}
			else showAlert("Ошибка связи с сервером!");
			
			
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        
       
        
        
    }

}


/**
 * Method to show alert dialog
 * */
private void showAlert(String message) {
    AlertDialog.Builder builder = new AlertDialog.Builder(this);
    builder.setMessage(message).setTitle("Response from Servers")
            .setCancelable(false)
            .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int id) {
                    // do nothing
                }
            });
    AlertDialog alert = builder.create();
    alert.show();
}



public void reconDelay(){
	
	//Log.e(tag, "Я TEST DEYAY - 4 с" + socketReconnectTimer);
		 socketReconnectTimer.postDelayed(
		 //socketReconnectTimer = new android.os.Handler().postDelayed(
				    new Runnable() {
				        public void run() {
				            Log.i("tag", "reconnect, client " + client.isConnected());
				            //tryServerReconnect();
				            //stopReconTimer();
				        }
				    }, 
				    4000);
		 
}


public void clearTimeuotReconnect(){
	//-Log.e(TAG, "### Reconnect timer: " + socketReconnectTimer);
	
	if(socketReconnectTimer!=null){
	
	socketReconnectTimer.removeCallbacksAndMessages(null); //stop clearTimeout
	//-Log.e(TAG, "### Reconnect timer: " + socketReconnectTimer);
	
	socketReconnectTimer=null;
	//-Log.e(TAG, "### Reconnect timer clearTimeout " + socketReconnectTimer);
	}
}

public void WebSocketCreate(){
	
	//Log.d(TAG, "WEBSOCKET CREATE");
	chatStatus(rightStatus, "Соединение с сервером");
	clearTimeuotReconnect();

	socketReconnectTimer = new Handler();
	 socketReconnectTimer.postDelayed( //setTimeout
			    new Runnable() {
			        public void run() {
			            tryServerReconnect();
			        }
			    }, 
			    4000);
	

	 
	 
	 
	 client = new WebSocketClient(URI.create(WsConfig.URL_WEBSOCKET), new WebSocketClient.Listener() {
         
         @Override
         public void onConnect() {

         	setPoint(true);
         	
         	clearTimeuotReconnect();
      	
      	
         	//100% выключает таймер SetTimeOut
			if(socketConnectionRestoreInterval!=null){
				Log.i("tag", "Сброс счетчика...");
				//js analog: clearInterval(socketConnectionRestoreInterval);
				socketConnectionRestoreInterval.cancel();
				socketConnectionRestoreInterval=null;
			}
  		
  		
			//Log.i("tag",  "##################################################");
         	//Log.i("tag",  "######     [[[ Connected! ]]] --- " + client.isConnected());
         	//Log.i("tag",  "##################################################");
         	
     		isConnected=true;
         	
 			if(isConnected && (client!=null)){

		 			chatStatus(rightStatus, "Поиск собеседника..."); //error...
		 			if(ss_uid != null && ss_chat != null){

		Integer has_msgs = 0; //$('#messages ol li').length;
		sendMessageToServer("{\"action\":\"user_reconnect\",\"uid\":\"" + Utils.CN(ss_uid) + "\",\"chat\":" + Utils.CN(ss_chat) + "}");
		 			}else{
		 				//Точка входа в чат... 				
		 	String msg = "{\"action\":\"user_connect\",\"prev_connected\":" + Utils.CN(ss_prev_guid) + "}"; 
		 	
		 	
		 	msg = "{\"action\":\"user_connect\",\"prev_connected\":null,\"guid\":" + Utils.CN(guid) + "}";
		 	
		        sendMessageToServer(msg);
		 			
		 		}
			}
     		
}

         /**
          * On receiving the message from web socket server
          */
         @Override
         public void onMessage(String message) {
         	//Log.e("tag", "#######################################################");
         	//Log.e("tag",  String.format("###### Got string message! %s", message));
         	//Log.e("tag", "#######################################################");
            parseMessage(message);

         }

         @Override
         public void onMessage(byte[] data) {
             //Log.e(TAG, String.format("~ # ~ # ~ Got binary message! %s", bytesToHex(data)));

             // Message will be in JSON format
             parseMessage(bytesToHex(data));
         }

         /**
          * Called when the connection is terminated
          */ 
         @Override
         public void onDisconnect(int code, String reason) { //Обрыв связи...

String message = String.format(Locale.US,"######### Disconnected! Code: %d Reason: %s", code, reason);
//showToast(message);



if(ss_chat == null){
	closeCurrentChat();
}else{
	//100% выключает таймер SetTimeOut
	if(socketConnectionRestoreInterval!=null){
		Log.i("tag", "Сброс счетчика...");
		//js analog: clearInterval(socketConnectionRestoreInterval);
		socketConnectionRestoreInterval.cancel();
		socketConnectionRestoreInterval=null;
	}
	
			//setInterval
			 socketConnectionRestoreInterval.scheduleAtFixedRate(new TimerTask(){
				
			    @Override
			    public void run(){
			    	WebSocketCreate();
			    }
			},0,socketConnectionRestoreTime);
}
				
						//Log.e(tag, message);
						
						isConnected=false;
						chatStatus(rightStatus, "Отключен от сервера...");
						setPoint(false);
         }

         @Override
         public void onError(Exception error) {
             //Log.e(TAG, "#################### SOCKET ERROR! : " + error);

             //showToast("Error! : " + error);
             //showToast(getString(R.string.err_network));
             chatStatus(rightStatus, getString(R.string.err_network)); 
         }

     }, null); //null - extraHeaders	 
	 

	 client.connect();     	
}


private void playBeep(MediaPlayer mp) {
	mp.seekTo(0);
	mp.setVolume(1.0f, 1.0f);
	mp.start();
}

private void stopBeep(MediaPlayer mp) {
	if(mp.isPlaying()) {
	    mp.pause();
	}
}

@Override
public void onBackPressed(){
    // do something here and don't write super.onBackPressed()
	closeCurrentChat();
	//client.disconnect();
	finish();
}







//ON RESUME
protected void onResume() {
    super.onResume();
if ((appReloaded == RATERELOADED) && (!appRated)) {
   //Rating popUp
   RatingPopUp();
}
if (mAdView != null) {
    mAdView.resume();
}

}
//RATE
private void RatingPopUp() {
	// TODO Auto-generated method stub

     AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(this);

     alertDialogBuilder.setTitle("Оцените приложение"); // Set title

     alertDialogBuilder
         // Set dialog message
         .setMessage(
             " Вам нравится приложение \"" + getString(R.string.app_name)
                 + "?\", Пожалуйста, найдите время, чтобы оценить его. Спасибо за поддержку! ").setCancelable(false)
         .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
           public void onClick(DialogInterface dialog, int id) {
             appRated = true;

             Uri uri = Uri.parse("market://details?id=" + getPackageName()); // Go to Android market
             Intent goToMarket = new Intent(Intent.ACTION_VIEW, uri);
             try {
               startActivity(goToMarket);
             } catch (ActivityNotFoundException e) {
               Toast.makeText(MainActivity.this, R.string.couldnt_rate, Toast.LENGTH_LONG).show();
             }
             dialog.cancel();
           }
         }).setNegativeButton("No", new DialogInterface.OnClickListener() {
           public void onClick(DialogInterface dialog, int id) {
             appRated = true;
             dialog.cancel();
           }
         });
     AlertDialog alertDialog = alertDialogBuilder.create(); // Create alert dialog
     alertDialog.show(); // Show alert dialog
}
//END_RATE

@SuppressLint("NewApi")
public View onCreateView(View parent, String name, Context context, AttributeSet attrs)
{
    if(Build.VERSION.SDK_INT >= 11)
      return super.onCreateView(parent, name, context, attrs);
    return null;
}
}