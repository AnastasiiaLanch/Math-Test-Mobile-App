package com.example.project3;

import androidx.appcompat.app.AppCompatActivity;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class UserActivity extends AppCompatActivity {
    EditText nameBox;
    EditText yearBox;
    Button save;
    Button delete;
    DatabaseHelper databaseHelper;
    SQLiteDatabase db;
    long userId = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user);

        nameBox = findViewById(R.id.name);
        yearBox = findViewById(R.id.year);
        save = findViewById(R.id.save);
        delete = findViewById(R.id.delete);

        databaseHelper = new DatabaseHelper(getApplicationContext());
        db = databaseHelper.getWritableDatabase();

        userId = getIntent().getLongExtra("id", 0);
        if (userId > 0) {
            Cursor c = db.rawQuery("select " + DatabaseHelper.COLUMN_NAME + ", "
                    + DatabaseHelper.COLUMN_YEAR + " from " + DatabaseHelper.TABLE
                    + " where " + DatabaseHelper.COLUMN_ID + " = ?",
                    new String[]{String.valueOf(userId)});
            if (c.moveToFirst()) {
                nameBox.setText(c.getString(0));
                yearBox.setText(String.valueOf(c.getInt(1)));
            }
            c.close();
        }

        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = nameBox.getText().toString().trim();
                String yearStr = yearBox.getText().toString().trim();
                if (name.isEmpty() || yearStr.isEmpty()) {
                    Toast.makeText(UserActivity.this, "Заполните имя и год", Toast.LENGTH_SHORT).show();
                    return;
                }
                int year;
                try {
                    year = Integer.parseInt(yearStr);
                } catch (NumberFormatException e) {
                    Toast.makeText(UserActivity.this, "Год должен быть числом", Toast.LENGTH_SHORT).show();
                    return;
                }
                ContentValues cv = new ContentValues();
                cv.put(DatabaseHelper.COLUMN_NAME, name);
                cv.put(DatabaseHelper.COLUMN_YEAR, year);
                if (userId > 0) {
                    db.update(DatabaseHelper.TABLE, cv,
                            DatabaseHelper.COLUMN_ID + " = ?", new String[]{String.valueOf(userId)});
                } else {
                    db.insert(DatabaseHelper.TABLE, null, cv);
                }
                finish();
            }
        });

        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (userId > 0) {
                    db.delete(DatabaseHelper.TABLE,
                            DatabaseHelper.COLUMN_ID + " = ?", new String[]{String.valueOf(userId)});
                }
                finish();
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (db != null) db.close();
    }
}
