# System Overview

NpcInteractionSystem is composed of two main subsystems:

- Dialogue System
- Quest System

These systems are designed to be independent but connected through explicit state changes and triggers.

NPCs themselves do not contain hard-coded logic. Instead, they reference dialogue and quest data and react to current game state.

---

## Design principles

- Data-driven dialogue and quests
- Clear separation of responsibilities
- Predictable state transitions
- Minimal coupling between systems
- Easy debugging and extension

---

## High-level flow

1. Player interacts with an NPC
2. Dialogue system selects an entry point
3. Player makes dialogue choices
4. Choices may update quest or flag state
5. NPC behavior adapts based on updated state
