# Activitat 06: Espera wait

### 1. Per què s'atura l'execució al cap d'un temps?
Perquè es queda bloquejat (deadlock). Quan s'ocupen les 5 places, si els 5 assistents que tenen reserva tornen a intentar reservar en lloc de cancel·lar, tots entren al `wait()` perquè no queden places. Com que els que tenen plaça estan adormits al `wait()`, ningú pot cridar a `cancelaReserva()` per alliberar lloc ni fer el `notifyAll()`, i els altres 5 assistents no tenen reserva per cancel·lar. El programa es queda aturat per sempre.

### 2. Què passaria si en lloc de 50%-50% fora 70% (ferReserva) - 30% (cancel·lar)? I al revés?

**Amb 70% reservar - 30% cancel·lar:**
Les places s'omplen molt ràpid i el programa es bloqueja molt abans que amb el 50%-50%, perquè gairebé sempre intenten reservar i entren al `wait()`.

Codi modificat:
```java
if (Math.random() < 0.7) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

Sortida:
```text
Assistent-2 ha fet una reserva. Places disponibles: 4
Assistent-0 ha fet una reserva. Places disponibles: 3
Assistent-5 ha fet una reserva. Places disponibles: 2
Assistent-1 ha fet una reserva. Places disponibles: 1
Assistent-8 ha fet una reserva. Places disponibles: 0
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-8 ha cancel·lat una reserva. Places disponibles: 1
Assistent-4 ha fet una reserva. Places disponibles: 0
```

**Amb 30% reservar - 70% cancel·lar:**
Com que gairebé sempre intenten cancel·lar, quasi mai s'omplen les 5 places. Surten molts missatges de reserva inexistent i el programa no s'atura mai perquè gairebé ningú arriba a entrar al `wait()`.

Codi modificat:
```java
if (Math.random() < 0.3) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

Sortida:
```text
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-7 ha fet una reserva. Places disponibles: 4
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4
Assistent-7 ha cancel·lat una reserva. Places disponibles: 5
Assistent-9 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
```

### 3. Per què creus que fa falta la llista i no valdria només amb una variable sencera de reserves?
Perquè un `int` només compta quantes places hi ha ocupades, però no sap **qui** les ha reservat. Sense la `List<Assistent>`, qualsevol assistent que no tingués reserva podria cancel·lar la reserva d'un altre i alliberar places falses. Amb la llista podem comprovar amb `contains()` si aquell assistent realment té plaça abans de deixar-lo cancel·lar.