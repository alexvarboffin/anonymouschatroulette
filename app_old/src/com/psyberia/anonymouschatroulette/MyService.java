package com.psyberia.anonymouschatroulette;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;

public class MyService extends Service {
  
  final String LOG_TAG = "TAG";
  
//+
  ExecutorService es;
//+
  Object someRes;

  public void onCreate() {
    super.onCreate();
    Log.d(LOG_TAG, "onCreate");
    

    /* эта строка дает нам объект (я буду называть его - экзекутор), 
     * который будет получать от нас задачи (Runnable) и запускать их по очереди в 
     * одном потоке (на вход ему мы передаем значение 1). 
    Он сделает за нас всю работу по управлению потоками.*/
//+
    es = Executors.newFixedThreadPool(1); //Для запуска задач Runnable 1-указывает на кол.во потоков для задач
//+
    someRes = new Object();
    
  }
  
  // – срабатывает, когда сервис запущен методом startService. 
  public int onStartCommand(Intent intent, int flags, int startId) {
    Log.d(LOG_TAG, "Service onStartCommand");
    
    
 //someTask();
/*В onStartCommand  мы читаем из intent параметр time. 
 * Создаем Runnable-объект MyRun, передаем ему time и startId и 
 * отдаем этот объект экзекутору, который его запустит в отдельном потоке.*/    
//+
int time = intent.getIntExtra("time", 1); //Читаем intentom время 1
//+
MyRun mr = new MyRun(time, startId); //startId - счетчик запусков Сервиса
//+   
es.execute(mr);
    
    return super.onStartCommand(intent, flags, startId);
  }

  public void onDestroy() {
    super.onDestroy();
    Log.d(LOG_TAG, "onDestroy");
    
   // someRes = null; //В onDestroy обнуляем someRes
  }

  public IBinder onBind(Intent intent) {
    Log.d(LOG_TAG, "onBind");
    return null;
  }
  


  void someTask0000() {
	    for (int i = 1; i<=50000; i++) {
	      Log.d(LOG_TAG, "i = " + i);
	      try {
	        TimeUnit.SECONDS.sleep(1);
	      } catch (InterruptedException e) {
	        e.printStackTrace();
	      }
	    }
	  }
  
  
//Вынесем в отдельный поток
  void someTask() {
	    new Thread(new Runnable() {
	      public void run() {
	        for (int i = 1; i<=10000; i++) {
	          Log.d(LOG_TAG, "i = " + i);
	          try {
	            TimeUnit.SECONDS.sleep(1);
	          } catch (InterruptedException e) {
	            e.printStackTrace();
	          }
	        }
	        stopSelf(); //stopSelf – этот метод аналогичен методу stopService, он останавливает сервис, в котором был вызван.
	      }
	    }).start();
	  }
  
  
  //
	  
/*MyRun – Runnable-объект. Он и будет обрабатывать входящие вызовы сервиса. 
 * В конструкторе он получает time и startId. Параметр time будет использован 
 * для кол-ва секунд паузы (т.е. эмуляции работы). А startId будет использован в 
 * методе stopSelf(startId), который даст сервису понять, что вызов под номером 
 * strartId обработан. В лог выводим инфу о создании, старте и завершении работы. 
 * Также здесь используем объект someRes, в лог просто выводим его класс. 
 * Если же объект = null, то ловим эту ошибку и выводим ее в лог.*/	  
 class MyRun implements Runnable {
	    
	    int time;
	    int startId;
	    
	    public MyRun(int time, int startId) {
	      this.time = time;
	      this.startId = startId;
	      Log.d(LOG_TAG, "MyRun#" + startId + " create");
	    }
	    
	    public void run() {
	      Log.d(LOG_TAG, "MyRun#" + startId + " start, time = " + time);
	      try {
	        TimeUnit.SECONDS.sleep(time);
	      } catch (InterruptedException e) {
	        e.printStackTrace();
	      }
	      try {
	        Log.d(LOG_TAG, "MyRun#" + startId + " someRes = " + someRes.getClass() );
	      } catch (NullPointerException e) {
	        Log.d(LOG_TAG, "MyRun#" + startId + " error, null pointer");
	      }
	      stop();
	    }
	    
	    void stop() {
	      Log.d(LOG_TAG, "MyRun#" + startId + " end, stopSelf(" + startId + ")");
	      stopSelf(startId);
	    }
	  }
}
