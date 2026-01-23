# Namespaces

Namespaces define **ownership and scope** for dialogues, quests, and other NPC-related data.
They allow multiple NPCs to reuse the same IDs without conflicts, while still enabling cross-NPC references when needed.

This page describes how namespaces work **within the NPC system**.

---

## What is an NPC Namespace?

Each NPC implicitly defines its own **namespace**.

When you create dialogues, quests, or other definitions for an NPC, they belong to that NPC’s namespace by default.

Example NPC namespaces:

- `Villager`
- `Merchant`
- `Blacksmith`
- `GuardCaptain`

Within a single NPC namespace, all IDs must be unique.

---

## Local References (Same NPC)

When referencing something that belongs to the **same NPC**, you only need to use the local ID.

### Example: Local dialogue reference

```json
{
  "type": "TRANSFER_DIALOGUE",
  "dialogue": "trade_dialogue"
}
```

This assumes:

- The current NPC owns `trade_dialogue`
- No namespace prefix is required

---

### Example: Local quest reference

```json
{
  "type": "QUEST_BEGIN",
  "quest": "build_a_house"
}
```

This quest is resolved inside the current NPC’s namespace.

---

## Global References (Other NPCs)

To reference a dialogue or quest that belongs to a **different NPC**, the reference must be fully qualified using a namespace.

### Format

```text
Namespace:Id
```

---

### Example: External dialogue reference

```json
{
  "type": "TRANSFER_DIALOGUE",
  "dialogue": "Merchant:trade_dialogue"
}
```

This explicitly targets the `trade_dialogue` dialogue owned by the `Merchant` NPC.

---

### Example: External quest reference

```json
{
  "type": "QUEST_BEGIN",
  "quest": "MainQuest:FindTheArtifact"
}
```

This starts a quest defined in the `MainQuest` namespace instead of the current NPC.

---

## How Resolution Works

When the system encounters a reference:

1. If the ID contains **no `:`**, it is treated as a local reference  
2. If the ID contains **`Namespace:Id`**, it is treated as a global reference  
3. The system resolves the target using the specified namespace  

If resolution fails, the reference is considered invalid.

---

## Restrictions and Rules

- IDs **must not** contain `:`  
- The `:` character is reserved exclusively for namespace separation  
- Namespace names should be stable and descriptive  
- Changing a namespace name will break external references  