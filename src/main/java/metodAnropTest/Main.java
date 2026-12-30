package metodAnropTest;

public class Main {



    public void main(){

        //Skapar objektet "objekt" av typen PrintClass för att kunna anropa metoden printMethod().
        // Variabeln objekt håller en referens till objektet.
            PrintClass objekt = new PrintClass();



       //Anropar metoden printMethod i klassen PrintClass med hjälp av objektet som har skapats från klassen med samma
       //namn.
            objekt.printMethod("Anrop till annan klass.");


        // Anropar metoden printMethod2 i samma klass.
        // Ingen referens till objektet behövs eftersom vi redan befinner oss i objektets klass.
            printMethod2("Anrop till samma klass");

    }

    void printMethod2(String a) {

        IO.println(a);
    }


    }


