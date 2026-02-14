package com.psyberia.anonymouschatroulette;

import android.content.Context;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.PopupWindow;

public class ShowPopup {
	Context ctx;
	Button btnDismiss, btnSaveRecord, btnLastRecord;
	Button btnUpload;
	EditText edSpeciesLookup,edSpeciesLookupRowid;
	//DBAdapter msdb;
	//SQLiteDatabase db;

	public void showPopup(Context ctx){
	    this.ctx = ctx; 
	    //msdb = new DBAdapter(ctx,"gfda", null);     
	   // db = msdb.getWritableDatabase();
	}

	public void goJoe(View parent){ 
	    LayoutInflater inflater = (LayoutInflater) ctx.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
	    View popUpView = inflater.inflate(R.layout.photo_popup_layout, null, false);
	    
	    final PopupWindow popup = new PopupWindow(popUpView, 400,
	                    580, true);         
	    popup.setContentView(popUpView);
	    
	    btnDismiss = (Button) popUpView.
	                    findViewById(R.id.btnDismiss);
	    /*edSpeciesLookup = (EditText) popUpView.
	                    findViewById(R.id.editspecieslookupxml);
	    edSpeciesLookupRowid = (EditText) popUpView.
	                    findViewById(R.id.editspecieslookuprowidxml);*/
	    
	    btnUpload = (Button) popUpView.findViewById(R.id.btnUpload);
	    popup.showAtLocation(parent, Gravity.CENTER_HORIZONTAL, 10, 10);        

	    btnDismiss.setOnClickListener(new View.OnClickListener() {
	        @Override
	        public void onClick(View v) {
	            popup.dismiss();    
	        }
	    });

	    /* btnSaveRecord = (Button) popUpView.findViewById(R.id.btnSaveRecordxml);
	    btnSaveRecord.setOnClickListener(new View.OnClickListener() {
	        @Override
	        public void onClick(View v) {//SAVE
	            String szSpecies = edSpeciesLookup.getText().toString();
	        if(szSpecies.matches("")){//checks to see if species field is empty...
	            ///nothing happens...
	        }else{db.execSQL("INSERT INTO speciesLookupDb (species) VALUES ('"+szSpecies+"')");
	            resetForm();
	        }
	    }
	    
	    });

	    btnLastRecord=(Button)popUpView.findViewById(R.id.btnLastRecordxml);
	    btnLastRecord.setOnClickListener(new View.OnClickListener() {
	        @Override
	        public void onClick(View v) {
	            Cursor c = db.rawQuery("SELECT * FROM speciesLookupDb WHERE _id = (SELECT MAX(_id) FROM speciesLookupDb)",null);
	            if (c.moveToFirst()){////a record exists (table is not blank)           
	                edSpeciesLookupRowid.setText(c.getString(0));
	                edSpeciesLookup.setText(c.getString(1));            
	            }else{//no record here...table is blank.        
	            }
	        }
	    });*/
	  }
	}