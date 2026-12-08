import 'package:mascotas/models/entidad.dart';

class Cliente extends Entidad {
  String nombre;
  String email;
  String? telefono;
  String? direccion;

  Cliente(super.id, this.nombre, this.email, this.direccion, this.telefono);

  @override
  String toString() {
    return '$nombre ($email) -${telefono ?? "Sin teléfono"}';
  }

  void mostrar() {
    var tlfn = (telefono ?? "Sin telefono");
    print('$nombre($email) - $tlfn!');
  }
}
