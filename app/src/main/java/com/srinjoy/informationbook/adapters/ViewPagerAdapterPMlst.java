package com.srinjoy.informationbook.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.srinjoy.informationbook.fragments.FragmentAndhraPradesh;
import com.srinjoy.informationbook.fragments.FragmentArunachalPradesh;
import com.srinjoy.informationbook.fragments.FragmentAssam;
import com.srinjoy.informationbook.fragments.FragmentGulzarilalNanda;
import com.srinjoy.informationbook.fragments.FragmentIndiraGandhi;
import com.srinjoy.informationbook.fragments.FragmentJawaharlalNehru;
import com.srinjoy.informationbook.fragments.FragmentLalBahadurShastri;

public class ViewPagerAdapterPMlst extends FragmentStateAdapter {
    public ViewPagerAdapterPMlst(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {

        Fragment fragment;
        switch (position){

            case 0:
                fragment = FragmentJawaharlalNehru.newInstance();
                break;

            case 1:
                fragment = FragmentGulzarilalNanda.newInstance();
                break;

            case 2:
                fragment = FragmentLalBahadurShastri.newInstance();
                break;

            case 3:
                fragment = FragmentIndiraGandhi.newInstance();
                break;

            default:
                return FragmentJawaharlalNehru.newInstance();

        }

        return fragment;
    }

    @Override
    public int getItemCount() {
        return 4;
    }
}
