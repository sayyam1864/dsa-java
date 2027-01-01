/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stackwll;

/**
 *
 * @author sayyam
 */
public class In2Pre {
    
    Stk<Character> s = new Stk<>();
    
    public String inToPre(String exp){
        String str = "";
        String e = Reverse(exp);
        
        for(int i = 0; i < e.length(); i++){
            
            char c = e.charAt(i);
            
            if(Character.isLetterOrDigit(c)){
                str += c;
            }
            else if(c == '('){
                s.push(c);
            }
            else if(c == ')'){
                while(!s.isEmpty() && s.peek() != '('){
                    str += s.pop();
                    
                    if(!s.isEmpty() && s.peek() == '(')
                        s.pop();
                }
            }
            else{
                while(!s.isEmpty() && (prec(c) < prec(s.peek()) || 
      (prec(c) == prec(s.peek())))){
                    
                    str += s.pop();
                }  
                
                s.push(c);
                        
            }   
        }
        while(!s.isEmpty()){
            str += s.pop();
        }
        
        
       
        return Reverse(str);
    }
    
    private static int prec(char e){
        if(e == '^')
            return 3;
        if(e == '*' || e == '/')
            return 2;
        if(e == '+' || e == '-')
            return 1;
        else return 0;
    }
    
    public String Reverse(String e){
        String str = "";
        for(int i = 0; i< e.length(); i++){
            char c = e.charAt(i);
            if(c == '('){
                s.push(')');
            }
            else if(c == ')'){
                s.push('(');
            }
            else
            s.push(c);
        }
        
        for(int i= 0; i<e.length(); i++){
            str += s.pop();
        }
        
        return str;
    }
    
}
