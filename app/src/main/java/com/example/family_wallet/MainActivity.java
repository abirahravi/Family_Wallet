package com.example.family_wallet;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    // UI Components
    private TextView greetingText, userName, totalBalance, monthlyIncome, monthlyExpense;
    private TextView viewAllText;
    private ImageView profileImage;
    private RecyclerView recentTransactionsList;
    private LinearLayout emptyState;
    private MaterialButton addFirstButton;

    // Quick Action Views
    private LinearLayout actionCalendar, actionAddIncome, actionAddExpense;
    private LinearLayout actionCategories, actionStatistics, actionReports, actionMore;

    // Data
    private List<Transaction> transactionList;
    private TransactionAdapter transactionAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        setupGreeting();
        setupClickListeners();
        setupRecyclerView();
        loadData();
    }

    private void initializeViews() {
        greetingText = findViewById(R.id.greeting_text);
        userName = findViewById(R.id.user_name);
        profileImage = findViewById(R.id.profile_image);

        totalBalance = findViewById(R.id.total_balance);
        monthlyIncome = findViewById(R.id.monthly_income);
        monthlyExpense = findViewById(R.id.monthly_expense);

        actionCalendar = findViewById(R.id.action_calendar);
        actionAddIncome = findViewById(R.id.action_add_income);
        actionAddExpense = findViewById(R.id.action_add_expense);
        actionCategories = findViewById(R.id.action_categories);
        actionStatistics = findViewById(R.id.action_statistics);
        actionReports = findViewById(R.id.action_reports);
        actionMore = findViewById(R.id.action_more);

        recentTransactionsList = findViewById(R.id.recent_transactions_list);
        viewAllText = findViewById(R.id.view_all_text);
        emptyState = findViewById(R.id.empty_state);
        addFirstButton = findViewById(R.id.add_first_button);
    }

    private void setupGreeting() {
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);

        String greeting;
        if (hour >= 5 && hour < 12) {
            greeting = "Good Morning!";
        } else if (hour >= 12 && hour < 17) {
            greeting = "Good Afternoon!";
        } else if (hour >= 17 && hour < 21) {
            greeting = "Good Evening!";
        } else {
            greeting = "Good Night!";
        }

        greetingText.setText(greeting);
        userName.setText("John Doe");
    }

    private void setupClickListeners() {

        profileImage.setOnClickListener(v ->
                Toast.makeText(this, "Profile clicked", Toast.LENGTH_SHORT).show());

        actionCalendar.setOnClickListener(v -> {
            // Navigate to CalendarActivity
            startActivity(new Intent(MainActivity.this, CalendarActivity.class));
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });
        actionAddIncome.setOnClickListener(v -> {
            // Navigate to AddIncomeActivity
            startActivity(new Intent(MainActivity.this, AddIncomeActivity.class));
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });

        actionAddExpense.setOnClickListener(v ->
                Toast.makeText(this, "Add Expense clicked", Toast.LENGTH_SHORT).show());

        actionCategories.setOnClickListener(v ->
                Toast.makeText(this, "Categories clicked", Toast.LENGTH_SHORT).show());

        actionStatistics.setOnClickListener(v ->
                Toast.makeText(this, "Statistics clicked", Toast.LENGTH_SHORT).show());

        actionReports.setOnClickListener(v ->
                Toast.makeText(this, "Reports clicked", Toast.LENGTH_SHORT).show());

        actionMore.setOnClickListener(v ->
                Toast.makeText(this, "More clicked", Toast.LENGTH_SHORT).show());

        viewAllText.setOnClickListener(v ->
                Toast.makeText(this, "View All Transactions", Toast.LENGTH_SHORT).show());

        addFirstButton.setOnClickListener(v ->
                Toast.makeText(this, "Add your first transaction", Toast.LENGTH_SHORT).show());
    }

    private void setupRecyclerView() {
        recentTransactionsList.setLayoutManager(new LinearLayoutManager(this));
        transactionList = new ArrayList<>();
        transactionAdapter = new TransactionAdapter(this, transactionList);
        recentTransactionsList.setAdapter(transactionAdapter);

        transactionAdapter.setOnItemClickListener(position ->
                Toast.makeText(this,
                        transactionList.get(position).getTitle(),
                        Toast.LENGTH_SHORT).show());
    }

    private void loadData() {
        totalBalance.setText("₹ 00");
        monthlyIncome.setText("₹ 00");
        monthlyExpense.setText("₹ 00");

        loadTransactions();
        updateEmptyState();
    }

    private void loadTransactions() {
        transactionList.clear();

        transactionList.add(new Transaction("Grocery Shopping", "Supermarket", "₹ 1,250", "Expense", "Today", R.drawable.ic_food));
        transactionList.add(new Transaction("Salary", "Company", "₹ 32,000", "Income", "Yesterday", R.drawable.ic_salary));
        transactionList.add(new Transaction("Netflix", "Entertainment", "₹ 799", "Expense", "2 days ago", R.drawable.ic_entertainment));

        transactionAdapter.notifyDataSetChanged();
        updateEmptyState();
    }

    private void updateEmptyState() {
        if (transactionList.isEmpty()) {
            emptyState.setVisibility(View.VISIBLE);
            recentTransactionsList.setVisibility(View.GONE);
        } else {
            emptyState.setVisibility(View.GONE);
            recentTransactionsList.setVisibility(View.VISIBLE);
        }
    }

    // ================= MODEL =================
    public static class Transaction {
        private String title, description, amount, type, date;
        private int iconResId;

        public Transaction(String title, String description, String amount, String type, String date, int iconResId) {
            this.title = title;
            this.description = description;
            this.amount = amount;
            this.type = type;
            this.date = date;
            this.iconResId = iconResId;
        }

        public String getTitle() { return title; }
        public String getDescription() { return description; }
        public String getAmount() { return amount; }
        public String getType() { return type; }
        public String getDate() { return date; }
        public int getIconResId() { return iconResId; }
    }

    // ================= ADAPTER =================
    public static class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.ViewHolder> {

        public interface OnItemClickListener {
            void onItemClick(int position);
        }

        private final List<Transaction> list;
        private final android.content.Context context;
        private OnItemClickListener listener;

        public TransactionAdapter(android.content.Context context, List<Transaction> list) {
            this.context = context;
            this.list = list;
        }

        public void setOnItemClickListener(OnItemClickListener listener) {
            this.listener = listener;
        }

        @Override
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_transaction, parent, false);
            return new ViewHolder(v);
        }

        @Override
        public void onBindViewHolder(ViewHolder h, int pos) {
            Transaction t = list.get(pos);

            h.title.setText(t.getTitle());
            h.desc.setText(t.getDescription());
            h.amount.setText(t.getAmount());
            h.date.setText(t.getDate());
            h.icon.setImageResource(t.getIconResId());

            h.amount.setTextColor(
                    ContextCompat.getColor(context,
                            "Income".equals(t.getType())
                                    ? android.R.color.holo_green_dark
                                    : android.R.color.holo_red_dark));

            h.itemView.setOnClickListener(v -> {
                if (listener != null) listener.onItemClick(pos);
            });
        }

        @Override
        public int getItemCount() {
            return list.size();
        }

        static class ViewHolder extends RecyclerView.ViewHolder {
            ImageView icon;
            TextView title, desc, amount, date;

            ViewHolder(View v) {
                super(v);
                icon = v.findViewById(R.id.transaction_icon);
                title = v.findViewById(R.id.transaction_title);
                desc = v.findViewById(R.id.transaction_description);
                amount = v.findViewById(R.id.transaction_amount);
                date = v.findViewById(R.id.transaction_date);
            }
        }
    }
}
