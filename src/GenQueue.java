import java.util.ArrayList;

public class GenQueue<T>{
    private ArrayList<T>el;

    public GenQueue(){

        el  = new ArrayList<T>();

    }
    public void enqueue(T item){
        el.add(item);
    }
    public T dequeue(){
        if(!empty()){
            return el.remove(0);
        }
        return null;
    }
    public boolean empty(){
        return el.isEmpty();
    }
}