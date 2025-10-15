package com.example.quiz_app_RANJAN;

import android.os.Bundle;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SqlQuestionActivity extends AppCompatActivity {
    int flag = 0;
    int marks = 0;
    public static int correct = 0;
    int wrong = 0;

    String[] questions = {
            "1. What does SQL stand for?",
            "2. Which SQL statement is used to extract data from a database?",
            "3. Which command is used to remove all records from a table without removing the table itself?",
            "4. Which of the following is the correct syntax to update data in SQL?",
            "5. Which keyword is used to sort the result-set in SQL?"
    };

    String[] options = {
            "Structured Query Language", "Strong Question Language", "Sequential Query Language", "Structured Question Language",
            "EXTRACT", "GET", "SELECT", "OPEN",
            "DELETE", "TRUNCATE", "REMOVE", "DROP",
            "UPDATE table_name SET column1 = value1 WHERE condition", "MODIFY table_name SET column1 = value1", "CHANGE table_name", "ALTER table_name",
            "ORDER BY", "SORT", "GROUP BY", "RANK"
    };

    String[] answers = {
            "Structured Query Language",
            "SELECT",
            "TRUNCATE",
            "UPDATE table_name SET column1 = value1 WHERE condition",
            "ORDER BY"
    };



    TextView quitBtn, dispNo, score, question;
    Button next;
    RadioGroup radio_g;
    RadioButton rb1, rb2, rb3, rb4;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sql_question);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        quitBtn = findViewById(R.id.quitBtn);
        question = findViewById(R.id.question);
        score = findViewById(R.id.score);
        dispNo = findViewById(R.id.dispNo);
        next = findViewById(R.id.nextBtn);
        radio_g = findViewById(R.id.answerGroup);
        rb1 = findViewById(R.id.radioBtn1);
        rb2 = findViewById(R.id.radioBtn2);
        rb3 = findViewById(R.id.radioBtn3);
        rb4 = findViewById(R.id.radioBtn4);

        question.setText(questions[flag]);
        rb1.setText(options[0]);
        rb2.setText(options[1]);
        rb3.setText(options[2]);
        rb4.setText(options[3]);

        next.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                if(radio_g.getCheckedRadioButtonId() == -1){
                    Toast.makeText(SqlQuestionActivity.this, "please select an option", Toast.LENGTH_LONG).show();
                    return;
                }
                RadioButton uAnswer = findViewById(radio_g.getCheckedRadioButtonId());
                String ansText = uAnswer.getText().toString();

                if(ansText.equals(answers[flag])){
                    correct++;
                    Toast.makeText(SqlQuestionActivity.this, "Hurray!! it was correct", Toast.LENGTH_LONG).show();

                }else {
                    wrong++;
                    Toast.makeText(SqlQuestionActivity.this, "Ohh!! it was incorrect", Toast.LENGTH_LONG).show();
                }
                flag++;
                if(score!= null){
                    score.setText("" + correct);
                    if(flag<questions.length){
                        question.setText(questions[flag]);
                        rb1.setText(options[flag*4]);
                        rb2.setText(options[flag*4 + 1]);
                        rb3.setText(options[flag*4 + 2]);
                        rb4.setText(options[flag*4 + 3]);

                        dispNo.setText((flag + 1) + "/" + questions.length);
                    }else {
                        marks = correct;
                        Intent intent = new Intent(SqlQuestionActivity.this, ResultActivity.class);
                        intent.putExtra("attempted", flag);
                        intent.putExtra("correct", correct);
                        intent.putExtra("wrong", wrong);
                        startActivity(intent);
                        finish();
                    }
                    radio_g.clearCheck();
                }

            }
        });
        quitBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = (new Intent(SqlQuestionActivity.this, ResultActivity.class));
                intent.putExtra("attempted", flag);
                intent.putExtra("correct", correct);
                intent.putExtra("wrong", wrong);
                startActivity(intent);
                finish();
            }
        });


    }
}