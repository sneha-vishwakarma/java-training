//public class hello //file handling
//{
//	public static void main(String[] args) {
//        try {
//            File file = new file("home.html");
//            if (file.createnewfile()) {
//                System.out.println("donee" + file.getName());
//            } else {
//                System.out.println("already file created");
//            }
//         catch(exception e){
//                System.out.println(e);
//            }
//
//            static void createdata(){
//                try{
//                    filewriter writer=new filewriter("home.html,")
//                }
//            }
//            }
//        }

class MyThread extends Thread { //multithreading concept
    public void run() {
        System.out.println("hello");
        //System.out.println(Thread.currentThread().getName());
        for(int i=0;i<5;i++) {
            System.out.println(i+"t1");
        }
    }
}
class Main{
    public static void main(String[] args){
        System.out.println(Thread.currentThread().getName());
        MyThread t1=new MyThread();
        t1.start();
        for(int i=0;i<5;i++){
            System.out.println(i+"main");
        }
    }
}






