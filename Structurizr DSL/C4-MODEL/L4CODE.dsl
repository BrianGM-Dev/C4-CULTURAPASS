workspace "CULTURA PASS" "C4 - Nivel 4 (Código) | Servicio de Reservas" {

  model {
    culturaPass = softwareSystem "CULTURA PASS" "Venta/gestión de boletos y control de acceso" {

      resSvc = container "Servicio de Reservas" "Gestión de reservas, cupos y eventos" "Spring Boot" {

        component "Reserva" "Entidad de dominio de reserva" "Clase" {
          tags "Dominio"
          properties {
            "paquete" "dominio"
          }
        }

        component "EstadoReserva" "Estados de la reserva (enum)" "Enum" {
          tags "Dominio"
          properties { "paquete" "dominio" }
        }

        component "Dinero" "Value Object para monto/moneda" "Clase" {
          tags "Dominio"
          properties { "paquete" "dominio" }
        }

        component "PoliticaCupos" "Reglas de cupos y anti-sobreventa" "Servicio Dominio" {
          tags "Dominio"
          properties { "paquete" "dominio" }
        }

        component "PoliticaPrecios" "Cálculo de tarifas y totales" "Servicio Dominio" {
          tags "Dominio"
          properties { "paquete" "dominio" }
        }

        component "PoliticaHold" "Bloqueo temporal (hold) y expiración" "Servicio Dominio" {
          tags "Dominio"
          properties { "paquete" "dominio" }
        }

        component "CasoUsoCrearReserva" "Caso de uso para crear reserva" "Use Case" {
          tags "Aplicacion"
          properties { "paquete" "aplicacion" }
        }

        component "CasoUsoConfirmarReserva" "Caso de uso para confirmar reserva" "Use Case" {
          tags "Aplicacion"
          properties { "paquete" "aplicacion" }
        }

        component "JobExpirarReservas" "Job para expirar reservas vencidas" "Job" {
          tags "Aplicacion"
          properties { "paquete" "aplicacion" }
        }

        component "ComandoCrearReserva" "DTO de entrada para creación" "Command/DTO" {
          tags "Aplicacion"
          properties { "paquete" "aplicacion" }
        }

        component "ComandoConfirmarReserva" "DTO de entrada para confirmación" "Command/DTO" {
          tags "Aplicacion"
          properties { "paquete" "aplicacion" }
        }

        component "RepositorioReservas" "Puerto de persistencia (interfaz)" "Interface" {
          tags "Aplicacion"
          properties { "paquete" "aplicacion" }
        }

        component "PublicadorEventos" "Puerto de eventos (interfaz)" "Interface" {
          tags "Aplicacion"
          properties { "paquete" "aplicacion" }
        }

        component "PasarelaPagos" "Puerto de pagos (interfaz)" "Interface" {
          tags "Aplicacion"
          properties { "paquete" "aplicacion" }
        }

        component "ControladorReservas" "Controlador HTTP (REST) del servicio" "Controller" {
          tags "Infraestructura"
          properties { "paquete" "infraestructura" }
        }

        component "RepositorioReservasPostgreSQL" "Implementación PostgreSQL del repositorio" "Adapter/Repository" {
          tags "Infraestructura"
          properties { "paquete" "infraestructura" }
        }

        component "PublicadorEventosKafka" "Implementación Kafka del publicador" "Adapter/Event" {
          tags "Infraestructura"
          properties { "paquete" "infraestructura" }
        }

        component "ClienteServicioPagos" "Cliente HTTP hacia servicio de pagos" "Adapter/HTTP Client" {
          tags "Infraestructura"
          properties { "paquete" "infraestructura" }
        }

        component "EntidadReserva" "Modelo de persistencia (ORM)" "Entity" {
          tags "Infraestructura"
          properties { "paquete" "infraestructura" }
        }

        component "MapeadorReserva" "Mapea dominio <-> persistencia" "Mapper" {
          tags "Infraestructura"
          properties { "paquete" "infraestructura" }
        }

        component "ReservaCreada" "Evento: reserva creada" "Event" {
          tags "Eventos"
          properties { "paquete" "contratos.eventos" }
        }

        component "ReservaConfirmada" "Evento: reserva confirmada" "Event" {
          tags "Eventos"
          properties { "paquete" "contratos.eventos" }
        }

        component "ReservaExpirada" "Evento: reserva expirada" "Event" {
          tags "Eventos"
          properties { "paquete" "contratos.eventos" }
        }
      }
    }

  s.

    // Infra -> App
 
  }

  views {
    component resSvc "C4_Codigo_Reservas" {
      include *
      autolayout lr
      title "C4 - Nivel 4 (Código) | CULTURA PASS - Servicio de Reservas"
    }

    styles {
      element "Software System" { background "#1168bd" color "#ffffff" }
      element "Container" { background "#438dd5" color "#ffffff" }
      element "Component" { background "#85bbf0" color "#000000" }

      element "Dominio" { background "#cfe9ff" color "#000000" }
      element "Aplicacion" { background "#d7f5d7" color "#000000" }
      element "Infraestructura" { background "#ffe4c4" color "#000000" }
      element "Eventos" { background "#f3d1ff" color "#000000" }
    }
  }
}