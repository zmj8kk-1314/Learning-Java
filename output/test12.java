public class test12 {
    public static void main(String[] args) {
        LearningPlatform.CourseInfo course =
                new LearningPlatform.CourseInfo("Java基础", "王老师");
        course.printInfo();

        LearningPlatform onlinePlatform =
                new LearningPlatform("线上课堂");
        LearningPlatform.Enrollment first =
                onlinePlatform.new Enrollment("小林", "Java基础");
        first.printReceipt();

        LearningPlatform campusPlatform =
                new LearningPlatform("校内课堂");
        LearningPlatform.Enrollment second =
                campusPlatform.new Enrollment("小周", "数据结构");
        second.printReceipt();
    }
}

class LearningPlatform {
    private String platformName;

    LearningPlatform(String platformName) {
        this.platformName = platformName;
    }

    static class CourseInfo {
        private String courseName;
        private String teacherName;

        CourseInfo(String courseName, String teacherName) {
            this.courseName = courseName;
            this.teacherName = teacherName;
        }

        void printInfo() {
            System.out.println(this.courseName);
            System.out.println(this.teacherName);
        }
    }

    class Enrollment {
        private String studentName;
        private String courseName;

        Enrollment(String studentName, String courseName) {
            this.studentName = studentName;
            this.courseName = courseName;
        }

        void printReceipt() {
            System.out.println(studentName);
            System.out.println(platformName);
            System.out.println(courseName);
        }
    }
}