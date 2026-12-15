package com.antiban.activity;
 
import android.os.Bundle;
import com.antiban.activity.fragmentActivity.HomeActivity;
import com.antiban.activity.fragmentActivity.DonwloadActivity;
import com.antiban.activity.fragmentActivity.UserActivity;
import com.antiban.activity.fragmentActivity.ToolActivity;

import com.ToxicBakery.viewpager.transforms.AccordionTransformer;
import android.support.v7.app.AppCompatActivity;
import android.support.v4.view.ViewPager;
import android.widget.LinearLayout;
import android.support.v4.app.FragmentStatePagerAdapter;
import android.support.v4.app.Fragment;
import java.util.List;
import android.support.v4.app.FragmentManager;
import java.util.ArrayList;
import android.view.View;
import com.antiban.activity.drawing.Internal;
import com.antiban.activity.downloader.DownloadZip;


public class MainActivity extends AppCompatActivity { 
    static {
        System.loadLibrary("DIPOK_MODS");
    }
    
	HomeActivity home;
    DonwloadActivity donwload;
    UserActivity user;
    ToolActivity tool;
    public native String urldata();
    String kontoldownload = urldata();
	private ViewPager viwpag;
    private LinearLayout btnhome,btntool,btnuser,btndonwload;
	ViewPagerAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        init();
		Root();
		new DownloadZip(MainActivity.this).execute("1", kontoldownload);
    }
	
	void init() {
		viwpag = (ViewPager) findViewById(R.id.viewpager);
        btnhome = (LinearLayout) findViewById(R.id.buttonhome);
        btntool = (LinearLayout) findViewById(R.id.buttonsetting);
        btnuser =(LinearLayout) findViewById(R.id.buttonuser);
        btndonwload = findViewById(R.id.buttondowload);
        NavClick(btnhome,0);
        NavClick(btntool,1);
        NavClick(btnuser,2);
        NavClick(btndonwload,3);

		viwpag.addOnPageChangeListener(new ViewPager.OnPageChangeListener(){
                @Override
                public void onPageScrolled(int p1, float p2, int p3) {
                }

                @Override
                public void onPageSelected(int p1) {
                    if (p1 == 0){
                        NavbarBG(btnhome,btntool,btnuser,btndonwload);
                    } else if (p1 == 1){
                        NavbarBG(btntool,btnhome,btnuser,btndonwload);
                    } else if (p1 == 2){
                        NavbarBG(btnuser,btntool,btnhome,btndonwload);
                    } else if (p1 == 3){
                        NavbarBG(btndonwload,btntool,btnuser,btnhome);

                    }
                }

                @Override
                public void onPageScrollStateChanged(int p1) {
                }
            });

        setupViewPager(viwpag);
		viwpag.setPageTransformer(true,new AccordionTransformer());
	}

	private void NavClick(LinearLayout a, final int b){
        a.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View view) {
					viwpag.setCurrentItem(b);
				}
			});
	}
	
	private void Root() {
        if (Internal.isRootGiven()) {
            new DownloadZip(MainActivity.this).execute("1", kontoldownload);
        } else {

        }
    }
	
	private void NavbarBG(LinearLayout a,LinearLayout b,LinearLayout c, LinearLayout d){
        a.setBackgroundResource(R.drawable.buttonnav);
        b.setBackgroundResource(R.drawable.trans);
        c.setBackgroundResource(R.drawable.trans);
        d.setBackgroundResource(R.drawable.trans);
	}
	private void setupViewPager(ViewPager viewPager) {
        adapter = new ViewPagerAdapter(getSupportFragmentManager());
        home = new HomeActivity();
        tool = new ToolActivity();
        user = new UserActivity();
        donwload = new DonwloadActivity();

        adapter.addFragment(home);
        adapter.addFragment(tool);
        adapter.addFragment(user);
        adapter.addFragment(donwload);

        viewPager.setAdapter(adapter);
    }

    private class ViewPagerAdapter extends FragmentStatePagerAdapter {
        private final List<Fragment> mFragmentList = new ArrayList<>();

        public ViewPagerAdapter(FragmentManager manager) {
            super(manager);
        }
        @Override
        public Fragment getItem(int position) {
            return mFragmentList.get(position);
        }

        @Override
        public int getCount() {
            return mFragmentList.size();
        }

        public void addFragment(Fragment fragment) {
            mFragmentList.add(fragment);
        }

    }


    

	
	
} 
