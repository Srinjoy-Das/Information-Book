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

public class FragmentLalBahadurShastri extends Fragment {

    public static FragmentLalBahadurShastri newInstance(){
        return new FragmentLalBahadurShastri();
    }

    private ImageView imageViewLalBahadurShastri;
    private ProgressBar progressBarLalBahadurShastri;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_lal_bahadur_shastri, container, false);

        imageViewLalBahadurShastri = view.findViewById(R.id.imageViewLalBahadurShastri);
        progressBarLalBahadurShastri = view.findViewById(R.id.progressBarLalBahadurShastri);

        Picasso.get().load("https://upload.wikimedia.org/wikipedia/commons/4/45/Lal_Bahadur_Shastri_%28cropped%29.jpg")
                .into(imageViewLalBahadurShastri, new Callback() {
                    @Override
                    public void onSuccess() {
                        progressBarLalBahadurShastri.setVisibility(View.INVISIBLE);
                    }

                    @Override
                    public void onError(Exception e) {
                        Toast.makeText(getActivity(), e.getLocalizedMessage(), Toast.LENGTH_LONG).show();
                    }
                });

        return view;
    }
}
