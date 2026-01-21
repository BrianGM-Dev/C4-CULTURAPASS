workspace "CULTURA PASS" "C4 - Nivel 2 (Contenedores) | CULTURA PASS" {

  model {
    turista = person "Visitante / Turista" "Usuario final (B2C)"
    agencia = person "Agencia de Viajes" "Canal B2B"
    admin = person "Administrador Cultural" "Gestiona cupos, tarifas, horarios y reportes"
    control = person "Control de Acceso" "Valida ingreso mediante QR"

    culturaPass = softwareSystem "CULTURA PASS" "Ticketing y control de accesos para espacios culturales" {

      webB2C = container "Portal Web B2C" "Compra y gestión de reservas (visitantes)" "Angular"
      webB2B = container "Portal Web B2B (Agencias)" "Gestión de compras y reservas para terceros" "Angular"
      webAdmin = container "Portal de Administración" "Administración funcional y operativa" "Angular"
      webIngreso = container "Portal Control de Ingreso" "Interfaz para validación de accesos (QR)" "Angular"

      apiGateway = container "API Gateway" "Enrutamiento, seguridad perimetral y control de APIs" "Kong / Konga"
      auth = container "Servicio de Autenticación" "SSO/OAuth2/OIDC, usuarios, roles y sesiones" "Keycloak"

      backend = container "Servicios Backend" "Orquesta dominios: reservas, pagos, accesos, reportes, interoperabilidad y notificaciones" "Spring Boot (Microservicios)"
      queue = container "Colas y Eventos" "Mensajería asíncrona para procesos y eventos de negocio" "Apache Kafka"

      dbRel = container "Base de Datos Transaccional" "Reservas, pagos, accesos, auditoría y configuración" "PostgreSQL" {
        tags "Database"
      }
      dbDoc = container "Base de Datos Documental" "Datos semi-estructurados y bitácoras operativas" "MongoDB" {
        tags "Database"
      }
      objStore = container "Repositorio de Documentos" "Almacenamiento de comprobantes, reportes y artefactos" "MinIO (S3)" {
        tags "Database"
      }
    }

    pasarelaPago = softwareSystem "Pasarela de Pago (Niubiz)" "Procesa pagos electrónicos y notifica resultados" {
      tags "External"
    }
    ventaPresencial = softwareSystem "Sistema de Venta Presencial" "Registra ventas en puntos físicos y sincroniza cupos" {
      tags "External"
    }
    interoperabilidad = softwareSystem "Servicios de Interoperabilidad" "Validación/consulta con entidades externas" {
      tags "External"
    }
    correo = softwareSystem "Servicio de Correo" "Entrega de correos y confirmaciones (SMTP/Exchange)" {
      tags "External"
    }

    turista -> webB2C "Compra/gestiona reservas" "HTTPS"
    agencia -> webB2B "Gestiona compras B2B" "HTTPS"
    admin -> webAdmin "Administra y reporta" "HTTPS"
    control -> webIngreso "Valida accesos" "HTTPS"

    webB2C -> apiGateway "Consume APIs" "HTTPS/REST"
    webB2B -> apiGateway "Consume APIs" "HTTPS/REST"
    webAdmin -> apiGateway "Consume APIs" "HTTPS/REST"
    webIngreso -> apiGateway "Consume APIs" "HTTPS/REST"
    apiGateway -> auth "Autenticación y autorización" "OIDC/OAuth2"

    apiGateway -> backend "Enruta solicitudes" "REST"

    backend -> dbRel "Lee/escribe" "SQL"
    backend -> dbDoc "Lee/escribe" "NoSQL"
    backend -> objStore "Guarda/recupera archivos" "S3 API"
    backend -> queue "Publica/consume eventos" "Kafka"

    backend -> pasarelaPago "Inicia pago / recibe confirmación" "API/Webhook"
    backend -> ventaPresencial "Sincroniza ventas/cupos" "API/Batch/Eventos"
    backend -> interoperabilidad "Consultas/validaciones" "API"
    backend -> correo "Envía tickets/avisos" "SMTP/API"
  }

  views {
    container culturaPass "C2_Contenedores" {
      include *
      autolayout lr
      title "C4 - Nivel 2 (Contenedores) | CULTURA PASS"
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
      element "Container" {
        background "#438dd5"
        color "#ffffff"
      }
      element "Database" {
        shape cylinder
        background "#2a4e6c"
        color "#ffffff"
      }
      element "External" {
        background "#999999"
        color "#ffffff"
      }
    }
  }
}
