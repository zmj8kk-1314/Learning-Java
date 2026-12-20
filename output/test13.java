public class test13 {
    public static void main(String[] args) {
        printRequest("1");
        printRequest("3");
        printRequest("5");
        printRequest("0");
        printRequest("6");
        printRequest("abc");
        printRequest("2147483648");
        printRequest(" 3 ");
    }

    static int parseSeats(String text) {
        int a=Integer.parseInt(text);
        if(a>=1&&a<=5){
            return a;
        }
        else{
            throw new IllegalArgumentException("人数必须在1到5之间");
        }
    }

    static void printRequest(String text) {
        try{
            int b=parseSeats(text);
            System.out.println("报名人数："+b);
        }
        catch(NumberFormatException error){
            System.out.println("请输入可表示为int的整数");
        }
        catch(IllegalArgumentException error){
            System.out.println(error.getMessage());
        }
    }
}