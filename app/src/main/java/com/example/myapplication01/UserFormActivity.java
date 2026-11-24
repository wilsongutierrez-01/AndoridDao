package com.example.myapplication01;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication01.dao.UserDao;
import com.example.myapplication01.model.User;

public class UserFormActivity extends AppCompatActivity
{
    EditText edtNombre, edtApellido, edtTelefono, edtCorreo;
    Button btnBackToHome, btnAddUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user_form);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtNombre = findViewById(R.id.edtNombre);
        edtApellido = findViewById(R.id.edtApellido);
        edtTelefono = findViewById(R.id.edtTelefono);
        edtCorreo = findViewById(R.id.edtCorreo);

        btnAddUser = findViewById(R.id.btnGuardar);
        UserDao userDao = new UserDao(this);

        btnAddUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                userDao.Insert(new User(
                        edtNombre.getText().toString(),
                        edtApellido.getText().toString(),
                        edtTelefono.getText().toString(),
                        edtCorreo.getText().toString(),
                        0
                ));
                Intent intent = new Intent(UserFormActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
        btnBackToHome = findViewById(R.id.btnBackToHome);
        btnBackToHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(UserFormActivity.this, UserFormActivity.class);
                startActivity(intent);
            }
        });
    }
}
