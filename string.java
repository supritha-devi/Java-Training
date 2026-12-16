public class string {
    public static void main(String[] args){
        
        StringBuilder s = new StringBuilder("java");
        System.out.println(s.append("Programming"));
        System.out.println(s.delete(0,2));
        System.out.println(s.deleteCharAt(0));
        System.out.println(s.replace(0,3,"world"));
        System.out.println(s.reverse());
        System.out.println(s.length());
        System.out.println(s.charAt(0));
        s.setCharAt(0,'m');
        System.out.println(s);
        System.out.println(s.capacity());
        
    }
    
}
