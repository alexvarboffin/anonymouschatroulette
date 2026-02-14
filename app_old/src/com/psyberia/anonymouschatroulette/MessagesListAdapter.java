package com.psyberia.anonymouschatroulette;

import java.util.List;

import com.psyberia.anonymouschatroulette.other.Message;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
 
public class MessagesListAdapter extends BaseAdapter {
 
    private Context context;
    private List<Message> messagesItems;
 
    public MessagesListAdapter(Context context, List<Message> navDrawerItems) {
        this.context = context;
        this.messagesItems = navDrawerItems;
    }
 
    @Override
    public int getCount() {
        return messagesItems.size();
    }
 
    @Override
    public Object getItem(int position) {
        return messagesItems.get(position);
    }
    
    
    //add
    public void clearData(){
    	messagesItems.clear();
    }
 
    @Override
    public long getItemId(int position) {
        return position;
    }
 
    @SuppressWarnings("deprecation")
	@SuppressLint("InflateParams")
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
    	
    	
        /**
         * The following list not implemented reusable list items as list items
         * are showing incorrect data Add the solution if you have one
         * */
 
        Message m = messagesItems.get(position);
 
        LayoutInflater mInflater = (LayoutInflater) context
                .getSystemService(Activity.LAYOUT_INFLATER_SERVICE);
        
        
        String mTemp = m.getMessage();
 
        // Identifying the message owner
        if (messagesItems.get(position).isSelf()) {
        	
        	
			if(mTemp.indexOf("Image_msg:") > -1)
			{
	            // message belongs to you, so load the right aligned layout
	            convertView = mInflater.inflate(R.layout.list_item_img_right,
	                    null);
			}else
	            // message belongs to you, so load the right aligned layout
	            convertView = mInflater.inflate(R.layout.list_item_message_right,
	                    null);
        	
        	

        } else {
        	if(mTemp.indexOf("Image_msg:") > -1){
                // message belongs to other person, load the left aligned layout
                convertView = mInflater.inflate(R.layout.list_item_img_left, //message
                        null);
        	}else
            // message belongs to other person, load the left aligned layout
            convertView = mInflater.inflate(R.layout.list_item_message_left, //message
                    null);
        }
 
        TextView lblFrom = (TextView) convertView.findViewById(R.id.lblMsgFrom);
        TextView txtMsg = (TextView) convertView.findViewById(R.id.txtMsg);
        ImageView imageView1 = (ImageView) convertView.findViewById(R.id.imageView1);
        
        
        lblFrom.setText(m.getFromName());
        
        
			if(mTemp.indexOf("Image_msg:") > -1)
			{
				mTemp = mTemp.replace("Image_msg:","");
				new DownloadImageTask(imageView1)
		        .execute(mTemp);
				
				Log.d("TAG", "##### Image Upload ####");

			}
			else
			{
				txtMsg.setText(m.getMessage());
			}
        return convertView;
    }
}