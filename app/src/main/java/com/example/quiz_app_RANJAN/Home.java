package com.example.quiz_app_RANJAN;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Home extends AppCompatActivity {
    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        toolbar = findViewById(R.id.toolbar);
    }
    public void java(View view){
        startActivity(new Intent(Home.this, JavaQuestionActivity.class));
        finish();
    }
    public void python(View view){
        startActivity((new Intent(Home.this, pythonQuestionActivity.class)));
        finish();
    }
    public void js(View view){
        startActivity(new Intent(Home.this, JsQuestionActivity.class));
        finish();
    }
    public void sql(View view){
        startActivity(new Intent(Home.this, SqlQuestionActivity.class));
        finish();
    }
    public void csharp(View view){
        startActivity(new Intent(Home.this, CsharpQuestionActivity.class));
        finish();
    }
    public void php(View view){
        startActivity(new Intent(Home.this,PhpQuestionActivity.class));
        finish();
    }
    public void html(View view){
        startActivity(new Intent(Home.this, HtmlQuestionActivity.class));
        finish();
    }
    public void c(View view){
        startActivity(new Intent(Home.this, CQuestionActivity.class));
        finish();
    }
}