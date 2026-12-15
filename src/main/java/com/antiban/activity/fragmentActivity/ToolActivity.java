package com.antiban.activity.fragmentActivity;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.antiban.activity.R;
import android.support.v4.app.Fragment;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.view.View.OnClickListener;
import java.io.File;
import android.content.SharedPreferences;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import android.util.Log;
import android.os.Environment;
import android.content.Intent;
import android.widget.Toast;
import android.app.Activity;
import android.net.Uri;
import net.lingala.zip4j.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import android.widget.RelativeLayout;
import android.view.WindowManager;
import android.graphics.drawable.ColorDrawable;
import android.graphics.Color;
import android.os.Handler;
import android.app.AlertDialog;
import android.annotation.SuppressLint;
import android.content.Context;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.database.Cursor;
import android.content.CursorLoader;
import android.os.Build;
import easyfilepickerdialog.kingfisher.com.library.model.DialogConfig;
import easyfilepickerdialog.kingfisher.com.library.model.SupportFile;
import easyfilepickerdialog.kingfisher.com.library.view.FilePickerDialogFragment;
import java.util.List;


/*
 

 
 */
    
public class ToolActivity extends Fragment {
    
    View fraggtool;
    AlertDialog alert;
    
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) { fraggtool = inflater.inflate(R.layout.fragment_tool, container, false);
        LinearLayout resetesp = fraggtool.findViewById(R.id.resetesp);
        RelativeLayout imprtesp = fraggtool.findViewById(R.id.importesp);
        LinearLayout exportesp = fraggtool.findViewById(R.id.exportesp);
        final File c = new File(getActivity().getDataDir().toString()+"/shared_prefs");
        final String n = "/espValue.xml";
        final File t = new File("storage/emulated/0/XonTwol");
        
        final DialogConfig dc = new DialogConfig.Builder()
        .enableMultipleSelect(true)
        .enableFolderSelect(false)
        .build();
        resetesp.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    SharedPreferences aa = getActivity().getSharedPreferences("espValue", getActivity().MODE_PRIVATE);
                    loding(1000);
                    new Handler().postDelayed(new Runnable(){
                            @Override
                            public void run() {
                                Toast.makeText(getActivity(),"Done √",Toast.LENGTH_LONG).show();
                            }
                        },1000);
                    aa.edit().clear().commit();
                }
            });
        
        exportesp.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    if(!t.exists()){
                        t.mkdirs();
                    } 
                    new Handler().postDelayed(new Runnable(){
                            @Override
                            public void run() {
                                try {
                                    new ZipFile(t+n).addFile(c+n);
                                    Toast.makeText(getActivity(),"Save Done to "+ t+n + " √",Toast.LENGTH_LONG).show();
                                } catch (ZipException e) {}
                            }
                        },1000);
                    loding(1000);
                }
            });
            
            
        imprtesp.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    if(!c.exists()){
                        c.mkdirs();
                    }
                    new FilePickerDialogFragment.Builder()
                        .configs(dc) 
                        .onFilesSelected(new FilePickerDialogFragment.OnFilesSelectedListener() {
                            @Override
                            public void onFileSelected(List<File> list) {
                                for (File file : list) {
                                    try {
                                        
                                        new ZipFile(file.getAbsolutePath()).extractAll(getActivity().getDataDir()+"/shared_prefs");
                                    } catch (ZipException e) {}
                                    new Handler().postDelayed(new Runnable(){
                                            @Override
                                            public void run() {
                                                
                                                Toast.makeText(getActivity(),"Done √",Toast.LENGTH_LONG).show();
                                            }
                                        },1000);
                                    loding(1000);
                                }
                                
                                
                            }
                        })
                       
                        .build()
                        .show(getActivity().getSupportFragmentManager(), null);
                  
                    
                    
                }
            });
        
            
        
        return fraggtool;

    }
    
  
    
    void loding(int waktu){
        alert = new AlertDialog.Builder(getActivity()).create();
        alert.setContentView(R.layout.loading_activity);
        alert.setView(alert.findViewById(R.id.reralert));
        alert.setCancelable(false);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(alert.getWindow().getAttributes());
        lp.width = 360;
        lp.height = 600;
        alert.getWindow().setAttributes(lp);
        alert.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        alert.getWindow().getAttributes().windowAnimations = R.style.SlidingDialogAnimation;
        alert.show();
        new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    alert.dismiss();
                }
            },waktu);

	}
    
    
    
}


