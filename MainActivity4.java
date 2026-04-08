package com.marwadiuniversity.myapplicantionmca;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.jar.Attributes;

public class MainActivity4 extends AppCompatActivity {

    ListView lstName;
    Spinner spinner;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main4);

        String[]  names = {"naznin", "hamida", "sana", "kruti"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(android this, android.R.layout.simple_list_item_1, name);
        listView.setAdapter(ad);


    }
}