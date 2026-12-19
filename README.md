# Academie API

API REST Spring Boot pour le catalogue des cours et les inscriptions étudiantes. Le projet utilise Java 21, Spring MVC, Spring Data JPA, H2 en développement et PostgreSQL en production.

## Prérequis et démarrage local

- JDK 21 (le projet peut aussi fonctionner avec un JDK plus récent)
- Docker Desktop et Docker Compose pour le lancement complet avec PostgreSQL
- Maven Wrapper fourni (`mvnw` / `mvnw.cmd`)

Avec le profil `dev`, l'application utilise H2 en mémoire. L'authentification exige trois variables d'environnement; ne mettez pas leurs valeurs dans le dépôt. Exemple PowerShell :

```powershell
$env:ADMIN_USERNAME = "admin"
$env:ADMIN_PASSWORD = "<mot-de-passe-local>"
$env:JWT_SECRET = "<secret-aleatoire-d-au-moins-32-caracteres>"
.\mvnw.cmd spring-boot:run
```

L'API est disponible à `http://localhost:8080`. L'interface OpenAPI se trouve à `/swagger-ui.html` et le document à `/v3/api-docs`.

## Tests et couverture

```powershell
.\mvnw.cmd test
.\mvnw.cmd verify
```

Les tests comprennent les cas unitaires de `CalculMoyenne` et `InscriptionService`, les contrôleurs, le dépôt JPA étudiant, l'accès sécurisé et le scénario de connexion de bout en bout sous `@SpringBootTest`.

Le rapport JaCoCo est généré dans `target/site/jacoco/index.html`. Couverture des instructions du paquet et de ses sous-paquets `sn.supdeco.academieapi` : **79,35 % (757/954)**. Après le premier rapport, `AuthService` était le service le moins couvert (92,9 %); des tests sur les identifiants invalides ont été ajoutés, puis un cas sans filtre a complété les branches de `CoursService`. Les quatre services métier testés sont maintenant couverts à 100 % des instructions.

## Lancement Docker

1. Copiez `.env.example` en `.env`, puis remplacez chaque valeur `replace-with-...` par des secrets uniques. `.env` est ignoré par Git.
2. Construisez et démarrez l'API et PostgreSQL :

   ```powershell
   docker compose up -d --build
   ```
3. Vérifiez l'état puis arrêtez les services lorsque vous avez terminé :

   ```powershell
   docker compose ps
   docker compose logs api
   docker compose down
   ```

Compose attend que le contrôle de santé PostgreSQL réussisse avant de démarrer l'API. Son propre contrôle de santé appelle ensuite `/actuator/health`. Les données PostgreSQL restent dans le volume `postgres-data`; `docker compose down -v` supprime ce volume et les données associées.

L'image est construite en deux étapes : la compilation utilise un JDK, tandis que l'image finale ne contient qu'un JRE et exécute le service sous un utilisateur non privilégié.

## Authentification et vérification avec Postman

`POST /api/auth/login` est public. Exemple de corps JSON (utilisez les identifiants que vous avez configurés dans `.env`) :

```json
{
  "username": "admin",
  "password": "<ADMIN_PASSWORD>"
}
```

La réponse contient `accessToken`. Pour appeler `GET /api/cours` ou `GET /actuator/metrics` dans Postman, sélectionnez **Bearer Token** et collez ce jeton. Un mot de passe erroné renvoie `401`.

- `GET /actuator/health` : `200`, sans jeton.
- `GET /actuator/metrics` : `401`, sans jeton; `200` avec le jeton du compte ADMIN.
- `GET /api/cours` : nécessite également un jeton ADMIN.

Les jetons signés expirent après une heure. Le secret JWT doit rester privé et être renouvelé par environnement.

## Endpoints cours

| Méthode | URL | Résultat |
|---|---|---|
| `GET` | `/api/cours` | Liste des cours; filtre facultatif `?credits=6` |
| `GET` | `/api/cours/{id}` | Détail ou `404` |
| `POST` | `/api/cours` | Création (`201`, en-tête `Location`) |
| `PUT` | `/api/cours/{id}` | Modification |
| `DELETE` | `/api/cours/{id}` | Suppression (`204`) |

La validation des entrées renvoie `400`; un code de cours déjà utilisé renvoie `409`.

## Questions de compréhension

1. **Pourquoi `@WebMvcTest` est-il plus rapide que `@SpringBootTest` ?**
   `@WebMvcTest` ne charge que la tranche web (contrôleurs, conversion HTTP, validation et MVC). Les services sont généralement simulés : il évite notamment de démarrer toute la persistance et les autres composants de l'application.

2. **Qu'apporte `@SpringBootTest` et que ne vérifie-t-il pas ?**
   Il charge le contexte complet Spring Boot et permet de vérifier le câblage et les interactions entre composants dans un scénario intégré, par exemple la connexion et l'accès sécurisé. Il ne garantit pas à lui seul la correction fonctionnelle, la qualité de tous les cas limites ni le comportement des systèmes externes réels (réseau, base distante ou déploiement).

3. **Pourquoi utiliser un JRE et un utilisateur non root dans l'image finale ?**
   Le JRE évite d'embarquer les outils de compilation inutiles à l'exécution et réduit la surface de l'image. Un utilisateur non root limite les privilèges du processus si l'application est compromise.

4. **Une couverture de 95 % garantit-elle l'absence de bogue ?**
   Non. La couverture mesure les lignes ou branches exécutées par les tests, pas la pertinence des assertions. Des tests peuvent exécuter un chemin sans vérifier le bon résultat; les cas limites, les défauts de conception, les problèmes de concurrence et les intégrations réelles peuvent rester non testés.

## Configuration et sécurité

- `application.yaml` : profil `dev`, port 8080, H2 et exigences de configuration communes.
- `application-prod.yml` : PostgreSQL et variables d'environnement obligatoires.
- `/actuator/health` est public; les autres routes, dont `/actuator/metrics`, exigent le rôle ADMIN.
- Les journaux d'inscription émettent un niveau `INFO` en cas de succès et `WARN` en cas de refus.
- Ne versionnez jamais `.env`; `.env.example` ne contient que des valeurs à remplacer.
