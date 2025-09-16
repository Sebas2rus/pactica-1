import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        int[] firstArray = new int[7];
        int[] secondArray = new int[7];
        int[] difArray = new int[7];
        int average = 0;

        firstArray = createArray("Primer");
        secondArray = createArray("Segundo");

        System.out.println(firstArray.length);

        for (int i = 0; i < firstArray.length; i++) {
            difArray[i] = firstArray[i] - secondArray[i];
            average += difArray[i];
        }

        average /= difArray.length;
        System.out.println("El promedio del arreglo diferencia es: " + average);
        System.out.println("El arreglo diferencia de los dos elementos es: \n" + arrayToString(difArray));
        System.out.println("El arreglo 1 es: " + arrayToString(firstArray));
        System.out.println("El arreglo 2 es: " + arrayToString(secondArray));
    }

    public static int[] createArray(String arrayName) {
        Scanner scanner = new Scanner(System.in);
        int[] array = new int[7];

        for (int i = 0; i < array.length; i++) {
            System.out.println("Ingresa en elemento " + (i + 1) + " Para el " + arrayName + " arreglo:");
            array[i] = scanner.nextInt();
        }

        return array;
    }

    public static String arrayToString(int[] array) {
        String result = "[";
        for (int i = 0; i < array.length; i++) {
            result += array[i];
            if (i < array.length - 1) {
                result += ", ";
            }
        }
        result += "]";
        return result;
    }
}
