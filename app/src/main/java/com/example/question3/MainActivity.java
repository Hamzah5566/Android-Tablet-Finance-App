package com.example.question3;




import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private static final double PRICE_TABLET_SMALL = 2500.00;
    private static final double PRICE_TABLET_MEDIUM = 3500.00;
    private static final double PRICE_TABLET_LARGE = 4500.00;
    private static final double INTEREST_RATE = 0.854;
    private static final int MONTHS = 24;

    private EditText editTextName;
    private EditText editTextMessage;
    private EditText editTextChoice;
    private TextView textViewResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextName = findViewById(R.id.editTextText);
        editTextMessage = findViewById(R.id.editTextText2);
        editTextChoice = findViewById(R.id.editTextText3);
        textViewResult = findViewById(R.id.textView5);
        Button buttonCalculate = findViewById(R.id.button);

        buttonCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateFinance();
            }
        });
    }

    private void calculateFinance() {
        String name = editTextName.getText().toString();
        String message = editTextMessage.getText().toString();
        String choice = editTextChoice.getText().toString().toUpperCase();
        double price = 0;

        if (choice.equals("S")) {
            price = PRICE_TABLET_SMALL;
        } else if (choice.equals("M")) {
            price = PRICE_TABLET_MEDIUM;
        } else if (choice.equals("L")) {
            price = PRICE_TABLET_LARGE;
        } else {
            textViewResult.setText("Invalid choice. Please enter S, M, or L.");
            return;
        }

        double totalCreditPrice = price + (price * INTEREST_RATE);
        double monthlyInstallment = totalCreditPrice / MONTHS;
        DecimalFormat df = new DecimalFormat("0.00");

        String result = "Name: " + name + "\n" +
                "Message: " + message + "\n" +
                "Monthly Installment: R" + df.format(monthlyInstallment) + "\n" +
                "Total Credit Price: R" + df.format(totalCreditPrice);

        textViewResult.setText(result);
    }
}
