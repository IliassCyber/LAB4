package com.example.fragmentslab;

import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FragmentTwo extends Fragment {

    private TextView valueDisplay;
    private SeekBar controlSeek;
    private int currentProgress = 0;
    private static final String STATE_PROGRESS = "current_progress";

    public FragmentTwo() {
        super(R.layout.fragment_two);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        valueDisplay = view.findViewById(R.id.lbl_progress_value);
        controlSeek = view.findViewById(R.id.sb_control);

        if (savedInstanceState != null) {
            currentProgress = savedInstanceState.getInt(STATE_PROGRESS, 0);
            controlSeek.setProgress(currentProgress);
            updateLabel(currentProgress);
        }

        controlSeek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                currentProgress = progress;
                updateLabel(progress);
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    private void updateLabel(int val) {
        valueDisplay.setText("Niveau : " + val);
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(STATE_PROGRESS, currentProgress);
    }
}