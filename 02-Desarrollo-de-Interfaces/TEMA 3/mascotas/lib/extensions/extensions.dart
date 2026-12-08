import 'package:mascotas/models/mascota.dart';

extension PrecioExtension on double {
  String toEuro() {
    return "${toStringAsFixed(2)} €";
  }
}

extension NombreExtension on String {
  String capitalize() {
    return isEmpty ? this : this[0].toUpperCase() + substring(1);
  }

  String isOk() {
    return (length > 4)
        ? "It is Ok"
        : (length > 1)
        ? "It is Ok"
        : "It is not Ok";
  }
}

extension FechaExtension on DateTime {
  String formaSpanishDate() {
    return "$day/$month/$year";
  }
}

extension MascotaExtension on Mascota {
  bool isExpensive() => precio >= 500;
  bool isCheap() => precio < 200;
  String resumen() {
    return '$nombre - ${precio.toEuro()}: ${isExpensive() ? "Es caro" : "Es barato"}';
  }
}
