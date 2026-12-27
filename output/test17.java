import java.util.HashMap;
import java.util.Map;

public class test17 {
    public static void main(String[] args) {
        String[] names = {
            "小林", "小周", "小林", "小陈", "小周", "小林"
        };

        Map<String, Integer> counts = countNames(names);

        System.out.println("姓名种类：" + counts.size());
        System.out.println("小林次数：" + counts.get("小林"));
        System.out.println("小周次数：" + counts.get("小周"));
        System.out.println("是否有小王：" + counts.containsKey("小王"));

        Map<String, Integer> emptyCounts =
                countNames(new String[0]);
        System.out.println("空名单种类：" + emptyCounts.size());
    }

    static Map<String, Integer> countNames(String[] names) {
        Map<String,Integer> a=new HashMap<>();
        for(String name:names){
            int b=a.getOrDefault(name,0);
            a.put(name,b+1);
        }
        return a;
    }
}