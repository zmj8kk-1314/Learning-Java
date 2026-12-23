import java.util.ArrayList;
import java.util.List;

public class test15 {
    public static void main(String[] args) {
        List<String> books = new ArrayList<>();
        books.add("Java入门");
        books.add("算法笔记");
        books.add("数据库基础");
        books.set(1, "数据结构");
        printBooks(books);

        System.out.println("删除下标 1：" + removeAt(books, 1));
        System.out.println("删除下标 -1：" + removeAt(books, -1));
        System.out.println("删除下标 2：" + removeAt(books, 2));
        printBooks(books);

        List<String> emptyBooks = new ArrayList<>();
        System.out.println("删除空书单下标 0：" + removeAt(emptyBooks, 0));
        printBooks(emptyBooks);
    }

    static void printBooks(List<String> books) {
        if(books.size()==0){
            System.out.println("书单为空");
        }
        for(int i=0;i<books.size();i++){
            System.out.println(i+1+"."+books.get(i));
        }
    }

    static boolean removeAt(List<String> books, int index) {
        if(index<0||index>=books.size()){
            return false;
        }
        books.remove(index);
        return true;
    }
}