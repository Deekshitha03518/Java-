class Box<T>{
    T item;

    public void setItem(T item){
        this.item = item;
    }
    public T getItem(){
        return this.item;
    }
}

class Prod<T,U>{
    T item;
    U price;

    Prod(T item, U price){
        this.item = item;
        this.price = price;
    }
    public T getItem(){
        return this.item;
    }
    public  U getPrice(){
        return this.price;
    }
}

public class Code38 {
    public static void main(){

        //Generics = A concept where you can write a class, interface or method
        //           that is compatible with different data types.
        //           <T> type parameter (placeholder that gets replaced with a real type)
        //           <String> type arguement (specific the type)

        //Example of generics

        //ArrayList<String> list = new ArrayList<>();
        //list.add("apple,orange,banana");
        //System.out.println(list);

        Box<String> box = new Box<>();
        Prod<String , Double> prod = new Prod<>("Apple" , 60.0);
        Prod<String , Integer> prod1 = new Prod<>("MovieTicket" , 450);

        System.out.println(prod.getItem());
        System.out.println(prod.getPrice());

        System.out.println(prod1.getItem());
        System.out.println(prod1.getPrice());

        box.setItem("banana,apple,orange");
        System.out.println(box.getItem());
    }
}