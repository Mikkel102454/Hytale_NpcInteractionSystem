# Registering Dialogues to NPCs

NPCs can have multiple dialogues registered to them.
When the player interacts with an NPC, the system selects which dialogue to start
based on priority and conditions.

This allows NPCs to react dynamically to quest progress, player actions,
and world state changes.

---

## Dialogue Registration

Dialogues are registered to an NPC using a dialogue entry object.

Each entry may define:
- A dialogue to start
- Optional conditions
- A priority value

---

## Priority

The priority field determines which dialogue is evaluated first.

- Higher values mean higher priority
- Dialogues are checked from highest priority to lowest
- The first dialogue whose conditions pass is selected
- If no conditions are defined, the dialogue is always valid

```json
"priority": 10
```

---

### Priority Example

```json
{
  "priority": 100,
  "conditions": {
    ...
  },
  "start": "turn_in"
}
```

In this example:
- This dialogue is checked before any dialogue with a lower priority
- Conditions must pass for it to be selected
- If conditions fail, the system continues to the next lower-priority dialogue

---

## Conditions

Conditions determine when a dialogue is valid.

- Conditions are optional
- If omitted, the dialogue is always available
- Conditions are evaluated using the same system as quest conditions

See the Conditions documentation for full details.

---

## Selection Process

When the player interacts with an NPC:

1. All registered dialogues are collected
2. Dialogues are sorted by priority (highest first)
3. Conditions are evaluated in order
4. The first dialogue whose conditions pass is selected
5. The dialogue starts at its configured start node

This guarantees predictable and debuggable behavior.

---

## Example: Multiple Dialogues on One NPC

```json
"dialogues": [
  { 
    "priority": 100,
    "conditions": {
      "all": [
        { "type": "QUEST_STATE", "quest": "build_a_house", "state": "COMPLETED" }
      ]
    },
    "start": "turn_in"
  },
  {
    "priority": 50,
    "conditions": {
      "all": [
        { "type": "QUEST_STATE", "quest": "build_a_house", "state": "ACTIVE" }
      ]
    },
    "start": "progress"
  },
  {
    "priority": 0,
    "start": "intro"
  }
]
```

In this setup:

  - The turn-in dialogue is checked first
  - The in-progress dialogue is checked second
  - The default dialogue is used as a fallback