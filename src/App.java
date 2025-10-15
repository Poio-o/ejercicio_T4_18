public class App {
    public static void main(String[] args) throws Exception {
        try {
            String numStr = (System.console()
                    .readLine("Por favor, introduzca un número entero positivo (de 5 cifras como máximo): "));
            int numLeng = numStr.length();
            int num = Integer.parseInt(numStr);

            switch (numLeng) {
                case 1 -> {
                    System.out.printf("La primera cifra del número introducido es el %d.", num);
                }
                case 2 -> {
                    System.out.printf("La primera cifra del número introducido es el %d.", num / 10);
                }
                case 3 -> {
                    System.out.printf("La primera cifra del número introducido es el %d.", num / 100);
                }
                case 4 -> {
                    System.out.printf("La primera cifra del número introducido es el %d.", num / 1000);
                }
                case 5 -> {
                    System.out.printf("La primera cifra del número introducido es el %d.", num / 10000);
                }

                default -> {
                    System.out.println("El valor introducido no es válido");
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Introduce un valor válido");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado");
        } finally {

        }

    }
}
