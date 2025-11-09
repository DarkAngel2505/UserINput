package com.example.userinput;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText nameEditText;
    private Button helloButton;
    private TextView greetingTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize the views
        nameEditText = findViewById(R.id.nameEditText);
        helloButton = findViewById(R.id.helloButton);
        greetingTextView = findViewById(R.id.greetingTextView);

        // Set a click listener on the button
        helloButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Get the name from the EditText
                String name = nameEditText.getText().toString().trim();

                // Check if the name is not empty
                if (!name.isEmpty()) {
                    // Display the greeting message
                    greetingTextView.setText("Hello " + name + "!");
                } else {
                    // Optional: Show a default message if the name is empty
                    greetingTextView.setText("Hello!");
                }
            }
        });
    }
}