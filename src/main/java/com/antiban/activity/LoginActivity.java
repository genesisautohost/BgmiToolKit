package com.antiban.activity;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.graphics.Color;
import android.os.Build;
import android.provider.Settings;
import android.content.Intent;
import com.antiban.activity.drawing.Internal;
import android.net.Uri;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.app.AlertDialog;
import android.os.Handler;
import android.graphics.drawable.ColorDrawable;
import android.os.Message;
import android.content.DialogInterface;
import android.support.v7.widget.CardView;
import com.antiban.activity.image.Prefs;
import android.widget.EditText;
import android.widget.ImageView;
import android.text.method.PasswordTransformationMethod;
import android.text.method.HideReturnsTransformationMethod;
import android.view.MotionEvent;
import android.annotation.SuppressLint;
import android.widget.TextView;
import android.content.pm.PackageManager;
import android.support.v4.app.ActivityCompat;
import android.widget.Toast;
import android.Manifest;
import android.util.Log;

public class LoginActivity extends Activity {

    private String TAG;
    
    static {
        System.loadLibrary("DIPOK_MODS");
    }
    
    private void setLightStatusBar(Activity activity) {
        activity.getWindow().setStatusBarColor(Color.parseColor("#FF121212"));
        activity.getWindow().setNavigationBarColor(Color.parseColor("#FF121212"));
    }
    
    void startPatcher() {
        if (Build.VERSION.SDK_INT >= 23 && !Settings.canDrawOverlays(LoginActivity.this)) {
            Intent intent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + LoginActivity.this.getPackageName()));
            startActivityForResult(intent, 123);
        }
    }
    
    private static final String USER = "USER";
    public static String USERKEY;
    public static boolean splashloaded;
    static boolean crackerdetect = false;
    CardView btnSignIn;
    private Prefs prefs;
    
     
    public static String a[] = GetKey().split(" ");
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setLightStatusBar(this);
        setContentView(R.layout.activity_login);
        Internal.isRootGiven();
        startPatcher();
        init();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (checkSelfPermission(android.Manifest.permission.WRITE_EXTERNAL_STORAGE)
                == PackageManager.PERMISSION_GRANTED) {
                Log.v(TAG, "Permission is granted");
            } else {
                Log.v(TAG,"Permission is revoked");
                ActivityCompat.requestPermissions(LoginActivity.this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1);
                Toast.makeText(LoginActivity.this,"Please Allow permision storage",Toast.LENGTH_SHORT).show();
                new Handler().postDelayed(new Runnable()  {
                        @Override
                        public void run() {
                            finishAffinity();
                        }
                    }, 2000);
            }
        } else { 
            Log.v(TAG,"Permission is granted");
        }
    }
    
    
    
    private void init(){
        String[] arraySpinner = new String[] { "English","Arab" };
        final Spinner spinlang = findViewById(R.id.spinbahasa);
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,android.R.layout.simple_spinner_item,arraySpinner);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
		spinlang.setAdapter(adapter);
        
        prefs = Prefs.with(this);
        final Context m_Context = this;
        final EditText textUsername = findViewById(R.id.textUsername);
        textUsername.setText(prefs.read(USER, ""));
        btnSignIn = findViewById(R.id.btnSignIn);
        btnSignIn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    TextView textUsername = findViewById(R.id.textUsername);
                    if (!textUsername.getText().toString().isEmpty()) {
                        prefs.write(USER, textUsername.getText().toString());
                        String userKey = textUsername.getText().toString().trim();
                        Login(m_Context, userKey);
                        USERKEY = userKey;
                    }
                    if (textUsername.getText().toString().isEmpty()) {
                        textUsername.setError("Please enter Licence Keys");
                    }
                    if (textUsername.getText().toString().isEmpty()) {
                        textUsername.setError("Please enter Licence Keys");
                    }
                }
            });

        final ImageView pler = findViewById(R.id.vis_pwd);
        pler.setOnTouchListener(new View.OnTouchListener() {
                @SuppressLint("ClickableViewAccessibility")
                @Override
                public boolean onTouch(View view, MotionEvent event) {
                    switch (event.getAction()) {
                        case MotionEvent.ACTION_DOWN:
                            pler.setBackgroundResource(R.drawable.eye);
                            textUsername.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                            break;
                        case MotionEvent.ACTION_UP:
                            pler.setBackgroundResource(R.drawable.baseline_visibility_off_24);
                            textUsername.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            break;
                    }
                    return true;
                }
            });
       
        
        ImageView getKey = findViewById(R.id.telegram);
        getKey.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    intent.setData(Uri.parse(a[0]));
                    startActivity(intent);
                }
            });
        
    }
    
    
    private static void Login(final Context m_Context, final String userKey) {
        LayoutInflater inflater = LayoutInflater.from(m_Context);
       // View viewloading = inflater.inflate(R.layout.login_animation_loading, null);
        final AlertDialog dialogloading = new AlertDialog.Builder(m_Context, 5)
            .setCancelable(false)
            .create();
        dialogloading.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialogloading.show();

        final Handler loginHandler = new Handler() {
            @Override
            public void handleMessage(Message msg) {
                if (msg.what == 0) {
                    Intent i = new Intent();
                    i = new Intent(m_Context.getApplicationContext(), MainActivity.class);
                    m_Context.startActivity(i);
                    splashloaded=true;
                } else if (msg.what == 1) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(m_Context, 5);
                    builder.setTitle("Server Error!!");
                    builder.setMessage(msg.obj.toString());
                    builder.setCancelable(false);
                    builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                            }
                        });
                    builder.show();
                }
                dialogloading.dismiss();
            }
        };

        new Thread(new Runnable() {
                @Override
                public void run() {
                    String result = Check(m_Context, userKey);
                    if (result.equals("OK")) {
                        loginHandler.sendEmptyMessage(0);
                    } else {
                        Message msg = new Message();
                        msg.what = 1;
                        msg.obj = result;
                        loginHandler.sendMessage(msg);
                    }
                }
            }).start();
    }
    private static native String Check(Context mContext, String userKey);


    static native String GetKey();
    
}
