# Objectives

Objectives define **what the player must do** to progress a quest phase.
Each objective tracks player actions and reports completion back to the quest system.

All objectives are defined inside a phase’s `objectives` array.

---

## Objective Structure

Each objective is defined as a JSON object with the following common properties:

- **id**  
  A unique identifier for the objective within the phase.

- **description**  
  Text shown to the player describing what must be done.  
  This can include placeholders such as `%has%` and `%need%`.

- **type**  
  Defines how the objective is completed.

Additional properties depend on the objective type.

---

## Example Objectives Array

```json
"objectives": [
  {
    "id": "find_supplies",
    "description": "Go to the woods and get 10 logs. (%has%/%need%)",
    "type": "COLLECT_ITEM",
    "items": {
      "Soil_Grass": 10
    }
  }
]
```

---

## Objective Types

Below is a list of supported objective types with a short description and example for each.

---

### TALK_TO_NPC

Complete the objective by talking to an NPC or NPC group.

```json
{
  "id": "talk_builder",
  "description": "Talk to the builder.",
  "type": "TALK_TO_NPC",
  "npc": "builder"
}
```

---

### GO_TO_LOCATION

Complete the objective by reaching a specific world position.

```json
{
  "id": "go_forest",
  "description": "Go to the forest clearing.",
  "type": "GO_TO_LOCATION",
  "location": { "x": 120, "y": 64, "z": -30 },
  "radius": 5
}
```

---

### COLLECT_ITEM

Complete the objective by collecting required items.

```json
{
  "id": "collect_logs",
  "description": "Collect 10 logs. (%has%/%need%)",
  "type": "COLLECT_ITEM",
  "items": {
    "Soil_Grass": 10
  }
}
```

---

### DELIVER_ITEM

Complete the objective by delivering items.

```json
{
  "id": "deliver_logs",
  "description": "Deliver the logs to the builder.",
  "type": "DELIVER_ITEM",
  "items": {
    "Soil_Grass": 10
  }
}
```

---

### KILL_ENTITY

Complete the objective by killing specific entities.

```json
{
  "id": "kill_wolf",
  "description": "Kill the wolf.",
  "type": "KILL_ENTITY",
  "entities": ["Wolf"]
}
```

---

### KILL_AMOUNT

Complete the objective by killing a number of entities.

```json
{
  "id": "kill_wolves",
  "description": "Kill 5 wolves. (%has%/%need%)",
  "type": "KILL_AMOUNT",
  "entities": {
    "Wolf": 5
  }
}
```

---

### INTERACT_OBJECT

Complete the objective by interacting with a world object.

```json
{
  "id": "use_lever",
  "description": "Pull the lever.",
  "type": "INTERACT_OBJECT",
  "object": "castle_lever"
}
```

---

### WAIT

Complete the objective after a duration.

```json
{
  "id": "wait_day",
  "description": "Wait for a while.",
  "type": "WAIT",
  "time": 60
}
```

---

### SURVIVE

Complete the objective by surviving for a duration.

```json
{
  "id": "survive_night",
  "description": "Survive the night.",
  "type": "SURVIVE",
  "time": 300
}
```

---

### ESCORT

Complete the objective by escorting an NPC to a location.

```json
{
  "id": "escort_builder",
  "description": "Escort the builder to the village.",
  "type": "ESCORT",
  "npc": "builder",
  "location": "village_center"
}
```

---

### FOLLOW

Complete the objective by following an NPC to a location.

```json
{
  "id": "follow_guard",
  "description": "Follow the guard.",
  "type": "FOLLOW",
  "npc": "guard",
  "location": "gate"
}
```

---

### DISCOVER_LOCATION

Complete the objective by discovering a location.

```json
{
  "id": "discover_ruins",
  "description": "Discover the ancient ruins.",
  "type": "DISCOVER_LOCATION",
  "location": "ancient_ruins"
}
```

---

### ENTER_AREA

Complete the objective by entering an area.

```json
{
  "id": "enter_cave",
  "description": "Enter the cave.",
  "type": "ENTER_AREA",
  "area": "dark_cave"
}
```

---

### SEARCH_AREA

Complete the objective by searching an area.

```json
{
  "id": "search_camp",
  "description": "Search the abandoned camp.",
  "type": "SEARCH_AREA",
  "area": "abandoned_camp"
}
```

---

### COMPLETE_PHASE

Complete the objective when another quest phase is completed.

```json
{
  "id": "wait_for_phase",
  "description": "Complete the previous phase.",
  "type": "COMPLETE_PHASE",
  "phaseDefinition": "find_supplies"
}
```