package com.example.xuantruong_ktgk;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
Button btnDangKy339;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btnDangKy339.findViewById(R.id.btnDangKy);
        btnDangKy339.setOnClickListener(v->{
            Intent intent_339 = new Intent(MainActivity.this, activity_add_task_xml.class);
            startActivity(intent_339);
            finish();
        });

    }
}