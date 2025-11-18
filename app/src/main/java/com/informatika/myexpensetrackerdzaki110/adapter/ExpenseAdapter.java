package com.informatika.myexpensetrackerdzaki110.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.informatika.myexpensetrackerdzaki110.AddEditActivity;
import com.informatika.myexpensetrackerdzaki110.R;
import com.informatika.myexpensetrackerdzaki110.model.Expense;

import java.util.ArrayList;
import java.util.List;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ViewHolder> {

    private Context context;
    private List<Expense> list;

    // Constructor ────────────────
    public ExpenseAdapter(Context context, List<Expense> list) {
        this.context = context;
        this.list = list;
    }

    public void updateData(List<Expense> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }


    // ViewHolder ────────────────
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, amount, date;
        com.google.android.material.chip.Chip category;

        CardView card;

        public ViewHolder(View v) {
            super(v);
            card = v.findViewById(R.id.cardItem);
            name = v.findViewById(R.id.tvName);
            amount = v.findViewById(R.id.tvAmount);
            category = v.findViewById(R.id.chipCategory);
            date = v.findViewById(R.id.tvDate);
        }
    }

    // onCreateViewHolder ─────────
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_expense, parent, false);
        return new ViewHolder(v);
    }

    // onBindViewHolder ───────────
    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Expense expense = list.get(position);

        holder.name.setText(expense.getName());
        holder.amount.setText("Rp " + expense.getAmount());
        holder.category.setText(expense.getCategory());
        holder.date.setText(expense.getDate());

        holder.card.setOnClickListener(v -> {
            Intent i = new Intent(context, AddEditActivity.class);
            i.putExtra("position", position);
            context.startActivity(i);
        });
    }

    // getItemCount ───────────────
    @Override
    public int getItemCount() {
        return list.size();
    }
}
