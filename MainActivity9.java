package com.marwadiuniversity.myapplicantionmca;

import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity9 extends AppCompatActivity {

    ToggleButton toggleButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main9);

        toggleButton = findViewById(R.id.toggelButton);

        toggleButton.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                      if  (isChecked){
                          Toast.makeText(MainActivity9.this, "Toggle Button is ON", Toast.LENGTH_SHORT).show();
                      }
                      else {
                          Toast.makeText(MainActivity9.this, "Toggle Button is OFF", Toast.LENGTH_SHORT).show();
                      }
                    }
                }
        );


    }
}