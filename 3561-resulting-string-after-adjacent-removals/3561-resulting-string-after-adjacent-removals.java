class Solution {
    public String resultingString(String s) {
      Stack<Character> stack=new Stack<>();
      if(s.length()==1){
        return s;
      }
      int i=1;
      stack.push(s.charAt(0));
      while(i<s.length()){
        while(!stack.isEmpty() && i<s.length() && (Math.abs(s.charAt(i)-stack.peek())==1 || stack.peek()=='z' && s.charAt(i)=='a'||stack.peek() == 'a' && s.charAt(i) == 'z')){
            stack.pop();
            i++;
        }
        if(i>=s.length()){break;}
        stack.push(s.charAt(i));
        i++;
      }
      StringBuilder result=new  StringBuilder();
      while(!stack.isEmpty()){
        result.append(stack.pop());
      }
      return result.reverse().toString();


    }
}