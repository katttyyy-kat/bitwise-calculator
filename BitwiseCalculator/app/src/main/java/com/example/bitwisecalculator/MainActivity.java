package com.example.bitwisecalculator;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{

    TextView resultTv,solutionTv;
    MaterialButton buttonBrackenOpen,buttonBrackenClose,buttonShiftLeft,buttonShiftRight;
    MaterialButton buttonAnd,buttonOr,buttonNot;
    MaterialButton button0,button1,button2,button3,button4,button5,button6,button7,button8,button9;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        resultTv = findViewById(R.id.result_tv);
        solutionTv = findViewById(R.id.solution_tv);

        assignId(buttonBrackenOpen,R.id.button_open_bracket);
        assignId(buttonBrackenClose,R.id.button_close_bracket);
        assignId(buttonBrackenOpen,R.id.button_open_bracket);
        assignId(buttonShiftLeft,R.id.button_shift_left);
        assignId(buttonShiftRight,R.id.button_shift_right);
        assignId(buttonAnd,R.id.button_and);
        assignId(buttonOr,R.id.button_or);
        assignId(buttonNot,R.id.button_xor);
        assignId(button0,R.id.button_0);
        assignId(button1,R.id.button_1);
        assignId(button2,R.id.button_2);
        assignId(button3,R.id.button_3);
        assignId(button4,R.id.button_4);
        assignId(button5,R.id.button_5);
        assignId(button6,R.id.button_6);
        assignId(button7,R.id.button_7);
        assignId(button8,R.id.button_8);
        assignId(button9,R.id.button_9);


    }

    void assignId(MaterialButton btn, int id){
        btn = findViewById(id);
        btn.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        MaterialButton button = (MaterialButton) view;
        String buttonText = button.getText().toString();
        String dataToCalculate = solutionTv.getText().toString();

        if(buttonText.equals("=")) {
            solutionTv.setText(resultTv.getText());
            return;
        }

        String getResult(String data){
            try{
                Context context = Context.enter();
                context.setOptimizationLevel(-1);
                Scriptable scriptable = context.initStandardObjects();
                String finalResult = context.evaluateString(scriptable,data,"Javascript",1,null);
                if(finalResult.endsWith(".0")){
                    finalResult = finalResult.replace(".0", "");
                }
                return finalResult;
            }catch ((Exception e) {
                return "Error";
            }
        }
    }
}