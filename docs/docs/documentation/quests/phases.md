# Phases

Phases define the **step-by-step progression** of a quest.
Each phase represents a distinct stage that the player must complete before moving on.

A quest can consist of one or many phases, executed **in order**.

---

## What Is a Phase?

A phase is a structured unit of progression within a quest.

A phase:

- Becomes active when the previous phase is completed
- Tracks player progress through objectives
- Can grant rewards upon completion
- Advances the quest to the next phase

Only **one phase is active at a time**.

---

## Phase Structure

A phase is defined as a JSON object inside the quest’s `phases` array.

Each phase has the following properties:

- **id**  
  A unique identifier for the phase within the quest.

- **title**  
  The name of the phase shown to the player.

- **description**  
  A short description explaining the current goal.

- **objectives**  
  A list of objectives that must be completed to finish the phase.

- **rewards** *(optional)*  
  Rewards granted immediately when the phase is completed.

---

## Example Phase

```json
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
```

---

## Objectives Within a Phase

Objectives define **what the player must do** to complete the phase.

- All objectives in a phase must be completed
- Objective progress is tracked automatically
- Objectives report completion back to the phase

See the [Objectives documentation](objectives.md) for details on available objective types.

---

## Phase Rewards

Phase rewards are granted **immediately** when the phase is completed.

Typical uses:

- Giving items required for the next phase
- Rewarding partial progress
- Teaching the player step-by-step mechanics

Phase rewards are independent from quest-level rewards.

---

## Phase Completion

A phase is considered complete when:

- All objectives are fulfilled

Upon completion:

1. Phase rewards are granted
2. The next phase becomes active
3. Quest progress is updated