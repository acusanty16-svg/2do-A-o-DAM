double calcularIVA(double precio) {
  return precio * 0.21;
}

double calcularPrecioFinal(double precio, double descuento) {
  return precio - descuento;
}

double calcularVenta({required double precio, double descuento = 0}) {
  //->LA DIFERENCIA ESTA AQUI!!! EN EL DESCUENTO=0 (VALOR POR DEFECTO)
  return precio - descuento;
}
// double calcularVenta({required double precio, required double descuento}) { -> ESTO ES VALOR NOMBRADO
//   return precio - descuento;
// }

double calcularPrecioConIVA(double precio, {double iva = 0.21}) {
  return precio * (1 + iva);
}
