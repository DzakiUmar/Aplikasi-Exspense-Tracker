package com.informatika.myexpensetrackerdzaki110;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.informatika.myexpensetrackerdzaki110.adapter.ExpenseAdapter;
import com.informatika.myexpensetrackerdzaki110.database.ExpenseRepository;
import com.informatika.myexpensetrackerdzaki110.model.Expense;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recycler;
    TextView tvTotal, tvToday, tvWeek, tvMonth;
    FloatingActionButton fab;

    List<Expense> list = new ArrayList<>();
    ExpenseAdapter adapter;

    ExpenseRepository repo;
    boolean isHidden = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // === FIND VIEW ===
        tvTotal = findViewById(R.id.tvTotal);
        tvToday = findViewById(R.id.tvToday);
        tvWeek = findViewById(R.id.tvWeek);
        tvMonth = findViewById(R.id.tvMonth);

        recycler = findViewById(R.id.recyclerExpense);
        fab = findViewById(R.id.fabAdd);

        // === REPOSITORY ===
        repo = new ExpenseRepository(this);

        loadData();

        fab.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AddEditActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {

        // Ambil semua data
        list = repo.getAll();

        // ===== FIX ADAPTER AGAR DATA BISA UPDATE =====
        if (adapter == null) {
            adapter = new ExpenseAdapter(this, list);
            recycler.setLayoutManager(new LinearLayoutManager(this));
            recycler.setAdapter(adapter);
        } else {
            adapter.updateData(list);
        }

        // ===== UPDATE CARD TOTAL =====
        int total = repo.getTotal();

        if (isHidden) {
            tvTotal.setText("Total: *****");
            tvTotal.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_eye_closed, 0);
        } else {
            tvTotal.setText("Total: Rp " + formatRupiah(total));
            tvTotal.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_eye_open, 0);
        }

        tvTotal.setOnClickListener(v -> {
            isHidden = !isHidden;
            loadData();
        });

        // === UPDATE HARI, MINGGU, BULAN ===
        updateStats();
    }

    private void updateStats() {
        int today = repo.getTodayTotal();
        int week = repo.getWeekTotal();
        int month = repo.getMonthTotal();

        tvToday.setText("Hari Ini: Rp " + formatRupiah(today));
        tvWeek.setText("Minggu Ini: Rp " + formatRupiah(week));
        tvMonth.setText("Bulan Ini: Rp " + formatRupiah(month));
    }

    private String formatRupiah(int number) {
        return String.format("%,d", number).replace(",", ".");
    }
}
