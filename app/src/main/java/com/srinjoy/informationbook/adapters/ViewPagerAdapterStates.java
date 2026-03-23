package com.srinjoy.informationbook.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.srinjoy.informationbook.fragments.FragmentAndhraPradesh;
import com.srinjoy.informationbook.fragments.FragmentArunachalPradesh;
import com.srinjoy.informationbook.fragments.FragmentAssam;

public class ViewPagerAdapterStates extends FragmentStateAdapter {
    public ViewPagerAdapterStates(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {

        Fragment fragment;
        switch (position){

            case 0:
                fragment = FragmentAndhraPradesh.newInstance();
                break;

            case 1:
                fragment = FragmentArunachalPradesh.newInstance();
                break;

            case 2:
                fragment = FragmentAssam.newInstance();
                break;

            default:
                return FragmentAndhraPradesh.newInstance();

        }

        return fragment;
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
