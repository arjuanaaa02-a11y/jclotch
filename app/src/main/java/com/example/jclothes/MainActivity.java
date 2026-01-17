package com.example.jclothes;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    DatabaseHelper db;
    EditText editId, editMerk, editHarga;
    Button btnAdd, btnView, btnUpdate, btnDelete;
    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);
        editId = findViewById(R.id.edit_id);
        editMerk = findViewById(R.id.edit_merk);
        editHarga = findViewById(R.id.edit_harga);
        btnAdd = findViewById(R.id.btn_add);
        btnView = findViewById(R.id.btn_view);
        btnUpdate = findViewById(R.id.btn_update);
        btnDelete = findViewById(R.id.btn_delete);
        listView = findViewById(R.id.list_view);

        btnAdd.setOnClickListener(v -> {
            db.insertData(editId.getText().toString(), editMerk.getText().toString(), Integer.parseInt(editHarga.getText().toString()));
            Toast.makeText(this, "Berhasil Simpan!", Toast.LENGTH_SHORT).show();
        });

        btnView.setOnClickListener(v -> {
            ArrayList<Baju> list = db.getAllBaju();
            ArrayAdapter adapter = new ArrayAdapter(this, android.R.layout.simple_list_item_1, list);
            listView.setAdapter(adapter);
        });

        btnUpdate.setOnClickListener(v -> {
            db.updateData(editId.getText().toString(), Integer.parseInt(editHarga.getText().toString()));
            Toast.makeText(this, "Harga Terupdate!", Toast.LENGTH_SHORT).show();
        });

        btnDelete.setOnClickListener(v -> {
            db.deleteData(editId.getText().toString());
            Toast.makeText(this, "Data Dihapus!", Toast.LENGTH_SHORT).show();
        });
    }
}