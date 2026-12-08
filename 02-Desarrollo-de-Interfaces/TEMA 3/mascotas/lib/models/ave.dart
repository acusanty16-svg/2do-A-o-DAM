import 'package:mascotas/models/animal.dart';

class Ave extends Animal {
  Ave(super.nombre, super.edad);

  @override
  void emitirSonido() {
    print('Pio Pio');
  }
}
