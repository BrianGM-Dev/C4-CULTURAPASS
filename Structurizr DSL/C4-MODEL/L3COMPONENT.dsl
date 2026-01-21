workspace "CULTURA PASS" "C4 - Nivel 3 (Componentes) | Servicio de Reservas" {

  model {
    culturaPass = softwareSystem "CULTURA PASS" "Venta/gestión de boletos y control de acceso" {

      resSvc = container "Servicio de Reservas" "Gestión de reservas y cupos" "Spring Boot" {

        component "ReservationController" "API reservas/disponibilidad" "REST"
        component "ReservationService" "Orquesta casos de uso" "App Service"
        component "Cupos" "Control cupos/antiso" "Domain"
        component "Hold" "Bloqueo/expiración" "Domain"
        component "Tarifas" "Reglas/cálculo" "Domain"
        component "ReservationRepository" "Persistencia" "Repo"
        component "EventsPublisher" "Publica eventos" "Event"
      }
    }
  }

  views {
    component resSvc "C3_Reservas" {
      include *
      autolayout lr
      title "C4 - Nivel 3 (Componentes) | CULTURA PASS - Servicio de Reservas"
    }

    styles {
      element "Software System" { background "#1168bd" color "#ffffff" }
      element "Container" { background "#438dd5" color "#ffffff" }
      element "Component" { background "#85bbf0" color "#000000" }
    }
  }
}
