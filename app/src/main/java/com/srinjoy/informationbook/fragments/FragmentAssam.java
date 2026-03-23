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

public class FragmentAssam extends Fragment {

    public static FragmentAssam newInstance(){
        return new FragmentAssam();
    }

    private ImageView imageViewAssam;
    private ProgressBar progressBarAssam;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_assam, container, false);

        imageViewAssam = view.findViewById(R.id.imageViewAssam);
        progressBarAssam = view.findViewById(R.id.progressBarAssam);

        Picasso.get().load("https://upload.wikimedia.org/wikipedia/commons/thumb/8/80/IN-AS.svg/960px-IN-AS.svg.png")
                .into(imageViewAssam, new Callback() {
                    @Override
                    public void onSuccess() {
                        progressBarAssam.setVisibility(View.INVISIBLE);
                    }

                    @Override
                    public void onError(Exception e) {
                        Toast.makeText(getActivity(), e.getLocalizedMessage(), Toast.LENGTH_LONG).show();
                    }
                });

        return view;
    }
}
