public class Palindrom {
    public static void main(String[] args) {
        String name="mam";
        int len=name.length();
        String rev="";
        for(int i=len-1;i>=0;i--)
        {
            rev=rev+name.charAt(i);
            }
            if(rev.equals(name)){

            
             System.out.println("palindrome");
        }
    
        else {
             System.out.println("not palindrom");
        }
            
    }
}
    

