package com.informatika.myexpensetrackerdzaki110.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.informatika.myexpensetrackerdzaki110.model.Expense;

import java.util.List;

@Dao
public interface ExpenseDao {

    @Insert
    void insert(Expense expense);

    @Update
    void update(Expense expense);

    @Delete
    void delete(Expense expense);

    @Query("SELECT * FROM expense_table ORDER BY id DESC")
    List<Expense> getAll();

    @Query("SELECT SUM(amount) FROM expense_table")
    Integer getTotalExpense();


    // 🔹 TOTAL HARI INI
    @Query("SELECT SUM(amount) FROM expense_table WHERE date = :today")
    Integer getTodayTotal(String today);

    // 🔹 TOTAL MINGGU INI (7 hari terakhir)
    @Query("SELECT SUM(amount) FROM expense_table WHERE date BETWEEN :startWeek AND :endWeek")
    Integer getWeekTotal(String startWeek, String endWeek);

    // 🔹 TOTAL BULAN INI (format: yyyy-MM)
    @Query("SELECT SUM(amount) FROM expense_table WHERE date LIKE :month || '%'")
    Integer getMonthTotal(String month);
}
