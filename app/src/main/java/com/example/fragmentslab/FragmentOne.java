package com.example.fragmentslab;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FragmentOne extends Fragment {

    private TextView statusText;
    private Button actionButton;

    public FragmentOne() {
        super(R.layout.fragment_one);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        statusText = view.findViewById(R.id.lbl_message_one);
        actionButton = view.findViewById(R.id.btn_action_one);

        actionButton.setOnClickListener(v -> {
            statusText.setText("Salutations du Fragment 1 !");
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        Log.d("FragmentOne", "onResume invoked");
    }

    @Override
    public void onPause() {
        super.onPause();
        Log.d("FragmentOne", "onPause invoked");
    }
}