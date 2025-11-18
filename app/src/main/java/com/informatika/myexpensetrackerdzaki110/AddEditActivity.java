package com.informatika.myexpensetrackerdzaki110;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputEditText;
import com.informatika.myexpensetrackerdzaki110.database.ExpenseRepository;
import com.informatika.myexpensetrackerdzaki110.model.Expense;

import java.util.Calendar;
import java.util.List;

public class AddEditActivity extends AppCompatActivity {

    TextInputEditText etName, etAmount, etDate;
    MaterialAutoCompleteTextView spCategory;
    Button btnSave, btnDelete;

    int position = -1;
    List<Expense> list;
    ExpenseRepository repo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit);

        // Init View
        etName = findViewById(R.id.etName);
        etAmount = findViewById(R.id.etAmount);
        etDate = findViewById(R.id.etDate);
        spCategory = findViewById(R.id.spCategory);
        btnSave = findViewById(R.id.btnSave);
        btnDelete = findViewById(R.id.btnDelete);

        repo = new ExpenseRepository(this);
        list = repo.getAll();

        // Ambil posisi → jika edit
        position = getIntent().getIntExtra("position", -1);

        if (position != -1) {
            Expense e = list.get(position);
            etName.setText(e.getName());
            etAmount.setText(String.valueOf(e.getAmount()));
            etDate.setText(e.getDate());
            spCategory.setText(e.getCategory(), false);
            btnDelete.setEnabled(true);
        } else {
            btnDelete.setEnabled(false);
        }

        // Dropdown Kategori (MaterialAutoCompleteTextView)
        ArrayAdapter<CharSequence> adapterSpin = ArrayAdapter.createFromResource(
                this,
                R.array.kategori_array,
                android.R.layout.simple_list_item_1
        );
        spCategory.setAdapter(adapterSpin);

        // Date Picker
        etDate.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            DatePickerDialog dialog = new DatePickerDialog(
                    AddEditActivity.this,
                    (view, year, month, day) -> {
                        month++;
                        etDate.setText(day + "/" + month + "/" + year);
                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
            );
            dialog.show();
        });

        // Save / Update
        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString();
            int amount = Integer.parseInt(etAmount.getText().toString());
            String category = spCategory.getText().toString();
            String date = etDate.getText().toString();

            if (position == -1) {
                // Insert
                repo.insert(new Expense(name, amount, category, date));
            } else {
                // Update
                Expense e = list.get(position);
                e.setName(name);
                e.setAmount(amount);
                e.setCategory(category);
                e.setDate(date);
                repo.update(e);
            }

            finish();
        });

        // Delete
        btnDelete.setOnClickListener(v -> {
            if (position != -1) {
                repo.delete(list.get(position));
                finish();
            }
        });
    }
}
