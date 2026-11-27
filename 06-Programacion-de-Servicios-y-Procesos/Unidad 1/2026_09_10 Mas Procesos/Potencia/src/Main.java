public class Main {
    public static void main(String[] args) {

        if(args.length != 2){
            System.out.println("[ERROR] Debe recibir 2 argumentos");
            System.exit(1);
        }

        int base = Integer.parseInt(args[0]);
        int exponente = Integer.parseInt(args[1]);

        try{
            double resultado = Math.pow(base, exponente);
            System.out.println(resultado);
    }catch (NumberFormatException e){
            System.out.println("[ERROR] Los parametros deben de ser enteros");
            System.exit(2);
            e.printStackTrace();
        }

        double resultado = Math.pow(base, exponente);
        System.out.println(resultado);
    }
}