package com.example.family_wallet;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.*;

public class CalendarActivity extends AppCompatActivity {

    private ImageView backButton;
    private TextView monthYearText, selectedDateText;
    private TextView totalIncomeText, totalExpenseText, netBalanceText, noTransactionsText;
    private LinearLayout previousMonth, nextMonth, calendarDaysContainer;
    private RecyclerView transactionsRecyclerView;
    private MaterialButton addTransactionButton;

    private Calendar currentCalendar;
    private Date selectedDate;

    private final List<Transaction> transactionList = new ArrayList<>();
    private final Map<String, List<Transaction>> transactionsByDate = new HashMap<>();
    private TransactionAdapter transactionAdapter;

    private final SimpleDateFormat monthYearFormat =
            new SimpleDateFormat("MMMM yyyy", Locale.getDefault());
    private final SimpleDateFormat dateFormat =
            new SimpleDateFormat("EEEE, MMMM d, yyyy", Locale.getDefault());
    private final SimpleDateFormat storageDateFormat =
            new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    private String transactionType = "Expense";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calendar);

        initializeViews();
        setupCurrentDate();
        setupRecyclerView();
        setupClickListeners();
        setupCalendar();
        loadTransactions();
    }

    private void initializeViews() {
        backButton = findViewById(R.id.back_button);
        monthYearText = findViewById(R.id.month_year_text);
        selectedDateText = findViewById(R.id.selected_date_text);
        previousMonth = findViewById(R.id.previous_month);
        nextMonth = findViewById(R.id.next_month);
        calendarDaysContainer = findViewById(R.id.calendar_days_container);
        transactionsRecyclerView = findViewById(R.id.transactions_recycler_view);
        addTransactionButton = findViewById(R.id.add_transaction_button);
        totalIncomeText = findViewById(R.id.total_income_text);
        totalExpenseText = findViewById(R.id.total_expense_text);
        netBalanceText = findViewById(R.id.net_balance_text);
        noTransactionsText = findViewById(R.id.no_transactions_text);
    }

    private void setupCurrentDate() {
        currentCalendar = Calendar.getInstance();
        selectedDate = currentCalendar.getTime();
        updateDateDisplay();
    }

    private void setupClickListeners() {

        backButton.setClickable(true);
        backButton.setFocusable(true);
        backButton.setOnClickListener(v ->
                getOnBackPressedDispatcher().onBackPressed()
        );

        previousMonth.setOnClickListener(v -> {
            currentCalendar.add(Calendar.MONTH, -1);
            updateDateDisplay();
            setupCalendar();
        });

        nextMonth.setOnClickListener(v -> {
            currentCalendar.add(Calendar.MONTH, 1);
            updateDateDisplay();
            setupCalendar();
        });

        addTransactionButton.setOnClickListener(v ->
                showAddTransactionDialog()
        );
    }

    private void updateDateDisplay() {
        monthYearText.setText(monthYearFormat.format(currentCalendar.getTime()));
        selectedDateText.setText(dateFormat.format(selectedDate));
    }

    private void setupCalendar() {
        calendarDaysContainer.removeAllViews();

        Calendar monthCal = (Calendar) currentCalendar.clone();
        monthCal.set(Calendar.DAY_OF_MONTH, 1);

        int firstDay = monthCal.get(Calendar.DAY_OF_WEEK);
        int daysInMonth = monthCal.getActualMaximum(Calendar.DAY_OF_MONTH);

        String[] days = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};

        for (String d : days) {
            View v = LayoutInflater.from(this)
                    .inflate(R.layout.item_calendar_header, calendarDaysContainer, false);
            ((TextView) v.findViewById(R.id.day_header)).setText(d);
            calendarDaysContainer.addView(v);
        }

        for (int i = 1; i < firstDay; i++) {
            calendarDaysContainer.addView(
                    new View(this),
                    new LinearLayout.LayoutParams(0, 120, 1)
            );
        }

        for (int day = 1; day <= daysInMonth; day++) {

            View dayView = LayoutInflater.from(this)
                    .inflate(R.layout.item_calendar_day, calendarDaysContainer, false);

            TextView dayNumber = dayView.findViewById(R.id.day_number);
            View indicator = dayView.findViewById(R.id.day_indicator);
            LinearLayout container = dayView.findViewById(R.id.day_container);

            dayNumber.setText(String.valueOf(day));
            container.setLayoutParams(new LinearLayout.LayoutParams(0, 120, 1));

            Calendar temp = (Calendar) currentCalendar.clone();
            temp.set(Calendar.DAY_OF_MONTH, day);
            String key = storageDateFormat.format(temp.getTime());

            if (transactionsByDate.containsKey(key)) {
                indicator.setVisibility(View.VISIBLE);
            }

            if (isSameDay(temp.getTime(), selectedDate)) {
                container.setBackgroundColor(
                        ContextCompat.getColor(this, R.color.primary_color));
                dayNumber.setTextColor(
                        ContextCompat.getColor(this, android.R.color.white));
            }

            int finalDay = day;
            dayView.setOnClickListener(v -> {
                Calendar sel = (Calendar) currentCalendar.clone();
                sel.set(Calendar.DAY_OF_MONTH, finalDay);
                selectedDate = sel.getTime();
                updateDateDisplay();
                setupCalendar();
                loadTransactions();
            });

            calendarDaysContainer.addView(dayView);
        }
    }

    private void setupRecyclerView() {
        transactionAdapter = new TransactionAdapter(this, transactionList);
        transactionsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        transactionsRecyclerView.setAdapter(transactionAdapter);
    }

    private void loadTransactions() {
        transactionList.clear();
        String key = storageDateFormat.format(selectedDate);
        if (transactionsByDate.containsKey(key)) {
            transactionList.addAll(transactionsByDate.get(key));
        }
        transactionAdapter.notifyDataSetChanged();
        updateSummary();
        updateEmptyState();
    }

    private void updateSummary() {
        double income = 0, expense = 0;

        for (Transaction t : transactionList) {
            double val = Double.parseDouble(t.amount.replaceAll("[^0-9]", ""));
            if (t.type.equals("Income")) income += val;
            else expense += val;
        }

        totalIncomeText.setText("Income: ₹" + (int) income);
        totalExpenseText.setText("Expense: ₹" + (int) expense);
        netBalanceText.setText("Net: ₹" + (int) (income - expense));
    }

    private void updateEmptyState() {
        noTransactionsText.setVisibility(
                transactionList.isEmpty() ? View.VISIBLE : View.GONE);
        transactionsRecyclerView.setVisibility(
                transactionList.isEmpty() ? View.GONE : View.VISIBLE);
    }

    private boolean isSameDay(Date d1, Date d2) {
        Calendar c1 = Calendar.getInstance();
        Calendar c2 = Calendar.getInstance();
        c1.setTime(d1);
        c2.setTime(d2);
        return c1.get(Calendar.YEAR) == c2.get(Calendar.YEAR)
                && c1.get(Calendar.MONTH) == c2.get(Calendar.MONTH)
                && c1.get(Calendar.DAY_OF_MONTH) == c2.get(Calendar.DAY_OF_MONTH);
    }

    // ================= ADD TRANSACTION DIALOG =================
    private void showAddTransactionDialog() {

        BottomSheetDialog dialog = new BottomSheetDialog(this);
        View view = LayoutInflater.from(this)
                .inflate(R.layout.dialog_add_transaction, null);

        ImageView closeBtn = view.findViewById(R.id.close_button);
        MaterialButton incomeBtn = view.findViewById(R.id.income_button);
        MaterialButton expenseBtn = view.findViewById(R.id.expense_button);
        Spinner categorySpinner = view.findViewById(R.id.category_spinner);
        TextInputEditText amountInput = view.findViewById(R.id.amount_input);
        TextInputEditText descInput = view.findViewById(R.id.description_input);
        MaterialButton saveBtn = view.findViewById(R.id.save_button);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.categories_array,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categorySpinner.setAdapter(adapter);

        transactionType = "Expense";

        incomeBtn.setOnClickListener(v -> transactionType = "Income");
        expenseBtn.setOnClickListener(v -> transactionType = "Expense");

        saveBtn.setOnClickListener(v -> {

            String amt = amountInput.getText().toString().trim();
            if (amt.isEmpty()) {
                Toast.makeText(this, "Enter amount", Toast.LENGTH_SHORT).show();
                return;
            }

            String desc = descInput.getText().toString().trim();
            String cat = categorySpinner.getSelectedItem().toString();

            if (desc.isEmpty()) desc = cat;

            String key = storageDateFormat.format(selectedDate);

            Transaction t = new Transaction(
                    cat,
                    desc,
                    "₹ " + amt,
                    transactionType,
                    dateFormat.format(selectedDate)
            );

            if (!transactionsByDate.containsKey(key)) {
                transactionsByDate.put(key, new ArrayList<>());
            }
            transactionsByDate.get(key).add(t);

            setupCalendar();
            loadTransactions();
            dialog.dismiss();
        });

        closeBtn.setOnClickListener(v -> dialog.dismiss());

        dialog.setContentView(view);
        dialog.show();
    }

    // ================= MODEL =================
    public static class Transaction {
        String title, description, amount, type, date;

        public Transaction(String t, String d, String a, String ty, String da) {
            title = t;
            description = d;
            amount = a;
            type = ty;
            date = da;
        }
    }

    // ================= ADAPTER =================
    public static class TransactionAdapter
            extends RecyclerView.Adapter<TransactionAdapter.VH> {

        Context context;
        List<Transaction> list;

        public TransactionAdapter(Context c, List<Transaction> l) {
            context = c;
            list = l;
        }

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup p, int v) {
            return new VH(LayoutInflater.from(p.getContext())
                    .inflate(R.layout.item_transaction, p, false));
        }

        @Override
        public void onBindViewHolder(@NonNull VH h, int i) {
            Transaction t = list.get(i);
            h.title.setText(t.title);
            h.desc.setText(t.description);
            h.amount.setText(t.amount);
            h.date.setText(t.date);
        }

        @Override
        public int getItemCount() {
            return list.size();
        }

        static class VH extends RecyclerView.ViewHolder {
            TextView title, desc, amount, date;

            VH(View v) {
                super(v);
                title = v.findViewById(R.id.transaction_title);
                desc = v.findViewById(R.id.transaction_description);
                amount = v.findViewById(R.id.transaction_amount);
                date = v.findViewById(R.id.transaction_date);
            }
        }
    }
}
