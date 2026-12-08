void main() {
  String? telefono = "";
  telefono = null;
  print(telefono);

  List<String?>? vacunas = ["Rabia", "Antiparasitos", "Antiacaros", null];

  print(vacunas[0]?.length);
}
