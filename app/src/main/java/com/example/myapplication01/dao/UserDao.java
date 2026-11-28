package com.example.myapplication01.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.example.myapplication01.database.DBContext;
import com.example.myapplication01.model.User;

import java.util.ArrayList;
import java.util.List;

public class UserDao {
    private final DBContext ctx;

    public UserDao(Context context)
    {
        this.ctx = DBContext.getInstance(context);
        SQLiteDatabase db = ctx.getWritableDatabase();
        Log.d("DATABASE", "Ruta: " + db.getPath());
    }

    public List<User> getAll()
    {
        List<User> countries = new ArrayList<>();
        SQLiteDatabase db = ctx.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM users", null);
        if(cursor != null)
        {
            while(cursor.moveToNext())
            {
                countries.add(mapCursorToUser(cursor));
            }
            cursor.close();
        }
        return countries;
    }

    public boolean Delete(int id)
    {
        SQLiteDatabase db = ctx.getWritableDatabase();
        int rows = db.delete(
                "users",
                "id = ?",
                new String[]{String.valueOf(id)}
        );
        return rows > 0;
    }

    public void Insert(User user)
    {
        SQLiteDatabase db = ctx.getReadableDatabase();
        ContentValues values = buildContentValues(user);
        db.insertOrThrow("users", null, values);
    }

    public boolean Update(User user)
    {
        SQLiteDatabase db = ctx.getWritableDatabase();
        ContentValues values = buildContentValues(user);
        int rows = db.update(
                "users",
                values,
                "id = ?",
                new String[]{String.valueOf(user.getId())}
        );
        return rows > 0;
    }

    private ContentValues buildContentValues(User user) {
        ContentValues values = new ContentValues();
        values.put("nombre", user.getNombre());
        values.put("apellido", user.getApellido());
        values.put("telefono", user.getTelefono());
        values.put("correo", user.getCorreo());
        return values;
    }

    private User mapCursorToUser(Cursor cursor)
    {
        return new User(
                cursor.getString(cursor.getColumnIndexOrThrow("nombre")),
                cursor.getString(cursor.getColumnIndexOrThrow("apellido")),
                cursor.getString(cursor.getColumnIndexOrThrow("telefono")),
                cursor.getString(cursor.getColumnIndexOrThrow("correo")),
                cursor.getInt(cursor.getColumnIndexOrThrow("id"))
        );
    }
}
