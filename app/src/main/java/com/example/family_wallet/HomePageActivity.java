package com.example.family_wallet;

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



    public class HomePageActivity extends AppCompatActivity {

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
            setContentView(R.layout.activity_home_page); // Changed from activity_main

            initializeViews();
            setupGreeting();
            setupClickListeners();
            setupRecyclerView();
            loadData();
        }

        private void initializeViews() {
            // Header views
            greetingText = findViewById(R.id.greeting_text);
            userName = findViewById(R.id.user_name);
            profileImage = findViewById(R.id.profile_image);

            // Balance views
            totalBalance = findViewById(R.id.total_balance);
            monthlyIncome = findViewById(R.id.monthly_income);
            monthlyExpense = findViewById(R.id.monthly_expense);

            // Quick Action views
            actionCalendar = findViewById(R.id.action_calendar);
            actionAddIncome = findViewById(R.id.action_add_income);
            actionAddExpense = findViewById(R.id.action_add_expense);
            actionCategories = findViewById(R.id.action_categories);
            actionStatistics = findViewById(R.id.action_statistics);
            actionReports = findViewById(R.id.action_reports);
            actionMore = findViewById(R.id.action_more);

            // Recent Transactions views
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

            // You can set user name from shared preferences or database
            // For now, using hardcoded value
            userName.setText("John Doe");
        }

        private void setupClickListeners() {
            // Profile image click
            profileImage.setOnClickListener(v -> {
                Toast.makeText(HomePageActivity.this, "Profile clicked", Toast.LENGTH_SHORT).show();
                // Navigate to profile activity or show profile dialog
            });

            // Quick Actions click listeners
            actionCalendar.setOnClickListener(v -> {
                Toast.makeText(HomePageActivity.this, "Calendar clicked", Toast.LENGTH_SHORT).show();
                // Navigate to calendar activity
            });

            actionAddIncome.setOnClickListener(v -> {
                Toast.makeText(HomePageActivity.this, "Add Income clicked", Toast.LENGTH_SHORT).show();
                // Open add income dialog/fragment
            });

            actionAddExpense.setOnClickListener(v -> {
                Toast.makeText(HomePageActivity.this, "Add Expense clicked", Toast.LENGTH_SHORT).show();
                // Open add expense dialog/fragment
            });

            actionCategories.setOnClickListener(v -> {
                Toast.makeText(HomePageActivity.this, "Categories clicked", Toast.LENGTH_SHORT).show();
                // Navigate to categories activity
            });

            actionStatistics.setOnClickListener(v -> {
                Toast.makeText(HomePageActivity.this, "Statistics clicked", Toast.LENGTH_SHORT).show();
                // Navigate to statistics activity
            });

            actionReports.setOnClickListener(v -> {
                Toast.makeText(HomePageActivity.this, "Reports clicked", Toast.LENGTH_SHORT).show();
                // Navigate to reports activity
            });

            actionMore.setOnClickListener(v -> {
                Toast.makeText(HomePageActivity.this, "More clicked", Toast.LENGTH_SHORT).show();
                // Show more options bottom sheet
            });

            // View All text click
            viewAllText.setOnClickListener(v -> {
                Toast.makeText(HomePageActivity.this, "View All Transactions", Toast.LENGTH_SHORT).show();
                // Navigate to full transactions list activity
            });

            // Add First Transaction button
            addFirstButton.setOnClickListener(v -> {
                Toast.makeText(HomePageActivity.this, "Add your first transaction", Toast.LENGTH_SHORT).show();
                // Open add transaction dialog/fragment
            });
        }

        private void setupRecyclerView() {
            recentTransactionsList.setLayoutManager(new LinearLayoutManager(this));
            transactionList = new ArrayList<>();
            transactionAdapter = new TransactionAdapter(this, transactionList);
            recentTransactionsList.setAdapter(transactionAdapter);

            // Add item click listener to recyclerview items
            transactionAdapter.setOnItemClickListener(position -> {
                Transaction transaction = transactionList.get(position);
                Toast.makeText(HomePageActivity.this,
                        "Transaction: " + transaction.getTitle(),
                        Toast.LENGTH_SHORT).show();
                // Navigate to transaction detail or edit
            });
        }

        private void loadData() {
            // Load user data from database/shared preferences
            // For demo, using hardcoded values
            totalBalance.setText("₹ 45,670");
            monthlyIncome.setText("₹ 32,000");
            monthlyExpense.setText("₹ 24,550");

            // Load transactions from database
            loadTransactions();

            // Update empty state visibility
            updateEmptyState();
        }

        private void loadTransactions() {
            // Clear existing list
            transactionList.clear();

            // In real app, fetch from database/API
            // Sample data for demo
            transactionList.add(new Transaction("Grocery Shopping", "Supermarket", "₹ 1,250", "Expense", "Today", R.drawable.ic_food));
            transactionList.add(new Transaction("Salary", "Company", "₹ 32,000", "Income", "Yesterday", R.drawable.ic_salary));
            transactionList.add(new Transaction("Netflix", "Entertainment", "₹ 799", "Expense", "2 days ago", R.drawable.ic_entertainment));
            transactionList.add(new Transaction("Fuel", "Petrol Pump", "₹ 2,000", "Expense", "3 days ago", R.drawable.ic_transport));
            transactionList.add(new Transaction("Freelance Work", "Client", "₹ 8,500", "Income", "4 days ago", R.drawable.ic_work));

            // Notify adapter
            transactionAdapter.notifyDataSetChanged();

            // Update empty state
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

        // Method to refresh data when coming back from other activities
        @Override
        protected void onResume() {
            super.onResume();
            // Refresh data if needed
            // loadData();
        }

        // Transaction Model Class (should be in separate file)
        public static class Transaction {
            private String title;
            private String description;
            private String amount;
            private String type;
            private String date;
            private int iconResId;

            public Transaction(String title, String description, String amount, String type, String date, int iconResId) {
                this.title = title;
                this.description = description;
                this.amount = amount;
                this.type = type;
                this.date = date;
                this.iconResId = iconResId;
            }

            // Getters and Setters
            public String getTitle() { return title; }
            public void setTitle(String title) { this.title = title; }

            public String getDescription() { return description; }
            public void setDescription(String description) { this.description = description; }

            public String getAmount() { return amount; }
            public void setAmount(String amount) { this.amount = amount; }

            public String getType() { return type; }
            public void setType(String type) { this.type = type; }

            public String getDate() { return date; }
            public void setDate(String date) { this.date = date; }

            public int getIconResId() { return iconResId; }
            public void setIconResId(int iconResId) { this.iconResId = iconResId; }
        }

        // ========== FIXED: Transaction Adapter Class (Made STATIC) ==========
        public static class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.ViewHolder> {

            // Now this interface is allowed because TransactionAdapter is static
            public interface OnItemClickListener {
                void onItemClick(int position);
            }

            private List<Transaction> transactionList;
            private OnItemClickListener listener;
            private android.content.Context context;

            public TransactionAdapter(android.content.Context context, List<Transaction> transactionList) {
                this.context = context;
                this.transactionList = transactionList;
            }

            public void setOnItemClickListener(OnItemClickListener listener) {
                this.listener = listener;
            }

            @Override
            public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
                View view = LayoutInflater.from(parent.getContext())
                        .inflate(R.layout.item_transaction, parent, false);
                return new ViewHolder(view);
            }

            @Override
            public void onBindViewHolder(ViewHolder holder, int position) {
                Transaction transaction = transactionList.get(position);

                holder.titleText.setText(transaction.getTitle());
                holder.descriptionText.setText(transaction.getDescription());
                holder.amountText.setText(transaction.getAmount());
                holder.dateText.setText(transaction.getDate());

                // Set icon
                if (transaction.getIconResId() != 0) {
                    holder.iconImage.setImageResource(transaction.getIconResId());
                }

                // Set amount color based on type - using ContextCompat for safety
                if ("Income".equals(transaction.getType())) {
                    holder.amountText.setTextColor(ContextCompat.getColor(context, android.R.color.holo_green_dark));
                } else {
                    holder.amountText.setTextColor(ContextCompat.getColor(context, android.R.color.holo_red_dark));
                }

                // Item click
                holder.itemView.setOnClickListener(v -> {
                    if (listener != null) {
                        listener.onItemClick(position);
                    }
                });
            }

            @Override
            public int getItemCount() {
                return transactionList.size();
            }

            // ViewHolder class - doesn't need to be static
            public class ViewHolder extends RecyclerView.ViewHolder {
                ImageView iconImage;
                TextView titleText, descriptionText, amountText, dateText;

                public ViewHolder(View itemView) {
                    super(itemView);
                    iconImage = itemView.findViewById(R.id.transaction_icon);
                    titleText = itemView.findViewById(R.id.transaction_title);
                    descriptionText = itemView.findViewById(R.id.transaction_description);
                    amountText = itemView.findViewById(R.id.transaction_amount);
                    dateText = itemView.findViewById(R.id.transaction_date);
                }
            }
        }
    }