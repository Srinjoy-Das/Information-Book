package com.srinjoy.informationbook.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.srinjoy.informationbook.fragments.FragmentJawaharlalNehru;
import com.srinjoy.informationbook.fragments.FragmentNationalMuseum;
import com.srinjoy.informationbook.fragments.FragmentTajMahal;

public class ViewPagerAdapterMuseums extends FragmentStateAdapter {
    public ViewPagerAdapterMuseums(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {

        Fragment fragment;
        switch (position){

            case 0:
                fragment = FragmentNationalMuseum.newInstance();
                break;

            default:
                return FragmentNationalMuseum.newInstance();

        }

        return fragment;
    }

    @Override
    public int getItemCount() {
        return 1;
    }
}
