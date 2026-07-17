class DownloadTask extends Thread{

  private String filename ;
  //constructor
  public DownloadTask( String filename) {
    
    this.filename = filename;
  }
  //run method
  @Override
  public void run() {
    
    System.out.println(filename + "started.....");

    for(int i = 20 ; i <= 100 ; i += 20){
      //exception handling
      try{
        Thread.sleep(1000); //paused for 1 sec
      } catch(InterruptedException e){
        e.printStackTrace();
      }

      System.out.println(filename + ":" + i + "%" ) ; //print iterator for 20% 20% until it completed 100%
    }
    System.out.println(filename + "completed") ;
  }
}





public class DownloadManager {
  public static void main(String[] args) {
    
    DownloadTask d1 = new DownloadTask("Download-1");
    DownloadTask d2 = new DownloadTask("Dowload-2");
    DownloadTask d3 = new DownloadTask("Dowload-3");

    d1.start(); //used start insted of run bcz calling run will created a single thread 
    d2.start();
    d3.start();

    try{
      d1.join(); //it makes calling thread wait until the specified thread finished execution
      d2.join();
      d3.join();
    } catch(InterruptedException e){
      e.printStackTrace();
    }
    System.out.println("All downloads completed");
  }
}
