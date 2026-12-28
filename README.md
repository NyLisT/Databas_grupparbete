## Gruppinlämning - Cargo

- **Java-version:** 25
- **Spring Boot-version:** 4.2.1
- **Ordinarie databas:** `cargo`
- **Testdatabas:** `cargo_test`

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

---

## Electronics - Rami Aldelemi

**Collection:** `electronics`
**Java-Class:** `Electronics`

| MongoDB-fält | BSON-typ   | Java-fält  | Java-typ  | Krav                  |
|--------------|------------|------------|-----------|-----------------------|
| `_id`        | `objectId` | `id`       | `String`  | Genereras automatiskt |
| `name`       | `string`   | `name`     | `String`  | Obligatoriskt         |
| `price`      | `double`   | `price`    | `Double`  | Valfritt              |
| `quantity`   | `int`      | `quantity` | `Integer` | Valfritt              |

### Validering MongoDB Atlas

**Validation Action:** `Error`
**Validation Level:** `Strict`

```json
{
  "$jsonSchema": {
    "required": [
      "name"
    ],
    "properties": {
      "name": {
        "bsonType": "string"
      }
    }
  }
}
```