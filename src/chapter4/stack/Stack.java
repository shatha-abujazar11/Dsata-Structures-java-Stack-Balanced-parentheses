/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chapter4.stack;

public class Stack<T> {
    class node<T> {
        T data;
        node<T> next;
        
        public node(T data){ 
            this.data=data; 
            this.next=null;
        }
    }
    private node<T> top ;
    private int size;
    
    public Stack(){
        this.top=null;
        this.size=0;
    }
 
    public void push(T data){
        node<T> newnode = new node(data);
        newnode.next=top;
        top=newnode;
        size++;
    
    }
    
    public boolean isEmpty(){
        return top==null;
    }
    
    public T pop(){ 
        if(isEmpty()){
            System.out.println("the stack is empty");
            return null;
        }
        
        T data = top.data;
        top = top.next;
        size--;
        return data;
        
        }
    public T peek (){
        if(isEmpty()){
            System.out.println("the stack is empty");
            return null;
        }
        
        return top.data;
    }  
}
