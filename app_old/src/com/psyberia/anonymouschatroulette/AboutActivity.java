package com.psyberia.anonymouschatroulette;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.support.v7.app.ActionBarActivity;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;



public class AboutActivity extends  Activity { //Иначе все падает ActionBarActivity {
	
	//final int M_CLOSE = 0;
	//Create Menu...
    public boolean onCreateOptionsMenu(Menu menu) {
        // TODO Auto-generated method stub
        
        //menu.add("menu1");
        //menu.add("menu2");
        //menu.add("menu3");
        //menu.add("menu4");
        
    	 getMenuInflater().inflate(R.menu.menu, menu);
    	 
    	 //menu.add(0, M_CLOSE, 0, "Отмена");
    	 
    	 
        return super.onCreateOptionsMenu(menu);
      }	
    
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
    	switch(item.getItemId())
    	{
    	case R.id.action_exit:
    		//launchMainActivity(true);
    		finish();
    		break;
    		
    		default:
    		break;
    		}
    	
    	
    	
      //Toast.makeText(this, item.getTitle(), Toast.LENGTH_SHORT).show();
      return super.onOptionsItemSelected(item);
    	
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_about);
        
        //Support lib
        getActionBar().setDisplayHomeAsUpEnabled(true);
        // If your minSdkVersion is 11 or higher, instead use:
        //getActionBar().setDisplayHomeAsUpEnabled(true);
    }
    
    
    private void launchMainActivity(boolean isImage){
        Intent i = new Intent(AboutActivity.this, MainActivity.class);
        //i.putExtra("filePath", fileUri.getPath());
        //i.putExtra("isImage", isImage);
        startActivity(i);
    }

    @SuppressLint("NewApi")
    public View onCreateView(View parent, String name, Context context, AttributeSet attrs)
    {
        if(Build.VERSION.SDK_INT >= 11)
          return super.onCreateView(parent, name, context, attrs);
        return null;
    }
}