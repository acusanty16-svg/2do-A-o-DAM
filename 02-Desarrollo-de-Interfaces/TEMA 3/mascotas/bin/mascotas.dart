import 'package:mascotas/database/supabase_client.dart';
import 'package:mascotas/extensions/extensions.dart';
import 'package:mascotas/models/animal.dart';
import 'package:mascotas/models/ave.dart';
import 'package:mascotas/models/cliente.dart';
import 'package:mascotas/models/gato.dart';
import 'package:mascotas/models/mascota.dart';
import 'package:mascotas/models/pedido.dart';
import 'package:mascotas/models/perro.dart';
import 'package:mascotas/models/pez.dart';
import 'package:mascotas/services/ventas_services.dart';

void main() async {
  final mascota = Mascota(
    3,
    'Billy',
    'Perro Salchica',
    1,
    800,
    false,
    "Todas las vacunas al dia",
  );
  print(mascota);
  mascota.mostrarInformacion();

  final cliente = Cliente(1, 'Alejandro', 'ale@gmail.com', null, null);
  print(cliente);

  final aleCompraBilly = Pedido(1, cliente, mascota, DateTime.now());
  print(aleCompraBilly.fecha);

  final vacia = Mascota.vacia(22);
  print(vacia);

  // double precioFinal = calcularVenta(precio: 500, descuento: 30);
  // print(precioFinal);

  // precioFinal = calcularVenta(precio: 500);
  // print(precioFinal);

  final ventaService = VentasService();
  var precioRebajado = ventaService.calcularDescuento(
    mascota.precio,
    porcentaje: 0.1,
  );
  print(precioRebajado);

  var finalConIVA = ventaService.calcularIVA(precioRebajado);
  print(finalConIVA);

  print("Billy cuesta $finalConIVA");

  var supabase = DataBaseConfig.client;
  final mascotas = await supabase.from('mascotas').select();
  print(mascotas);

  List<Animal> animales = [
    Perro('Coco', 2, 'Bichón Maltes'),
    Gato('Luna', 1),
    Ave('Comunista', 1),
    Pez('Nathaniel', 1),
  ];

  if (animales[0] is Perro) {
    print("Es un perro ${animales[0].nombre}");
  }

  for (final animal in animales) {
    animal.mostrarFicha();
  }

  List<String> inventario = ['Bambi', 'Tambor', 'Flor'];

  inventario.add('Gus Gus');

  inventario.addAll(["Toulouse", "Marie", "Berlioz"]);

  inventario.remove('Bambi');

  var mofeta = inventario.firstWhere((m) => m == "Flor");

  var comienzaConT = inventario.where((m) => m[0] == "T").toList();

  var inventarioMayus = inventario.map((m) => m.toUpperCase()).toList();

  inventario.sort((a, b) => a[0].compareTo(b[0]));

  inventario.add("Marie");

  Set<String> conjuntoInventario = inventario.toSet();

  Map<String, int> games = {
    'GATVI': 0,
    'AnimalCrossing': 10,
    'LosSims2': 20,
    'ZeldaOcarinOfTime': 2,
  };

  games['PokemonPokopia'] = 4;

  for (final i in inventario) {
    print(i);
  }

  print(inventario.toString());

  print("Mofeta: $mofeta");

  print(comienzaConT);

  print(inventarioMayus.toString());
  print(inventario.toString());

  print("Conjunto: ${conjuntoInventario.toString()}");
  print(games.toString());

  games.forEach((nombre, cantidad) {
    print('$nombre -> $cantidad');
  });

  games.containsKey('ZeldaOcarinaOfTime');

  games.values.any((m) => m <= 0); //true
  games.values.any((v) => v > 0); //false

  print(25.467.toEuro());
  print(mascota.precio.toEuro());
  print(DateTime.now());
  print(DateTime.now().formaSpanishDate());
  print(mascota.resumen());
}
