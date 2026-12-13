package com.example.three;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText Textbox;
    private Button equalButton;
    private Button clearButton;
    private Button Nine;
    private Button plusButton;
    private Button Six;
    private Button Seven;
    private Button Eight;
    private Button minusButton;
    private Button Five;
    private Button Four;
    private Button Three;
    private Button mulButton;
    private Button Zero;
    private Button One;
    private Button Two;
    private Button divButton;
    char c;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        equalButton=findViewById(R.id.equalButton);
        clearButton=findViewById(R.id.ClearButton);
        Nine=findViewById(R.id.Nine);
        Eight=findViewById(R.id.Eight);
        Seven=findViewById(R.id.Seven);
        Six=findViewById(R.id.Six);
        Five=findViewById(R.id.Five);
        Four=findViewById(R.id.Four);
        Three=findViewById(R.id.Three);
        Two=findViewById(R.id.Two);
        One=findViewById(R.id.One);
        Zero=findViewById(R.id.Zero);
        plusButton=findViewById(R.id.plusButton);
        minusButton=findViewById(R.id.minusButton);
        mulButton=findViewById(R.id.mulButton);
        divButton=findViewById(R.id.divButton);
        Textbox=findViewById(R.id.TextBox);

        Zero.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Textbox.append("0");
            }
        });
        One.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Textbox.append("1");
            }
        });
        Two.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Textbox.append("2");
            }
        });
        Three.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Textbox.append("3");
            }
        });
        Four.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Textbox.append("4");
            }
        });
        Five.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Textbox.append("5");
            }
        });
        Six.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Textbox.append("6");
            }
        });
        Seven.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Textbox.append("7");
            }
        });
        Eight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Textbox.append("8");
            }
        });
        Nine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Textbox.append("9");
            }
        });
        plusButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            }
        });
        mulButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            }
        });
        minusButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            }
        });
        divButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            }
        });
        equalButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switch (c) {
                    case '/':
                        }
                        break;
                }
            }
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}