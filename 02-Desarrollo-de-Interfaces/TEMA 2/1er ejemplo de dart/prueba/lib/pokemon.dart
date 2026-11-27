import 'package:prueba/pkm.dart';

class Pokemon {
  String nombre = "";
  int numeroPokedex = 0;
  int nivel = 1;

  void subirNivel() {
    nivel++;
  }

  void mostrarPokemon() {
    print("$nombre - Nº Pokedex: $numeroPokedex - Nivel: $nivel");
  }

  void evolucionar(String nombre, [int nivel = 25]) {
    print("Nombre: $nombre");
    if (nivel > 24) {
      print("Nivel para evolucionar: $nivel");
    } else {
      print("Nivel insuficiente para evolucionar");
    }
  }

  void crear({String param1 = "Ditto", int param2 = 1}) {
    print("Se ha creado el pokemon: $param1 con nivel: $param2");
  }

  Function saludar([String nombre = "Vulpix"]) {
    return () {
      print("hola $nombre");
    };
  }
}

class Monopoly {
  int contarBilletes(List<int> numeros, int total) {
    numeros.sort((a, b) => b.compareTo(a));
    int totalSumado = 0;
    for (var i = 0; i < numeros.length; i++) {
      if (totalSumado + numeros[i] <= total) {
        totalSumado = totalSumado + numeros[i];
        print("Billete de ${numeros[i]} se ha sumado al total: $totalSumado ");
      }
      if (totalSumado == total) {
        return totalSumado;
      }
    }
    return totalSumado;
  }
}

void main() {
  List<int> numeros = [500, 200, 100, 50, 20, 10, 5, 2, 1];
  int total = 567;

  var feligart = Pokemon()
    ..nombre = "Feligart"
    ..numeroPokedex = 160
    ..nivel = 49
    ..subirNivel()
    ..mostrarPokemon();

  var totodile = Pokemon()
    ..nombre = "Totodile"
    ..numeroPokedex = 148
    ..nivel = 24
    ..evolucionar("Croconaw", 24)
    ..subirNivel()
    ..evolucionar("Croconaw", 25);

  var ditto = Pokemon().crear();
  var lugia = Pokemon().crear(param1: "Lugia", param2: 50);

  String? pikachu;
  void prueba() {
    print(pikachu ?? "Pikachu");
  }

  prueba();

  String? trainer = "Ash";
  void prueba2() {
    print(trainer.length);
  }

  prueba2();

  var saludo = Pokemon().saludar();
  saludo();
  var saludoBulbasur = Pokemon().saludar("Bulbasur");
  saludoBulbasur();

  var cuadradoNivel = (int n) => n * n;
  print(cuadradoNivel(totodile.nivel));

  var lista = ["Pikachu", "Charmander", "Squirtle"]; //tipo mutable
  List<String> pokemons = ["Eeve", "Togepy", "Riolu"]; //tipo mutable
  //const listaConst = ["Eeve", "Togepy", "Riolu"]; //Tipo inmutable

  lista.add("Chiikorita");
  lista.add("Bulbasur");
  pokemons.addAll(["ho-ho", "zapdos"]);
  pokemons.add("Torchic");
  pokemons.insert(lista.length, "Charizad");
  lista[1] = "dugtrio";
  var tieneBulbasur = lista.contains("Bulbasur");

  print(tieneBulbasur);
  print(lista);
  print(pokemons);

  //listaConst.add("dmgg");

  Monopoly();
  print("Total final entregado: ${Monopoly().contarBilletes(numeros, total)}");
}

//567, 500, 200, 100, 50, 20, 10, 5, 2, 1
