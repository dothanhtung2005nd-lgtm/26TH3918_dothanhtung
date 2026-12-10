package com.example.tinhsum2so;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {

    EditText so1, so2, edtKQ;
    Button btnTinhTong;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //Ánh xạ (tìm điều khiển từ file XML)
        so1 = findViewById(R.id.so1);
        so2 = findViewById(R.id.so2);
        edtKQ = findViewById(R.id.edtKQ);
        btnTinhTong = findViewById(R.id.btnTinhTong);

        // Tạo bộ lắng nghe sự kiện (Cách của BaiTH6)
        View.OnClickListener boLangNghe = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                XuLyTinhTong();
            }
        };

        // Gắn bộ lắng nghe cho nút bấm
        btnTinhTong.setOnClickListener(boLangNghe);
    }

    // Hàm xử lý tính tổng tách riêng cho gọn code
    private void XuLyTinhTong() {
        String str1 = so1.getText().toString();
        String str2 = so2.getText().toString();

        if (str1.isEmpty() || str2.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ số a và số b!", Toast.LENGTH_SHORT).show();
            return;
        }

        double so1 = Double.parseDouble(str1);
        double so2 = Double.parseDouble(str2);
        double tong = so1 + so2;

        edtKQ.setText(String.valueOf(tong));
    }
}