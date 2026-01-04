/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chapter4.stack;

import static java.lang.Math.exp;


public class Stackimplemntation {
   
    public static boolean isBalanced(String exp){
         // Stack to store opening brackets
        Stack <Character> stack = new Stack ();
        char[] array = exp.toCharArray();
        
        for(char ch : array){
            // If opening bracket, push it into the stack
            if(ch=='(' || ch =='{' || ch =='[' ){
                stack.push(ch);
            }
            //closung parenthesis
            else if (ch==')'){
                if(stack.isEmpty()){
                    return false;
                }
                else {
                  if(stack.peek()=='('){
                    stack.pop();
                 }
                  else{
                    return false;
                  }
                 }
            }
            //closing curly bracket
            else if (ch=='}'){
                if(stack.isEmpty()){
                    return false;
                }
               else{
                 if(stack.peek()=='{'){
                     stack.pop();
                 }
                 else{
                     return false;
                 }
           }
            } 
            //closing sequare bracket
            else if (ch==']'){
                if(stack.isEmpty()){return false;}
                else{
                 if(stack.peek()=='['){stack.pop();}
                 else{return false;}
             }
        }
            
            } 
        return stack.isEmpty();
        
        }
    
    
    public static void main(String[] args) {

        String[] testExpressions = {
            "(2 + 3) * {4 - 1}",
            "((5 + 2) * 3",
            "({[]})",
            "({[}])",
            "())",
            "((()))",
            "3*(1)+{2}",
            "{}()[])",
            "[{()}](){}",
            "[(])"
        };
        // Print result for each test case
        for (String expression : testExpressions) {
            if (isBalanced(expression)){
                System.out.println(expression + " -> " +"Balanced");
            } else {
                System.out.println(expression + " -> " +"Not balanced");
            }
        }
    }
}
