# TP13 - SOAP avec Spring Boot + Apache CXF

> 🚿 *"SOAP is not dirty, it's just structured!"*

---

## 🎯 Objectif

Créer un service web **SOAP** intégré à **Spring Boot** avec **Apache CXF** pour la gestion de comptes bancaires.

## ⚡ Différence avec TP12

| Aspect | TP12 (JAX-WS pur) | TP13 (Spring + CXF) |
|--------|-------------------|---------------------|
| Framework | Standalone | Spring Boot |
| Configuration | XML/Code | Beans Spring |
| Persistance | Mock | JPA + H2 |
| Injection | Manuelle | @Autowired |

## 🏗️ Architecture

```
src/main/java/org/example/demo/
│
├── Tp13SoapApplication.java     # @SpringBootApplication
│
├── config/
│   └── CxfConfig.java           # Configuration endpoint CXF
│
├── entitise/                    # Modèles JPA
│   ├── Compte.java
│   └── TypeCompte.java
│
├── repositories/
│   └── CompteRepository.java    # Spring Data JPA
│
└── ws/
    └── CompteSoapService.java   # Service SOAP exposé
```

## 🔌 Configuration CXF

```java
@Bean
public Endpoint endpoint() {
    EndpointImpl endpoint = new EndpointImpl(bus, compteSoapService);
    endpoint.publish("/ws");  // → http://localhost:8080/services/ws
    return endpoint;
}
```

## 📋 Opérations SOAP

| Opération | Action |
|-----------|--------|
| `getComptes()` | Liste tous les comptes |
| `getCompteById(id)` | Récupère un compte |
| `createCompte(solde, type)` | Crée un compte |
| `deleteCompte(id)` | Supprime un compte |

## 🚀 Lancement

```bash
mvn spring-boot:run

# WSDL disponible sur:
http://localhost:8080/services/ws?wsdl
```

## 📸 Tests SoapUI

### createCompte
![Création](img.png)

### getCompteById
![Récupération](img_1.png)

### getComptes
![Liste](img_2.png)

### deleteCompte
![Suppression](img_3.png)

---
*TP13 - SOAP Moderne avec Spring Boot*