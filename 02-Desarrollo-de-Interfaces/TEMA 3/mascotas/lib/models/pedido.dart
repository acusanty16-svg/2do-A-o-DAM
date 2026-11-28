import 'package:mascotas/models/cliente.dart';
import 'package:mascotas/models/mascota.dart';

class Pedido {
  int id;
  Cliente cliente;
  Mascota mascota;
  DateTime fecha;

  Pedido(this.id, this.cliente, this.mascota, this.fecha);
}
