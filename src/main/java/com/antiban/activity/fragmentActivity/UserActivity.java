package com.antiban.activity.fragmentActivity;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import static com.antiban.activity.fragmentActivity.HomeActivity.TimeExpired;
import com.antiban.activity.R;
import android.support.v4.app.Fragment;
import android.os.Handler;
import java.text.SimpleDateFormat;
import java.util.Date;
import android.widget.TextView;
import com.antiban.activity.LoginActivity;
import android.support.v7.widget.CardView;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;


public class UserActivity extends Fragment {

    View fragguser;
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) { fragguser = inflater.inflate(R.layout.fragment_user, container, false);
CalenderAndUser();
DeviceInformation();
SosialMedia();
        return fragguser;

    }
    
    private void CalenderAndUser(){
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
                        TextView Datetimer = fragguser.findViewById(R.id.datetime);
                        if (days > 0 & hours > 0 & minutes > 0 & seconds > 0){
                            Datetimer.setText(String.format("%02d", days) + "/" + String.format("%02d", hours) + "/" + String.format("%02d", minutes) + "/" + String.format("%02d", seconds));
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
        handler.postDelayed(runnable, 0);

        TextView userkey = fragguser.findViewById(R.id.userkey);
        userkey.setText(LoginActivity.USERKEY);
    }

    private void DeviceInformation(){
        TextView android = fragguser.findViewById(R.id.androidversion);
        TextView device = fragguser.findViewById(R.id.devicename);

        android.setText(Build.VERSION.RELEASE);
        device.setText(Settings.Global.getString(getActivity().getContentResolver(), "device_name"));
    }

    private void SosialMedia(){
        CardView owner = fragguser.findViewById(R.id.ownertele);
        CardView chanel = fragguser.findViewById(R.id.chaneltele);

        owner.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    intent.setData(Uri.parse(LoginActivity.a[0]));
                    startActivity(intent);
                }
            });

        chanel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    intent.setData(Uri.parse(LoginActivity.a[1]));
                    startActivity(intent);
                }
            });

    }
    

}


