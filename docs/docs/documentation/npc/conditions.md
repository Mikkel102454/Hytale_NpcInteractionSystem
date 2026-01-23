# Conditions

Conditions are used inside **quest files** to control when quests, phases, or rewards
are available. They allow quest logic to react to the current game state in a
structured and predictable way.

Conditions are **purely declarative** — they do not modify state, they only evaluate it.

---

## Condition Container

Conditions are defined inside a `conditions` object.
This object supports logical composition using `all`, `any`, and `not`.

```json
"conditions": {
  "all": [
    ...
  ],
  "any": [
    ...
  ],
  "not": [
    ...
  ]
}
```

---

## Logical Operators

### all

All child conditions must evaluate to `true`.

```json
"conditions": {
  "all": [
    { "type": "QUEST_STATE", "quest": "build_a_house", "state": "ACTIVE" }
  ]
}
```

---

### any

At least one child condition must evaluate to `true`.

```json
"conditions": {
  "any": [
    { "type": "QUEST_STATE", "quest": "build_a_house", "state": "COMPLETED" }
  ]
}
```

---

### not

Inverts the result of its child conditions.

```json
"conditions": {
  "not": [
    { "type": "QUEST_STATE", "quest": "build_a_house", "state": "FAILED" }
  ]
}
```

---

## Condition Types

Below is an overview of supported condition types.
You can extend or customize these as needed.

---

### QUEST_STATE

Checks the current state of a quest.

```json
{ "type": "QUEST_STATE", "quest": "build_a_house", "state": "ACTIVE" }
```

---

### FLAG

Checks whether a boolean flag is set.

```json
{ "type": "FLAG", "flag": "talked_to_builder" }
```

---

### ITEM_COUNT

Checks whether the player has a certain number of items.

```json
{ "type": "ITEM_COUNT", "item": "log", "count": 10 }
```

---

### PLAYER_LEVEL

Checks the player’s level.

```json
{ "type": "PLAYER_LEVEL", "level": 5 }
```

---

### LOCATION

Checks whether the player is in a specific location.

```json
{ "type": "LOCATION", "location": "village_center" }
```

---

### TIME_OF_DAY

Checks the current in-game time.

```json
{ "type": "TIME_OF_DAY", "time": "NIGHT" }
```