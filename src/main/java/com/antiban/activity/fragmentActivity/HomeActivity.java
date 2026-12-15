package com.antiban.activity.fragmentActivity;

import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.view.View;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;



import com.ToxicBakery.viewpager.transforms.DefaultTransformer;
import com.antiban.activity.R;
import com.antiban.activity.image.xdirs;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.CardView;
import com.antiban.activity.drawing.MenuFloatingView;
import java.text.SimpleDateFormat;
import java.util.Date;
import com.antiban.activity.drawing.Overlay;
import com.suke.widget.SwitchButton;
import java.io.File;
import java.io.InputStream;
import java.io.FileOutputStream;
import android.util.Log;
import java.io.IOException;
import android.support.v4.widget.CompoundButtonCompat;
import butterknife.OnCheckedChanged;
import android.widget.CompoundButton;

public class HomeActivity extends Fragment {
	
	View fraghome;
	private ViewPager viewPagerMain;
	private CardView bgl,bkr,bvn,btw,bindia,openmenu;
	private LinearLayout b32,b64;
	private int startmenu = 1;
	private SwitchButton antiban1,antiban2;
	private int antiban = 1;
	AlertDialog alert;
    public static native String EXP();
    public static String TimeExpired;

	private TextView openhack;

	public View onCreateView(LayoutInflater inflater, ViewGroup container,
							 Bundle savedInstanceState) { fraghome = inflater.inflate(R.layout.fragment_home, container, false);
		Init();
		BitVersion();
		OpenMenu();
        TimerGetLogin();
        return fraghome;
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

	private void Init(){
        
        
		 viewPagerMain = fraghome.findViewById(R.id.viewpagerimg);
		 bgl = fraghome.findViewById(R.id.buletgl);
		 bkr = fraghome.findViewById(R.id.buletkr);
		 btw = fraghome.findViewById(R.id.bulettw);
		 bvn = fraghome.findViewById(R.id.buletvn);
		 bindia = fraghome.findViewById(R.id.buletbgmi);
	     antiban1 = fraghome.findViewById(R.id.antiban1);
		 antiban2 = fraghome.findViewById(R.id.antiban2);

		 
		antiban1.setOnCheckedChangeListener(new SwitchButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(SwitchButton compoundButton, boolean b) {
                    if(b) {
						if (antiban == 1) {
							loding(1000);
							Execute("su -c chmod 777 /data/data/com.youtube.clone/gl.sh");
							ExecuteElf("su -c chmod 777 /data/data/com.youtube.clone/gl.sh");
							Execute("su -c /data/data/com.youtube.clone/gl.sh");
							ExecuteElf("su -c /data/data/com.youtube.clone/gl.sh");
							Toast.makeText(getActivity(),"BYPASS DOWNLOADED" + Integer.toString(antiban),Toast.LENGTH_SHORT).show();
						} else if (antiban == 2){
							Execute("su -c chmod 777 /data/data/com.youtube.clone/kr.sh");
							ExecuteElf("su -c chmod 777 /data/data/com.youtube.clone/kr.sh");
							Execute("su -c /data/data/com.youtube.clone/kr.sh");
							ExecuteElf("su -c /data/data/com.youtube.clone/kr.sh");
							loding(1000);
							Toast.makeText(getActivity(),"Korea ACTIVED" + Integer.toString(antiban),Toast.LENGTH_SHORT).show();
						} else if (antiban == 3){
							loding(1000);
							Execute("su -c chmod 777 /data/data/com.youtube.clone/tw.sh");
							ExecuteElf("su -c chmod 777 /data/data/com.youtube.clone/tw.sh");
							Execute("su -c /data/data/com.youtube.clone/vn.sh");
							ExecuteElf("su -c /data/data/com.youtube.clone/vn.sh");
							Toast.makeText(getActivity(),"Taiwan ACTIVED" + Integer.toString(antiban),Toast.LENGTH_SHORT).show();
						}else if (antiban == 4){
							loding(1000);
							Execute("su -c chmod 777 /data/data/com.youtube.clone/vn.sh");
							ExecuteElf("su -c chmod 777 /data/data/com.youtube.clone/vn.sh");
							Execute("su -c /data/data/com.youtube.clone/vn.sh");
							ExecuteElf("su -c /data/data/com.youtube.clone/vn.sh");
							Toast.makeText(getActivity(),"Vietnam ACTIVED" + Integer.toString(antiban),Toast.LENGTH_SHORT).show();
						}
					} else {
						loding(2000);
						Toast.makeText(getActivity(),"Protection Actived" + Integer.toString(antiban),Toast.LENGTH_SHORT).show();
					}
                }
            });
		
		
		 
        

		 xdirs adapter = new xdirs(getActivity());
		viewPagerMain.addOnPageChangeListener(new ViewPager.OnPageChangeListener(){
			@Override
			public void onPageScrolled(int p1, float p2, int p3) {
			}

			@Override
			public void onPageSelected(int p1) {
				if (p1 == 0){
					Buletan(1.0F,0.4F,0.4F,0.4F,0.4F);
					antiban = 1;
				} else if (p1 == 1){
					Buletan(0.4F,1.0F,0.4F,0.4F,0.4F);
					antiban = 2;
				}else if (p1 == 2){
					Buletan(0.4F,0.4F,1.0F,0.4F,0.4F);
					antiban = 3;
				}else if (p1 == 3){
					Buletan(0.4F,0.4F,0.4F,1.0F,0.4F);
					antiban = 4;
				}else if (p1 == 4){
					Buletan(0.4F,0.4F,0.4F,0.4F,1.0F);
					antiban = 5;
				}
			}

			@Override
			public void onPageScrollStateChanged(int p1) {
			}
		});
		viewPagerMain.setAdapter(adapter);
		viewPagerMain.setPageTransformer(true,new DefaultTransformer());
	}


