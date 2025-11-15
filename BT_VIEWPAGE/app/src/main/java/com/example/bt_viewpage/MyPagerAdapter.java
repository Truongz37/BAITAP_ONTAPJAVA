package com.example.bt_viewpage;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class MyPagerAdapter extends FragmentStateAdapter {

    public MyPagerAdapter(@NonNull FragmentActivity fa) {
        super(fa);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position == 0)
            return new Tab1Fragment();
        else if (position == 1)
            return new Tab2Fragment();
        else
            return new Tab3Fragment();
    }

    @Override
    public int getItemCount() {
        return 3; // có 3 trang
    }
}
