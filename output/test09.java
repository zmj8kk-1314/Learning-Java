public class test09 {
    public static void main(String[] args) {
        TicketOrder regular = new TicketOrder(2);
        TicketOrder custom = new TicketOrder(2, 45);

        System.out.println(regular.total());    // 60
        System.out.println(custom.total());     // 90
        System.out.println(regular.total(15));  // 45
        System.out.println(regular.total(60));  // 0
        System.out.println(regular.total(100)); // 0
        System.out.println(regular.total(0));   // 60
    }
}
class TicketOrder {
    private int count;
    private int price;

    TicketOrder(int count) {
        this.count = count;
        this.price = 30;
    }

    TicketOrder(int count, int price) {
        this.count = count;
        this.price = price;
    }

    public int total() {
        return count * price;
    }

    public int total(int coupon) {
        if (coupon >= total()) {
            return 0;
        }
        return total() - coupon;
    }
}