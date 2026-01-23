# Features

NpcInteractionSystem focuses on providing a flexible and predictable foundation for NPC interactions.

---

## Core features

- Branching NPC dialogue system
- Player dialogue choices with consequences
- Quest system based on states and objectives
- Tight integration between dialogue and quest progression
- Conditional dialogue based on quest state or flags
- Clear separation between dialogue logic and game logic

---

## Dialogue system

- Dialog nodes representing NPC or player lines
- Multiple response options per dialog node
- Support for linear and branching conversations
- Conditional responses based on game state
- Dialogue that changes after quest completion

---

## Quest system

- Quests with unique identifiers
- Support for multiple objectives per quest
- Common quest states:
  - Not started
  - Active
  - Completed
- Quest progress driven by dialogue and game events
- NPC dialogue reacts dynamically to quest progress

---

## Design goals

- Easy to reason about dialogue flow
- Predictable quest state transitions
- Minimal coupling between systems
- Scalable to many NPCs and quests
- Easy to debug and extend
