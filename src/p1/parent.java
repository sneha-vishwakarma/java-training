package p1;
//using final keyword code
public class parent {
    final void show(){
        System.out.println("parent show");
    }
}
class child extends parent{
    //void show() {}//error
}
//we can change the value of final keyword using constructor only.