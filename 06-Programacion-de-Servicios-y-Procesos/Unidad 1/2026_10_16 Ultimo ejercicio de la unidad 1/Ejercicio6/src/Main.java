import java.time.LocalDateTime;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        if(args.length != 1){
            System.err.println("[ERROR] El programa requiere un argumento");
            System.exit(1);
        }

        System.out.println("Inicio: "+ LocalDateTime.now());
        int base= 0;
        try {
            base = Integer.parseInt(args[0]);
        }catch (NumberFormatException e){
            System.err.println("[ERROR] El argumento debe ser un numero entero");
            System.exit(2);
        }
        if (base <= 0){
            System.err.println("[ERROR] El argumento debe ser un numero positivo");
            System.exit(3);
        }
        for (int i = base; i >= 1; i--) {
            for (int j=1; j <= i; j++){
                System.out.print(j);
            }
            System.out.println();
        }

        System.out.println("Final: "+LocalDateTime.now());
    }
}