/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package stacki;

/**
 *
 * @author sayyam
 */
public class StackI {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ST S = new ST();
        
        i2p("A+B-C*D/E+F");

    }
    
    public static String i2p(String exp){
        ST.nsize = exp.length();
        ST s = new ST();
        
        String cExp = "";
        for(int i = 0; i<exp.length(); i++){
            char c = exp.charAt(i);
            if(Character.isLetterOrDigit(c))
                cExp = cExp + c;
            
            else if(c == '(')
                s.push(c);
            
            else if(c == ')'){
                while(!s.isEmpty() && s.peek() !='(')
                    cExp += s.pop();
                
                if(s.peek() == '(')
                    s.pop();
            }
            else
            {
                while(!s.isEmpty() && prec(c) < prec((char) s.peek()))
                    cExp += s.pop();
                
                s.push(c);
            }
        }
        while(!s.isEmpty())
            cExp += s.pop();
        return cExp;
    }
    
    private static int prec(char op){
        if(op == '^')
            return 3;
        else if(op == '*' || op == '/')
            return 2;
        else if(op == '+' || op == '-')
            return 1;
        else return 0;
    }
}
