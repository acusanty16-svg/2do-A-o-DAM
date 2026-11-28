import 'package:mascotas/database/supabase_client.dart';
import 'package:mascotas/models/cliente.dart';
import 'package:mascotas/models/mascota.dart';
import 'package:mascotas/models/pedido.dart';

void main() async {
  final mascota = Mascota(3, 'Billy', 'Perro Salchica', 1, 800, false);
  print(mascota);
  mascota.mostrarInformacion();

  final cliente = Cliente(1, 'Alejandro', 'ale@gmail.com');
  print(cliente);

  final aleCompraBilly = Pedido(1, cliente, mascota, DateTime.now());
  print(aleCompraBilly.fecha);

  var supabase = DataBaseConfig.client;
  final mascotas = await supabase.from('mascotas').select();
  print(mascotas);
}
