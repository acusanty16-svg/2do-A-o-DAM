// double calcularIVA(double precio) {
//   return precio * 0.21;
// }

// double calcularPrecioFinal(double precio, double descuento) {
//   return precio - descuento;
// }

// double calcularVenta({required double precio, double descuento = 0}) {
//   //->LA DIFERENCIA ESTA AQUI!!! EN EL DESCUENTO=0 (VALOR POR DEFECTO)
//   return precio - descuento;
// }
// // double calcularVenta({required double precio, required double descuento}) { -> ESTO ES VALOR NOMBRADO
// //   return precio - descuento;
// // }

// double calcularPrecioConIVA(double precio, {double iva = 0.21}) {
//   return precio * (1 + iva);
// }

// double aplicaerDescuento(double precio, double descuento) => precio - descuento;

// double procesarPrecio(double precio, double Function(double) operacion) {
//   return operacion(precio);
// }

// var nuevoPrecio = procesarPrecio(100, (precio)=>precio*0.9);
// var nuevoPrecio1 = procesarPrecio(100, (precio)=>precio*1.21);
// var nuevoPrecio2 = procesarPrecio(100, (precio)=>precio*0.21);

//ESTO ES LO QUE OLGA PONDRIA EN UN PROGRAMA REAL

class VentasService {
  double calcularDescuento(double precio, {double porcentaje = 0}) {
    return precio - (precio * porcentaje);
  }

  double calcularIVA(double precio, {double iva = 0.21}) {
    return precio * (1 + iva);
  }
}
