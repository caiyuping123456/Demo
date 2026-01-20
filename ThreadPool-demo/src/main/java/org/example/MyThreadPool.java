package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

/**
 * 线程池demo
 */
public class MyThreadPool {

    public MyThreadPool(int timeOut, BlockingQueue<Runnable> runnableBlockingQueue, int mainPoolSize, int maxPoolSize) {
        this.timeOut = timeOut;
        this.runnableBlockingQueue = runnableBlockingQueue;
        this.mainPoolSize = mainPoolSize;
        this.maxPoolSize = maxPoolSize;
    }

    /**
     * 非核心线程超时死亡时间
     */
    private int timeOut;

    /**
     * 使用阻塞队列存储任务
     */
    private BlockingQueue<Runnable> runnableBlockingQueue = new ArrayBlockingQueue<>(1024);

    /**
     * 主要线程个数
     */
    private int mainPoolSize;

    /**
     * 非核心线程个数
     */
    private int maxPoolSize;

    /**
     * 管理线程List
     */
    private List<Thread> coreList = new ArrayList<>();
    private List<Thread> supperList = new ArrayList<>();
//    /**
//     * 执行任务
//     */
//    private Runnable runnable = ()->{
//        while (true){
//            /**
//             * 获取任务
//             */
//            try {
//                Runnable take = runnableBlockingQueue.take();
//                take.run();
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        }
//    };

    public void excute(Runnable run){
        //主线程没有满，调用主线程
        if(coreList.size()<mainPoolSize){
            Thread thread = new corePool();
            coreList.add(thread);
            thread.start();
        }
        //添加到阻塞队列中
        if(runnableBlockingQueue.offer(run)) return;
        //阻塞队列满了
        if(coreList.size()+supperList.size() < maxPoolSize){
            Thread thread = new supperPool();
            supperList.add(thread);
            thread.start();
        }
        //如果所有都满了
        if(!runnableBlockingQueue.offer(run)){
            throw new RuntimeException("线程池满了");
        }
    }

    class corePool extends Thread {
        @Override
        public void run(){
            while (true){
                /**
                 * 获取任务
                 */
                try {
                    Runnable take = runnableBlockingQueue.take();
                    take.run();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    class supperPool extends Thread {
        @Override
        public void run(){
            while (true){
                /**
                 * 获取任务
                 */
                try {
                    Runnable take = runnableBlockingQueue.poll(timeOut, TimeUnit.SECONDS);
                    if (take == null){
                        break;
                    }
                    take.run();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

}
