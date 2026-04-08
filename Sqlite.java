package com.marwadiuniversity.myapplicantionmca;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Sqlite extends AppCompatActivity {

    EditText editText;
    Button btnSave, btnLoad;
    TextView textView;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sqlite);

        editText  = findViewById(R.id.editTextName);
        btnSave   = findViewById(R.id.btnSave);
        btnLoad   = findViewById(R.id.btnLoad);
        textView  = findViewById(R.id.textViewResult);

        dbHelper = new DBHelper(this);


        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = editText.getText().toString();
                dbHelper.inserData(name);
                textView.setText("Saved to DB!");
            }
        });

        btnLoad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String data = dbHelper.getData();
                textView.setText(data);
            }
        });

    }
}