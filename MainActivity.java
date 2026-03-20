package com.example.lab1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText editQuestion;
    private RadioGroup groupDifficulty, groupType;
    private Button btnOk;
    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editQuestion = findViewById(R.id.editQuestion);
        groupDifficulty = findViewById(R.id.groupDifficulty);
        groupType = findViewById(R.id.groupType);
        btnOk = findViewById(R.id.btnOk);
        textResult = findViewById(R.id.textResult);

        btnOk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String question = editQuestion.getText().toString();
                int diffId = groupDifficulty.getCheckedRadioButtonId();
                int typeId = groupType.getCheckedRadioButtonId();

                if (question.trim().isEmpty() || diffId == -1 || typeId == -1) {
                    Toast.makeText(MainActivity.this, "Завершіть введення всіх даних", Toast.LENGTH_LONG).show();
                } else {
                    RadioButton rbDiff = findViewById(diffId);
                    RadioButton rbType = findViewById(typeId);

                    String result = "Питання: " + question +
                            "\nСкладність: " + rbDiff.getText() +
                            "\nТип: " + rbType.getText();

                    textResult.setText(result);
                }
            }
        });
    }
}
