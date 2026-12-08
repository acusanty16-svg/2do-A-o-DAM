import 'package:mascotas/models/animal.dart';

class Pez extends Animal {
  Pez(super.nombre, super.edad);

  @override
  void emitirSonido() {
    print('Glu Glu');
  }
}
