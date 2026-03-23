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

public class FragmentIndiraGandhi extends Fragment {

    public static FragmentIndiraGandhi newInstance(){
        return new FragmentIndiraGandhi();
    }

    private ImageView imageViewIndiraGandhi;
    private ProgressBar progressBarIndiraGandhi;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_indira_gandhi, container, false);

        imageViewIndiraGandhi = view.findViewById(R.id.imageViewIndiraGandhi);
        progressBarIndiraGandhi = view.findViewById(R.id.progressBarIndiraGandhi);

        Picasso.get().load("https://upload.wikimedia.org/wikipedia/commons/4/45/Lal_Bahadur_Shastri_%28cropped%29.jpg")
                .into(imageViewIndiraGandhi, new Callback() {
                    @Override
                    public void onSuccess() {
                        progressBarIndiraGandhi.setVisibility(View.INVISIBLE);
                    }

                    @Override
                    public void onError(Exception e) {
                        Toast.makeText(getActivity(), e.getLocalizedMessage(), Toast.LENGTH_LONG).show();
                    }
                });

        return view;
    }
}
