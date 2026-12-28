public class Test18 {
    public static void main(String[] args) {
        int[] numbers = {4, 1, 6};

        System.out.println(sumFrom(numbers, 0));
        System.out.println(sumFrom(numbers, 1));
        System.out.println(sumFrom(numbers, numbers.length));
        System.out.println(sumFrom(new int[0], 0));
    }

    static int sumFrom(int[] numbers, int index) {
        if(index==numbers.length){
            return 0;
        }
        return numbers[index]+sumFrom(numbers, index+1);
    }
}
