/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dumaogstacklinkedlist;

/**
 *
 * @author User
 */
public class DumaogStackLinkedList {
   
    private Node top;

    public DumaogStackLinkedList(int id, String name, double salary) {
        this.top = null;
    }
     
    public void push(Node data){
        if (top == null) {
            System.out.println("Empty.");
        }else {
            data.next = top;
            top = data;
        }
        System.out.println("Data value" + data + " enter value:");
    }
    public int pop(){
        if (top == null) {
            System.out.println("Empty.");
            return -1;
        } else {
            int data = top.data;
            top = top.next;
            return data;
        }
        
    }
    public int peek(){
        if (top == null) {
            System.out.println("Empty.");
        }
        return top.data;
        
    }
    public boolean isEmpty(){
        return top == null;
        
        
    }
    
}
