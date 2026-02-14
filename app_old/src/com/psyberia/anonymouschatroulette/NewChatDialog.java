package com.psyberia.anonymouschatroulette;


import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;
import android.view.ViewGroup;

public class NewChatDialog extends AlertDialog.Builder implements OnCheckedChangeListener {

	private MainActivity root = null;
	private final String TAG = "Dont hack me please(";

    private Activity mActivity;
    private Context mContext;
    private LayoutInflater inflater = null;
    private View dialoglayout = null;

   

    public NewChatDialog(Context context, final Activity activity/*, final List<CheckedTxtView> mList*/) {
        super(context);
        this.mActivity = activity;
        this.mContext = context;
       

        //this.setTitle("Select color");
        this.setIcon(R.drawable.ic_launcher);
        
        inflater = LayoutInflater.from(context);
        
        dialoglayout = inflater.inflate(R.layout.popup_new_chat, null);
        this.setView(dialoglayout);
        
        
        
        
        //colorMenu1 = (LinearLayout) dialoglayout.findViewById(R.id.paint_colors);
 		//colorMenu2 = (LinearLayout) dialoglayout.findViewById(R.id.colorLayout);
        
/* 		for(int i=0;i<((ViewGroup) colorMenu1).getChildCount();i++){
 	 		 ToggleButton child = (ToggleButton) colorMenu1.getChildAt(i);
 	 		  child.setOnCheckedChangeListener(this);
 	 		  child = (ToggleButton) colorMenu2.getChildAt(i);
 	 		  child.setOnCheckedChangeListener(this);
 	 		  }*/
    	
    	// set dialog message
    	setCancelable(false)
    	.setNegativeButton("Отмена",
  	    	  new DialogInterface.OnClickListener() {
  	    	    public void onClick(DialogInterface dialog,int id) {
  	    	dialog.cancel();
  	    	    }
  	    	  })
      
      .setNeutralButton("Сохранить лог",
              new DialogInterface.OnClickListener() {
                  public void onClick(DialogInterface dialog,
                          int id) {
                      //dialog.cancel();
                	  ((MainActivity) activity).saveMessLog(); //log	  
                  }
              })
  	.setPositiveButton("Начать чат",
  	  new DialogInterface.OnClickListener() {
  	    public void onClick(DialogInterface dialog,int id) {
  	    	((MainActivity) activity).startNewChat();
  	    }
  	  });
    }


	//Color
	@Override
	public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {

	Log.e(TAG, "Click: " + isChecked + " " + buttonView.getTag());

	// TODO Auto-generated method stub
	if(isChecked){
	//On Now update the UI to reflect the new chosen paint and set the previous one back to normal:
	//buttonView.setBackgroundResource(R.drawable.paint_pressed);

	}
	//else
	//Off
	//buttonView.setBackgroundResource(R.drawable.paint_enabled);
	}
   }
