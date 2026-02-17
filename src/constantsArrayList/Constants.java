package constantsArrayList;

import java.util.ArrayList;

public class Constants {
    static void main() {

        ArrayList<String> names = new ArrayList<>();
        ArrayList<Double> value = new ArrayList<>();

        names.add("pi");
        value.add(3.1415926535);

        names.add("e");
        value.add(2.7182818284);

        names.add("sqrt2");
        value.add(1.4142135623);

        names.add("phi");
        value.add(1.6180339887);

        names.add("ln10");
        value.add(2.3025850929);

        System.out.println("Matematiska konstanter: ");

        for(int i = 0; i<names.size(); i++) {
            System.out.println(names.get(i) + " = " + value.get(i));
        }
    }
}
