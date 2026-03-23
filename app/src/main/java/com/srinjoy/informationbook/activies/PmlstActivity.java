package com.srinjoy.informationbook.activies;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.srinjoy.informationbook.R;
import com.srinjoy.informationbook.adapters.ViewPagerAdapterPMlst;

public class PmlstActivity extends AppCompatActivity {

    private TabLayout tabLayoutPM;
    private ViewPager2 viewPagerPM;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pmlst);

        tabLayoutPM = findViewById(R.id.tabLayoutPM);
        viewPagerPM = findViewById(R.id.viewPagerPM);


        ViewPagerAdapterPMlst adapter = new ViewPagerAdapterPMlst(getSupportFragmentManager(),getLifecycle());
        viewPagerPM.setAdapter(adapter);

        TabLayoutMediator tabLayoutMediator = new TabLayoutMediator(tabLayoutPM, viewPagerPM, true, true, new TabLayoutMediator.TabConfigurationStrategy() {
            @Override
            public void onConfigureTab(@NonNull TabLayout.Tab tab, int i) {

                switch (i){

                    case 0:
                        tab.setText("Jawaharlal Nehru");
                        break;
                    case 1:
                        tab.setText("Gulzarilal Nanda");
                        break;
                    case 2:
                        tab.setText("Lal Bahadur Shastri");
                        break;
                    case 3:
                        tab.setText("Indira Gandhi");
                        break;
                }

            }
        });
        tabLayoutMediator.attach();
    }
}