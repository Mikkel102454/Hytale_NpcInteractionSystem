# NPC Overview

An NPC file defines an **NPC group** — a template describing how one or more NPCs
behave, what dialogues they can start, and how they react to the player.

Multiple NPC instances can belong to the same group and will behave **identically**,
while still having their own unique identity in the world.

---

## NPC Groups vs NPC Instances

It is important to distinguish between two concepts:

- **NPC Group**  
  Defined by this file.  
  Controls dialogue logic, priorities, and conditions.

- **NPC Instance**  
  A concrete NPC placed in the world.  
  Each instance has its own unique instance ID so the game knows **which exact NPC**
  the player is interacting with.

All NPCs that belong to the same group share:
- Dialogue behavior
- Quest logic
- Conditions and priorities

But each NPC instance can still be uniquely identified by the game.

---

## NPC Structure

An NPC group is defined as a single JSON object with the following top-level properties:

- **name**  
  The display name shown to the player.

- **id**  
  The unique identifier of the NPC group.  
  This ID defines the NPC’s **namespace** for dialogues and quests.

- **dialogues**  
  A list of dialogue registrations that define how NPCs in this group respond
  to the player.

---

## Example NPC Group File

```json
{
  "name": "Bob",
  "id": "builder",

  "dialogues": [
    {
      "priority": 100,
      "conditions": {
        "all": [
          { "type": "QUEST_STATE", "quest": "build_a_house", "state": "ACTIVE" },
          { "type": "ITEM_COUNT", "item": "log", "operator": ">=", "value": 10 }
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
      "start": "missing_items"
    },
    {
      "priority": 10,
      "conditions": {
        "all": [
          { "type": "QUEST_STATE", "quest": "build_a_house", "state": "NOT_STARTED" }
        ]
      },
      "start": "offer_quest"
    },
    {
      "priority": 5,
      "conditions": {
        "all": [
          { "type": "QUEST_STATE", "quest": "build_a_house", "state": "COMPLETED" }
        ]
      },
      "start": "after_complete"
    },
    {
      "priority": 1,
      "start": "fallback"
    }
  ]
}
```

---

## NPC Group Identity

The `id` field identifies the **NPC group**, not an individual NPC instance.

- All dialogues owned by this group belong to the `builder` namespace
- Dialogue and quest references resolve relative to this namespace
- External references must use fully qualified names

See the Namespaces documentation for more details.

---

## Dialogue Registration

NPC groups do not contain dialogue content directly.
Instead, they **register dialogues** with priorities and conditions.

Each dialogue registration defines:
- When it is valid (conditions)
- How important it is (priority)
- Where the dialogue starts (start node)

This registration logic is shared by **all NPC instances** of the group.

See the Dialogue Registration documentation for full details.

---

## Priority-Based Dialogue Selection

When the player interacts with an NPC instance:

1. The NPC group’s registered dialogues are collected
2. Dialogues are sorted by priority (highest first)
3. Conditions are evaluated in order
4. The first valid dialogue is selected
5. The dialogue begins at its configured start node

The NPC instance identity is preserved throughout the interaction.

---

## Fallback Dialogue

Every NPC group should define a **fallback dialogue**:

- Low priority
- No conditions
- Always available

This guarantees that any NPC instance of the group always has valid dialogue.