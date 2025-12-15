package Generics.Task1;

public class Storage <T>{
     private T item;

    public Storage(T item) {
        this.item = item;
    }
    public T retrieve() {
        return item;
    }
}

