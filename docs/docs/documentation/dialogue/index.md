# Dialogues

A dialogue defines a complete conversation flow between the player and an NPC.
It describes where a conversation starts, what nodes exist, and how the player can progress through them.

Each dialogue is self-contained and identified by a unique dialogue ID.

---

## Dialogue Structure

A dialogue consists of the following top-level properties:

- **id**  
  A unique identifier for the dialogue.

- **start**  
  The ID of the node where the dialogue begins.

- **nodes**  
  A collection of dialogue nodes indexed by their node IDs.

---

## Example Dialogue

```json
{
  "id": "offer_quest",
  "start": "intro",
  "nodes": {
    "intro": {
      "text": [
        "Hello there traveler!",
        "We could use your help. Are you willing to assist us?"
      ],
      "choices": [
        {
          "text": "Yes, tell me more.",
          "next": "accept"
        },
        {
          "text": "No, not right now.",
          "type": "TRANSFER_DIALOGUE",
          "dialogue": "exit"
        }
      ]
    },
    "accept": {
      "text": [
        "Great, I'm trying to build a house, but I need 10 more logs.",
        "Could you get those for me?"
      ],
      "choices": [
        {
          "text": "Yes, of course.",
          "type": "QUEST_BEGIN",
          "quest": "build_a_house",
          "next": "accepted"
        },
        {
          "text": "No, not right now.",
          "type": "TRANSFER_DIALOGUE",
          "dialogue": "exit"
        }
      ]
    },
    "accepted": {
      "text": [
        "Thank you so much, traveler!"
      ]
    }
  }
}
```

---

## How Dialogue Flow Works

1. The dialogue starts at the node defined by `start`
2. The node’s text is displayed line by line
3. Once all lines are shown, available choices appear
4. A selected choice determines what happens next:
   - Continue to another node
   - Start a quest
   - Transfer to another dialogue
   - End the dialogue

---

## Nodes

Nodes represent individual points in a conversation.

- Each node is identified by its node ID
- Node IDs must be unique within a dialogue
- Node IDs must not contain `:` (reserved for namespaces)

See the [Nodes documentation](nodes.md) for full details.

---

## Choices

Choices define how the player can respond at a node.

- Choices control dialogue flow and game state
- Each choice has a type that determines its behavior

See the [Choices documentation](choices.md) for full details.

---

## Best Practices

- Keep dialogues focused on a single interaction or topic
- Use short, readable node IDs
- Avoid overly long text blocks; split dialogue into multiple nodes
- Use choices to drive logic instead of embedding behavior in text
