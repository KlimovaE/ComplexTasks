package task6;

import java.util.Calendar;
import java.util.Date;
import java.util.Objects;

public class Task <T> {
    //Должен содержать поля для ID, статуса, приоритета и даты.
    private T id;
    private String status;
    private int priority;
    private Date date;

    public Task(T id, String status, int priority, Date date) {
        this.id = id;
        this.status = status;
        this.priority = priority;
        this.date = date;
    }

    static Date createDate(int year, int month, int day) {
        Calendar cal = Calendar.getInstance();
        cal.set(year, month - 1, day, 0, 0, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    public T getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public int getPriority() {
        return priority;
    }

    public Date getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", status='" + status + '\'' +
                ", priority=" + priority +
                ", date=" + date +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Task<?> task = (Task<?>) o;
        return priority == task.priority && Objects.equals(id, task.id) && Objects.equals(status, task.status) && Objects.equals(date, task.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, status, priority, date);
    }
}
