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

public class FragmentNationalMuseum extends Fragment {

    public static FragmentNationalMuseum newInstance(){
        return new FragmentNationalMuseum();
    }

    private ImageView imageViewNationalMuseum;
    private ProgressBar progressBarNationalMUseum;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_national_museum, container, false);

        imageViewNationalMuseum = view.findViewById(R.id.imageViewNationalMuseum);
        progressBarNationalMUseum = view.findViewById(R.id.progressBarNationalMuseum);

        Picasso.get().load("https://upload.wikimedia.org/wikipedia/commons/thumb/a/ad/India_national_museum_01.jpg/1920px-India_national_museum_01.jpg")
                .into(imageViewNationalMuseum, new Callback() {
                    @Override
                    public void onSuccess() {
                        progressBarNationalMUseum.setVisibility(View.INVISIBLE);
                    }

                    @Override
                    public void onError(Exception e) {
                        Toast.makeText(getActivity(), e.getLocalizedMessage(), Toast.LENGTH_LONG).show();
                    }
                });

        return view;
    }
}
