class Product<T, U>{
  T item;
  U price;

  Product(T item, U price ){
    this.item=item;
    this.price=price;

  }
  public T getitem(){
    return this.item;
  }
  public U getprice(){
    return this.price;
  }
  

}
class Generics{
    public static void main(String[] args){
    Product<Integer,Double> product1=new Product<>(100,67.08);
    Product<String,Float>product2=new Product<>("Manisha",87.8f);

    System.out.println(product1.getitem());
    System.out.println(product2.getprice());
  }
}