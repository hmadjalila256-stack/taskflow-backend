# ⚙️ TaskFlow Backend — API REST (Spring Boot) & Service Web SOAP (Java)

Ce dépôt regroupe l'architecture backend hybride de l'application mobile **TaskFlow Mobile** :
- **Une API REST** développée avec **Spring Boot** pour la gestion des utilisateurs et les opérations CRUD sur les tâches.
- **Un Service Web SOAP** développé en **Java (`PlanificationTache`)** pour le calcul de priorité et de niveau d'urgence des tâches via XML.

📱 **Application Mobile associée (Flutter)** : [hmadjalila256-stack/taskflow_mobile](https://github.com/hmadjalila256-stack/taskflow_mobile)

---

## 🏗️ Structure du dépôt

```text
taskflow-backend/
├── src/                                  # API REST Spring Boot (TaskFlowAPI)
│   └── main/
│       ├── java/TaskFlowAPI/
│       │   ├── controller/               # Contrôleurs REST (TaskController)
│       │   ├── dto/                      # Objets de transfert de données (TaskRequest)
│       │   ├── entity/                   # Entités JPA (Task)
│       │   ├── exception/                # Gestion globale des exceptions
│       │   ├── repository/               # Accès aux données (TaskRepository)
│       │   ├── service/                  # Logique métier (TaskService)
│       │   └── TaskflowApiApplication.java
│       └── resources/
│           └── application.properties    # Configuration du serveur et de la base de données
├── pom.xml                               # Dépendances Maven de l'API REST
└── soap-service/                         # Service Web SOAP (TaskFlowSOAP)
    ├── src/main/
    │   ├── java/TaskFlowSOAP/
    │   │   ├── PlanificationTache.java   # Web Service SOAP (opération niveauUrgence)
    │   │   └── SOAPServer.java           # Publication et démarrage du serveur SOAP
    │   └── webapp/
    │       ├── index.jsp
    │       └── WEB-INF/web.xml
    └── pom.xml                           # Dépendances Maven du service SOAP
