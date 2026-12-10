package com.example.demo;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    // Biến lưu cửa sổ EditText để xử lý
    EditText name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Thiết lập giao diện
        setContentView(R.layout.activity_main);

        // Lấy cửa sổ EditText
        name = findViewById(R.id.EditText);

        // Xử lý sự kiện bấm nút "Thoát"
        findViewById(R.id.button2).setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        finish();
                    }
                });

        // Xử lý sự kiện bấm nút "Xin Chào"
        findViewById(R.id.button3).setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        String ten = name.getText().toString();
                        Toast.makeText(MainActivity.this, "CHÀO Lai Khanh Toan " + ten, Toast.LENGTH_LONG).show();
                    }
                });
    }
}