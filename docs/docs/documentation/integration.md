# Dialogue and Quest Integration

The dialogue and quest systems are tightly integrated through **explicit, data-driven triggers**.
Dialogue does not directly manipulate quest logic internally; instead, it **emits actions**
that the quest system reacts to.

This separation keeps both systems modular, predictable, and easy to extend.

---

## How Dialogue Interacts With Quests

Dialogue can influence quests in several controlled ways:

- **Start quests**  
  A dialogue choice can begin a quest when selected.

- **Advance objectives or phases**  
  Dialogue can mark progress by triggering quest updates or setting flags that objectives depend on.

- **Change quest state**  
  Dialogue can move quests between states such as `NOT_STARTED`, `ACTIVE`, or `COMPLETED`.

- **React to quest progress**  
  Dialogue availability and flow can change based on the current quest state using conditions.

This allows NPC conversations to feel responsive and context-aware.

---

## Typical Interaction Flow

A typical interaction between the player, dialogue system, and quest system follows this flow:

1. **Player initiates conversation**  
  The player interacts with an NPC instance.

2. **Dialogue selection begins**  
  The NPC system evaluates all registered dialogues for the NPC group, using:

    - Priority
    - Conditions (often based on quest state)

3. **Dialogue starts**  
  The selected dialogue begins at its configured start node.

4. **Player selects a response**  
  The player chooses a dialogue option.

5. **Dialogue triggers actions**  
  The selected choice may:
  
    - Start a quest
    - Update quest progress
    - Set flags
    - Transfer to another dialogue
    - End the dialogue

6. **Quest system evaluates state**  
  The quest system processes any triggered changes and updates:

    - Active phases
    - Objective completion
    - Quest state transitions

7. **Dialogue continues or ends**  
  Based on the choice type, the conversation may continue, transfer, or close.

---

## Example Use Cases

- An NPC offers a quest only if it has not been started
- Dialogue changes after a quest is completed
- New dialogue options unlock when objectives are fulfilled
- NPCs acknowledge player actions through conditional dialogue
