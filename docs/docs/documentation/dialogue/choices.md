# Choices

Choices define how the player interacts with an NPC during a dialogue.
Each choice represents an option the player can select and determines what happens next in the conversation or game state.

---

## Choice Structure

A choice consists of the following properties:

- **text**  
  The text displayed on the choice button.

- **type** *(optional)*  
  Defines what action the choice performs.  
  Defaults to `CONTINUE` if not specified.

- **parameters** *(type-dependent)*  
  Some choice types require additional properties to function correctly.

---

## Example

```json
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
```

---

## Choice Types

Choice types define what happens when a player selects a dialogue option.
Each type represents a specific action that affects dialogue flow or quest state.

---

## CONTINUE

Continues the dialogue to the next `VoiceLine`.

- The next line is determined by the `next` property
- This is the default choice type if `type` is not specified
- Use this when the conversation should proceed normally

### Example

```json
{
  "text": "Yes, tell me more.",
  "next": "explain_details"
}
```

---

## QUEST_BEGIN

Starts a quest.

- The quest is identified by the `quest` property
- After starting the quest, the dialogue continues to the `next` `VoiceLine`

### Example

If the quest belongs to the **same NPC namespace**, only the quest ID is required.

```json
{
  "text": "I can help you.",
  "type": "QUEST_BEGIN",
  "quest": "FindTheArtifact",
  "next": "quest_accepted"
}
```

If the quest belongs to a **different namespace**, it must be fully qualified.

```json
{
  "text": "I can help you.",
  "type": "QUEST_BEGIN",
  "quest": "MainQuest:FindTheArtifact",
  "next": "quest_accepted"
}
```

**Format**

```
Namespace:QuestId
```

---

## END_DIALOGUE

Immediately ends the current dialogue.

- Closes and removes the player’s dialogue UI
- This choice type does not require any additional properties

### Example

```json
{
  "text": "Goodbye.",
  "type": "END_DIALOGUE"
}
```

---

## TRANSFER_DIALOGUE

Transfers the conversation to a different dialogue.

- The target dialogue is defined by the `dialogue` property
- The first `VoiceLine` is determined by the target dialogue’s `start` property

### Exmaple

If the target dialogue is in the **same NPC namespace**, only the dialogue ID is required.

```json
{
  "text": "I want to talk about something else.",
  "type": "TRANSFER_DIALOGUE",
  "dialogue": "trade_dialogue"
}
```

If the target dialogue is in a **different namespace**, use a fully qualified reference.

```json
{
  "text": "I want to talk about something else.",
  "type": "TRANSFER_DIALOGUE",
  "dialogue": "Merchant:trade_dialogue"
}
```

**Format**

```
Namespace:DialogueId
```
