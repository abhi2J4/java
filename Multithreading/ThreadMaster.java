// public class ThreadMaster extends Thread{
//  @Override 
//    public  void run(){
//  System.out.println("Threading is running....");
//     }
//     public static void main(String[] args) {
//         ThreadMaster t1 = new ThreadMaster();
//         t1.start();
//     }
// }

// another way of mulrithreading


// public class ThreadMaster extends Thread {

//  @Override 
//    public  void run(){
//  for(int i = 0; i <= 5; i++){
//     try {
//           Thread.sleep(1000);
//     } catch (InterruptedException e) {
//        throw new RuntimeException(e);
//     }
  
//     System.out.println(i);
//   }
//     }
//     public static void main(String[] args) {
//         ThreadMaster t1 = new ThreadMaster();
//         t1.start();
//     }
// }

// t1.join();

// public class ThreadMaster extends Thread {

//  @Override 
//    public  void run(){

//     try {
//           Thread.sleep(5000);
//     } catch (InterruptedException e) {
//        throw new RuntimeException(e);
//     }
  
    
  
//     }
//     public static void main(String[] args) throws InterruptedException{
//         ThreadMaster t1 = new ThreadMaster();
//         t1.start();
//         t1.join();
//         System.out.println("hello");
//     }
// }


     
// public class ThreadMaster extends Thread {

//     // created constructor
//     public ThreadMaster(String name) {
//         super(name);
//     };

//  @Override 
//    public  void run(){
//  for(int i = 0; i <= 5; i++){

//     String a = " ";
//     for(int j = 0; j <10000;j++){
//         a += "a";
//     }
 
//     System.out.println(Thread.currentThread().getName()+ "-  Priority: " + Thread.currentThread().getPriority() + " - count:  "+ i);
  
//      try {
//         Thread.sleep(100);
//      } catch (Exception e){

//      }
// }
//     }
//     public static void main(String[] args) throws InterruptedException{
//         ThreadMaster l = new ThreadMaster("Low Priority");
//         ThreadMaster m = new ThreadMaster("Medium Priority");
//         ThreadMaster h  = new ThreadMaster("Hight Priority");
//         l.setPriority(Thread.MIN_PRIORITY);
//         m.setPriority(Thread.NORM_PRIORITY);
//         h.setPriority(Thread.MAX_PRIORITY);
//         l.start();
//         m.start();
//         h.start();
//     }
// }


// 

// public class ThreadMaster extends Thread {

//     public  ThreadMaster(String name){
//         super(name);
//     }

//  @Override 
//    public  void run(){
   
//      for(int i = 0;i< 5; i++){
//         System.out.println(Thread.currentThread().getName() + " is running ");
//         Thread.yield();
//      } 
// }
    
//     public static void main(String[] args) throws InterruptedException{
//       ThreadMaster t1 = new ThreadMaster("t1");
//       ThreadMaster t2 = new ThreadMaster("t2");
//       t1.start();
//       t2.start();
      

// }
// }


public class ThreadMaster extends Thread {

 @Override 
   public  void run(){
   
   while (true) {
    System.out.println("hello world");
   }
}
    
    public static void main(String[] args) throws InterruptedException{
      ThreadMaster t1 = new ThreadMaster();
      t1.setDaemon(true);
      t1.start();
      System.out.println("Main done");
     
      

}
}

// start run sleep join setPriority interrupt yield  setDaemon