	private void Buletan(float a,float b,float c,float d,float e){
		bgl.setAlpha(a);
		bkr.setAlpha(b);
		bvn.setAlpha(c);
		btw.setAlpha(d);
		bindia.setAlpha(e);
	}


	void startPatcher() {
		if (Build.VERSION.SDK_INT >= 23 && !Settings.canDrawOverlays(getActivity())) {
			Intent intent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" +getActivity().getPackageName()));
			startActivityForResult(intent, 123);
		} else {
			startFloater();
		}
	}
	private void startFloater() {
		if (!isServiceRunning()) {
			getActivity().startService(new Intent(getActivity(), MenuFloatingView.class));
			Execute("/THUNDER.xml");
			Execute("/THUNDER2.xml");
			Execute("/THUNDER3.xml");
		}else {
			Toast.makeText(getActivity(), "Injector Already Running!", Toast.LENGTH_SHORT).show();
		}
	}
	private boolean isServiceRunning() {
		ActivityManager manager = (ActivityManager)getActivity().getSystemService(Context.ACTIVITY_SERVICE);
		if (manager != null) {
			for (ActivityManager.RunningServiceInfo service : manager.getRunningServices(Integer.MAX_VALUE)) {
				if (MenuFloatingView.class.getName().equals(service.service.getClassName())) {
					return true;
				}
			}
		}
		return false;
	}

	private void OpenMenu(){
		openmenu = fraghome.findViewById(R.id.openhack);
		openhack = fraghome.findViewById(R.id.textopenmenu);
		openmenu.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				if (startmenu == 1){
					startPatcher();
					startmenu = 2;
					openhack.setText("Stop Menu");
				} else if (startmenu == 2){
					getActivity().stopService(new Intent(getActivity(),MenuFloatingView.class));
                    getActivity().stopService(new Intent(getActivity(),Overlay.class));
					startmenu = 1;
					openhack.setText("Start Menu");
					Execute("/THUNDER.xml");
                    Execute("/THUNDER2.xml");
					Execute("/THUNDER3.xml");
					
				}
			}
		});
	}

	
	
	private boolean MoveAssets(String outPath, String fileName) throws IOException {
		File file = new File(outPath);
		if (!file.exists()) {
			if (!file.mkdirs()) {
				Log.e("--Method--", "copyAssetsSingleFile: cannot create directory.");
				return false;
			}
		}
		try {
			InputStream inputStream = getActivity().getAssets().open(fileName);
			File outFile = new File(file, fileName);
			FileOutputStream fileOutputStream = new FileOutputStream(outFile);
			byte[] buffer = new byte[1024];
			int byteRead;
			while (-1 != (byteRead = inputStream.read(buffer))) {
				fileOutputStream.write(buffer, 0, byteRead);
			}
			inputStream.close();
			fileOutputStream.flush();
			fileOutputStream.close();
			return true;
		} catch (IOException e) {
			e.printStackTrace();
			return false;
		}

	}
	public void Execute(String path) {
		try {
			ExecuteElf("chmod 777 " + getActivity().getFilesDir() + path);//VIRTUAL
			ExecuteElf(getActivity().getFilesDir() + path);
			ExecuteElf("su -c chmod 777 " + getActivity().getFilesDir() + path);//ROOT
			ExecuteElf("su -c " + getActivity().getFilesDir() + path);
		} catch (Exception e) {
		}
	}

	private void ExecuteElf(String shell) {
		try {
			Runtime.getRuntime().exec(shell, null, null);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void BitVersion(){
		b64 = fraghome.findViewById(R.id.b64);
		b32 = fraghome.findViewById(R.id.b32);

		b64.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				b64.setBackgroundResource(R.drawable.gradientred);
				b32.setBackgroundResource(R.drawable.buttonnav);
			}
		});

		b32.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				b32.setBackgroundResource(R.drawable.gradientred);
				b64.setBackgroundResource(R.drawable.buttonnav);
			}
		});
	}

    private void TimerGetLogin(){
        TimeExpired = EXP();
        final Handler handler = new Handler();
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                try {
                    handler.postDelayed(this, 1000);
                    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    Date expiryDate = dateFormat.parse(TimeExpired);
                    long now = System.currentTimeMillis();
                    long distance = expiryDate.getTime() - now;
                    long days = distance / (24 * 60 * 60 * 1000);
                    long hours = distance / (60 * 60 * 1000) % 24;
                    long minutes = distance / (60 * 1000) % 60;
                    long seconds = distance / 1000 % 60;
                    if (distance < 0) {
                    } else {
                        TextView Hari = fraghome.findViewById(R.id.tv_d);
                        TextView Jam = fraghome.findViewById(R.id.tv_h);
                        TextView Menit = fraghome.findViewById(R.id.tv_m);
                        TextView Detik = fraghome.findViewById(R.id.tv_s);
                        if (days > 0) {
                            Hari.setText(" " + String.format("%02d", days));
                        }
                        if (hours > 0) {
                            Jam.setText(" " + String.format("%02d", hours));
                        }
                        if (minutes > 0) {
                            Menit.setText(" " + String.format("%02d", minutes));
                        }
                        if (seconds > 0) {
                            Detik.setText(" " + String.format("%02d", seconds));
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
        handler.postDelayed(runnable, 0);
    }
    

    
}
