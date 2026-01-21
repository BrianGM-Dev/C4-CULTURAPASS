workspace "CULTURA PASS" "C4 - Nivel 1 (Contexto) | CULTURA PASS" {

  model {
    turista = person "Visitante / Turista" "Usuario final (B2C)"
    agencia = person "Agencia de Viajes" "Canal B2B"
    admin = person "Administrador Cultural" "Gestiona cupos, tarifas, horarios"
    control = person "Control de Acceso" "Valida ingresos con QR"

    culturaPass = softwareSystem "CULTURA PASS" "Ticketing y control de accesos para espacios culturales"

    pasarelaPago = softwareSystem "Pasarela de Pago (Niubiz)" "Procesa pagos online" {
      tags "External"
    }
    ventaPresencial = softwareSystem "Venta Presencial" "Registra ventas en puntos físicos" {
      tags "External"
    }
    interoperabilidad = softwareSystem "Servicios de Interoperabilidad" "Validaciones/consultas externas" {
      tags "External"
    }
    notificaciones = softwareSystem "Servicio de Notificaciones" "Correo/confirmaciones" {
      tags "External"
    }

    turista -> culturaPass "Compra y gestiona reservas"
    agencia -> culturaPass "Gestiona compras B2B"
    admin -> culturaPass "Administra parámetros y reportes"
    control -> culturaPass "Valida acceso"

    culturaPass -> pasarelaPago "Solicita/Confirma pagos"
    culturaPass -> ventaPresencial "Sincroniza cupos/ventas"
    culturaPass -> interoperabilidad "Consulta/Valida datos"
    culturaPass -> notificaciones "Envía tickets/avisos"
  }

  views {
    systemContext culturaPass "C1_Contexto" {
      include *
      autolayout lr
      title "C4 - Nivel 1 (Contexto) | CULTURA PASS"
    }

    styles {
      element "Person" {
        shape person
        background "#08427b"
        color "#ffffff"
      }
      element "Software System" {
        background "#1168bd"
        color "#ffffff"
      }
      element "External" {
        background "#999999"
        color "#ffffff"
      }
    }
  }
}
