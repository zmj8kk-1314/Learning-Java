public class test14 {
    public static void main(String[] args) {
        SignupEntry<String, Integer> count =
                new SignupEntry<>("Java基础", 2);
        printEntry(count);

        count.setValue(3);
        printEntry(count);

        SignupEntry<Integer, String> student =
                new SignupEntry<>(101, "小林");
        printEntry(student);
    }

    static <k, v> void printEntry(SignupEntry<k,v> entry) {
        System.out.print("键："+entry.getkey()+", ");
        System.out.println("值："+entry.getvalue());
    }
}

class SignupEntry<k, v> {
    private k key;
    private v value;
    SignupEntry(k key,v value){
        this.key=key;
        this.value=value;
    }
    k getkey(){
        return key;
    }
    v getvalue(){
        return value;
    }
    void setValue(v value){
        this.value=value;
    }
}