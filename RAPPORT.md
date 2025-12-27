# Rapport Mini-Projet Spring Boot - Gestion Hospitalière

**Nom et Prénom:** [VOTRE NOM]
**Groupe:** [VOTRE GROUPE]
**Année:** 2025/2026

---

## 1. Modélisation (Diagramme de Classes)

Le système est composé de trois entités principales réparties dans leurs micro-services respectifs :

*   **Patient (patient-service)** : Gère les informations des patients (Nom, Prénom, Email).
*   **Doctor (doctor-service)** : Gère les informations des médecins (Nom, Spécialité, Email).
*   **Appointment (appointment-service)** : Gère les rendez-vous. Elle contient les clés étrangères `patientId` et `doctorId` pour référencer les autres entités.

*(Insérer ici une capture d'écran de votre diagramme de classe ou le dessiner)*

## 2. Pattern DTO (Data Transfer Object)

Le pattern DTO est utilisé pour découpler la couche de persistance (Entités JPA) de la couche de présentation (API REST).

*   **Service(s) Concerné(s)** : Tous les services fonctionnels (`patient-service`, `doctor-service`, `appointment-service`).
*   **Structure** :
    *   `Entity` : Représente la table en base de données (ex: `Patient`).
    *   `DTO` : Objet léger pour le transport de données (ex: `PatientDTO` sans annotations JPA).
*   **Mapper** : Nous avons utilisé des classes `Mapper` (ex: `PatientMapper`) qui utilisent `BeanUtils` pour copier les propriétés d'une entité vers un DTO et vice-versa.
*   **Utilisation** : Le Contrôleur reçoit un DTO, le transmet au Service. Le Service convertit le DTO en Entité, appelle le Repository, puis reconvertit le résultat en DTO avant de le renvoyer au Contrôleur. Cela protège la structure interne de la base de données.

## 3. Communication Synchrone

Nous avons mis en place une communication synchrone entre `appointment-service` et les deux autres services (`patient-service`, `doctor-service`).

*   **Justification** : Un rendez-vous ne peut être créé que si le patient et le médecin existent réellement. Il est donc nécessaire de vérifier leur existence en temps réel au moment de la création du rendez-vous. De plus, lors de l'affichage d'un rendez-vous, nous voulons afficher les détails complets du patient et du médecin, pas seulement leurs ID.
*   **Implémentation** : Nous utilisons **Spring Cloud OpenFeign**.
    *   Dans `appointment-service`, nous avons défini des interfaces `PatientRestClient` et `DoctorRestClient` annotées avec `@FeignClient`.
    *   Ces clients permettent d'appeler les API GET de `patient-service` et `doctor-service` comme s'il s'agissait de méthodes locales Java.

## 4. Stratégie de Sécurité (JWT)

Nous avons sécurisé l'architecture en utilisant un service d'authentification dédié (`auth-service`) et le standard JWT (JSON Web Token).

*   **Dépendances** : `spring-boot-starter-security`, `jjwt-api`, `jjwt-impl`.
*   **Implémentation** :
    *   Le service `auth-service` expose un endpoint `/auth/token`.
    *   L'utilisateur envoie ses identifiants (username/password).
    *   Si valides, le service génère un token JWT signé avec une clé secrète (HMAC SHA256) contenant le username et une date d'expiration.
    *   Pour protéger les autres micro-services, on peut configurer le Gateway pour valider ce token dans le header `Authorization` avant de router la requête (ou chaque micro-service peut valider le token individuellement via un filtre de sécurité).

---

**Note pour l'étudiant** :
1. Générez le diagramme de classes avec un outil (StarUML, PlantUML) et collez l'image dans le PDF final.
2. Ajoutez des captures d'écran de Postman montrant :
    *   Le démarrage des services dans Eureka.
    *   La création d'un patient et d'un docteur.
    *   La génération d'un token dans `auth-service`.
    *   La création d'un rendez-vous réussi.
