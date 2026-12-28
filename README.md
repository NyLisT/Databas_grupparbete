Java version : 25
Spring boot version : 4.2 (nyaste)
Vår gemensamma databas heter Cargo, en sändning med olika gods.
Testdatabasen heter Cargo_test, väldigt lätt att komma ihåg

---
Jacob
Beer
Beer
Jag har endast String, name, percentage samt type.
Detta visar namn/märke på ölen, hur mycket procent den innehåller och sen vilken typ av öl det är, t.ex lager
Det obligatioriska värdet här är name.

---
Felix

Produce

Java Klass: Produce

String name, String farm, localDate bbd "Best before date", Integer price, Integer quantity.

name är obligatoriskt

---

Valideringsregel:
{
"$jsonSchema": {
"required": ["name"],
"properties": {
"name": {
"bsonType": "string"
}
}
}
}