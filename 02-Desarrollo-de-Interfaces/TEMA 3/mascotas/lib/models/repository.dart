import 'package:mascotas/models/entidad.dart';

class Repository<T extends Entidad> {
  List<T> items = [];

  T? findByIdOrNull(int id) {
    return items.where((item) => item.id == id).firstOrNull;
  }

  T? findById(int id) {
    try {
      return items.firstWhere((item) => item.id == id);
    } catch (_) {
      return null;
    }
  }
}
