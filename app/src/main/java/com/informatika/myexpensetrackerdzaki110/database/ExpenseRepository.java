package com.informatika.myexpensetrackerdzaki110.database;

import android.content.Context;

import com.informatika.myexpensetrackerdzaki110.model.Expense;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ExpenseRepository {

    private ExpenseDao expenseDao;

    public ExpenseRepository(Context context) {
        ExpenseDatabase db = ExpenseDatabase.getInstance(context);
        expenseDao = db.expenseDao();
    }

    // ======================
    // TOTAL SEMUA
    // ======================
    public int getTotalExpense() {
        Integer total = expenseDao.getTotalExpense();
        return total == null ? 0 : total;
    }

    // ======================
    // TOTAL HARI INI
    // ======================
    public int getTodayTotal() {
        String today = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
        Integer total = expenseDao.getTodayTotal(today);
        return total == null ? 0 : total;
    }

    // ======================
    // TOTAL MINGGU INI
    // ======================
    public int getWeekTotal() {

        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_WEEK, cal.getFirstDayOfWeek());

        String startWeek = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(cal.getTime());

        cal.add(Calendar.DAY_OF_WEEK, 6);
        String endWeek = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(cal.getTime());

        Integer total = expenseDao.getWeekTotal(startWeek, endWeek);

        return total == null ? 0 : total;
    }

    // ======================
    // TOTAL BULAN INI
    // ======================
    public int getMonthTotal() {

        // Format bulan = yyyy-MM (contoh: 2025-11)
        String month = new SimpleDateFormat("yyyy-MM", Locale.getDefault()).format(new Date());

        Integer total = expenseDao.getMonthTotal(month);

        return total == null ? 0 : total;
    }

    // ======================
    // AMBIL SEMUA DATA
    // ======================
    public List<Expense> getAll() {
        return expenseDao.getAll();
    }

    // ======================
    // TOTAL UNTUK CARD TOTAL
    // ======================
    public int getTotal() {
        Integer total = expenseDao.getTotalExpense();
        return total == null ? 0 : total;
    }

    // INSERT DATA
    public void insert(Expense expense) {
        expenseDao.insert(expense);
    }

    // UPDATE DATA
    public void update(Expense expense) {
        expenseDao.update(expense);
    }

    // DELETE DATA
    public void delete(Expense expense) {
        expenseDao.delete(expense);
    }

}
