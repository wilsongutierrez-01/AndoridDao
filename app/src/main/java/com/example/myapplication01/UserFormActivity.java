package com.example.myapplication01;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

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

        btnAddUser.setOnClickListener(this::saveUser);

        btnBackToHome = findViewById(R.id.btnBackToHome);
        btnBackToHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(UserFormActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }

    private void saveUser(View v) {
        UserDao userDao = new UserDao(this);
        String nombre = edtNombre.getText().toString().trim();
        String apellido = edtApellido.getText().toString().trim();

        if (nombre.isEmpty() || apellido.isEmpty()) {
            Toast.makeText(this, "Nombre y apellido son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        userDao.Insert(new User(
                nombre,
                apellido,
                edtTelefono.getText().toString().trim(),
                edtCorreo.getText().toString().trim(),
                0
        ));

        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}
