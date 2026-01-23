# Nodes

Nodes are the backbone of the dialogue system.
Each node represents a single point in a conversation where text is displayed and the player can make a choice.

Every node is identified by a unique **node ID**, which acts as the key in the `nodes` object.

!!! danger
    Node IDs must **not** contain the `:` character, as it is reserved for namespace 
    resolution and may cause conflicts.

---

## Node Location

All nodes must be defined as children of the top-level `nodes` JSON object.

```json
"nodes": {
  ...
}
```

---

## Node Structure

Each node consists of two main parts:

### **text**

An array of strings representing the dialogue lines shown to the player.

- Each entry is displayed one after another
- The player advances through lines by clicking
- Once all lines are shown, the available choices are displayed

### **choices**

An array of choice objects that define how the player can respond.

- Choices control dialogue flow, quest state, or dialogue termination
- Each choice follows the structure defined in the [**Choices**](choices.md) documentation

(See the Choices documentation for full details.)

---

## Example Node

```json
"intro": {
  "text": [
    "Hello there, traveler!",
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
}
```

---

## Dialogue Flow Notes

- The node ID (`intro` in the example) is used by other nodes via the `next` property
- If a node has no choices, the dialogue will end automatically
- Nodes can be reused by multiple dialogue paths