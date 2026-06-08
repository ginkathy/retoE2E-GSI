#language: es
@testfeature
Característica: Compra de 2 articulos
  Yo, como usuario
  Quiero, agregar productos al carrito
  Para, realizar una compra

  @test
  Esquema del escenario: Realizar la compra de 2 articulos
    Dado que me encuentro en la pagina de login de Saucedemo
    Cuando inicio sesion con las credenciales user: "standard_user" y password: "secret_sauce"
    Entonces valido aparezca el titulo de "Products"
    Y agrego el producto <producto1> al carrito de compras
    Y agrego el producto <producto2> al carrito de compras
    Y accedo al carrito para confirmar los productos agregados
    Y completo el formulario de compra con los datos <name> <lastname> <zipcode>
    Entonces se visualiza el mensaje de confirmacion "Thank you for your order!"

    Ejemplos:
      | producto1                 | producto2                  | name      | lastname | zipcode  |
      | "Sauce Labs Bolt T-Shirt" | "Sauce Labs Bike Light"    | "Ricardo" | "Ruiz"   | "165017" |
      | "Sauce Labs Backpack"     | "Sauce Labs Fleece Jacket" | "Andres"  | "Romero" | "165020" |
