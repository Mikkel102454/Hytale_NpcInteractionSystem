# Quest System Overview

The quest system defines structured tasks that the player can accept, progress,
and complete. Quests are composed of **phases**, **objectives**, and **rewards**,
allowing complex gameplay flows to be expressed in a clear, data-driven way.

This page provides a high-level overview of the quest format and how its parts fit together.

---

## What Is a Quest?

A quest represents a long-running goal for the player.

A quest can:
- Be started by dialogue or other game events
- Track player progress over time
- React to gameplay actions
- Grant rewards when completed

Quests are defined as standalone JSON files and are referenced by their ID.

---

## Quest Structure

A quest is defined as a single JSON object with the following top-level properties:

- **id**  
  A unique identifier for the quest.

- **title**  
  The name of the quest shown to the player.

- **description**  
  A short description explaining the goal of the quest.

- **phases**  
  An ordered list of phases that define the progression of the quest.

- **rewards** *(optional)*  
  Rewards granted when the entire quest is completed.

---

## Example Quest File

```json
{
  "id": "build_a_house",
  "title": "Build a House",
  "description": "Find and bring back 10 logs.",

  "phases": [
    {
      "id": "find_supplies",
      "title": "Find the Supplies",
      "description": "Search the nearby area for the missing supplies",

      "objectives": [
        {
          "id": "find_supplies",
          "description": "Go to the woods and get 10 logs. (%has%/%need%)",
          "type": "COLLECT_ITEM",
          "items": {
            "Soil_Grass": 10
          }
        }
      ],

      "rewards": [
        {
          "type": "GIVE_ITEM",
          "items": {
            "Soil_Grass": 10
          }
        }
      ]
    }
  ],

  "rewards": [
    {
      "type": "GIVE_ITEM",
      "items": {
        "Soil_Grass": 200
      }
    }
  ]
}
```

---

## Phases

Phases break a quest into **distinct steps**.

- Only one phase is active at a time
- Completing a phase advances the quest
- Each phase can have its own objectives and rewards

Phases make it easy to structure quests that evolve over time.

---

## Objectives

Objectives define **what the player must do** to complete a phase.

Common objective responsibilities:
- Track progress
- Validate completion
- Report updates to the quest system

Each objective type defines how progress is measured.

---

## Rewards

Rewards can be granted at two levels:

- **Phase rewards**  
  Granted when a phase is completed

- **Quest rewards**  
  Granted when the entire quest is completed

Rewards are data-driven and can include items, currency, experience,
or other game-specific effects.

---

## Quest Lifecycle

A typical quest lifecycle looks like this:

1. Quest is started
2. First phase becomes active
3. Objectives track player progress
4. Phase completes and rewards are granted
5. Next phase becomes active
6. Final phase completes
7. Quest rewards are granted
8. Quest is marked as completed

---

## Integration With Other Systems

The quest system integrates tightly with:

- **Dialogue system** – quests can be started or progressed through dialogue
- **Conditions system** – quest state can gate dialogue and content
- **NPC system** – NPCs react dynamically to quest progress