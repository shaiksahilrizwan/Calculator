package com.bareminimumcalculator.calculator;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private AppCompatButton ac;
    private AppCompatButton leftBracket;
    private AppCompatButton rightBracket;
    private AppCompatButton one;
    private AppCompatButton two;
    private AppCompatButton three;
    private AppCompatButton four;
    private AppCompatButton five;
    private AppCompatButton six;
    private AppCompatButton seven;
    private AppCompatButton eight;
    private AppCompatButton nine;
    private AppCompatButton add;
    private AppCompatButton sub;
    private AppCompatButton multiply;
    private AppCompatButton divide;
    private AppCompatButton point;
    private AppCompatButton equal;
    private AppCompatButton zero;
    private String inputExpression;
    private TextView tv;
    private TextView tvOutput;
    private TextView errorDialogTv;
    private ExpressionEvaluator ev;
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
        ac=findViewById(R.id.ac);
        zero=findViewById(R.id.zero);
        one=findViewById(R.id.one);
        two=findViewById(R.id.two);
        three=findViewById(R.id.three);
        four=findViewById(R.id.four);
        five=findViewById(R.id.five);
        six=findViewById(R.id.six);
        seven=findViewById(R.id.seven);
        eight=findViewById(R.id.eight);
        nine=findViewById(R.id.nine);
        rightBracket=findViewById(R.id.rightBracket);
        leftBracket=findViewById(R.id.leftBracket);
        point=findViewById(R.id.point);
        equal=findViewById(R.id.equal);
        add=findViewById(R.id.add);
        sub=findViewById(R.id.sub);
        multiply=findViewById(R.id.multiply);
        divide=findViewById(R.id.divide);
        tv=findViewById(R.id.inputSection);
        inputExpression="";
        ev=new ExpressionEvaluator("");
        tvOutput=findViewById(R.id.outputSection);
    }
    public void clickListner(View v) {
        AppCompatButton btn=(AppCompatButton)v;
        if(btn.getText().toString().equalsIgnoreCase("×"))
            inputExpression+="*";
        else if(btn.getText().toString().equalsIgnoreCase("÷"))
            inputExpression+="/";
        else
            inputExpression+=btn.getText().toString();
        ev.setExpression(inputExpression);
        tv.setText(ev.getExpression());
    }
    public void clearInput(View v){
            inputExpression = "";
            ev.setExpression(inputExpression);
            tv.setText("0");
            tvOutput.setText("0");
    }
    public void backSpace(View v){
        String str = inputExpression;
        if (!str.isEmpty() && str!=null) {
            inputExpression=str.substring(0, str.length() - 1);
            ev.setExpression(inputExpression);
            tv.setText(ev.getExpression());
        }
    }
    public void evaluateInput(View v){
        try {
            String output=ev.getEvaluatedExpression();
            if(output.endsWith(".0"))
                output=output.substring(0, output.length() - 2);
            tvOutput.setText(output);
        }catch (Exception e){
            Dialog d= new Dialog(MainActivity.this);
            d.setContentView(R.layout.error_dialog);
            TextView errorTv=d.findViewById(R.id.errorDialogTv);
            errorTv.setText(e.getMessage());
            d.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public void onCancel(DialogInterface dialog) {
                    d.dismiss();
                }
            });
            d.show();
        }catch (StackOverflowError e){
            Dialog d= new Dialog(MainActivity.this);
            TextView errorTv=d.findViewById(R.id.errorDialogTv);
            errorTv.setText("Wrong Expression or The Calculation is too complex to perform ");
            d.setContentView(R.layout.error_dialog);
            d.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public void onCancel(DialogInterface dialog) {
                    clearInput(v);
                    d.dismiss();
                }
            });
            d.show();
        }
    }
}