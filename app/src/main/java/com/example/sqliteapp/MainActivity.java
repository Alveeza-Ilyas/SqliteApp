package com.example.sqliteapp;

import android.database.Cursor;
import android.os.Bundle;
import android.view.Menu;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    DatabaseHelper myDb;
    EditText editName, editSurname, editMarks, editId;
    Button btnAdd, btnView, btnUpdate, btnDelete;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myDb = new DatabaseHelper(this);

        editName = findViewById(R.id.editName);
        editSurname = findViewById(R.id.editSurname);
        editMarks = findViewById(R.id.editMarks);
        editId = findViewById(R.id.editId);

        btnAdd = findViewById(R.id.btnAdd);
        btnView = findViewById(R.id.btnView);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        btnAdd.setOnClickListener(v -> addData());
        btnView.setOnClickListener(v -> viewAll());
        btnUpdate.setOnClickListener(v -> updateData());
        btnDelete.setOnClickListener(v -> deleteData());
    }

    // Three dots menu at the top, as shown in the picture
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add("Settings");
        return true;
    }

    void addData() {
        boolean done = myDb.insertData(
                editName.getText().toString(),
                editSurname.getText().toString(),
                editMarks.getText().toString());
        showToast(done ? "Data Inserted" : "Data not Inserted");
    }

    void viewAll() {
        Cursor cursor = myDb.getAllData();
        String data = "";

        while (cursor.moveToNext()) {
            data += "Id :" + cursor.getString(0) + "\n";
            data += "Name :" + cursor.getString(1) + "\n";
            data += "Surname :" + cursor.getString(2) + "\n";
            data += "Marks :" + cursor.getString(3) + "\n\n";
        }
        cursor.close();

        if (data.isEmpty()) {
            data = "No records found";
        }

        new AlertDialog.Builder(this)
                .setTitle("Data")
                .setMessage(data)
                .show();
    }

    void updateData() {
        boolean done = myDb.updateData(
                editId.getText().toString(),
                editName.getText().toString(),
                editSurname.getText().toString(),
                editMarks.getText().toString());
        showToast(done ? "Data Updated" : "Data not Updated");
    }

    void deleteData() {
        boolean done = myDb.deleteData(editId.getText().toString());
        showToast(done ? "Data Deleted" : "Data not Deleted");
    }

    void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
