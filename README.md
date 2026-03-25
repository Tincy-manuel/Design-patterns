# Design Patterns

This repository contains implementations and examples of common software design patterns. The goal is to provide clear, minimal examples that demonstrate each pattern and how it can be applied in real-world code.

## Contents

- Creational Patterns
  - Singleton
  - Factory Method
  - Abstract Factory
  - Builder
  - Prototype

- Structural Patterns
  - Adapter
  - Decorator
  - Facade
  - Composite
  - Proxy

- Behavioral Patterns
  - Strategy
  - Observer
  - Command
  - Chain of Responsibility
  - Iterator
  - State

Each pattern is placed in its own directory with at least one example and a short README explaining the intent, participants, consequences, and typical usage.

## Repository structure

- /<language>/
  - /pattern-name/
    - example files (e.g. *.py, *.java, *.js)
    - README.md (pattern explanation and how to run the example)

Examples are organized by programming language when multiple languages are provided.

## Contributing

Contributions are welcome. If you add a new pattern or language:

1. Create a directory for the language (if it doesn't exist).
2. Create a directory for the pattern.
3. Add a short README for the pattern that includes:
   - Intent
   - Participants
   - Example usage
   - How to run the example
4. Add clear, minimal code example(s). Keep dependencies minimal and prefer standard libraries.
5. Open a pull request with a descriptive title and reference to the pattern(s) added.

## License

This project is provided under the MIT License. See LICENSE for details (if present).

---

If you have a preferred language or a specific pattern you want added first, open an issue or a PR and we'll prioritize it.