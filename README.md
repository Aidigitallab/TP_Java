# Application de Gestion de Livres - Spring Boot

## 📚 Description du Projet

Application web complète de gestion de bibliothèque développée avec Spring Boot. Ce projet implémente une architecture multi-couches permettant la gestion CRUD (Create, Read, Update, Delete) de livres via une interface web Thymeleaf et une API REST documentée.

---

## 🎯 Objectifs Pédagogiques

- Maîtriser l'architecture MVC avec Spring Boot
- Implémenter une couche de persistance avec Spring Data JPA
- Développer une API REST conforme aux principes RESTful
- Créer une interface web dynamique avec Thymeleaf
- Documenter une API avec Swagger/OpenAPI
- Respecter les bonnes pratiques de séparation des responsabilités

---

## 🏗️ Architecture du Projet

### Architecture en Couches

```
┌─────────────────────────────────────────┐
│     COUCHE PRÉSENTATION                 │
│  ┌──────────────┐  ┌─────────────────┐  │
│  │   Web MVC    │  │   REST API      │  │
│  │ (Thymeleaf)  │  │   (JSON)        │  │
│  └──────────────┘  └─────────────────┘  │
└─────────────────────────────────────────┘
                  ↓
┌─────────────────────────────────────────┐
│     COUCHE MÉTIER (SERVICE)             │
│      Logique applicative                │
└─────────────────────────────────────────┘
                  ↓
┌─────────────────────────────────────────┐
│     COUCHE PERSISTANCE                  │
│   Repository (Spring Data JPA)          │
└─────────────────────────────────────────┘
                  ↓
┌─────────────────────────────────────────┐
│     BASE DE DONNÉES H2                  │
└─────────────────────────────────────────┘
```

### Structure des Packages

```
com.tp.gestionlivres/
├── entity/                 # Entités JPA
│   └── Livre.java
├── repository/             # Couche d'accès aux données
│   └── LivreRepository.java
├── service/                # Logique métier
│   └── LivreService.java
├── controller/             # Contrôleurs
│   ├── LivreController.java       (MVC/Thymeleaf)
│   └── LivreRestController.java   (REST API)
├── config/                 # Configuration
│   └── OpenApiConfig.java
└── GestionLivresApplication.java  # Classe principale
```

---

## 🛠️ Technologies Utilisées

| Technologie | Version | Rôle |
|------------|---------|------|
| **Spring Boot** | 3.2.2 | Framework principal |
| **Spring Data JPA** | 3.2.2 | Persistance des données |
| **Spring Web** | 3.2.2 | API REST |
| **Thymeleaf** | 3.2.2 | Moteur de templates |
| **H2 Database** | 2.2.x | Base de données en mémoire |
| **SpringDoc OpenAPI** | 2.3.0 | Documentation API (Swagger) |
| **Hibernate Validator** | 8.0.x | Validation des données |
| **Bootstrap** | 5.3.0 | Framework CSS |
| **Maven** | 3.x | Gestion des dépendances |
| **Java** | 17 | Langage de programmation |

---

## 📦 Installation et Lancement

### Prérequis

- **JDK 17** ou supérieur
- **Maven 3.x**
- Un IDE Java (IntelliJ IDEA, Eclipse, VS Code)

### Étapes d'installation

1. **Cloner le projet**
```bash
git clone <url-du-repository>
cd Tp_Java
```

2. **Compiler le projet**
```bash
mvn clean install
```

3. **Lancer l'application**
```bash
mvn spring-boot:run
```

Ou lancer directement la classe `GestionLivresApplication.java` depuis votre IDE.

### Accès aux interfaces

Une fois l'application démarrée :

| Interface | URL | Description |
|-----------|-----|-------------|
| **Application Web** | http://localhost:8080 | Interface Thymeleaf |
| **API REST (Swagger)** | http://localhost:8080/swagger-ui.html | Documentation interactive |
| **Console H2** | http://localhost:8080/h2-console | Gestion de la base de données |

#### Paramètres de connexion H2 :
- **JDBC URL** : `jdbc:h2:mem:livresdb`
- **Username** : `sa`
- **Password** : *(vide)*

---

## 🔌 API REST - Endpoints

### Base URL : `/api/livres`

