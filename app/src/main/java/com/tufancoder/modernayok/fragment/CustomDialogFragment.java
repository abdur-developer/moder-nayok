package com.tufancoder.modernayok.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.tufancoder.modernayok.R;

import java.util.Objects;

public class CustomDialogFragment extends DialogFragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dialog, container, false);

        Animation rotateAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.rotate);
        view.startAnimation(rotateAnimation);

        view.findViewById(R.id.close).setOnClickListener(v -> dismiss());
        view.findViewById(R.id.sohid).setOnClickListener(v -> Sohid());
        view.findViewById(R.id.injury).setOnClickListener(v -> Sohid());
        view.findViewById(R.id.post).setOnClickListener(v -> Post());
        view.findViewById(R.id.report).setOnClickListener(v -> Report());


        return view;
    }

    @Override
    public void onStart() {
        super.onStart();
        if (getDialog() != null) {
            getDialog().getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            getDialog().getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }
    }

    public void Sohid() {
        dismiss();
        AddSohidFragment dialog = new AddSohidFragment();
        dialog.setCancelable(false);
        dialog.show(requireActivity().getSupportFragmentManager(), "CustomDialog");
    }

    public void Post() {
        dismiss();

        PostFragment dialog = new PostFragment();
        dialog.setCancelable(false);
        dialog.show(requireActivity().getSupportFragmentManager(), "CustomDialog");
    }

    public void Report() {
        dismiss();
        Toast.makeText(getContext(), "Report", Toast.LENGTH_SHORT).show();
    }
}
