import java.util.*;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {


        // 학생 이름 목록 (ArrayList)
        List<String> students = new ArrayList<>();
        students.add("철수");
        students.add("영희");
        students.add("민수");

        // 학생별 점수 (HashMap)
        Map<String, Integer> scores = new HashMap<>();
        scores.put("철수", 90);
        scores.put("영희", 85);
        scores.put("민수", 95);

        // 출석한 학생 (Set - 중복 없이)
        Set<String> attendance = new HashSet<>();
        attendance.add("철수");
        attendance.add("철수"); // 중복 무시
        attendance.add("영희");

        // 전체 학생 점수 출력
        for (String name : students) {
            System.out.println(name + " 점수: " + scores.get(name));
        }

        // 출석 인원
        System.out.println("출석 인원: " + attendance.size());
    }
}