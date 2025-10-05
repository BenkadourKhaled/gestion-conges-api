# Politique de Sécurité

## Versions Supportées

Les versions suivantes reçoivent des mises à jour de sécurité:

| Version | Support         |
| ------- | --------------- |
| 1.0.x   | :white_check_mark: |

## Reporter une Vulnérabilité

### Processus de Signalement

Si vous découvrez une vulnérabilité de sécurité, **NE PAS** créer d'issue publique. 

Au lieu de cela:

1. **Envoyer un email** à: security@agence.dz
2. **Inclure** les informations suivantes:
   - Description détaillée de la vulnérabilité
   - Steps pour reproduire le problème
   - Impact potentiel
   - Suggestions de correction (si disponibles)
   - Votre nom/pseudo (pour les remerciements)

3. **Recevoir** une confirmation sous 48 heures
4. **Collaborer** avec l'équipe pour la résolution

### Ce que nous nous engageons à faire

- Confirmer la réception dans les **48 heures**
- Évaluer et confirmer la vulnérabilité dans les **5 jours ouvrables**
- Fournir une correction dans les **30 jours** (selon gravité)
- Vous créditer dans les notes de version (si souhaité)
- Vous informer de l'avancement

### Gravité des Vulnérabilités

#### Critique (P0)
- Exécution de code à distance
- Injection SQL permettant l'accès aux données
- Contournement d'authentification complet
- **Délai de correction: 7 jours**

#### Haute (P1)
- Élévation de privilèges
- XSS permettant l'exécution de code
- Exposition de données sensibles
- **Délai de correction: 14 jours**

#### Moyenne (P2)
- CSRF sur actions importantes
- Énumération d'utilisateurs
- Information disclosure limitée
- **Délai de correction: 30 jours**

#### Basse (P3)
- Problèmes de configuration
- Headers de sécurité manquants
- Améliorations de sécurité mineures
- **Délai de correction: 60 jours**

## Meilleures Pratiques de Sécurité

### Pour les Développeurs

#### 1. Authentification et Autorisation
```java
// ✅ BON - Vérifier les permissions
@PreAuthorize("hasRole('ADMIN')")
public void deleteEmploye(Long id) { }

// ❌ MAUVAIS - Pas de vérification
public void deleteEmploye(Long id) { }
```

#### 2. Validation des Entrées
```java
// ✅ BON - Validation stricte
@NotBlank(message = "L'email est obligatoire")
@Email(message = "Format email invalide")
private String email;

// ❌ MAUVAIS - Pas de validation
private String email;
```

#### 3. Gestion des Mots de Passe
```java
// ✅ BON - Hash avec BCrypt
String hashedPassword = passwordEncoder.encode(plainPassword);

// ❌ MAUVAIS - Stockage en clair
String password = plainPassword;
```

#### 4. Requêtes SQL
```java
// ✅ BON - Requêtes paramétrées (JPQL)
@Query("SELECT e FROM Employe e WHERE e.email = :email")
Optional<Employe> findByEmail(@Param("email") String email);

// ❌ MAUVAIS - Concaténation (risque SQL injection)
String query = "SELECT * FROM employes WHERE email = '" + email + "'";
```

#### 5. Exposition des Erreurs
```java
// ✅ BON - Message générique
catch (Exception e) {
    log.error("Error creating employee", e);
    throw new BusinessException("Une erreur est survenue");
}

// ❌ MAUVAIS - Exposition des détails
catch (Exception e) {
    throw new RuntimeException(e.getMessage());
}
```

### Pour les Administrateurs

#### 1. Configuration JWT
```yaml
# ✅ BON - Secret fort et expiration courte
jwt:
  secret: ${JWT_SECRET} # Min 256 bits, de l'environnement
  expiration: 3600000   # 1 heure
```

#### 2. Base de Données
```yaml
# ✅ BON - Credentials de l'environnement
spring:
  datasource:
    username: ${DB_USER}
    password: ${DB_PASSWORD}
```

#### 3. HTTPS
```yaml
# ✅ BON - Forcer HTTPS en production
server:
  ssl:
    enabled: true
    key-store: classpath:keystore.p12
```

#### 4. Rate Limiting
Implémenter un rate limiting pour éviter les attaques par force brute:
```java
// Exemple avec Bucket4j
@GetMapping("/api/endpoint")
@RateLimited(maxRequests = 100, window = "1m")
public ResponseEntity<?> endpoint() { }
```

## Dépendances et Vulnérabilités

### Scan Régulier
Nous utilisons:
- Maven Dependency Check
- Snyk
- GitHub Security Alerts

### Mise à Jour
- Dépendances critiques: Immédiatement
- Dépendances importantes: Sous 7 jours
- Dépendances mineures: Cycle de release normal

### Vérifier les Vulnérabilités
```bash
# Vérifier les dépendances vulnérables
mvn dependency-check:check

# Mettre à jour les dépendances
mvn versions:display-dependency-updates
```

## Checklist de Sécurité pour Production

### Avant le Déploiement

- [ ] Secrets externalisés (pas dans le code)
- [ ] HTTPS activé
- [ ] CORS configuré correctement
- [ ] Rate limiting en place
- [ ] Logs sanitisés (pas de données sensibles)
- [ ] Mots de passe forts requis
- [ ] Sessions/tokens avec expiration
- [ ] Headers de sécurité configurés
- [ ] Erreurs génériques en production
- [ ] Dépendances à jour
- [ ] Backup de la base de données configuré
- [ ] Monitoring actif

### Headers de Sécurité Recommandés
```yaml
# Configuration Spring Security
security:
  headers:
    content-security-policy: "default-src 'self'"
    x-frame-options: DENY
    x-content-type-options: nosniff
    x-xss-protection: "1; mode=block"
    strict-transport-security: max-age=31536000; includeSubDomains
```

## Tests de Sécurité

### Tests Automatisés
- Tests d'authentification
- Tests d'autorisation
- Tests de validation
- Tests anti-CSRF
- Tests de sessions

### Tests Manuels
- Pentesting périodique
- Review de code de sécurité
- Audit des logs
- Test de récupération de désastre

## Incident de Sécurité

### En Cas de Compromission

1. **Isoler** le système affecté
2. **Notifier** l'équipe de sécurité
3. **Analyser** l'étendue de la compromission
4. **Corriger** la vulnérabilité
5. **Communiquer** avec les parties affectées
6. **Documenter** l'incident
7. **Améliorer** les procédures

### Contact d'Urgence
- Email: security@agence.dz
- Téléphone: +213 XX XX XX XX (24/7)

## Conformité

### Réglementations
- RGPD (Protection des données)
- Loi informatique et libertés
- Standards de sécurité de l'État

### Audit
- Audit de sécurité annuel
- Review de code mensuel
- Scan de vulnérabilités hebdomadaire

## Ressources

### Documentation
- [OWASP Top 10](https://owasp.org/www-project-top-ten/)
- [Spring Security Reference](https://docs.spring.io/spring-security/reference/)
- [JWT Best Practices](https://tools.ietf.org/html/rfc8725)

### Formation
- Formation sécurité pour développeurs
- Awareness training pour utilisateurs
- Exercices de réponse aux incidents

## Historique des Vulnérabilités

Aucune vulnérabilité signalée à ce jour.

Les vulnérabilités passées seront listées ici après correction.

---

**Dernière mise à jour**: Décembre 2024  
**Version**: 1.0  
**Contact**: security@agence.dz
