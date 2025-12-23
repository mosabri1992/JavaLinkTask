package chapter12;

import java.util.Map;

public class GradeBook {
    public static void main(String[] args) {
        Map <String,Integer> grades=TestResults.getOriginalGrades();
        Map <String,Integer> makeUpGrades=TestResults.getMakeUpGrades();

        for (String student: grades.keySet()){
            int originalScore=grades.get(student);
            int makeUpScore=makeUpGrades.get(student);
            if (makeUpScore>originalScore){
                grades.put(student,makeUpScore);
            }
        }

        System.out.println("Final Grades:");
        grades.forEach((k,v)->System.out.println(k+":"+v));
    }
}
