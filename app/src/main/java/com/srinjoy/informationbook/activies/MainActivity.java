package com.srinjoy.informationbook.activies;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.srinjoy.informationbook.adapters.AdapterClass;
import com.srinjoy.informationbook.ModelClass;
import com.srinjoy.informationbook.R;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ArrayList<ModelClass> arrayList;
    private AdapterClass adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recycleView);
        recyclerView.setLayoutManager(new GridLayoutManager(this,2));

        arrayList = new ArrayList<>();

        ModelClass modelClass1 = new ModelClass("museums","The Museums");
        ModelClass modelClass2 = new ModelClass("pmlst","Prime Ministers");
        ModelClass modelClass3 = new ModelClass("states","All 28 States");
        ModelClass modelClass4 = new ModelClass("wonders","The Wonders");

        arrayList.add(modelClass1);
        arrayList.add(modelClass2);
        arrayList.add(modelClass3);
        arrayList.add(modelClass4);

        adapter = new AdapterClass(arrayList,this);
        recyclerView.setAdapter(adapter);
    }
}