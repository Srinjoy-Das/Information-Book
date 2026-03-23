package com.srinjoy.informationbook.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.srinjoy.informationbook.fragments.FragmentAndhraPradesh;
import com.srinjoy.informationbook.fragments.FragmentArunachalPradesh;
import com.srinjoy.informationbook.fragments.FragmentAssam;
import com.srinjoy.informationbook.fragments.FragmentTajMahal;

public class ViewPagerAdapterWonders extends FragmentStateAdapter {
    public ViewPagerAdapterWonders(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {

        Fragment fragment;
        switch (position){

            case 0:
                fragment = FragmentTajMahal.newInstance();
                break;

            default:
                return FragmentTajMahal.newInstance();

        }

        return fragment;
    }

    @Override
    public int getItemCount() {
        return 1;
    }
}
