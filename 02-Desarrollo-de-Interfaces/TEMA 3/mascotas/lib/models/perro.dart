import 'package:mascotas/models/animal.dart';

class Perro extends Animal {
  final String raza;
  Perro(super.nombre, super.edad, this.raza);

  @override
  void emitirSonido() {
    print('Guau Guau');
  }

  @override
  void mostrarFicha() {
    print("Ficha del perro");
    super.mostrarFicha();
    print('Raza del perro: $raza');
  }
}
