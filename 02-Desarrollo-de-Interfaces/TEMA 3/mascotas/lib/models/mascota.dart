import 'package:mascotas/models/entidad.dart';

class Mascota extends Entidad {
  String _nombre;
  final String _especie;
  final int _edad;
  final double _precio;
  final bool _disponible;
  final String? _observaciones;

  Mascota(
    super.id,
    this._nombre,
    this._especie,
    this._edad,
    this._precio,
    this._disponible,
    this._observaciones,
  );

  Mascota.vacia(super.id)
    : _nombre = '',
      _especie = '',
      _edad = 0,
      _precio = 0.0,
      _disponible = false,
      _observaciones = null;

  int get id => super.id;
  String get nombre => _nombre;
  String get especie => _especie;
  int get edad => _edad;
  double get precio => _precio;
  bool get disponible => _disponible;
  String? get observaciones => _observaciones;

  set nombre(String valor) {
    if (valor.isNotEmpty) {
      _nombre = valor;
    }
  }

  void mostrarInformacion() {
    print('$nombre ($especie) - $edad años - \$$precio €');
  }

  @override
  String toString() {
    var obs = _observaciones ?? "Sin observaciones";
    return '$nombre ($especie) - $obs';
  }
}
