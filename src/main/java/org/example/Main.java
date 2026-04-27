package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        int nums[] = new int[4];
        int respuesta[] = new int[4];
        int acumulado;

        nums[0] = 1;
        nums[1] = 2;
        nums[2] = 3;
        nums[3] = 4;

        for (int i = 0; i <= respuesta.length - 1; i++) {
            acumulado = 1;
            for (int j = 0; j <= nums.length - 1; j++) {
                if (j != i) {
                    acumulado = acumulado * nums[j];
                }
                respuesta[i] = acumulado;
            }
            System.out.println(respuesta[i]);
        }
    }
}
