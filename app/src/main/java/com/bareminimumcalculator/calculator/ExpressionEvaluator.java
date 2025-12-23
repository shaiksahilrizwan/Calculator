package com.bareminimumcalculator.calculator;

import java.util.HashMap;
import java.util.Stack;
import java.lang.Double;

public class ExpressionEvaluator {
    // Needed variables and Storage Classes for computation
    private String expression;
    Stack<Character> op;
    Stack<Double> num;
    HashMap<Character,Integer> priority;

    public ExpressionEvaluator(String expression) {
        this.expression = expression;
        this.op=new Stack<>();
        this.num=new Stack<>();
        this.priority=new HashMap<Character,Integer>();
        priority.put('(',5);
        priority.put(')',5);
        priority.put('*',4);
        priority.put('/',4);
        priority.put('+',3);
        priority.put('-',3);
    }
    /**
     *
     * @param val1
     * @param val2
     * @param operator
     * @return double value the result of val2 operator val1
     * It takes two double parameters and a operator character that can be associated with the
     * simple Math Operators and perform the operation between the val1 and val2
     * the parameters and returns the double value
     */
    public  double eval(double val1,double val2,char operator){
        switch (operator) {
            case '+':
                return val1+val2;
            case '-':
                return val1-val2;
            case '*':
                return val1*val2;
            case '/':
                return val1/val2;
            default:
                throw new AssertionError();
        }
    }

    public void setExpression(String expression) {
        this.expression = expression;
    }

    public String getExpression() {
        return expression;
    }

    /**
     *
     * @return A String representing overall calculation value
     */
    public String getEvaluatedExpression() throws Exception{
        if(expression==null || expression=="")
            throw new Exception("Enter the Numbers to calculate");
        if(expression.charAt(0)=='.'){
            expression ="0"+ expression;
        }
        int i=0;
        while(i< expression.length()){
            // get the chanracter
            char curr= expression.charAt(i);
            // check if it is operator or not
            if(curr !='*' && curr !='+' && curr!='-'  && curr !='/' && curr !='(' && curr != ')'){
                // checking and extracting numbers that are not single digit
                if(!(i-1<0) && expression.charAt(i-1)!='*' && expression.charAt(i-1)!='+' && expression.charAt(i-1)!='-' && expression.charAt(i-1)!='/' && expression.charAt(i-1)!='(' && expression.charAt(i-1)!=')'){
                    String decimal="";
                    decimal+=num.pop().intValue();
                    int deciStart=i;
                    while(deciStart< expression.length() && expression.charAt(deciStart)!='*' && expression.charAt(deciStart)!='-' && expression.charAt(deciStart)!='+' && expression.charAt(deciStart)!='/' && expression.charAt(deciStart)!='(' && expression.charAt(deciStart)!=')'){
                        char element= expression.charAt(deciStart);
                        decimal+=String.valueOf(element);
                        deciStart++;
                    }
                    num.push(Double.valueOf(decimal));
                    i=deciStart-1;
                }else{
                    // single digit numbers
                    num.push(Double.valueOf(String.valueOf(curr)));
                }
            }
            else{
                // based upon priority and empttness of Stack
                if(op.isEmpty() || curr=='(')
                    op.push(curr);
                else if(!op.isEmpty()){
                    // if the peek element is ( then push the operator to stack
                    if(curr!=')' && op.peek()=='(')
                        op.push(curr);
                    else if(curr==')'){
                        // solve the expression within the brackets
                        while(op.peek()!='('){
                            double val2=num.pop();
                            double val1=num.pop();
                            num.push(eval(val1,val2,op.pop()));
                        }
                        // pop the (
                        op.pop();
                    }
                    // do the priority wise calculation
                    else if(priority.get(op.peek())>=priority.get(curr)){
                        double val2=num.pop();
                        double val1=num.pop();
                        num.push(eval(val1,val2,op.pop()));
                        op.push(curr);
                    }
                    else{
                        op.push(curr);
                    }
                }
            }
            i++;
        }
        // left over numbers and operators
        while(num.size()>1 && !op.isEmpty()){
            double val2=num.pop();
            double val1=num.pop();
            num.push(eval(val1,val2,op.pop()));
        }
        return ""+num.pop();
    }
}