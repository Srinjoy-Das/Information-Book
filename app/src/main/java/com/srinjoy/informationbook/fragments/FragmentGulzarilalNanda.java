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

public class FragmentGulzarilalNanda extends Fragment {

    public static FragmentGulzarilalNanda newInstance(){
        return new FragmentGulzarilalNanda();
    }

    private ImageView imageViewGulzarilalNanda;
    private ProgressBar progressBarGulzarilalNanda;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_gulzarilal_nanda, container, false);

        imageViewGulzarilalNanda = view.findViewById(R.id.imageViewGulzarilalNanda);
        progressBarGulzarilalNanda = view.findViewById(R.id.progressBarGulzarilalNanda);

        Picasso.get().load("https://upload.wikimedia.org/wikipedia/commons/thumb/f/f7/" +
                        "Gulzarilal_Nanda_1.jpg/500px-Gulzarilal_Nanda_1.jpg")
                .into(imageViewGulzarilalNanda, new Callback() {
                    @Override
                    public void onSuccess() {
                        progressBarGulzarilalNanda.setVisibility(View.INVISIBLE);
                    }

                    @Override
                    public void onError(Exception e) {
                        Toast.makeText(getActivity(), e.getLocalizedMessage(), Toast.LENGTH_LONG).show();
                    }
                });

        return view;
    }
}
