import 'package:mascotas/models/animal.dart';

class Gato extends Animal {
  Gato(super.nombre, super.edad);

  @override
  void emitirSonido() {
    print('Miauuuu');
  }
}
