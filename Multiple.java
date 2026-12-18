class Multiple{
    public static void main(String[] args) {
        String str1="Hello";
        String str2 = new String("Hello");
        String str3 =  "Hello";
        System.out.println(str1==str2);
        System.out.println(str1==str3);
        str1= str1+"123";
        System.out.println(str1);
    }
}

//why string is immutable?
/* commmon string method
method 
length */