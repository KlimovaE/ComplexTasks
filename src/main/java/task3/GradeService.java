package task3;

import java.util.ArrayList;
import java.util.List;

public class GradeService <T extends Number>{
    private List<StudentGrade<T>> studentGrades;

    public GradeService() {
        studentGrades = new ArrayList<>();
    }

    /*Метод для добавления оценки (addGrade), который также валидирует оценку на предмет того, что она не отрицательна.
Метод для расчёта среднего значения оценок по конкретному предмету.
Обработка исключений через InvalidGradeException, если оценка некорректна.

     */

    public synchronized void addGrade(StudentGrade studentGrade){
        if (studentGrade.getStudentName() == null || studentGrade.getStudentName().replaceAll("\\s+", "").isEmpty()) {
            throw new InvalidGradeException("Имя не может быть пустым или null");
        }
        if (studentGrade.getSubject() == null || studentGrade.getSubject().replaceAll("\\s+", "").isEmpty()) {
            throw new InvalidGradeException("Предмет не может быть null");
        }
        if (studentGrade.getGrade() == null) {
            throw new InvalidGradeException("Оценка не может быть пустым или null");
        }

        if (studentGrade.getGrade().doubleValue() <= 0) {
            throw new InvalidGradeException("Оценка не может быть отрицательной");
        }

        studentGrades.add(studentGrade);
    }

    public int getListSize() {
        return studentGrades.size();
    }

    public double getAverageSubjectGrade(String subject) {
        double averageSubjectGrade = studentGrades.stream()
                .filter(s-> s.getSubject().equals(subject))
                .mapToDouble(s->s.getGrade().doubleValue())
                .average()
                .orElse(0.0);
        return averageSubjectGrade;
    }


}
