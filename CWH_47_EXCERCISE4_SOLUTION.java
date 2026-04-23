class library{
     String[]books;
     int noOfBOOks;
    library(){
        this .books= new String[100];
        this.noOfBOOks=0;
    }
    void addBook(String book){
        this.books[noOfBOOks]=book;
        noOfBOOks++;
        System.out.println(book+"books has been added");
    }
    void showAvailableBooks(){
        System.out.println("available books are ");
    for(String book:this.books){
        if(book==null){
            continue;
        }
        System.out.println("*"+book);

        }

    }
    void issueBook(String book){

        for(String b:this.books){
            for(int i=0;i<this.books.length;i++){
                if(this.books[i].equals(book)){
                    System.out.println("the book has been issued");
                    this.books[i]=null;
                    return;

                }
            }
        }
    }
    void  returnBook(String book){
        addBook(book);
    }


}









public class CWH_47_EXCERCISE4_SOLUTION {
    public static void main(String[] args) {
     library obj=new library();

        obj.addBook("java");
        obj.addBook("python");
        obj.addBook("c++");
        obj.addBook("react");
        obj.addBook("c");
        obj.addBook("thunder");
        obj.addBook("jumanji");
        obj.addBook("java");

     obj.showAvailableBooks();
     obj.issueBook("c++");
    }
}
