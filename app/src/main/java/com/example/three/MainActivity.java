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
    double a;
    boolean textcheck;
    private void chooseOperator(char operator) {
        String input = Textbox.getText().toString();

        if (input.isEmpty()) {
            return;
        }

        double current = Double.parseDouble(input);

        if (c != '\0') {
            switch (c) {
                case '+': a += current; break;
                case '-': a -= current; break;
                case '*': a *= current; break;
                case '/':
                    if (current == 0) {
                        Textbox.setText("Can't divide by 0");
                        c = '\0';
                        return;
                    }
                    a /= current;
                    break;
            }
        } else {
            a = current;
        }

        c = operator;
        Textbox.setText("");
        textcheck = false;
    }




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
                if (textcheck) {
                    Textbox.setText("");
                    textcheck = false;
                }
                Textbox.append("0");
            }
        });
        One.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (textcheck) {
                    Textbox.setText("");
                    textcheck = false;
                }
                Textbox.append("1");
            }
        });
        Two.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (textcheck) {
                    Textbox.setText("");
                    textcheck = false;
                }
                Textbox.append("2");
            }
        });
        Three.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (textcheck) {
                    Textbox.setText("");
                    textcheck = false;
                }
                Textbox.append("3");
            }
        });
        Four.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (textcheck) {
                    Textbox.setText("");
                    textcheck = false;
                }
                Textbox.append("4");
            }
        });
        Five.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (textcheck) {
                    Textbox.setText("");
                    textcheck = false;
                }
                Textbox.append("5");
            }
        });
        Six.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (textcheck) {
                    Textbox.setText("");
                    textcheck = false;
                }
                Textbox.append("6");
            }
        });
        Seven.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (textcheck) {
                    Textbox.setText("");
                    textcheck = false;
                }
                Textbox.append("7");
            }
        });
        Eight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (textcheck) {
                    Textbox.setText("");
                    textcheck = false;
                }
                Textbox.append("8");
            }
        });
        Nine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (textcheck) {
                    Textbox.setText("");
                    textcheck = false;
                }
                Textbox.append("9");

            }
        });
        plusButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chooseOperator('+');
            }
        });
        mulButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chooseOperator('*');
            }
        });
        minusButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chooseOperator('-');
            }
        });
        divButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chooseOperator('/');
            }
        });
        equalButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = Textbox.getText().toString();

                if (input.isEmpty() || c == '\0') {
                    return;
                }

                double current = Double.parseDouble(input);

                switch (c) {
                    case '+': a += current; break;
                    case '-': a -= current; break;
                    case '*': a *= current; break;
                    case '/':
                        if (current == 0) {
                            Textbox.setText("Can't divide by 0");
                            c = '\0';
                            return;
                        }
                        a /= current;
                        break;
                }

                Textbox.setText(String.valueOf(a));
                c = '\0';
                textcheck = true;
            }
        });
        clearButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Textbox.setText("");

            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}