| Méthode | Endpoint | Description | Code HTTP |
|---------|----------|-------------|-----------|
| **GET** | `/api/livres` | Récupérer tous les livres | 200 OK |
| **GET** | `/api/livres/{id}` | Récupérer un livre par ID | 200 OK / 404 Not Found |
| **POST** | `/api/livres` | Créer un nouveau livre | 201 Created |
| **PUT** | `/api/livres/{id}` | Mettre à jour un livre | 200 OK / 404 Not Found |
| **DELETE** | `/api/livres/{id}` | Supprimer un livre | 204 No Content / 404 Not Found |
| **GET** | `/api/livres/auteur/{auteur}` | Rechercher par auteur | 200 OK |

### Exemple de requête POST (création d'un livre)

```json
{
  "titre": "Le Parachutage",
  "auteur": "Norbert Zongo",
  "prix": 5000
}
```

### Exemple de réponse

```json
{
  "id": 1,
  "titre": "Le Parachutage",
  "auteur": "Norbert Zongo",
  "prix": 5000.0
}
```

---

## 🌐 Interface Web (Thymeleaf)

### Fonctionnalités

1. **Page d'accueil** (`/`)
   - Affichage de tous les livres dans un tableau
   - Statistiques (nombre total de livres)
   - Actions : Modifier, Supprimer

2. **Formulaire d'ajout** (`/livres/nouveau`)
   - Saisie : Titre, Auteur, Prix
   - Validation côté serveur
   - Messages d'erreur

3. **Formulaire de modification** (`/livres/edit/{id}`)
   - Pré-remplissage des données
   - Mise à jour des informations
   - Validation

4. **Suppression** (`/livres/delete/{id}`)
   - Confirmation avant suppression
   - Redirection vers la page d'accueil

---

## 🗄️ Modèle de Données

### Entité Livre

| Champ | Type | Contraintes | Description |
|-------|------|-------------|-------------|
| `id` | Long | @Id, @GeneratedValue | Identifiant unique (auto-généré) |
| `titre` | String | @NotBlank, @Column(nullable=false) | Titre du livre |
| `auteur` | String | @NotBlank, @Column(nullable=false) | Nom de l'auteur |
| `prix` | Double | @NotNull, @Positive, @Column(nullable=false) | Prix en euros |

---

## 🧪 Comment Tester l'Application - Guide Détaillé

### Étape 1 : Démarrer l'Application

```bash
# Cloner le projet (si ce n'est pas déjà fait)
git clone <url-du-repository>
cd Tp_Java

# Compiler et lancer l'application
mvn clean install
mvn spring-boot:run
```

**Attendez ce message dans la console :**
```
========================================
Application démarrée avec succès !
========================================
Interface Web : http://localhost:8080
API REST (Swagger) : http://localhost:8080/swagger-ui.html
Console H2 : http://localhost:8080/h2-console
========================================
```

---

### Étape 2 : Tester l'Interface Web (Thymeleaf)

#### Test 1 : Afficher la liste des livres
1. Ouvrir votre navigateur
2. Aller à **http://localhost:8080**
3. ✅ Vous devriez voir 5 livres pré-chargés dans un tableau

#### Test 2 : Ajouter un nouveau livre
1. Cliquer sur le bouton **"Ajouter un nouveau livre"**
2. Remplir le formulaire :
   - **Titre** : `Spring Boot Guide`
   - **Auteur** : `John Doe`
   - **Prix** : `39.99`
3. Cliquer sur **"Enregistrer"**
4. ✅ Vous devriez être redirigé vers la page d'accueil
5. ✅ Le nouveau livre apparaît dans la liste

#### Test 3 : Tester la validation
1. Cliquer sur **"Ajouter un nouveau livre"**
2. Laisser le titre vide
3. Entrer un prix négatif : `-10`
4. Cliquer sur **"Enregistrer"**
5. ✅ Des messages d'erreur rouges apparaissent sous les champs invalides

#### Test 4 : Modifier un livre
1. Retourner à la page d'accueil
2. Cliquer sur **"Modifier"** sur n'importe quel livre
3. Changer le prix : `29.99`
4. Cliquer sur **"Mettre à jour"**
5. ✅ Le prix est mis à jour dans la liste

#### Test 5 : Supprimer un livre
1. Sur la page d'accueil, cliquer sur **"Supprimer"** sur un livre
2. ✅ Une confirmation JavaScript apparaît
3. Confirmer la suppression
4. ✅ Le livre disparaît de la liste

---

### Étape 3 : Tester l'API REST via Swagger UI

#### Accéder à Swagger
1. Ouvrir **http://localhost:8080/swagger-ui.html**
2. ✅ Vous voyez l'interface Swagger avec "Livres" comme section

