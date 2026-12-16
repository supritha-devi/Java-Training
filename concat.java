public class concat {
    public static void main(String[] args){
        String a = "java";
        a=a.concat("programming");
        System.out.println(a);

        String b = new String("java");
        b=b.concat("programming");
        System.out.println(b);
        System.out.println(b.length());
        System.out.println(b.charAt(1));
        boolean c = a.equals(b);
        System.out.println(c);
        System.out.println(a==b);

        String name1 = "praveena";

        String name2 = "prathiksha";
        System.out.println (name2.substring(0,6));
        String result = name1.substring(0,3);
        System.out.println(result);
        
        int num = 56;

        System.out.println(name1+" "+name2);
        System.out.println(name1+" "+num);

        System.out.println(a.charAt(3));

        System.out.println(a.toUpperCase());

        String d = "cataaa ";
        System.out.println(d.trim());

        System.out.println(d.contains("a"));
        System.out.println(d.indexOf("a"));
        System.out.println(d.lastIndexOf("a"));
        System.out.println(d.startsWith("c"));
        System.out.println(d.endsWith("c"));




    }
    
}
