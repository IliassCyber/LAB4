package com.example.fragmentslab;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    private Button navFirst, navSecond;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        // Gestion des insets pour le mode Edge-to-Edge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_root), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        navFirst = findViewById(R.id.nav_btn_first);
        navSecond = findViewById(R.id.nav_btn_second);

        // Charger le fragment initial
        if (savedInstanceState == null) {
            switchFragment(new FragmentOne(), false);
        }

        // Configuration des listeners
        navFirst.setOnClickListener(v -> switchFragment(new FragmentOne(), true));
        navSecond.setOnClickListener(v -> switchFragment(new FragmentTwo(), true));
    }

    /**
     * Remplace le contenu de la zone d'affichage par un nouveau fragment.
     */
    private void switchFragment(Fragment frag, boolean useBackStack) {
        FragmentManager manager = getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.main_display_area, frag);

        if (useBackStack) {
            transaction.addToBackStack(null);
        }

        transaction.commit();
    }
}