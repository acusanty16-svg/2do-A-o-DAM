import 'package:mascotas/database/supabase_client.dart';
import 'package:mascotas/models/cliente.dart';
import 'package:mascotas/models/mascota.dart';
import 'package:mascotas/models/pedido.dart';
import 'package:mascotas/services/ventas_services.dart';

void main() async {
  final mascota = Mascota(3, 'Billy', 'Perro Salchica', 1, 800, false);
  print(mascota);
  mascota.mostrarInformacion();

  final cliente = Cliente(1, 'Alejandro', 'ale@gmail.com');
  print(cliente);

  final aleCompraBilly = Pedido(1, cliente, mascota, DateTime.now());
  print(aleCompraBilly.fecha);

  final vacia = Mascota.vacia();
  print(vacia);

  double precioFinal = calcularVenta(precio: 500, descuento: 30);
  print(precioFinal);

  precioFinal = calcularVenta(precio: 500);
  print(precioFinal);

  var supabase = DataBaseConfig.client;
  final mascotas = await supabase.from('mascotas').select();
  print(mascotas);
}
