# Guide de Contribution

Merci de votre intérêt pour contribuer à l'API Gestion des Congés ! Ce document explique comment contribuer efficacement au projet.

## Table des Matières
- [Code de Conduite](#code-de-conduite)
- [Comment Contribuer](#comment-contribuer)
- [Standards de Code](#standards-de-code)
- [Workflow Git](#workflow-git)
- [Tests](#tests)
- [Documentation](#documentation)

## Code de Conduite

### Nos Engagements
- Respecter tous les contributeurs
- Accepter les critiques constructives
- Se concentrer sur ce qui est meilleur pour le projet
- Faire preuve d'empathie envers les autres

### Comportements Inacceptables
- Langage ou images sexualisés
- Trolling ou commentaires insultants
- Harcèlement public ou privé
- Publication d'informations privées

## Comment Contribuer

### Reporter un Bug

1. **Vérifier** que le bug n'a pas déjà été reporté
2. **Créer** une issue avec le template bug
3. **Inclure**:
   - Description claire du problème
   - Steps pour reproduire
   - Comportement attendu vs actuel
   - Logs si disponibles
   - Version de l'application
   - Environnement (OS, Java version, etc.)

### Proposer une Nouvelle Fonctionnalité

1. **Créer** une issue avec le template feature
2. **Décrire**:
   - Cas d'usage
   - Bénéfices attendus
   - Impact sur l'existant
   - Implémentation proposée (optionnel)

3. **Attendre** la validation par un mainteneur

### Soumettre un Pull Request

1. **Fork** le repository
2. **Créer** une branche pour votre feature
3. **Implémenter** vos changements
4. **Tester** votre code
5. **Commiter** avec des messages clairs
6. **Pousser** vers votre fork
7. **Créer** un Pull Request

## Standards de Code

### Style Java

#### Conventions de Nommage
```java
// Classes: PascalCase
public class EmployeService { }

// Méthodes et variables: camelCase
public void creerEmploye() { }
private String nomEmploye;

// Constantes: UPPER_SNAKE_CASE
private static final int MAX_TENTATIVES = 3;

// Packages: lowercase
package com.agence.conges.service;
```

#### Formatage
- **Indentation**: 4 espaces (pas de tabs)
- **Longueur de ligne**: Max 120 caractères
- **Accolades**: Style K&R
- **Imports**: Organisés et groupés

```java
// ✅ Bon
public class Example {
    public void method() {
        if (condition) {
            doSomething();
        }
    }
}

// ❌ Mauvais
public class Example 
{
    public void method() 
    {
        if (condition) 
        {
            doSomething();
        }
    }
}
```

### Principes SOLID

#### Single Responsibility
```java
// ✅ Bon - Une seule responsabilité
public class EmployeService {
    public Employe creerEmploye(EmployeRequest request) {
        // Logique de création uniquement
    }
}

// ❌ Mauvais - Multiples responsabilités
public class EmployeService {
    public Employe creerEmploye(EmployeRequest request) { }
    public void envoyerEmail(String email) { }
    public void genererRapport() { }
}
```

#### Dependency Injection
```java
// ✅ Bon - Constructor injection
@Service
@RequiredArgsConstructor
public class EmployeService {
    private final EmployeRepository employeRepository;
    private final EmployeMapper employeMapper;
}

// ❌ Mauvais - Field injection
@Service
public class EmployeService {
    @Autowired
    private EmployeRepository employeRepository;
}
```

### Documentation du Code

#### Javadoc
```java
/**
 * Crée un nouvel employé dans le système.
 *
 * @param request Les données de l'employé à créer
 * @return L'employé créé avec son ID
 * @throws DuplicateResourceException si l'email ou le matricule existe déjà
 * @throws ResourceNotFoundException si le service ou sous-direction n'existe pas
 */
public EmployeResponse creerEmploye(EmployeRequest request) {
    // ...
}
```

#### Commentaires
```java
// ✅ Bon - Explique le pourquoi
// Utiliser BCrypt pour le hashage car plus sécurisé que MD5
String hashedPassword = passwordEncoder.encode(password);

// ❌ Mauvais - Explique le quoi (évident)
// Hasher le mot de passe
String hashedPassword = passwordEncoder.encode(password);
```

### Gestion des Erreurs

```java
// ✅ Bon - Exceptions spécifiques
public Employe getEmployeById(Long id) {
    return employeRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException(
            "Employé introuvable avec l'ID: " + id
        ));
}

// ❌ Mauvais - Exception générique
public Employe getEmployeById(Long id) {
    return employeRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Erreur"));
}
```

## Workflow Git

### Branches

```
main (production)
  ├── develop (développement)
  │    ├── feature/nouvelle-fonctionnalite
  │    ├── bugfix/correction-bug
  │    └── hotfix/correction-urgente
```

#### Conventions de Nommage
- `feature/`: Nouvelles fonctionnalités
- `bugfix/`: Corrections de bugs
- `hotfix/`: Corrections urgentes
- `refactor/`: Refactoring de code
- `docs/`: Modifications de documentation

### Messages de Commit

#### Format
```
type(scope): description courte

[Corps optionnel]

[Footer optionnel]
```

#### Types
- `feat`: Nouvelle fonctionnalité
- `fix`: Correction de bug
- `docs`: Documentation uniquement
- `style`: Formatage, points-virgules, etc.
- `refactor`: Refactoring du code
- `test`: Ajout ou modification de tests
- `chore`: Maintenance, dépendances, etc.

#### Exemples
```bash
feat(employe): ajouter recherche par département

Permet de filtrer les employés par département
pour faciliter la gestion RH.

Closes #123
```

```bash
fix(conge): corriger calcul des jours ouvrables

Les weekends n'étaient pas correctement exclus
du calcul des jours de congés.

Fixes #456
```

### Pull Request

#### Template
```markdown
## Description
Brève description des changements

## Type de Changement
- [ ] Bug fix
- [ ] Nouvelle fonctionnalité
- [ ] Breaking change
- [ ] Documentation

## Tests
- [ ] Tests unitaires ajoutés/modifiés
- [ ] Tests d'intégration ajoutés/modifiés
- [ ] Tests manuels effectués

## Checklist
- [ ] Code conforme aux standards
- [ ] Documentation mise à jour
- [ ] Changelog mis à jour
- [ ] Pas de warnings
- [ ] Tests passent
```

## Tests

### Couverture Minimale
- Nouvelles features: **80%**
- Bug fixes: **100%** de la zone corrigée
- Code critique: **95%+**

### Structure des Tests

```java
@ExtendWith(MockitoExtension.class)
class EmployeServiceTest {

    @Mock
    private EmployeRepository employeRepository;
    
    @InjectMocks
    private EmployeService employeService;

    @Test
    void creerEmploye_AvecDonneesValides_RetourneEmployeCree() {
        // Arrange
        EmployeRequest request = createValidRequest();
        Employe employe = new Employe();
        when(employeRepository.save(any())).thenReturn(employe);

        // Act
        EmployeResponse response = employeService.creerEmploye(request);

        // Assert
        assertNotNull(response);
        verify(employeRepository, times(1)).save(any());
    }

    @Test
    void creerEmploye_AvecEmailDuplique_LanceException() {
        // Arrange
        EmployeRequest request = createValidRequest();
        when(employeRepository.existsByEmail(any())).thenReturn(true);

        // Act & Assert
        assertThrows(DuplicateResourceException.class, 
            () -> employeService.creerEmploye(request));
    }
}
```

### Nommage des Tests
```
methodName_condition_expectedBehavior
```

Exemples:
- `creerEmploye_AvecDonneesValides_RetourneEmployeCree`
- `validerDemande_DemandeDejaValidee_LanceException`
- `calculerEligibilite_Avec30Jours_RetourneEligible`

## Documentation

### README.md
Mettre à jour si vous:
- Ajoutez une fonctionnalité majeure
- Changez les instructions d'installation
- Modifiez les prérequis

### ARCHITECTURE.md
Mettre à jour si vous:
- Changez l'architecture
- Ajoutez un pattern important
- Modifiez des choix techniques

### Swagger/OpenAPI
- Documenter tous les endpoints
- Ajouter des exemples de requêtes/réponses
- Spécifier les codes de retour possibles

```java
@Operation(
    summary = "Créer un employé",
    description = "Crée un nouvel employé dans le système",
    responses = {
        @ApiResponse(
            responseCode = "201",
            description = "Employé créé avec succès"
        ),
        @ApiResponse(
            responseCode = "409",
            description = "Email ou matricule déjà existant"
        )
    }
)
public ResponseEntity<EmployeResponse> creerEmploye(@Valid @RequestBody EmployeRequest request) {
    // ...
}
```

## Processus de Review

### Ce que nous vérifions
1. **Fonctionnalité**: Le code fait ce qu'il doit faire
2. **Tests**: Couverture suffisante et tests pertinents
3. **Lisibilité**: Code clair et bien structuré
4. **Performance**: Pas de goulots d'étranglement évidents
5. **Sécurité**: Pas de failles de sécurité
6. **Documentation**: Code et API documentés

### Temps de Review
- PRs simples: 1-2 jours
- PRs complexes: 3-5 jours
- PRs urgentes: Même jour (avec label priority:high)

## Questions ?

Si vous avez des questions sur comment contribuer:
1. Consultez la documentation existante
2. Cherchez dans les issues fermées
3. Créez une nouvelle issue avec le label `question`
4. Contactez l'équipe: support@agence.dz

## Remerciements

Merci pour vos contributions ! Chaque contribution, petite ou grande, aide à améliorer ce projet. 🙏

---

**Note**: Ce guide est vivant et peut être mis à jour. N'hésitez pas à proposer des améliorations !
