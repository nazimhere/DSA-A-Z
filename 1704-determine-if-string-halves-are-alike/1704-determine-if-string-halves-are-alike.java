class Solution {
    public boolean halvesAreAlike(String s) {
        String a="";
        String b="";
        for(int i=0;i<s.length();i++){
            if(i<s.length()/2){
                a+=s.charAt(i);
            }
            else{
                b+=s.charAt(i);
            }
        }
      a=  a.toLowerCase();
       b=   b.toLowerCase();
          int acoount=0;
         for(int i=0;i<a.length();i++){
           if(a.charAt(i)=='a' || a.charAt(i)=='e' || a.charAt(i)=='i' || a.charAt(i)=='o' || a.charAt(i)=='u'){
                acoount++;
            }
         }   
         int bcoount=0;
         for(int i=0;i<b.length();i++){
           if(b.charAt(i)=='a' || b.charAt(i)=='e' || b.charAt(i)=='i' || b.charAt(i)=='o' || b.charAt(i)=='u'){
                bcoount++;
            }
         }
         return (acoount==bcoount);
    }
}