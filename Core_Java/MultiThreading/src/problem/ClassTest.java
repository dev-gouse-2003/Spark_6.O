package problem;

import java.time.temporal.TemporalAccessor;

class Classroom
{

    public synchronized void waitforteacher() throws InterruptedException {
        System.out.println("Waiting for teacher...!!");
        wait();

        System.out.println("Joining the Class...!!!");
    }

    public synchronized void startclass()
    {
        System.out.println("Class Started....");
        notify();
    }
}

class StudentThread extends Thread {
    private Classroom classsroom;

    public StudentThread (Classroom classsroom)
    {
        this.classsroom = classsroom;
    }

    @Override
    public void run() {
        try {
            classsroom.waitforteacher();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

    class TeacherThread extends Thread
    {
        private Classroom classroom;
        public TeacherThread (Classroom classsroom)
        {
            this.classroom = classsroom;
        }

        @Override
        public void run() {
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
            classroom.startclass();

        }
    }


public class ClassTest{
    public static void main(String[] args) {

        Classroom classroom = new Classroom();

        StudentThread studentThread = new StudentThread(classroom);
        TeacherThread teacherThread = new TeacherThread(classroom);

        teacherThread.start();
        studentThread.start();

    }
}