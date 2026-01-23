# Rewards

Rewards define **what the player receives** for completing quest content.
They are used to reinforce progress and provide tangible outcomes for player actions.

Rewards can be granted at **two different levels**:
- **Phase rewards** – granted when a phase is completed
- **Quest rewards** – granted when the entire quest is completed

---

## Where Rewards Are Used

Rewards can appear in two places:

### Phase Rewards
Granted immediately when a phase is completed.

```json
"rewards": [
  {
    "type": "GIVE_ITEM",
    "items": {
      "Soil_Grass": 10
    }
  }
]
```

### Quest Rewards
Granted when the final phase of a quest is completed.

```json
"rewards": [
  {
    "type": "GIVE_ITEM",
    "items": {
      "Soil_Grass": 200
    }
  }
]
```

Phase rewards are useful for incremental progression, while quest rewards are
typically larger and more impactful.

---

## Reward Structure

Each reward is defined as a JSON object with:

- **type**  
  Defines what kind of reward is granted.

- **parameters** *(type-dependent)*  
  Additional data required by the reward type.

---

## Reward Types

Below is an overview of supported reward types.
Each type includes a description and an example.

---

### GIVE_ITEM

Gives one or more items to the player.

```json
{
  "type": "GIVE_ITEM",
  "items": {
    "Soil_Grass": 10
  }
}
```

---

### GIVE_EXPERIENCE

Grants experience points to the player.

```json
{
  "type": "GIVE_EXPERIENCE",
  "amount": 250
}
```

---

### SET_FLAG

Sets a boolean game flag.

```json
{
  "type": "SET_FLAG",
  "flag": "builder_helped",
  "value": true
}
```

---

### REMOVE_ITEM

Removes items from the player’s inventory.

```json
{
  "type": "REMOVE_ITEM",
  "items": {
    "Soil_Grass": 10
  }
}
```

---

## Reward Execution Order

When multiple rewards are defined:

1. Rewards are processed in the order they are listed
2. Each reward is applied independently
3. Failures in one reward do not block others (engine-defined behavior)