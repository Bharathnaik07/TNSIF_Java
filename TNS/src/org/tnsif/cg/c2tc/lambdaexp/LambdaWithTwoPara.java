
package org.tnsif.cg.c2tc.lambdaexp;

interface Bonus1 {
    double calculate(double salary, double bonus);
}

public class LambdaWithTwoPara {

    public static void main(String[] args) {

        Bonus1 obj = (salary, bonus) -> 
            (salary * bonus) / 100;
        

        double result = obj.calculate(40000, 10);

        System.out.println("Bonus result: " + result);
    }
}
