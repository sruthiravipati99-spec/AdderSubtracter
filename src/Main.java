//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.locks.ReentrantLock;


public class Main {
    public static void main(String[] args) throws Exception{

        Value v = new Value();
        ReentrantLock lock1 = new ReentrantLock();

        ExecutorService es = Executors.newFixedThreadPool(2);

         Adder a = new Adder(v,lock1);

         Subtracter sb = new Subtracter(v,lock1);

        Future<Void> f1 =  es.submit(a);
        Future<Void> f2 = es.submit(sb);

        f1.get();
        f2.get();

        System.out.println(v.x);


    }
}