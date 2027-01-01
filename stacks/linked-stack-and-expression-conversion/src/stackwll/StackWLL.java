/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package stackwll;

/**
 *
 * @author sayyam
 */
public class StackWLL {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
//        Stk<Integer> s = new Stk<Integer>();
//        Stk<String> c = new Stk<String>();
//        
//        s.isEmpty();
//        s.push(20);
//        s.push(30);
//        s.push(40);
//        s.print();
//        s.peek();
//        s.pop();
//        s.print();
//        s.pop();
//        s.peek();
//        s.print();
        
          InToPost i = new InToPost();
          System.out.println(i.postfix("((A+B)-((C*D)/E))+F"));
          In2Pre p = new In2Pre();
          
          System.out.println(p.inToPre("((A+B)-((C*D)/E))+F"));
    }
}