#### Test 1 : GET - Récupérer tous les livres
1. Cliquer sur **"GET /api/livres"**
2. Cliquer sur **"Try it out"**
3. Cliquer sur **"Execute"**
4. ✅ **Code : 200 OK**
5. ✅ **Response body** : Liste de tous les livres en JSON

#### Test 2 : GET - Récupérer un livre par ID
1. Cliquer sur **"GET /api/livres/{id}"**
2. Cliquer sur **"Try it out"**
3. Entrer **id : 1**
4. Cliquer sur **"Execute"**
5. ✅ **Code : 200 OK**
6. ✅ **Response body** : Le livre avec id=1

#### Test 3 : POST - Créer un nouveau livre
1. Cliquer sur **"POST /api/livres"**
2. Cliquer sur **"Try it out"**
3. Dans le champ **Request body**, entrer :
```json
{
  "titre": "Microservices Patterns",
  "auteur": "Chris Richardson",
  "prix": 52.00
}
```
4. Cliquer sur **"Execute"**
5. ✅ **Code : 201 Created**
6. ✅ **Response body** : Le livre créé avec un ID généré

#### Test 4 : PUT - Mettre à jour un livre
1. Cliquer sur **"PUT /api/livres/{id}"**
2. Cliquer sur **"Try it out"**
3. Entrer **id : 1**
4. Dans le **Request body** :
```json
{
  "titre": "Clean Code - Édition Révisée",
  "auteur": "Robert C. Martin",
  "prix": 49.99
}
```
5. Cliquer sur **"Execute"**
6. ✅ **Code : 200 OK**
7. ✅ Le livre est mis à jour

#### Test 5 : DELETE - Supprimer un livre
1. Cliquer sur **"DELETE /api/livres/{id}"**
2. Cliquer sur **"Try it out"**
3. Entrer **id : 2**
4. Cliquer sur **"Execute"**
5. ✅ **Code : 204 No Content**
6. ✅ Le livre est supprimé

#### Test 6 : Tester la validation (erreur 400)
1. Cliquer sur **"POST /api/livres"**
2. Cliquer sur **"Try it out"**
3. Entrer un JSON invalide :
```json
{
  "titre": "",
  "auteur": "Test",
  "prix": -10
}
```
4. Cliquer sur **"Execute"**
5. ✅ **Code : 400 Bad Request**
6. ✅ Message d'erreur de validation

