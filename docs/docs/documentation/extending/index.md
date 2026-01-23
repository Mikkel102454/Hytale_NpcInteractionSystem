# Extending the System with Custom Java Extensions

The dialogue and quest systems are designed to be **data-driven by default**,
but can be extended using **custom Java extensions** to support game-specific
logic, mechanics, and integrations.

Custom extensions allow you to go far beyond what static JSON alone can express,
while still keeping content definitions clean and readable.

---

## Why Use Java Extensions?

JSON definitions are ideal for:

- Structuring content
- Declaring intent
- Configuring behavior

However, some gameplay logic cannot be expressed cleanly in pure data.

Custom Java extensions allow you to:

- Integrate with game systems
- Implement complex logic
- React to real-time game state
- Add new behaviors without changing core systems

---

## What Can Be Extended?

The system is built around **extension points**.
Common areas for extension include:

- [**Custom Objectives**](objectives.md)
- [**Custom Rewards**](rewards.md)
- [**Custom Conditions**](conditions.md)

Each extension is registered once and can then be referenced from JSON.

---

## Custom Objectives

Custom objectives allow entirely new quest mechanics.

Examples:

- Puzzle completion
- Mini-games
- Timed challenges
- Multiplayer coordination objectives

```json
{
  "type": "CUSTOM_OBJECTIVE",
  "arg1": "custom_thing"
}
```

The objective logic, progress tracking, and completion rules are implemented in Java.

---

## Custom Rewards

Custom rewards allow quests and phases to trigger complex outcomes.

Examples:

- Playing cutscenes
- Unlocking abilities
- Triggering world changes
- Granting achievements

```json
{
  "type": "CUSTOM_REWARD",
  "arg1": "custom_thing"
}
```

---

## Custom Conditions

Custom conditions allow you to evaluate complex or game-specific state.

Examples:

- Player reputation level
- Faction alignment
- Time-limited world events
- Server-side or multiplayer state

```json
{
  "type": "CUSTOM_CONDITION",
  "arg1": "custom_thing"
}
```

The Java implementation decides how this condition is evaluated.

---

## How Extensions Are Used in JSON

From a content creator’s perspective, extensions are simple:

- Reference them by `type`
- Provide configuration data if required
- Let the engine handle execution

This keeps JSON readable and designer-friendly, while allowing programmers
to implement powerful logic.

---

## Design Benefits

Extending the system with Java provides major advantages:

- **Unlimited flexibility**  
  Any behavior that can be coded can be exposed to content.

- **Clean separation of concerns**  
  Designers work in JSON, programmers work in Java.

- **No core system modification**  
  New features can be added without touching existing logic.

- **Safe scaling**  
  Complex mechanics remain isolated and testable.

---

## When to Use Extensions

Use Java extensions when:

- Logic depends on dynamic or complex game state
- Performance is critical
- Behavior cannot be expressed declaratively
- Multiple systems must interact

Prefer pure JSON when:

- Behavior is simple and reusable
- Logic is static and predictable
- No external systems are involved