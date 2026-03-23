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

public class FragmentAndhraPradesh extends Fragment {

    public static FragmentAndhraPradesh newInstance(){
        return new FragmentAndhraPradesh();
    }

    private ImageView imageViewAndhraPradesh;
    private ProgressBar progressBarAndhraPradesh;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_andhra_pradesh, container, false);

        imageViewAndhraPradesh = view.findViewById(R.id.imageViewAndhraPradesh);
        progressBarAndhraPradesh = view.findViewById(R.id.progressBarAndhraPradesh);

        Picasso.get().load("https://upload.wikimedia.org/wikipedia/commons/thumb/3/37/" +
                "Emblem_of_Andhra_Pradesh.svg/960px-Emblem_of_Andhra_Pradesh.svg.png")
                .into(imageViewAndhraPradesh, new Callback() {
                    @Override
                    public void onSuccess() {
                        progressBarAndhraPradesh.setVisibility(View.INVISIBLE);
                    }

                    @Override
                    public void onError(Exception e) {
                        Toast.makeText(getActivity(), e.getLocalizedMessage(), Toast.LENGTH_LONG).show();
                    }
                });

        return view;
    }
}
