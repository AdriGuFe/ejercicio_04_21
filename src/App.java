public class App {
    public static void main(String[] args) throws Exception {
        try{
            System.out.print("Nota del primer control: ");
            double nota1 = Double.parseDouble(System.console().readLine());
            System.out.print("Nota del segundo control: ");
            double nota2 = Double.parseDouble(System.console().readLine());
            double media = (nota1 + nota2) / 2;
            if (media >= 5)
                System.out.printf("Tu nota media de Programación es %.1f", media);
            else {
                System.out.print("¿Cuál ha sido el resultado de tu recuperación? (apto/no apto) ");
                String recuperacion = System.console().readLine();
                if (recuperacion.toLowerCase().equals("apto"))
                    System.out.println("Tu nota de Programación es 5");
                else if (recuperacion.toLowerCase().equals("no apto"))
                    System.out.printf("Tu nota de Programación es %.1f", media);
                else {
                    System.out.println("Entrada no válida");
                    return;
                }
             }
        } catch(NumberFormatException e){
            System.out.println("Error, entrada no válida");
        } catch (Exception e){
            System.out.println("Error inesperado");
        }
    }
}
