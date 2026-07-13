@BookingAll
Feature: APIS from Booking

  Como usuario de Booking
  Quiero obtener la lista de bookings
  Para poder verificar los detalles de los registros

  @CP01_Booking @Booking
  Scenario: Obtener todas los booking exitosamente
    Given el actor establece el endpoint de booking
    When el actor realiza una solicitud GET
    Then el codigo de respuesta debe ser 200

  @CP02_Booking @Patch_Booking @Booking
  Scenario Outline: Crear un booking exitosamente
    Given el actor establece el endpoint de booking
    When el actor crea un booking con el "<firstname>" "<lastname>" "<totalprice>" "<depositpaid>" "<checkin>" "<checkout>" "<additionalneeds>"
    Then el codigo de respuesta debe ser 200

    Examples:
      | firstname | lastname | totalprice | depositpaid | checkin    | checkout   | additionalneeds |
      | Mario     | Castilla | 111        | true        | 2018-01-01 | 2019-01-01 | Breakfast       |

  @CP03_Booking @Patch_Booking @Booking
  Scenario Outline: Actualizar un booking exitosamente
    Given el actor establece el endpoint de booking
    When el actor crea un booking con el "<firstnameCreacion>" "<lastnameCreacion>" "<totalpriceCreacion>" "<depositpaidCreacion>" "<checkinCreacion>" "<checkoutCreacion>" "<additionalneedsCreacion>"
    Then el codigo de respuesta debe ser 200
    Given el actor se autentica
    Then el codigo de respuesta debe ser 200
    When el actor actualiza el booking con el "<firstname>" "<lastname>" "<totalprice>"
    Then el codigo de respuesta debe ser 200
    Examples:
      | firstnameCreacion | lastnameCreacion | totalpriceCreacion | depositpaidCreacion | checkinCreacion | checkoutCreacion | additionalneedsCreacion | firstname | lastname | totalprice |
      | Mario              | Castilla         | 111                 | true                 | 2018-01-01       | 2019-01-01        | Breakfast                | James     | Brown    | 250        |

  @CP04_Booking @Delete_Booking @Booking
  Scenario Outline: Eliminar un booking exitosamente
    Given el actor establece el endpoint de booking
    When el actor crea un booking con el "<firstnameCreacion>" "<lastnameCreacion>" "<totalpriceCreacion>" "<depositpaidCreacion>" "<checkinCreacion>" "<checkoutCreacion>" "<additionalneedsCreacion>"
    Then el codigo de respuesta debe ser 200
    Given el actor se autentica
    Then el codigo de respuesta debe ser 200
    When el actor elimina el booking
    Then el codigo de respuesta debe ser 201
    Examples:
      | firstnameCreacion | lastnameCreacion | totalpriceCreacion | depositpaidCreacion | checkinCreacion | checkoutCreacion | additionalneedsCreacion |
      | Mario              | Castilla         | 111                 | true                 | 2018-01-01       | 2019-01-01        | Breakfast                |