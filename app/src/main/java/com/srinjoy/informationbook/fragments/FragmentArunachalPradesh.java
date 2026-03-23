package com.srinjoy.informationbook.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import com.srinjoy.informationbook.R;

public class FragmentArunachalPradesh extends Fragment {

    public static FragmentArunachalPradesh newInstance(){
        return new FragmentArunachalPradesh();
    }

    private ImageView imageViewArunachalPradesh;
    private ProgressBar progressBarArunachalPradesh;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_arunachal_pradesh, container, false);

        imageViewArunachalPradesh = view.findViewById(R.id.imageViewArunachalPradesh);
        progressBarArunachalPradesh = view.findViewById(R.id.progressBarArunachalPradesh);

        Picasso.get().load("https://upload.wikimedia.org/wikipedia/en/thumb/d/d4/" +
                        "Arunachal_Pradesh_Seal.svg/1920px-Arunachal_Pradesh_Seal.svg.png")
                .into(imageViewArunachalPradesh, new Callback() {
                    @Override
                    public void onSuccess() {
                        progressBarArunachalPradesh.setVisibility(View.INVISIBLE);
                    }

                    @Override
                    public void onError(Exception e) {
                        Toast.makeText(getActivity(), e.getLocalizedMessage(), Toast.LENGTH_LONG).show();
                    }
                });

        return view;
    }
}
