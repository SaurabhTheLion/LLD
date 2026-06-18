package Singleton;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class File {
    private static File file;
    private static Lock lock=new ReentrantLock();
    private File(){
    }
    void openFile(){
        System.out.println("File is open Now");
    }
    void CloseFile(){
        System.out.println("File is Close Now");
    }
    static File Create(){
        if(file==null) {
            lock.lock();
            if (file == null) {
                file = new File();
            }
            lock.unlock();
        }
       return file;
    }
}
