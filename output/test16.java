import java.util.HashSet;
import java.util.Set;

public class test16 {
    public static void main(String[] args) {
        String[] registrations = {
            "小林", "小周", "小林", "小陈", "小周"
        };

        Set<String> attendees = buildAttendees(registrations);

        System.out.println("去重后人数：" + attendees.size());
        System.out.println("是否有小周：" + attendees.contains("小周"));
        System.out.println("删除小林：" + attendees.remove("小林"));
        System.out.println("删除小王：" + attendees.remove("小王"));
        System.out.println("删除后人数：" + attendees.size());

        Set<String> emptyAttendees = buildAttendees(new String[0]);
        System.out.println("空名单人数：" + emptyAttendees.size());
    }

    static Set<String> buildAttendees(String[] registrations) {
        Set<String>a=new HashSet<>();
        for(String name:registrations){
            a.add(name);
        }
        return a;
    }
}