#### Test 7 : Tester une ressource inexistante (erreur 404)
1. Cliquer sur **"GET /api/livres/{id}"**
2. Entrer **id : 999** (qui n'existe pas)
3. Cliquer sur **"Execute"**
4. ✅ **Code : 404 Not Found**

---

### Étape 4 : Tester la Base de Données H2

1. Ouvrir **http://localhost:8080/h2-console**
2. Remplir les paramètres de connexion :
   - **JDBC URL** : `jdbc:h2:mem:livresdb`
   - **User Name** : `sa`
   - **Password** : *(laisser vide)*
3. Cliquer sur **"Connect"**
4. ✅ Vous accédez à la console H2

#### Requête SQL 1 : Voir tous les livres
```sql
SELECT * FROM LIVRES;
```
✅ Affiche tous les livres de la base

#### Requête SQL 2 : Compter les livres
```sql
SELECT COUNT(*) FROM LIVRES;
```
✅ Affiche le nombre total de livres

#### Requête SQL 3 : Rechercher par auteur
```sql
SELECT * FROM LIVRES WHERE AUTEUR = 'Robert C. Martin';
```
✅ Affiche les livres de cet auteur

---

### Étape 5 : Tester avec cURL (optionnel)

#### Récupérer tous les livres
```bash
curl http://localhost:8080/api/livres
```

#### Créer un livre
```bash
curl -X POST http://localhost:8080/api/livres \
  -H "Content-Type: application/json" \
  -d '{
    "titre": "Test Book",
    "auteur": "Test Author",
    "prix": 25.50
  }'
```

#### Mettre à jour un livre
```bash
curl -X PUT http://localhost:8080/api/livres/1 \
  -H "Content-Type: application/json" \
  -d '{
    "titre": "Updated Title",
    "auteur": "Updated Author",
    "prix": 30.00
  }'
```

#### Supprimer un livre
```bash
curl -X DELETE http://localhost:8080/api/livres/1
```

---

### Étape 6 : Vérifier les Logs

Dans la console où l'application tourne, vous devriez voir :
- Les requêtes SQL exécutées par Hibernate
- Les endpoints HTTP appelés
- Les éventuelles erreurs

**Exemple de log :**
```
Hibernate: select l1_0.id,l1_0.auteur,l1_0.prix,l1_0.titre from livres l1_0
```

---

### Checklist Complète de Tests ✅

- [ ] L'application démarre sans erreur
- [ ] La page web affiche les livres
- [ ] On peut ajouter un livre via le formulaire web
- [ ] On peut modifier un livre via le formulaire web
- [ ] On peut supprimer un livre via le web
- [ ] La validation fonctionne (champs vides, prix négatif)
- [ ] Swagger UI est accessible
- [ ] GET /api/livres retourne 200
- [ ] POST /api/livres crée un livre (201)
- [ ] PUT /api/livres/{id} met à jour (200)
- [ ] DELETE /api/livres/{id} supprime (204)
- [ ] Requête avec ID inexistant retourne 404
- [ ] Requête avec données invalides retourne 400
- [ ] La console H2 est accessible
- [ ] Les données sont persistées en base

---

### En Cas de Problème

#### Port déjà utilisé
Si le port 8080 est occupé, modifier dans `application.properties` :
```properties
server.port=8081
```

#### Erreur de compilation
```bash
mvn clean install -U
```

#### Base de données vide
Vérifier que `DataInitializer.java` existe et que les logs montrent :
```
✓ 5 livres ajoutés avec succès !
```

---

## 🎨 Choix Techniques et Justifications

### 1. **Spring Data JPA**
- Simplifie l'accès aux données
- Génération automatique des requêtes CRUD
- Méthodes de recherche personnalisées par convention de nommage

### 2. **Base de données H2**
- Base en mémoire (pas de configuration externe)
- Console web intégrée pour l'administration
- Idéale pour le développement et les tests

### 3. **Thymeleaf**
- Intégration native avec Spring Boot
- Templates naturels (HTML valide)
- Injection de données côté serveur

### 4. **Swagger/OpenAPI**
- Documentation automatique de l'API
- Interface de test interactive
- Conforme aux standards REST

### 5. **Architecture en couches**
- **Controller** : Gestion des requêtes HTTP
- **Service** : Logique métier et transactions
- **Repository** : Accès aux données
- **Entity** : Modèle de données

Cette séparation permet :
- Maintenabilité du code
- Testabilité
- Réutilisabilité
- Respect du principe de responsabilité unique (SRP)

### 6. **Validation des données**
- Annotations Jakarta Bean Validation
- Validation côté serveur
- Messages d'erreur personnalisés

---

## 📋 Fonctionnalités Bonus Implémentées

- ✅ Validation complète des données (titre, auteur, prix)
- ✅ Messages d'erreur personnalisés
- ✅ Interface utilisateur moderne avec Bootstrap
- ✅ Documentation API complète avec Swagger
- ✅ Méthodes de recherche personnalisées (par auteur, par titre)
- ✅ Console H2 pour l'administration de la base de données
- ✅ Configuration centralisée dans application.properties
- ✅ Architecture respectant les principes SOLID

---

## 🚀 Extensions Futures Possibles

- Pagination et tri des résultats
- Authentification et autorisation (Spring Security)
- Export des données (CSV, PDF)
- Upload d'images de couverture
- Gestion des catégories de livres
- Système de notation et commentaires
- API de recherche avancée (filtres multiples)
- Internationalisation (i18n)
- Tests unitaires et d'intégration

---

## � Auteurs

**Équipe de Développement :**
- **BOUGMA Guess Cédric Marie Magloire**
- **SAVADOGO Ousmane**
- **SAWADOGO Tarwendpanga Ahmed El Amine**

**Projet réalisé dans le cadre du TP Java** - Développement Web avec Spring Boot  

---

## 📄 Licence

Ce projet est réalisé à des fins pédagogiques.

---

## 📞 Support

Pour toute question ou problème :
- Consulter la documentation Swagger : http://localhost:8080/swagger-ui.html
- Vérifier les logs de l'application
- Consulter la console H2 pour les problèmes de base de données

---

## 🎓 Conclusion

Ce projet démontre une maîtrise complète de l'écosystème Spring Boot avec :
- Une architecture propre et maintenable
- Des API RESTful conformes aux standards
- Une interface utilisateur fonctionnelle et moderne
- Une documentation complète et interactive
- Le respect des bonnes pratiques de développement

L'application est prête pour une démonstration et peut servir de base pour des extensions futures.
