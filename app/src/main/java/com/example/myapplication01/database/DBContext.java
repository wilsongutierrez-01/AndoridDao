package com.example.myapplication01.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBContext extends SQLiteOpenHelper {
    private static final String DB_NAME = "user.db";
    private static final int DB_VERSION = 3;

    private static DBContext instance;

    public static synchronized DBContext getInstance(Context context)
    {
        if(instance == null)
        {
            instance = new DBContext(context.getApplicationContext());
        }
        return instance;
    }

    private DBContext (Context context)
    {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String createTable =
                "CREATE TABLE users (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "nombre TEXT NOT NULL, " +
                        "apellido TEXT NOT NULL, " +
                        "telefono TEXT NOT NULL," +
                        "correo TEXT NOT NULL" +
                        ")";
        db.execSQL(createTable);

       /* Cursor count = db.rawQuery("SELECT 1 FROM countries", null);
        if(!count.moveToNext())
        {
            String insertRecords = "INSERT INTO countries (name, description, flag) VALUES ('El Salvador', 'El pulgarcito de América', 'el_salvador')";
            db.execSQL(insertRecords);
            insertRecords = "INSERT INTO countries (name, description, flag) VALUES ('Panamá', 'El pulgarcito de América', 'panama')";
            db.execSQL(insertRecords);
        }*/
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        onCreate(db);
    }
}
