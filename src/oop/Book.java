package oop;

public class Book {
    //field (property)
    String name;
    int pages;
      //Constructor default
    public Book(){

    }
    //Constructor
    public Book(int pages,String name){
        this.pages=pages;
        this.name=name;
    }
    public void setPages(int pages){
        this.pages=pages;
    }
    public int getPages(){
        return pages;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
     // method
    public void displayInfo(){
        System.out.println("name: "+name);
        System.out.println("pages: "+pages);
    }

    @Override
    public String toString() {
        return "Book{" +
                "name='" + name + '\'' +
                ", pages=" + pages +
                '}';
    }
}
