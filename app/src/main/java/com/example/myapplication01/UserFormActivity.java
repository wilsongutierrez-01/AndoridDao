package com.example.myapplication01;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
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
    private TextView txtFormTitle;
    private User userToEdit;
    private UserDao userDao;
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
        userDao = new UserDao(this);

        edtNombre = findViewById(R.id.edtNombre);
        edtApellido = findViewById(R.id.edtApellido);
        edtTelefono = findViewById(R.id.edtTelefono);
        edtCorreo = findViewById(R.id.edtCorreo);
        txtFormTitle = findViewById(R.id.txtFormTitle);
        btnAddUser = findViewById(R.id.btnGuardar);
        btnBackToHome = findViewById(R.id.btnBackToHome);

        loadUserDataIfEditing();

        btnAddUser.setOnClickListener(this::saveUser);
        btnBackToHome.setOnClickListener(this::navigateToHome);
    }
/*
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
    */

    private void saveUser(View v) {
        edtNombre = findViewById(R.id.edtNombre);
        edtApellido = findViewById(R.id.edtApellido);
        edtTelefono = findViewById(R.id.edtTelefono);
        edtCorreo = findViewById(R.id.edtCorreo);
        String nombre = edtNombre.getText().toString().trim();
        String apellido = edtApellido.getText().toString().trim();
        String telefono = edtTelefono.getText().toString().trim();
        String correo = edtCorreo.getText().toString().trim();

        if (nombre.isEmpty() || apellido.isEmpty()) {
            Toast.makeText(this, "Nombre y apellido son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        if (userToEdit != null) {
            User updatedUser = new User(nombre, apellido, telefono, correo, userToEdit.getId());
            boolean updated = userDao.Update(updatedUser);
            if (updated) {
                Toast.makeText(this, "Usuario actualizado", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "No se pudo actualizar el usuario", Toast.LENGTH_SHORT).show();
            }
        } else {
            userDao.Insert(new User(nombre, apellido, telefono, correo, 0));
            Toast.makeText(this, "Usuario registrado", Toast.LENGTH_SHORT).show();
        }

        navigateToHome(v);
    }

    private void loadUserDataIfEditing() {
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("user")) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                userToEdit = intent.getSerializableExtra("user", User.class);
            } else {
                userToEdit = (User) intent.getSerializableExtra("user");
            }

            if (userToEdit != null) {
                edtNombre.setText(userToEdit.getNombre());
                edtApellido.setText(userToEdit.getApellido());
                edtTelefono.setText(userToEdit.getTelefono());
                edtCorreo.setText(userToEdit.getCorreo());

                if (txtFormTitle != null) {
                    txtFormTitle.setText("Editar Usuario");
                }
                btnAddUser.setText("Actualizar Usuario");
            }
        }
    }

    private void navigateToHome(View v) {
        Intent intent = new Intent(this, MainActivity.class);
        //intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish();
    }
}
