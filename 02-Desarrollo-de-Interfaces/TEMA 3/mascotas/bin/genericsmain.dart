import 'package:mascotas/models/caja.dart';
import 'package:mascotas/models/catalogo.dart';
import 'package:mascotas/models/cliente.dart';
import 'package:mascotas/models/mascota.dart';
import 'package:mascotas/models/par.dart';
import 'package:mascotas/models/repository.dart';

void main() {
  var cajaNumero = Caja<int>(15);
  var cajaTexto = Caja<String>("Hello");

  print(cajaTexto.obtener().toString());

  var catalogo = Catalogo<String>();

  catalogo.agregar("David");
  catalogo.agregar("Criss");
  catalogo.agregar("Sergio");

  var catalogoMascotas = Catalogo<Mascota>();
  var hedwig = Mascota(
    6,
    "Hedwig",
    "Lechuza",
    4,
    6000.0,
    false,
    "Murio en la ultima peli",
  );
  final cliente = Cliente(1, 'Alejandro', 'ale@gmail.com', null, null);

  catalogoMascotas.agregar(hedwig);

  var personajesMascotas = Par<String, String>("Harry", "Hedwig");
  print('${personajesMascotas.clave} - ${personajesMascotas.valor}');

  var mascotasRepository = Repository<Mascota>();
  var clientesRepository = Repository<Cliente>();

  mascotasRepository.items.add(hedwig);
  clientesRepository.items.add(cliente);

  print(mascotasRepository.findById(6));
  print(mascotasRepository.findByIdOrNull(1));
  print(clientesRepository.findByIdOrNull(1));
}
