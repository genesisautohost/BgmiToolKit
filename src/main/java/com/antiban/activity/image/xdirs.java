package com.antiban.activity.image;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;


import com.antiban.activity.R;

import java.util.List;
import java.util.ArrayList;
import android.support.v4.view.PagerAdapter;
import android.support.v4.view.ViewPager;

public class xdirs extends PagerAdapter {

    private Context ctx;
    private LayoutInflater li;
    private Integer[] images = {R.drawable.gl, R.drawable.gl, R.drawable.gl, R.drawable.gl, R.drawable.gl};


    public xdirs(Context ctx) {
        this.ctx = ctx;
    }

    @Override
    public int getCount() {
        return images.length;
    }

    @Override
    public boolean isViewFromObject(View p1, Object p2) {
        return p1 == p2;
    }

    @Override
    public Object instantiateItem(ViewGroup container, int position) {
        li = (LayoutInflater) ctx.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View v = li.inflate(R.layout.fragment_global, null);

        ImageView im = v.findViewById(R.id.image1);
        im.setImageResource(images[position]);


        ViewPager vp = (ViewPager) container;
        vp.addView(v);

        return v;


    }

    @Override
    public void destroyItem(ViewGroup container, int position, Object object) {

        ViewPager vp = (ViewPager) container;
        View v = (View) object;
        vp.removeView(v);
    }
}
