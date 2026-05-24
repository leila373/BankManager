# BankManager

Application Java démontrant les principes d'**héritage** et de **programmation orientée objet (POO)** à travers un système de gestion de comptes bancaires.

## Description

BankManager modélise différents types de comptes bancaires en utilisant une hiérarchie de classes :

- **`BankAccount`** — classe parent abstraite avec les attributs `account` et `balance`
- **`CheckingAccount`** — compte courant, hérite de `BankAccount`, ajoute `limit`
- **`SavingsAccount`** — compte d'épargne, hérite de `BankAccount`, ajoute `interestRate`
- **`COD`** — certificat de dépôt, hérite de `BankAccount`, ajoute `termMonths`

## Fonctionnalités

- Héritage
- Encapsulation
- Getters et Setters
- Création d’objets
- Lecture et modification des attributs

## Exécution

### Compiler

```bash
javac src/*.java
```

### Exécuter

```bash
java src/Main
```

