package com.example.ex016;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.ex016.R;

/**
 * calculator activity using a context menu on the output TextView.
 */
public class MainActivity extends AppCompatActivity {

    EditText etNum1, etNum2;
    TextView tvResult;

    /**
     * Initializes views and registers the context menu on the result TextView.
     *
     * @param savedInstanceState saved activity state
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);
        tvResult = findViewById(R.id.tvResult);

        registerForContextMenu(tvResult);
    }

    /**
     * Populates the context menu with the four basic arithmetic operations.
     *
     * @param menu     context menu to populate
     * @param v        registered view
     * @param menuInfo extra menu information
     */
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.add(0, 1, 0, "Add (+)");
        menu.add(0, 2, 1, "Subtract (-)");
        menu.add(0, 3, 2, "Multiply (*)");
        menu.add(0, 4, 3, "Divide (/)");
    }

    /**
     * Calculates and displays the result of the selected arithmetic operation.
     *
     * @param item selected context menu item
     * @return true if the event was handled
     */
    @Override
    public boolean onContextItemSelected(MenuItem item) {
        double n1 = Double.parseDouble(etNum1.getText().toString());
        double n2 = Double.parseDouble(etNum2.getText().toString());
        double res = 0;

        int id = item.getItemId();
        if (id == 1) {
            res = n1 + n2;
        } else if (id == 2) {
            res = n1 - n2;
        } else if (id == 3) {
            res = n1 * n2;
        } else if (id == 4) {
            if (n2 == 0) {
                tvResult.setText("Cannot divide by 0");
                return true;
            }
            res = n1 / n2;
        }

        tvResult.setText("Result: " + res);
        return true;
    }
}