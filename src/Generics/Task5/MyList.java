package Generics.Task5;

public class MyList<T>{
    private T elements;
    private  int index;
    private int size;

    public int getIndex() {
        return index;
    }

    @Override
    public String toString() {
        return "MyList{" +
                "elements=" + elements +
                ", index=" + index +
                ", size=" + size +
                '}';
    }
}
