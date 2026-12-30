package metodAnropTest;

public class Main {



     static void main(){

        //Skapar objektet "objekt" av typen PrintClass för att kunna anropa metoden printMethod().
        // Variabeln objekt håller en referens till objektet.
            PrintClass objekt = new PrintClass();



       //Anropar metoden printMethod i klassen PrintClass med hjälp av objektet som har skapats från klassen med samma
       //namn.
            objekt.printMethod("Anrop till annan klass med hjälp av objekt.");

            //Är metoden statisk så kan man anropa den utan något objekt genom att använda klassnamnet.
         PrintClass.printMethod("Anrop till annan klass med hjälp av klassnamnet");


         // Anropar instansmetoden printMethod2 i samma klass.
        // Ingen objektreferens behöver anges eftersom anropet sker
         // inifrån en annan instansmetod i samma objekt.
         printMethod2("Anrop till samma klass");

    }

    static void  printMethod2(String a) {

        IO.println(a);
    }


    }


