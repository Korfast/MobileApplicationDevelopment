package com.example.photoprintcalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Spinner sizeSpinner;
    private EditText quantityEditText;
    private TextView resultTextView;

    // Массив доступных размеров и соответствующие им цены за 1 фото (руб)
    private String[] sizes = {"10x15 см", "15x21 см", "20x30 см", "30x45 см"};
    private double[] prices = {5.0, 10.0, 20.0, 35.0};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sizeSpinner = findViewById(R.id.sizeSpinner);
        quantityEditText = findViewById(R.id.quantityEditText);
        resultTextView = findViewById(R.id.resultTextView);

        // Настраиваем адаптер для Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, sizes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sizeSpinner.setAdapter(adapter);
    }

    // Метод, вызываемый при нажатии на кнопку (android:onClick="calculatePrice")
    public void calculatePrice(View view) {
        String quantityStr = quantityEditText.getText().toString().trim();

        if (quantityStr.isEmpty()) {
            Toast.makeText(this, "Введите количество фотографий", Toast.LENGTH_SHORT).show();
            return;
        }

        int quantity;
        try {
            quantity = Integer.parseInt(quantityStr);
            if (quantity <= 0) {
                Toast.makeText(this, "Количество должно быть больше 0", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Введите целое число", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedPosition = sizeSpinner.getSelectedItemPosition();
        double pricePerOne = prices[selectedPosition];
        double total = pricePerOne * quantity;

        resultTextView.setText(String.format("Итоговая стоимость: %.2f руб.", total));
    }
}