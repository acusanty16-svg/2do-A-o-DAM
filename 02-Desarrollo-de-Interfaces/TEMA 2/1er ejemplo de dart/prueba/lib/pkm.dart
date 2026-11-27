var nombreUsuario = "pokemonTrainer";
dynamic pokemon = DateTime.now();
const regiones = 10;
final profesor = "Oak";

String nombre = "Olga";

void mostrarDatos (dynamic dato){
  print("el valor es: $dato");
}
void main(){
  mostrarDatos("Hola mundo");
  mostrarDatos(25);
  mostrarDatos(false);
  mostrarDatos(nombreUsuario);

}