# AI Usage and Development Process

This document describes how AI tools were used during the development of
the `pinapp-challenge-notifications` library.

The goal is transparency: what was assisted by AI, what decisions were
made manually, and how AI influenced (or did not influence) the final design.

## Tools Used

- ChatGPT (OpenAI)
    - Used for architectural brainstorming
    - Used to validate design decisions and edge cases
    - Used to draft initial skeletons and documentation

## How AI Was Used

AI was used primarily as a design assistant and reviewer.

Specifically:
- Brainstorming the initial architecture for a framework-agnostic notification library
- Exploring different abstraction strategies for channels and providers
- Generating initial code skeletons for interfaces and builders
- Reviewing test structure and proposing improvements to reduce duplication
- Drafting the initial version of README documentation

## Decisions Made by Me

The following decisions were made manually and deliberately:

- Defining `NotificationClient` as the single public entry point
- Separating channels from providers to enforce Open/Closed principle
- Using code-only configuration via a Builder pattern
- Designing `SendResult` as a value object instead of throwing exceptions for every failure
- Implementing samples as JUnit tests instead of a runnable application
- Keeping fake providers and test utilities out of the main artifact

## Limitations and Trade-offs

Some features were intentionally left out due to time and scope constraints:
- Retry strategies with exponential backoff
- Message templating engine
- Pub/Sub notification status callbacks
- Real provider SDK integrations

These were considered but deprioritized in favor of:
- Clear abstractions
- Extensibility
- Testability
- Clean and understandable code

