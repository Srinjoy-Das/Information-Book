package com.srinjoy.informationbook.activies;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.srinjoy.informationbook.R;
import com.srinjoy.informationbook.adapters.ViewPagerAdapterStates;

public class statesActivity extends AppCompatActivity {

    private TabLayout tabLayout;
    private ViewPager2 viewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_states);

        tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewPager);

        ViewPagerAdapterStates adapter = new ViewPagerAdapterStates(getSupportFragmentManager(),getLifecycle());

        viewPager.setAdapter(adapter);

        TabLayoutMediator tabLayoutMediator = new TabLayoutMediator(tabLayout, viewPager, true, true, new TabLayoutMediator.TabConfigurationStrategy() {
            @Override
            public void onConfigureTab(@NonNull TabLayout.Tab tab, int i) {

                switch (i){
                    case 0:
                        tab.setText("Andhra Pradesh");
                        break;
                    case 1:
                        tab.setText("Arunachal Pradesh");
                        break;
                    case 2:
                        tab.setText("Assam");
                        break;
                }

            }
        });

        tabLayoutMediator.attach();
    }
}