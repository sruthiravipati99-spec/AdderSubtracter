

import java.util.concurrent.Callable;
import java.util.concurrent.locks.ReentrantLock;
public class Subtracter implements Callable<Void> {

   ReentrantLock lock;
    Value v;

    Subtracter(Value v,ReentrantLock  lock){
        this.v = v;
        this.lock = lock;

    }

    public Void call(){

        for (int i = 1; i <= 100; i++) {
            lock.lock();
            v.x = v.x - i;
           lock.unlock();
        }

      return null;
    }
}
