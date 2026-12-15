package com.antiban.activity.drawing;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Environment;
import android.os.IBinder;
import android.util.Base64;
import android.view.GestureDetector;
import android.view.View;
import android.view.WindowManager;
import android.os.PowerManager;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.MotionEvent;
import android.view.Gravity;
import android.os.Build;
import android.graphics.PixelFormat;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import com.antiban.activity.R;
import com.antiban.activity.drawing.Internal;
import com.antiban.activity.drawing.Overlay;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import android.widget.SeekBar;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.graphics.Color;
import java.lang.reflect.Parameter;
import com.flask.colorpicker.ColorPickerView;
import com.flask.colorpicker.OnColorChangedListener;

public class MenuFloatingView extends Service {

    static {
        System.loadLibrary("DIPOK_MODS");
    }

    static View mainView;
    private PowerManager.WakeLock mWakeLock;
    public static String socket;
    public String daemonPath;
    private WindowManager windowManagerMainView;
    private WindowManager.LayoutParams paramsMainView;
    private LinearLayout layout_main_view;
    private RelativeLayout layout_icon_control_view;

    public native void recoil(int recoil);
    public native void distances(int distances);
    public native void Bulletspeed(int bulletspeed);
    public native void SettingValue(int setting_code, boolean value);
    public native void SettingMemory(int setting_code, boolean value);
    public native void Range(int range);
    public native void Target(int target);
    public native void AimBy(int aimby);
    public native void AimWhen(int aimwhen);
    public native void setlinethicknes(int tebal);
    public native void setboxthicknes(int tebal);
    public native void setskelthicknes(int tebal);
    public native void setPositionLine(int pos);
    public native void setBoxType(int boxtype);
    public native void setHealthType(int healthtype);
    public native void setCountType(int counttype);
    public native void setAlertType(int alertype);
    public static native void setLineColor(int a,int r, int g, int b);
    public static native void setBoxColor(int a,int r, int g, int b);
    public static native void setSkelColor(int a,int r, int g, int b);
    public static native void setHeadColor(int a,int r, int g, int b);
    

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        mainView = LayoutInflater.from(this).inflate(R.layout.activity_menu_floating_view, null);
        paramsMainView = getParams();
        windowManagerMainView = (WindowManager) getSystemService(WINDOW_SERVICE);
        windowManagerMainView.addView(mainView, paramsMainView);
        loadAssets();
        InitShowMainView();
        HeaderNavigation();
        Init();
        initsetting();
    }

    private void HeaderNavigation() {
        final LinearLayout layout_menu1 = mainView.findViewById(R.id.menu1);
        final LinearLayout layout_menu2 = mainView.findViewById(R.id.menu2);
        final LinearLayout layout_menu3 = mainView.findViewById(R.id.menu3);
        final LinearLayout layout_menu4 = mainView.findViewById(R.id.menu4);
        final LinearLayout layout_menu5 = mainView.findViewById(R.id.menu5);
        final LinearLayout layout_menu6 = mainView.findViewById(R.id.menu6);

        final LinearLayout menu_1 = mainView.findViewById(R.id.nav1);
        final LinearLayout menu_2 = mainView.findViewById(R.id.nav2);
        final LinearLayout menu_3 = mainView.findViewById(R.id.nav3);
        final LinearLayout menu_4 = mainView.findViewById(R.id.nav4);
        final LinearLayout menu_5 = mainView.findViewById(R.id.nav5);
        final LinearLayout menu_6 = mainView.findViewById(R.id.nav6);

        menu_1.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    hv(layout_menu1, layout_menu2, layout_menu3, layout_menu4, layout_menu5, layout_menu6);
                    bgmenu(menu_1, menu_2, menu_3, menu_4, menu_5, menu_6);
                }
            });

        menu_2.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    hv(layout_menu2, layout_menu1, layout_menu3, layout_menu4, layout_menu5, layout_menu6);
                    bgmenu(menu_2, menu_1, menu_3, menu_4, menu_5, menu_6);
                }
            });

        menu_3.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    hv(layout_menu3, layout_menu2, layout_menu1, layout_menu4, layout_menu5, layout_menu6);
                    bgmenu(menu_3, menu_2, menu_1, menu_4, menu_5, menu_6);
                }
            });


        menu_4.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    hv(layout_menu4, layout_menu2, layout_menu3, layout_menu1, layout_menu5, layout_menu6);
                    bgmenu(menu_4, menu_2, menu_3, menu_1, menu_5, menu_6);
                }
            });

        menu_5.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    hv(layout_menu5, layout_menu2, layout_menu3, layout_menu4, layout_menu1, layout_menu6);
                    bgmenu(menu_5, menu_2, menu_3, menu_4, menu_1, menu_6);
                }
            });


        menu_6.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    hv(layout_menu6, layout_menu2, layout_menu3, layout_menu4, layout_menu5, layout_menu1);
                    bgmenu(menu_6, menu_2, menu_3, menu_4, menu_5, menu_1);
                }
            });

        final LinearLayout layout_weapons = mainView.findViewById(R.id.menuweapons);
        final LinearLayout layout_accesories = mainView.findViewById(R.id.menuaccesories);
        final LinearLayout layout_vehicles = mainView.findViewById(R.id.menuother);

        final TextView menu_weapons = mainView.findViewById(R.id.menu_weapons);
        final TextView menu_accessories = mainView.findViewById(R.id.menu_accessories);
        final TextView menu_vehicles = mainView.findViewById(R.id.menu_vehicles);


        menu_weapons.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    hv1(layout_weapons, layout_accesories, layout_vehicles);
                    bgmenu1(menu_weapons, menu_accessories, menu_vehicles);
                }
            });
        menu_accessories.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    hv1(layout_accesories, layout_weapons, layout_vehicles);
                    bgmenu1(menu_accessories, menu_weapons, menu_vehicles);
                }
            });
        menu_vehicles.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    hv1(layout_vehicles, layout_accesories, layout_weapons);
                    bgmenu1(menu_vehicles, menu_accessories, menu_weapons);
                }
            });

    }

    void bgmenu1(TextView a, TextView b, TextView c) {
        a.setTextColor(0xffff0000);
        b.setTextColor(0xffffffff);
        c.setTextColor(0xffffffff);

    }
    void hv1(LinearLayout a, LinearLayout b, LinearLayout c) {
        a.setVisibility(View.VISIBLE);
        b.setVisibility(View.GONE);
        c.setVisibility(View.GONE);
    }

    void bgmenu(LinearLayout a, LinearLayout b, LinearLayout c, LinearLayout d, LinearLayout e, LinearLayout f) {
        a.setBackground(getResources().getDrawable(R.drawable.bgfituron));
        b.setBackground(getResources().getDrawable(R.drawable.struct));
        c.setBackground(getResources().getDrawable(R.drawable.struct));
        d.setBackground(getResources().getDrawable(R.drawable.struct));
        e.setBackground(getResources().getDrawable(R.drawable.struct));
        f.setBackground(getResources().getDrawable(R.drawable.struct));
    }
    void hv(LinearLayout a, LinearLayout b, LinearLayout c, LinearLayout d, LinearLayout e, LinearLayout f) {
        a.setVisibility(View.VISIBLE);
        b.setVisibility(View.GONE);
        c.setVisibility(View.GONE);
        d.setVisibility(View.GONE);
        e.setVisibility(View.GONE);
        f.setVisibility(View.GONE);
    }
    private void InitShowMainView() {
        layout_icon_control_view = mainView.findViewById(R.id.layout_icon_control_view);
        layout_main_view = mainView.findViewById(R.id.layout_main_view);
        ImageView layout_close_main_view = mainView.findViewById(R.id.image_close);
        layout_close_main_view.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    layout_main_view.setVisibility(View.GONE);
                    layout_icon_control_view.setVisibility(View.VISIBLE);
                }
            });
        LinearLayout layout_view = mainView.findViewById(R.id.layout_view);
        layout_view.setOnTouchListener(onTouchListener());
    }


    private View.OnTouchListener onTouchListener() {
        return new View.OnTouchListener() {
            final View collapsedView = layout_icon_control_view;
            //The root element of the expanded view layout
            final View expandedView = layout_main_view;
            private int initialX;
            private int initialY;
            private float initialTouchX;
            private float initialTouchY;

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:

                        //remember the initial position.
                        initialX = paramsMainView.x;
                        initialY = paramsMainView.y;

                        //get the touch location
                        initialTouchX = event.getRawX();
                        initialTouchY = event.getRawY();
                        return true;
                    case MotionEvent.ACTION_UP:
                        int Xdiff = (int) (event.getRawX() - initialTouchX);
                        int Ydiff = (int) (event.getRawY() - initialTouchY);

                        //The check for Xdiff <10 && YDiff< 10 because sometime elements moves a little while clicking.
                        //So that is click event.

                        if (Xdiff < 10 && Ydiff < 10) {
                            if (isViewCollapsed()) {
                                collapsedView.setVisibility(View.GONE);
                                expandedView.setVisibility(View.VISIBLE);
                            }
                        }
                        return true;
                    case MotionEvent.ACTION_MOVE:
                        //Calculate the X and Y coordinates of the view.
                        paramsMainView.x = initialX + (int) (event.getRawX() - initialTouchX);
                        paramsMainView.y = initialY + (int) (event.getRawY() - initialTouchY);

                        //Update the layout with new X & Y coordinate
                        windowManagerMainView.updateViewLayout(mainView, paramsMainView);
                        return true;
                }
                return false;
            }
        };
    }

    private boolean isViewCollapsed() {
        return mainView == null || layout_icon_control_view.getVisibility() == View.VISIBLE;
    }

    private WindowManager.LayoutParams getParams() {
        final WindowManager.LayoutParams params = new WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            getLayoutType(),
            getFlagsType(),
            PixelFormat.TRANSLUCENT);
        params.gravity = Gravity.TOP | Gravity.LEFT;
        params.x = 0;
        params.y = 0;
        return params;
    }
    private static int getLayoutType() {
        int LAYOUT_FLAG;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            LAYOUT_FLAG = WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY;
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            LAYOUT_FLAG = WindowManager.LayoutParams.TYPE_PHONE;
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            LAYOUT_FLAG = WindowManager.LayoutParams.TYPE_TOAST;
        } else {
            LAYOUT_FLAG = WindowManager.LayoutParams.TYPE_SYSTEM_ALERT;
        }
        return LAYOUT_FLAG;
    }
    private int getFlagsType() {
        int LAYOUT_FLAG = WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE;
        return LAYOUT_FLAG;
    }


    @Override
    public void onDestroy() {
        super.onDestroy();
        new Thread(new Runnable(){
                @Override
                public void run() {

                }
            }).start();
        if (mWakeLock != null) {
            mWakeLock.release();
            mWakeLock = null;
        }
        if (mainView != null) {
            windowManagerMainView.removeView(mainView);
        }
    }


    private void setValue(String key, boolean b) {
        SharedPreferences sp = this.getSharedPreferences("espValue", Context.MODE_PRIVATE);
        SharedPreferences.Editor ed = sp.edit();
        ed.putBoolean(key, b);
        ed.apply();
    }

    boolean getConfig(String key) {
        SharedPreferences sp = this.getSharedPreferences("espValue", Context.MODE_PRIVATE);
        return sp.getBoolean(key, false);
    }

    boolean getConfigitem(String key,boolean a) {
        SharedPreferences sp = this.getSharedPreferences("espValue", Context.MODE_PRIVATE);
        return sp.getBoolean(key, a);
    }
    void setConfigitem(String a, boolean b) {
        SharedPreferences sp = this.getSharedPreferences("espValue", Context.MODE_PRIVATE);
        SharedPreferences.Editor ed = sp.edit();
        ed.putBoolean(a, b);
        ed.apply();
    }

    int getEspValue(String a, int b) {
        SharedPreferences sp = this.getSharedPreferences("espValue", Context.MODE_PRIVATE);
        return sp.getInt(a, b);
    }
    void setEspValue(String a, int b) {
        SharedPreferences sp = this.getSharedPreferences("espValue", Context.MODE_PRIVATE);
        SharedPreferences.Editor ed = sp.edit();
        ed.putInt(a, b);
        ed.apply();
    }

    private void ExecuteElf(String shell) {
        try {
            Runtime.getRuntime().exec(shell, null, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void loadAssets() {
        String filepath = Environment.getExternalStorageDirectory() + "/Android/data/.tyb";
        FileOutputStream fos = null;
        try {
            fos = new FileOutputStream(filepath);
            byte[] buffer = "DO NOT DELETE".getBytes();
            fos.write(buffer, 0, buffer.length);
            fos.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        String pathf = getFilesDir().toString() + "/image.xml";


        try {
            OutputStream myOutput = new FileOutputStream(pathf);
            byte[] buffer = new byte[1024];
            int length;
            InputStream myInput = getAssets().open("image.xml");

            while ((length = myInput.read(buffer)) > 0) {
                myOutput.write(buffer, 0, length);
            }
            myInput.close();
            myOutput.flush();
            myOutput.close();
        } catch (IOException e) {
        }
        daemonPath = getFilesDir().toString() + "/image.xml";

        try {
            Runtime.getRuntime().exec("chmod 777 " + daemonPath);
        } catch (IOException e) {
        }
    }
    

    private void DrawESP() {
        if (Internal.isRootGiven()) {
            socket = "su -c " + daemonPath;
        } else {
            socket = daemonPath;
        }
        startService(new Intent(this, Overlay.class));
    }

    public void Exec(String path, String toast) {
        try {
            // ROOT
            ExecuteElf("su -c chmod 777 " + getFilesDir() + path);
            ExecuteElf("su -c " + getFilesDir() + path);
            // VIRTUAL
            ExecuteElf("chmod 777 " + getFilesDir() + path);
            ExecuteElf("" + getFilesDir() + path);
            Toast.makeText(getApplicationContext(), toast, Toast.LENGTH_LONG);
        } catch (Exception e) {
        }
    }
    void fititemvehicle(final ToggleButton a) {
        a.setChecked(getConfig((String) a.getText()));
        a.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(){
                @Override
                public void onCheckedChanged(CompoundButton p1, boolean p2) {
                    setValue(String.valueOf(a.getText()), a.isChecked());
                }
            });
    }

    void fitesp(final ToggleButton a, final int b) {
        a.setChecked(getConfig((String) a.getText()));
        SettingValue(b, getConfig((String) a.getText()));
        a.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton p1, boolean p2) {
                    setValue(String.valueOf(a.getText()), a.isChecked());
                    SettingValue(b, a.isChecked());
                }
            });
    }

    void fitsdk(final ToggleButton a,final int b) {
        a.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton p1, boolean p2) {
                    SettingMemory(b, a.isChecked());
                    if (p2){
                        a.setTextColor(Color.parseColor("#ffffff"));
                    } else {
                        a.setTextColor(Color.parseColor("#000000"));
                    }
                }
            });
    }

    private void Init() {
        final ToggleButton isEnable = mainView.findViewById(R.id.startesp);
        isEnable.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(){
                @Override
                public void onCheckedChanged(CompoundButton p1, boolean p2) {
                    if (p2) {
                        DrawESP();
                    } else {
                        stopService(new Intent(MenuFloatingView.this, Overlay.class));
                    }
                }
            });




        final ToggleButton isLine = mainView.findViewById(R.id.isLine);
        fitesp(isLine, 2);
        final ToggleButton isBox = mainView.findViewById(R.id.isBox);
        fitesp(isBox, 3);
        final ToggleButton isName = mainView.findViewById(R.id.isName);
        fitesp(isName, 7);
        final ToggleButton isSkel = mainView.findViewById(R.id.isSkele);
        fitesp(isSkel, 4);
        final ToggleButton isHead = mainView.findViewById(R.id.isHead);
        fitesp(isHead, 8);
        final ToggleButton isDistance = mainView.findViewById(R.id.isDistance);
        fitesp(isDistance, 5);
        final ToggleButton isWeaponText = mainView.findViewById(R.id.isWeaponText);
        fitesp(isWeaponText, 20);
        final ToggleButton isWeaponImage = mainView.findViewById(R.id.isWeaponIcon);
        fitesp(isWeaponImage, 10);
        final ToggleButton isAlert360 = mainView.findViewById(R.id.isAlert);
        fitesp(isAlert360, 9);
        final ToggleButton isWarngingGranade = mainView.findViewById(R.id.isWarning);
        fitesp(isWarngingGranade, 11);
        final ToggleButton isHealth = mainView.findViewById(R.id.isHealth);
        fitesp(isHealth, 6);
        
        //Items Ar & Smg Fiture :
        final ToggleButton M416 = mainView.findViewById(R.id.isM416);
        fititemvehicle(M416);
        final ToggleButton AUG = mainView.findViewById(R.id.isAUG);
        fititemvehicle(AUG);
        final ToggleButton M762 = mainView.findViewById(R.id.isM762);
        fititemvehicle(M762);
        final ToggleButton SCAR = mainView.findViewById(R.id.isSCARL);
        fititemvehicle(SCAR);
        final ToggleButton FAMAS = mainView.findViewById(R.id.isFAMAS);
        fititemvehicle(FAMAS);
        final ToggleButton MG3 = mainView.findViewById(R.id.isMG3);
        fititemvehicle(MG3);
        final ToggleButton AN94 = mainView.findViewById(R.id.isASM);
        fititemvehicle(AN94);
        final ToggleButton M16A4 = mainView.findViewById(R.id.isM16A);
        fititemvehicle(M16A4);
        final ToggleButton Mk47 = mainView.findViewById(R.id.isMK47);
        fititemvehicle(Mk47);
        final ToggleButton G36 = mainView.findViewById(R.id.isG36C);
        fititemvehicle(G36);
        final ToggleButton isGROZA = mainView.findViewById(R.id.isGROZA);
        fititemvehicle(isGROZA);
        final ToggleButton QBZ = mainView.findViewById(R.id.isQBZ);
        fititemvehicle(QBZ);
        final ToggleButton AKM = mainView.findViewById(R.id.isAKM);
        fititemvehicle(AKM);
        final ToggleButton BP_Rifle_HoneyBadger_Wrapper_C = mainView.findViewById(R.id.isHoney);
        fititemvehicle(BP_Rifle_HoneyBadger_Wrapper_C);

        //Items Sniper Fiture :
        final ToggleButton AWM = mainView.findViewById(R.id.isAWM);
        fititemvehicle(AWM);
        final ToggleButton QBU = mainView.findViewById(R.id.isQBU);
        fititemvehicle(QBU);
        final ToggleButton SLR = mainView.findViewById(R.id.isSLR);
        fititemvehicle(SLR);
        final ToggleButton SKS = mainView.findViewById(R.id.isSKS);
        fititemvehicle(SKS);
        final ToggleButton Mini14 = mainView.findViewById(R.id.isMINI14);
        fititemvehicle(Mini14);
        final ToggleButton Sniper_M24 = mainView.findViewById(R.id.isM24);
        fititemvehicle(Sniper_M24);
        final ToggleButton Kar98k = mainView.findViewById(R.id.isKAR98K);
        fititemvehicle(Kar98k);
        final ToggleButton Win94 = mainView.findViewById(R.id.isWin94);
        fititemvehicle(Win94);
        final ToggleButton Mk14 = mainView.findViewById(R.id.isMK14);
        fititemvehicle(Mk14);
        final ToggleButton Sniper_MK12 = mainView.findViewById(R.id.isMK12);
        fititemvehicle(Sniper_MK12);
        final ToggleButton Sniper_Mosin = mainView.findViewById(R.id.isMosin);
        fititemvehicle(Sniper_Mosin);
        final ToggleButton AMR = mainView.findViewById(R.id.isAMR);
        fititemvehicle(AMR);

        // SHOTUGUN
        final ToggleButton S686 = mainView.findViewById(R.id.isS686);
        fititemvehicle(S686);
        final ToggleButton S12K = mainView.findViewById(R.id.isS12K);
        fititemvehicle(S12K);
        final ToggleButton S1897 = mainView.findViewById(R.id.isS1897);
        fititemvehicle(S1897);
        final ToggleButton ShotGun_DP12 = mainView.findViewById(R.id.isDBS);
        fititemvehicle(ShotGun_DP12);

        // SMG
        final ToggleButton MP5K = mainView.findViewById(R.id.isMP5K);
        fititemvehicle(MP5K);
        final ToggleButton UMP9 = mainView.findViewById(R.id.isUMP);
        fititemvehicle(UMP9);
        final ToggleButton Vector = mainView.findViewById(R.id.isVector);
        fititemvehicle(Vector);
        final ToggleButton MachineGun_Uzi = mainView.findViewById(R.id.isUZI);
        fititemvehicle(MachineGun_Uzi);
        final ToggleButton TommyGun = mainView.findViewById(R.id.isTommyGun);
        fititemvehicle(TommyGun);
        final ToggleButton PP19 = mainView.findViewById(R.id.isBizon);
        fititemvehicle(PP19);

        // Machine
        final ToggleButton M249 = mainView.findViewById(R.id.isM249);
        fititemvehicle(M249);
        final ToggleButton DP28 = mainView.findViewById(R.id.isDP28);
        fititemvehicle(DP28);
        final ToggleButton BP_Other_MG3_Wrapper_C = mainView.findViewById(R.id.isMG3);
        fititemvehicle(BP_Other_MG3_Wrapper_C);

        // PISTOL
        final ToggleButton SawedOff = mainView.findViewById(R.id.isSawwedOlf);
        fititemvehicle(SawedOff);
        final ToggleButton R1895 = mainView.findViewById(R.id.is1895);
        fititemvehicle(R1895);
        final ToggleButton Vz61 = mainView.findViewById(R.id.isFZ61);
        fititemvehicle(Vz61);
        final ToggleButton P18C = mainView.findViewById(R.id.isP18C);
        fititemvehicle(P18C);
        final ToggleButton R45 = mainView.findViewById(R.id.isR45);
        fititemvehicle(R45);
        final ToggleButton P1911 = mainView.findViewById(R.id.isP1911);
        fititemvehicle(P1911);
        final ToggleButton DesertEagle = mainView.findViewById(R.id.isDeseartEangle);
        fititemvehicle(DesertEagle);
        final ToggleButton P92 = mainView.findViewById(R.id.isP92);
        fititemvehicle(P92);

        // Pan
        final ToggleButton isPan = mainView.findViewById(R.id.isPan);
        fititemvehicle(isPan);
        final ToggleButton Sickle = mainView.findViewById(R.id.isSickle);
        fititemvehicle(Sickle);
        final ToggleButton Machete = mainView.findViewById(R.id.isMachete);
        fititemvehicle(Machete);
        final ToggleButton CrossBow = mainView.findViewById(R.id.isCrossbow);
        fititemvehicle(CrossBow);
        final ToggleButton Cowbar = mainView.findViewById(R.id.isCowubar);
        fititemvehicle(Cowbar);

        // Ammo
        final ToggleButton Ammo_762mm = mainView.findViewById(R.id.is762);
        fititemvehicle(Ammo_762mm);
        final ToggleButton Ammo_556mm = mainView.findViewById(R.id.is556mm);
        fititemvehicle(Ammo_556mm);
        final ToggleButton Ammo_9mm = mainView.findViewById(R.id.is9mm);
        fititemvehicle(Ammo_9mm);
        final ToggleButton Ammo_45AC = mainView.findViewById(R.id.is9mm);
        fititemvehicle(Ammo_45AC);

        //Scope
        final ToggleButton MZJ_8X = mainView.findViewById(R.id.is8x);
        fititemvehicle(MZJ_8X);
        final ToggleButton MZJ_HD = mainView.findViewById(R.id.isReddot);
        fititemvehicle(MZJ_HD);
        final ToggleButton MZJ_3X = mainView.findViewById(R.id.is3x);
        fititemvehicle(MZJ_3X);
        final ToggleButton MZJ_6X = mainView.findViewById(R.id.is6x);
        fititemvehicle(MZJ_6X);
        final ToggleButton MZJ_4X = mainView.findViewById(R.id.is4x);
        fititemvehicle(MZJ_4X);


        //Helmet , Vest, Bag
        final ToggleButton Bag_Lv1 = mainView.findViewById(R.id.isBaglvl1);
        fititemvehicle(Bag_Lv1);
        final ToggleButton Bag_Lv2 = mainView.findViewById(R.id.isBaglvl2);
        fititemvehicle(Bag_Lv2);
        final ToggleButton Bag_Lv3 = mainView.findViewById(R.id.isBaglvl3);
        fititemvehicle(Bag_Lv3);

        final ToggleButton Armor_Lv1 = mainView.findViewById(R.id.isVestlvl1);
        fititemvehicle(Armor_Lv1);
        final ToggleButton Armor_Lv2 = mainView.findViewById(R.id.isVestlvl2);
        fititemvehicle(Armor_Lv2);
        final ToggleButton Armor_Lv3 = mainView.findViewById(R.id.isVestlvl3);
        fititemvehicle(Armor_Lv3);

        final ToggleButton Helmet_Lv1 = mainView.findViewById(R.id.isHelmetlvl1);
        fititemvehicle(Helmet_Lv1);
        final ToggleButton Helmet_Lv2 = mainView.findViewById(R.id.isHelmetlvl2);
        fititemvehicle(Helmet_Lv2);
        final ToggleButton Helmet_Lv3 = mainView.findViewById(R.id.isHelmetlvl3);
        fititemvehicle(Helmet_Lv3);

        // Healthkit
        final ToggleButton Pills = mainView.findViewById(R.id.isPainkiller);
        fititemvehicle(Pills);
        final ToggleButton Injection = mainView.findViewById(R.id.isAdrenaline);
        fititemvehicle(Injection);
        final ToggleButton Drink = mainView.findViewById(R.id.isEnergiDrink);
        fititemvehicle(Drink);
        final ToggleButton Firstaid = mainView.findViewById(R.id.isFirstAidkit);
        fititemvehicle(Firstaid);
        final ToggleButton Bandage = mainView.findViewById(R.id.isBandage);
        fititemvehicle(Bandage);
        final ToggleButton FirstAidbox = mainView.findViewById(R.id.isMedkit);
        fititemvehicle(FirstAidbox);

        // Special
        final ToggleButton Flare = mainView.findViewById(R.id.isFlaregun);
        fititemvehicle(Flare);
        final ToggleButton AirDrop = mainView.findViewById(R.id.isDropplane);
        fititemvehicle(AirDrop);
        final ToggleButton BP_AirDropBox_New_C = mainView.findViewById(R.id.isAirdrop);
        fititemvehicle(BP_AirDropBox_New_C);
        final ToggleButton GoldenTokenWrapper_C = mainView.findViewById(R.id.isToken);
        fititemvehicle(GoldenTokenWrapper_C);

        // Grande
        final ToggleButton Grenade_Stun = mainView.findViewById(R.id.isStung);
        fititemvehicle(Grenade_Stun);
        final ToggleButton Grenade_Shoulei = mainView.findViewById(R.id.isMolotov);
        fititemvehicle(Grenade_Shoulei);
        final ToggleButton Grenade_Smoke = mainView.findViewById(R.id.isSmoke);
        fititemvehicle(Grenade_Smoke);
        final ToggleButton Grenade_Burn = mainView.findViewById(R.id.isGranade);
        fititemvehicle(Grenade_Burn);

        // Vehicles
        final ToggleButton Buggy = mainView.findViewById(R.id.isBuggy);
        fititemvehicle(Buggy);
        final ToggleButton UAZ = mainView.findViewById(R.id.ISUAZ);
        fititemvehicle(UAZ);
        final ToggleButton MotorcycleC = mainView.findViewById(R.id.isTricke);
        fititemvehicle(MotorcycleC);
        final ToggleButton Motorcycle = mainView.findViewById(R.id.isBike);
        fititemvehicle(Motorcycle);
        final ToggleButton Dacia = mainView.findViewById(R.id.isDacia);
        fititemvehicle(Dacia);
        final ToggleButton AquaRail = mainView.findViewById(R.id.isJET);
        fititemvehicle(AquaRail);
        final ToggleButton PG117 = mainView.findViewById(R.id.isBoat);
        fititemvehicle(PG117);
        final ToggleButton MiniBus = mainView.findViewById(R.id.isBus);
        fititemvehicle(MiniBus);
        final ToggleButton Mirado = mainView.findViewById(R.id.isMirado);
        fititemvehicle(Mirado);
        final ToggleButton CoupeRB = mainView.findViewById(R.id.isCoupeRB);
        fititemvehicle(CoupeRB);
        final ToggleButton Scooter = mainView.findViewById(R.id.isScooter);
        fititemvehicle(Scooter);
        final ToggleButton Rony = mainView.findViewById(R.id.isRonny);
        fititemvehicle(Rony);
        final ToggleButton Snowbike = mainView.findViewById(R.id.isSnowbike);
        fititemvehicle(Snowbike);
        final ToggleButton Snowmobile = mainView.findViewById(R.id.isSnowMobile);
        fititemvehicle(Snowmobile);
        final ToggleButton Tuk = mainView.findViewById(R.id.isTempo);
        fititemvehicle(Tuk);
        final ToggleButton PickUp = mainView.findViewById(R.id.isTruck);
        fititemvehicle(PickUp);
        final ToggleButton BRDM = mainView.findViewById(R.id.isBRDM);
        fititemvehicle(BRDM);
        final ToggleButton LadaNiva = mainView.findViewById(R.id.isLadaniva);
        fititemvehicle(LadaNiva);
        final ToggleButton glider = mainView.findViewById(R.id.isMotorGlider);
        fititemvehicle(glider);
        final ToggleButton UTV = mainView.findViewById(R.id.isUtv);
        fititemvehicle(UTV);
        final ToggleButton ATV1 = mainView.findViewById(R.id.isAtv1);
        fititemvehicle(ATV1);
        final ToggleButton BP_TRexVehicle_C = mainView.findViewById(R.id.isTirex);
        fititemvehicle(BP_TRexVehicle_C);
        final ToggleButton BP_Pterosaur_C = mainView.findViewById(R.id.isPetrosaurus);
        fititemvehicle(BP_Pterosaur_C);
        final ToggleButton BP_RaptorVehicle_C = mainView.findViewById(R.id.isRaptor);
        fititemvehicle(BP_RaptorVehicle_C);
        final ToggleButton Bigfoot = mainView.findViewById(R.id.isMonsterTruck);
        fititemvehicle(Bigfoot);

        //Aimbot Fiture :
        final ToggleButton isAimbot = mainView.findViewById(R.id.isAimbot);
        isAimbot.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(){
                @Override
                public void onCheckedChanged(CompoundButton p1, boolean p2) {
                    if (p2) {
                        SettingValue(13, true);
                        isAimbot.setBackgroundResource(R.drawable.bgfituron);
                    } else {
                        SettingValue(13, false);
                        isAimbot.setBackgroundResource(R.drawable.bgfituroff);
                    }
                }
            });



        final ToggleButton isIgroneKock = mainView.findViewById(R.id.isIgroneKnock);
        fitesp(isIgroneKock,14);

        final SeekBar range = mainView.findViewById(R.id.radiusaim);
        range.setProgress(getEspValue("RangeAim",0));
        final TextView rangetext = mainView.findViewById(R.id.intradius);
        rangetext.setText(String.valueOf(getEspValue("RangeAim",0)));
        Range(range.getProgress());
        range.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override
                public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                    Range(range.getProgress());
                    String a = String.valueOf(range.getProgress());
                    rangetext.setText(a);
                    setEspValue("RangeAim",i);
                }

                @Override
                public void onStartTrackingTouch(SeekBar seekBar) {

                }

                @Override
                public void onStopTrackingTouch(SeekBar seekBar) {

                }
            });
            
        
            
            
            
        final TextView isTargetHead = mainView.findViewById(R.id.isTargetHead);
        final TextView isBoddy = mainView.findViewById(R.id.isBoddy);
        final TextView isWaist = mainView.findViewById(R.id.isWaist);
        Target(getEspValue("AimTarget",1));
        isTargetHead.setBackgroundResource(getEspValue("bgTargetHead",R.drawable.bgfituron));
        isBoddy.setBackgroundResource(getEspValue("bgBoddy",R.drawable.bgfituroff));
        isWaist.setBackgroundResource(getEspValue("bgWaist",R.drawable.bgfituroff));
        isTargetHead.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isTargetHead.setBackgroundResource(R.drawable.bgfituron);
                    isBoddy.setBackgroundResource(R.drawable.bgfituroff);
                    isWaist.setBackgroundResource(R.drawable.bgfituroff);
                    setEspValue("bgTargetHead", R.drawable.bgfituron);
                    setEspValue("bgBoddy", R.drawable.bgfituroff);
                    setEspValue("bgWaist", R.drawable.bgfituroff);
                    setEspValue("AimTarget",1);
                    AimWhen(1);

                }
            });
        isBoddy.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isTargetHead.setBackgroundResource(R.drawable.bgfituroff);
                    isBoddy.setBackgroundResource(R.drawable.bgfituron);
                    isWaist.setBackgroundResource(R.drawable.bgfituroff);
                    setEspValue("bgTargetHead", R.drawable.bgfituroff);
                    setEspValue("bgBoddy", R.drawable.bgfituron);
                    setEspValue("bgWaist", R.drawable.bgfituroff);
                    setEspValue("AimTarget",2);
                    AimWhen(2);
                }
            });
        isWaist.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isTargetHead.setBackgroundResource(R.drawable.bgfituroff);
                    isBoddy.setBackgroundResource(R.drawable.bgfituroff);
                    isWaist.setBackgroundResource(R.drawable.bgfituron);
                    setEspValue("bgTargetHead", R.drawable.bgfituroff);
                    setEspValue("bgBoddy", R.drawable.bgfituroff);
                    setEspValue("bgWaist", R.drawable.bgfituron);
                    setEspValue("AimTarget",3);
                    AimWhen(3);
                }
            });
         
            
        final TextView isAds = mainView.findViewById(R.id.isAds);
        final TextView isFiring = mainView.findViewById(R.id.isFiring);
        final TextView isBoth = mainView.findViewById(R.id.isBoth);
        AimWhen(getEspValue("AimWhen",3));
        isAds.setBackgroundResource(getEspValue("bgAds",R.drawable.bgfituroff));
        isFiring.setBackgroundResource(getEspValue("bgFiring",R.drawable.bgfituroff));
        isBoth.setBackgroundResource(getEspValue("bgBoth",R.drawable.bgfituron));
        isAds.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isAds.setBackgroundResource(R.drawable.bgfituron);
                    isFiring.setBackgroundResource(R.drawable.bgfituroff);
                    isBoth.setBackgroundResource(R.drawable.bgfituroff);
                    setEspValue("bgAds", R.drawable.bgfituron);
                    setEspValue("bgFiring", R.drawable.bgfituroff);
                    setEspValue("bgBoth", R.drawable.bgfituroff);
                    setEspValue("AimWhen",1);
                    AimWhen(1);

                }
            });
        isFiring.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isAds.setBackgroundResource(R.drawable.bgfituroff);
                    isFiring.setBackgroundResource(R.drawable.bgfituron);
                    isBoth.setBackgroundResource(R.drawable.bgfituroff);
                    setEspValue("bgAds", R.drawable.bgfituroff);
                    setEspValue("bgFiring", R.drawable.bgfituron);
                    setEspValue("bgBoth", R.drawable.bgfituroff);
                    setEspValue("AimWhen",2);
                    AimWhen(2);
                }
            });
        isBoth.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isAds.setBackgroundResource(R.drawable.bgfituroff);
                    isFiring.setBackgroundResource(R.drawable.bgfituroff);
                    isBoth.setBackgroundResource(R.drawable.bgfituron);
                    setEspValue("bgAds", R.drawable.bgfituroff);
                    setEspValue("bgFiring", R.drawable.bgfituroff);
                    setEspValue("bgBoth", R.drawable.bgfituron);
                    setEspValue("AimWhen",3);
                    AimWhen(3);
                }
            });
            
        final TextView iscroshair = mainView.findViewById(R.id.isCrosshair);
        final TextView isAimDistance = mainView.findViewById(R.id.isAimDistance);
        AimBy(getEspValue("AimBy",1));
        iscroshair.setBackgroundResource(getEspValue("bgCross",R.drawable.bgfituron));
        isAimDistance.setBackgroundResource(getEspValue("bgDist",R.drawable.bgfituroff));
        iscroshair.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    iscroshair.setBackgroundResource(R.drawable.bgfituron);
                    isAimDistance.setBackgroundResource(R.drawable.bgfituroff);
                    setEspValue("bgCross", R.drawable.bgfituron);
                    setEspValue("bgDist", R.drawable.bgfituroff);
                    setEspValue("AimBy",1);
                    AimBy(1);
                    
                }
            });
        isAimDistance.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    iscroshair.setBackgroundResource(R.drawable.bgfituroff);
                    isAimDistance.setBackgroundResource(R.drawable.bgfituron);
                    setEspValue("bgCross", R.drawable.bgfituroff);
                    setEspValue("bgDist", R.drawable.bgfituron);
                    setEspValue("AimBy",2);
                    AimBy(2);
                }
            });
        
        
            
            
        final SeekBar distances = mainView.findViewById(R.id.distanceaim);
        distances.setProgress(getEspValue("DistAim",0));
        final TextView distancetext = mainView.findViewById(R.id.intdistance);
        distancetext.setText(String.valueOf(getEspValue("DistAim",0)));
        distances(distances.getProgress());
        distances.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override
                public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                    distances(distances.getProgress());
                    String a = String.valueOf(distances.getProgress());
                    distancetext.setText(a);
                    setEspValue("DistAim",i);
                }

                @Override
                public void onStartTrackingTouch(SeekBar seekBar) {

                }

                @Override
                public void onStopTrackingTouch(SeekBar seekBar) {

                }
            });


        final SeekBar Recoil = mainView.findViewById(R.id.recoil);
        Recoil.setProgress(getEspValue("RecoilAim",0));
        final TextView setrecoil = mainView.findViewById(R.id.intrecoil);
        setrecoil.setText(String.valueOf(getEspValue("RecoilAim",0)));
        recoil(Recoil.getProgress());
        Recoil.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override
                public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                    recoil(Recoil.getProgress());
                    String a = String.valueOf(Recoil.getProgress());
                    setrecoil.setText(a);
                    setEspValue("RecoilAim",i);
                }

                @Override
                public void onStartTrackingTouch(SeekBar seekBar) {

                }

                @Override
                public void onStopTrackingTouch(SeekBar seekBar) {

                }
            });

        final SeekBar bulletspeed = mainView.findViewById(R.id.speedbullet);
        bulletspeed.setProgress(getEspValue("BulletAim",0));
        final TextView setbulletspeed = mainView.findViewById(R.id.intbullet);
        setbulletspeed.setText(String.valueOf(getEspValue("BulletAim",0)));
        Bulletspeed(bulletspeed.getProgress());
        bulletspeed.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override
                public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                    Bulletspeed(bulletspeed.getProgress());
                    String a = String.valueOf(bulletspeed.getProgress());
                    setbulletspeed.setText(a);
                    setEspValue("BulletAim",i);
                }

                @Override
                public void onStartTrackingTouch(SeekBar seekBar) {

                }

                @Override
                public void onStopTrackingTouch(SeekBar seekBar) {

                }
            });

        final ToggleButton LogoBypassv2 = mainView.findViewById(R.id.LogoBypassv2);
        LogoBypassv2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                    if (b){
					
						Exec("THUNDER.xml","𝙡𝙤𝙜𝙤 𝙗𝙮𝙥𝙖𝙨𝙨 𝙖𝙥𝙥𝙡𝙮 𝙨𝙪𝙘𝙘𝙚𝙨𝙨𝙛𝙪𝙡");
						
					    Toast.makeText(MenuFloatingView.this, "𝙡𝙤𝙜𝙤2𝙗𝙮𝙥𝙖𝙨𝙨 𝙖𝙥𝙥𝙡𝙮 𝙨𝙪𝙘𝙘𝙚𝙨𝙨𝙛𝙪𝙡", Toast.LENGTH_SHORT).show();					
                                                
                        LogoBypassv2.setTextColor(Color.parseColor("#ffffff"));
                    } else {
                        Toast.makeText(MenuFloatingView.this, "Don't worry, your anti-ban is still active", Toast.LENGTH_SHORT).show();
                        LogoBypassv2.setTextColor(Color.parseColor("#000000"));
                    }
                }
            });
	
        final ToggleButton LobbyBypaas = mainView.findViewById(R.id.LobbyBypaas);
        LobbyBypaas.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                    if (b){
                        Exec("/THUNDER2.xml","𝙡𝙤𝙜𝙤 𝙗𝙮𝙥𝙖𝙨𝙨 𝙖𝙥𝙥𝙡𝙮 𝙨𝙪𝙘𝙘𝙚𝙨𝙨𝙛𝙪𝙡");
						Toast.makeText(MenuFloatingView.this, "𝙡𝙤𝙜𝙤 𝙗𝙮𝙥𝙖𝙨𝙨 𝙖𝙥𝙥𝙡𝙮 𝙨𝙪𝙘𝙘𝙚𝙨𝙨𝙛𝙪𝙡", Toast.LENGTH_SHORT).show();					
						
                        LobbyBypaas.setTextColor(Color.parseColor("#ffffff"));
                    } else {
                        Toast.makeText(MenuFloatingView.this, "", Toast.LENGTH_SHORT).show();
                        LobbyBypaas.setTextColor(Color.parseColor("#000000"));
                    }
                }
            });
		final ToggleButton LogoBypass = mainView.findViewById(R.id.LogoBypass);
        LogoBypass.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                    if (b){
                        Exec("/THUNDER3.xml","Lobby Protection Actived");
						Toast.makeText(MenuFloatingView.this, "𝙇𝙤𝙗𝙗𝙮 𝙗𝙮𝙥𝙖𝙨𝙨3 𝙖𝙥𝙥𝙡𝙮 𝙨𝙪𝙘𝙘𝙚𝙨𝙨𝙛𝙪𝙡", Toast.LENGTH_SHORT).show();
                        LogoBypass.setTextColor(Color.parseColor("#ffffff"));
                    } else {
                        Toast.makeText(MenuFloatingView.this, "𝙇𝙤𝙗𝙗𝙮 𝙗𝙮𝙥𝙖𝙨𝙨3 𝙖𝙥𝙥𝙡𝙮 𝙨𝙪𝙘𝙘𝙚𝙨𝙨𝙛𝙪𝙡", Toast.LENGTH_SHORT).show();
                        LogoBypass.setTextColor(Color.parseColor("#000000"));
                    }
                }
            });
            
        final ToggleButton isSmall = mainView.findViewById(R.id.isSmallCross);
        fitsdk(isSmall,2);
        final ToggleButton isAimLock = mainView.findViewById(R.id.isAimlock);
        fitsdk(isAimLock,3);
        
        
    }


    void initsetting() {
        
        
        final TextView isAlertSquare = mainView.findViewById(R.id.isAlertSquare);
        final TextView isAlertCircle = mainView.findViewById(R.id.isAlertCircle);
        isAlertSquare.setBackgroundResource(getEspValue("BgAlertSquare", R.drawable.bgfituron));
        isAlertCircle.setBackgroundResource(getEspValue("BgAlertCircle", R.drawable.bgfituroff));
        setAlertType(getEspValue("AlertType",1));
        isAlertSquare.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isAlertSquare.setBackgroundResource(R.drawable.bgfituron);
                    isAlertCircle.setBackgroundResource(R.drawable.bgfituroff);
                    setEspValue("BgAlertSquare", R.drawable.bgfituron);
                    setEspValue("BgAlertCircle", R.drawable.bgfituroff);
                    setEspValue("AlertType", 1);
                    setAlertType(1);

                }
            });
        isAlertCircle.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isAlertSquare.setBackgroundResource(R.drawable.bgfituroff);
                    isAlertCircle.setBackgroundResource(R.drawable.bgfituron);
                    setEspValue("BgAlertSquare", R.drawable.bgfituroff);
                    setEspValue("BgAlertCircle", R.drawable.bgfituron);
                    setEspValue("AlertType", 2);
                    setAlertType(2);
                }
            });
        
        
        final TextView isicon = mainView.findViewById(R.id.isIcon);
        final TextView istext = mainView.findViewById(R.id.isText);
        final TextView isBothItem = mainView.findViewById(R.id.isBothItem);
        isicon.setBackgroundResource(getEspValue("bgIsIcon",R.drawable.bgfituroff));
        istext.setBackgroundResource(getEspValue("bgIstext",R.drawable.bgfituron));
        isBothItem.setBackgroundResource(getEspValue("bgIsIconTex",R.drawable.bgfituroff));
        getConfigitem("Text Distance",true);
        getConfigitem("Icon Distance",false);
        getConfigitem("Icon Text Distance",false);
        isicon.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isicon.setBackgroundResource(R.drawable.bgfituron);
                    istext.setBackgroundResource(R.drawable.bgfituroff);
                    isBothItem.setBackgroundResource(R.drawable.bgfituroff);
                    setEspValue("bgIsIcon", R.drawable.bgfituron);
                    setEspValue("bgIstext", R.drawable.bgfituroff);
                    setEspValue("bgIsIconTex", R.drawable.bgfituroff);
                    getConfigitem("Text Distance",false);
                    getConfigitem("Icon Distance",true);
                    getConfigitem("Icon Text Distance",false);
                    setConfigitem("Text Distance",false);
                    setConfigitem("Icon Distance",true);
                    setConfigitem("Icon Text Distance",false);
                }
            });
        istext.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isicon.setBackgroundResource(R.drawable.bgfituroff);
                    istext.setBackgroundResource(R.drawable.bgfituron);
                    isBothItem.setBackgroundResource(R.drawable.bgfituroff);
                    setEspValue("bgIsIcon", R.drawable.bgfituroff);
                    setEspValue("bgIstext", R.drawable.bgfituron);
                    setEspValue("bgIsIconTex", R.drawable.bgfituroff);
                    getConfigitem("Text Distance",true);
                    getConfigitem("Icon Distance",false);
                    getConfigitem("Icon Text Distance",false);
                    setConfigitem("Text Distance",true);
                    setConfigitem("Icon Distance",false);
                    setConfigitem("Icon Text Distance",false);

                }
            });
        isBothItem.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isicon.setBackgroundResource(R.drawable.bgfituroff);
                    istext.setBackgroundResource(R.drawable.bgfituroff);
                    isBothItem.setBackgroundResource(R.drawable.bgfituron);
                    setEspValue("bgIsIcon", R.drawable.bgfituroff);
                    setEspValue("bgIstext", R.drawable.bgfituroff);
                    setEspValue("bgIsIconTex", R.drawable.bgfituron);
                    getConfigitem("Text Distance",false);
                    getConfigitem("Icon Distance",false);
                    getConfigitem("Icon Text Distance",true);
                    setConfigitem("Text Distance",false);
                    setConfigitem("Icon Distance",false);
                    setConfigitem("Icon Text Distance",true);
                }
            });
        
            
        final TextView isIconCount = mainView.findViewById(R.id.isIconCount);
        final TextView isLinearCount = mainView.findViewById(R.id.isLinearCount);
        final TextView isGraphicCount = mainView.findViewById(R.id.isGraphicCount);
        final TextView isGraphicCountv2 = mainView.findViewById(R.id.isGraphicCountv2);

        isIconCount.setBackgroundResource(getEspValue("bgIconCount", R.drawable.bgfituron));
        isLinearCount.setBackgroundResource(getEspValue("bgLinearCount", R.drawable.bgfituroff));
        isGraphicCount.setBackgroundResource(getEspValue("bgGraphicCount", R.drawable.bgfituroff));
        isGraphicCountv2.setBackgroundResource(getEspValue("bgGraphicCountV2", R.drawable.bgfituroff));
        setCountType(getEspValue("CountStyle",1));
        isIconCount.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isIconCount.setBackgroundResource(R.drawable.bgfituron);
                    isLinearCount.setBackgroundResource(R.drawable.bgfituroff);
                    isGraphicCount.setBackgroundResource(R.drawable.bgfituroff);
                    isGraphicCountv2.setBackgroundResource(R.drawable.bgfituroff);
                    setEspValue("bgIconCount", R.drawable.bgfituron);
                    setEspValue("bgLinearCount", R.drawable.bgfituroff);
                    setEspValue("bgGraphicCount", R.drawable.bgfituroff);
                    setEspValue("bgGraphicCountV2", R.drawable.bgfituroff);
                    setCountType(1);
                    setEspValue("CountStyle",1);
                }
            });
        isLinearCount.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isIconCount.setBackgroundResource(R.drawable.bgfituroff);
                    isLinearCount.setBackgroundResource(R.drawable.bgfituron);
                    isGraphicCount.setBackgroundResource(R.drawable.bgfituroff);
                    isGraphicCountv2.setBackgroundResource(R.drawable.bgfituroff);
                    setEspValue("bgIconCount", R.drawable.bgfituroff);
                    setEspValue("bgLinearCount", R.drawable.bgfituron);
                    setEspValue("bgGraphicCount", R.drawable.bgfituroff);
                    setEspValue("bgGraphicCountV2", R.drawable.bgfituroff);
                    setCountType(2);
                    setEspValue("CountStyle",2);
                }
            });

        isGraphicCount.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isIconCount.setBackgroundResource(R.drawable.bgfituroff);
                    isLinearCount.setBackgroundResource(R.drawable.bgfituroff);
                    isGraphicCount.setBackgroundResource(R.drawable.bgfituron);
                    isGraphicCountv2.setBackgroundResource(R.drawable.bgfituroff);
                    setEspValue("bgIconCount", R.drawable.bgfituroff);
                    setEspValue("bgLinearCount", R.drawable.bgfituroff);
                    setEspValue("bgGraphicCount", R.drawable.bgfituron);
                    setEspValue("bgGraphicCountV2", R.drawable.bgfituroff);
                    setCountType(3);
                    setEspValue("CountStyle",3);
                }
            });
        isGraphicCountv2.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isIconCount.setBackgroundResource(R.drawable.bgfituroff);
                    isLinearCount.setBackgroundResource(R.drawable.bgfituroff);
                    isGraphicCount.setBackgroundResource(R.drawable.bgfituroff);
                    isGraphicCountv2.setBackgroundResource(R.drawable.bgfituron);
                    setEspValue("bgIconCount", R.drawable.bgfituroff);
                    setEspValue("bgLinearCount", R.drawable.bgfituroff);
                    setEspValue("bgGraphicCount", R.drawable.bgfituroff);
                    setEspValue("bgGraphicCountV2", R.drawable.bgfituron);
                    setCountType(4);
                    setEspValue("CountStyle",4);
                }
            });





        final TextView isThick = mainView.findViewById(R.id.isThick);
        final TextView isThin = mainView.findViewById(R.id.isThint);
        isThick.setBackgroundResource(getEspValue("BgThik", R.drawable.bgfituron));
        isThin.setBackgroundResource(getEspValue("BgThin", R.drawable.bgfituroff));
        setHealthType(getEspValue("HealthStyle",1));
        isThick.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isThick.setBackgroundResource(R.drawable.bgfituron);
                    isThin.setBackgroundResource(R.drawable.bgfituroff);
                    setEspValue("BgThik", R.drawable.bgfituron);
                    setEspValue("BgThin", R.drawable.bgfituroff);
                    setEspValue("HealthStyle", 1);
                    setHealthType(1);

                }
            });
        isThin.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isThick.setBackgroundResource(R.drawable.bgfituroff);
                    isThin.setBackgroundResource(R.drawable.bgfituron);
                    setEspValue("BgThik", R.drawable.bgfituroff);
                    setEspValue("BgThin", R.drawable.bgfituron);
                    setEspValue("HealthStyle", 2);
                    setHealthType(2);
                }
            });




        final TextView isStrokeBox = mainView.findViewById(R.id.isStokeBox);
        final TextView isFilledBox = mainView.findViewById(R.id.isFilledBox);
        final TextView isLBox = mainView.findViewById(R.id.isLBox);
        final TextView isLFilled = mainView.findViewById(R.id.isLFilled);

        isStrokeBox.setBackgroundResource(getEspValue("bgStroke", R.drawable.bgfituron));
        isFilledBox.setBackgroundResource(getEspValue("bgFilled", R.drawable.bgfituroff));
        isLBox.setBackgroundResource(getEspValue("bgLStroke", R.drawable.bgfituroff));
        isLFilled.setBackgroundResource(getEspValue("bgLFilled", R.drawable.bgfituroff));


        setBoxType(getEspValue("BoxStyle", 1));
        isStrokeBox.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isStrokeBox.setBackgroundResource(R.drawable.bgfituron);
                    isFilledBox.setBackgroundResource(R.drawable.bgfituroff);
                    isLBox.setBackgroundResource(R.drawable.bgfituroff);
                    isLFilled.setBackgroundResource(R.drawable.bgfituroff);
                    setEspValue("bgStroke", R.drawable.bgfituron);
                    setEspValue("bgFilled", R.drawable.bgfituroff);
                    setEspValue("bgLStroke", R.drawable.bgfituroff);
                    setEspValue("bgLFilled", R.drawable.bgfituroff);
                    setEspValue("BoxStyle", 1);
                    setBoxType(1);
                }
            });
        isFilledBox.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isStrokeBox.setBackgroundResource(R.drawable.bgfituroff);
                    isFilledBox.setBackgroundResource(R.drawable.bgfituron);
                    isLBox.setBackgroundResource(R.drawable.bgfituroff);
                    isLFilled.setBackgroundResource(R.drawable.bgfituroff);
                    setEspValue("bgStroke", R.drawable.bgfituroff);
                    setEspValue("bgFilled", R.drawable.bgfituron);
                    setEspValue("bgLStroke", R.drawable.bgfituroff);
                    setEspValue("bgLFilled", R.drawable.bgfituroff);
                    setEspValue("BoxStyle", 2);
                    setBoxType(2);
                }
            });

        isLBox.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isStrokeBox.setBackgroundResource(R.drawable.bgfituroff);
                    isFilledBox.setBackgroundResource(R.drawable.bgfituroff);
                    isLBox.setBackgroundResource(R.drawable.bgfituron);
                    isLFilled.setBackgroundResource(R.drawable.bgfituroff);
                    setEspValue("bgStroke", R.drawable.bgfituroff);
                    setEspValue("bgFilled", R.drawable.bgfituroff);
                    setEspValue("bgLStroke", R.drawable.bgfituron);
                    setEspValue("bgLFilled", R.drawable.bgfituroff);
                    setEspValue("BoxStyle", 3);
                    setBoxType(3);
                }
            });
        isLFilled.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isStrokeBox.setBackgroundResource(R.drawable.bgfituroff);
                    isFilledBox.setBackgroundResource(R.drawable.bgfituroff);
                    isLBox.setBackgroundResource(R.drawable.bgfituroff);
                    isLFilled.setBackgroundResource(R.drawable.bgfituron);
                    setEspValue("bgStroke", R.drawable.bgfituroff);
                    setEspValue("bgFilled", R.drawable.bgfituroff);
                    setEspValue("bgLStroke", R.drawable.bgfituroff);
                    setEspValue("bgLFilled", R.drawable.bgfituron);
                    setEspValue("BoxStyle", 4);
                    setBoxType(4);
                }
            });


        final TextView isTopLine = mainView.findViewById(R.id.isTopLine);
        final TextView isCenterLine = mainView.findViewById(R.id.isCenterLine);
        final TextView isBottomLine = mainView.findViewById(R.id.isBottomLine);
        isTopLine.setBackgroundResource(getEspValue("BgTop", R.drawable.bgfituron));
        isCenterLine.setBackgroundResource(getEspValue("BgCenter", R.drawable.bgfituroff));
        isBottomLine.setBackgroundResource(getEspValue("BgBottom", R.drawable.bgfituroff));
        setPositionLine(getEspValue("PosLine", 1));
        isTopLine.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isTopLine.setBackgroundResource(R.drawable.bgfituron);
                    isCenterLine.setBackgroundResource(R.drawable.bgfituroff);
                    isBottomLine.setBackgroundResource(R.drawable.bgfituroff);
                    setEspValue("BgTop", R.drawable.bgfituron);
                    setEspValue("BgCenter", R.drawable.bgfituroff);
                    setEspValue("BgBottom", R.drawable.bgfituroff);
                    setEspValue("PosLine", 1);
                    setPositionLine(1);
                }
            });
        isCenterLine.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isTopLine.setBackgroundResource(R.drawable.bgfituroff);
                    isCenterLine.setBackgroundResource(R.drawable.bgfituron);
                    isBottomLine.setBackgroundResource(R.drawable.bgfituroff);
                    setEspValue("BgTop", R.drawable.bgfituroff);
                    setEspValue("BgCenter", R.drawable.bgfituron);
                    setEspValue("BgBottom", R.drawable.bgfituroff);
                    setPositionLine(2);
                    setEspValue("PosLine", 2);
                }
            });

        isBottomLine.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    isTopLine.setBackgroundResource(R.drawable.bgfituroff);
                    isCenterLine.setBackgroundResource(R.drawable.bgfituroff);
                    isBottomLine.setBackgroundResource(R.drawable.bgfituron);
                    setEspValue("BgTop", R.drawable.bgfituroff);
                    setEspValue("BgCenter", R.drawable.bgfituroff);
                    setEspValue("BgBottom", R.drawable.bgfituron);
                    setPositionLine(3);
                    setEspValue("PosLine", 3);
                }
            });



        final SeekBar isLineThick = mainView.findViewById(R.id.isLineThick);
        final TextView isLineText = mainView.findViewById(R.id.intLinethicnes);
        isLineThick.setProgress(getEspValue("StrokeLine", 1));
        setlinethicknes(isLineThick.getProgress());
        isLineText.setText(String.valueOf(isLineThick.getProgress()));
        isLineThick.setOnSeekBarChangeListener(new OnSeekBarChangeListener(){
                @Override
                public void onProgressChanged(SeekBar p1, int p2, boolean p3) {
                    isLineText.setText(String.valueOf(p2));
                    setEspValue("StrokeLine", p2);
                    setlinethicknes(p2);

                }

                @Override
                public void onStartTrackingTouch(SeekBar p1) {
                }

                @Override
                public void onStopTrackingTouch(SeekBar p1) {
                }
            });

        final SeekBar isBoxThicknes = mainView.findViewById(R.id.isBoxThicnes);
        final TextView isBoxText = mainView.findViewById(R.id.intBoxthicnes);
        isBoxThicknes.setProgress(getEspValue("StrokeBox", 1));
        setboxthicknes(isBoxThicknes.getProgress());
        isBoxText.setText(String.valueOf(isBoxThicknes.getProgress()));
        isBoxThicknes.setOnSeekBarChangeListener(new OnSeekBarChangeListener(){
                @Override
                public void onProgressChanged(SeekBar p1, int p2, boolean p3) {
                    isBoxText.setText(String.valueOf(p2));
                    setEspValue("StrokeBox", p2);
                    setboxthicknes(p2);
                }

                @Override
                public void onStartTrackingTouch(SeekBar p1) {
                }

                @Override
                public void onStopTrackingTouch(SeekBar p1) {
                }
            });

        final SeekBar iskeletonthicnes = mainView.findViewById(R.id.iskeletonthicnes);
        final TextView intSkeletonthicnes = mainView.findViewById(R.id.intSkeletonthicnes);
        iskeletonthicnes.setProgress(getEspValue("StrokeSkelton", 1));
        setskelthicknes(iskeletonthicnes.getProgress());
        intSkeletonthicnes.setText(String.valueOf(iskeletonthicnes.getProgress()));
        iskeletonthicnes.setOnSeekBarChangeListener(new OnSeekBarChangeListener(){
                @Override
                public void onProgressChanged(SeekBar p1, int p2, boolean p3) {
                    intSkeletonthicnes.setText(String.valueOf(p2));
                    setEspValue("StrokeSkelton", p2);
                    setskelthicknes(p2);
                }

                @Override
                public void onStartTrackingTouch(SeekBar p1) {
                }

                @Override
                public void onStopTrackingTouch(SeekBar p1) {
                }
            });
        final LinearLayout btnheadpick = mainView.findViewById(R.id.btn_head_pick);
        final RelativeLayout layheadpick = mainView.findViewById(R.id.lay_head_pick);
        final ColorPickerView headcolorpick = mainView.findViewById(R.id.color_head_picker);
        int cccc = getEspValue("clrHeaf", -65536);
        headcolorpick.setColor(cccc,true);
        setSkelColor(Color.alpha(cccc),Color.red(cccc),Color.green(cccc),Color.blue(cccc));
        btnheadpick.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    if(chekhead == 1){
                        layheadpick.setVisibility(View.VISIBLE);
                        chekhead = 2;
                    } else if(chekhead == 2) {
                        layheadpick.setVisibility(View.GONE);
                        chekhead = 1;
                    }

                }
            });
        headcolorpick.addOnColorChangedListener(new OnColorChangedListener(){
                @Override
                public void onColorChanged(int p1) {
                    setEspValue("clrHead",p1);
                    setHeadColor(Color.alpha(p1),Color.red(p1),Color.green(p1),Color.blue(p1));
                }
            });
            
            
        final LinearLayout btnskelpick = mainView.findViewById(R.id.btn_skel_pick);
        final RelativeLayout layskelpick = mainView.findViewById(R.id.lay_skel_pick);
        final ColorPickerView skelcolorpick = mainView.findViewById(R.id.color_skel_picker);
        int ccc = getEspValue("clrSkel", -65536);
        skelcolorpick.setColor(ccc,true);
        setSkelColor(Color.alpha(ccc),Color.red(ccc),Color.green(ccc),Color.blue(ccc));
        btnskelpick.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    if(chekskel == 1){
                        layskelpick.setVisibility(View.VISIBLE);
                        chekskel = 2;
                    } else if(chekskel == 2) {
                        layskelpick.setVisibility(View.GONE);
                        chekskel = 1;
                    }

                }
            });
        skelcolorpick.addOnColorChangedListener(new OnColorChangedListener(){
                @Override
                public void onColorChanged(int p1) {
                    setEspValue("clrSkel",p1);
                    setSkelColor(Color.alpha(p1),Color.red(p1),Color.green(p1),Color.blue(p1));
                }
            });
            
            
            
        final LinearLayout btnBoxPicker = mainView.findViewById(R.id.btn_box_pick);
        final RelativeLayout layboxpick = mainView.findViewById(R.id.lay_box_pick);
        final ColorPickerView boxcolorpick = mainView.findViewById(R.id.color_box_picker);
        int cc = getEspValue("clrBox", -65536);
        boxcolorpick.setColor(cc,true);
        setBoxColor(Color.alpha(cc),Color.red(cc),Color.green(cc),Color.blue(cc));
        btnBoxPicker.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    if(chekbox == 1){
                        layboxpick.setVisibility(View.VISIBLE);
                        chekbox = 2;
                    } else if(chekbox == 2) {
                        layboxpick.setVisibility(View.GONE);
                        chekbox = 1;
                    }

                }
            });
        boxcolorpick.addOnColorChangedListener(new OnColorChangedListener(){
                @Override
                public void onColorChanged(int p1) {
                    setEspValue("clrBox",p1);
                    setBoxColor(Color.alpha(p1),Color.red(p1),Color.green(p1),Color.blue(p1));
                }
            });
            

        final LinearLayout btnLinePicker = mainView.findViewById(R.id.colorLinePicker);
        final RelativeLayout linepick = mainView.findViewById(R.id.lay_line_pick);
        final ColorPickerView linecolorpick = mainView.findViewById(R.id.color_line_picker);
        int c = getEspValue("clrLine", -65536);
        setLineColor(Color.alpha(c),Color.red(c),Color.green(c),Color.blue(c));
        linecolorpick.setColor(c,true);
        linecolorpick.addOnColorChangedListener(new OnColorChangedListener(){
                @Override
                public void onColorChanged(int p1) {
                    setEspValue("clrLine",p1);
                    setLineColor(Color.alpha(p1),Color.red(p1),Color.green(p1),Color.blue(p1));
                }
            });
        btnLinePicker.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    if(check == 1){
                        linepick.setVisibility(View.VISIBLE);
                       check = 2;
                    } else if(check == 2) {
                        linepick.setVisibility(View.GONE);
                        check = 1;
                    }
                    
                }
            });


    }
    int check = 1;
    int chekbox= 1;
    int chekskel = 1;
    int chekhead = 1;


}


    



class SingleTapConfirm extends GestureDetector.SimpleOnGestureListener {

    @Override
    public boolean onSingleTapUp(MotionEvent event) {
        return true;
    }
}

