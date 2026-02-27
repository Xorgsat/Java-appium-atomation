---
name: senior-java
description: Senior-level Java guidance for design, concurrency, performance, testing, and API design. Use when writing or reviewing Java code, refactoring, designing APIs, handling concurrency, optimizing performance, or when the user mentions Java, JVM, Maven, Gradle, Spring, or enterprise Java.
---

# Senior Java

Apply senior-level Java practices when implementing, reviewing, or refactoring Java code (Java 11+). Prefer clarity, correctness, and maintainability over cleverness.

## When to use this skill

Use this skill when the user:
- Writes or reviews **Java code** (applications, libraries, tests)
- Asks for **refactoring**, **design patterns**, or **API design**
- Works with **concurrency**, **threading**, or **reactive** code
- Needs **performance** tuning or **memory** considerations
- Sets up or improves **testing** (JUnit 5, TestNG, mocking)
- Uses **Maven**, **Gradle**, or **Spring** (Boot, Core, etc.)

## Core principles

- **Immutability**: Prefer immutable DTOs, records (Java 16+), and final fields. Avoid mutable shared state.
- **Null safety**: Use `Optional` for return types that may be absent; avoid returning null from public APIs. Use `Objects.requireNonNull` for parameters when null is invalid.
- **Exceptions**: Use checked exceptions only when the caller must handle recovery; prefer unchecked for programming errors. Don’t swallow exceptions; log or rethrow with cause.
- **SOLID**: Single responsibility, dependency injection (constructor injection), program to interfaces, small focused abstractions.
- **API design**: Clear method names, minimal surface area, avoid overloading with same arity and similar types; document contracts and thread-safety.

## Design patterns (when to use)

- **Builder**: When constructing objects with many optional fields or complex validation.
- **Factory / Factory method**: When creation logic should be encapsulated or vary by type.
- **Strategy**: When behavior must be swappable (e.g. different algorithms or policies).
- **Template method**: When steps are fixed but one or more steps vary in subclasses.
- **Repository / DAO**: Abstract data access behind an interface; keep domain free of persistence details.
- **Dependency injection**: Prefer constructor injection; avoid static factories or service locators for testability.

Avoid pattern overload: use patterns to reduce complexity, not to add structure for its own sake.

## Concurrency

- Prefer **java.util.concurrent** over raw `Thread` and `synchronized`: `ExecutorService`, `CompletableFuture`, `ConcurrentHashMap`, proper queue types.
- Document **thread-safety** of every public type (immutable, thread-safe, or not thread-safe).
- Use **synchronized** only on the smallest necessary block; avoid locking on non-final objects or `this` when a dedicated lock object is clearer.
- For async flows: **CompletableFuture** for composition; consider **virtual threads** (Java 21+) for high-throughput, blocking I/O.
- Never block inside a shared executor’s thread without understanding capacity and backpressure.

## Performance and memory

- **Measure first**: Use profilers (e.g. JProfiler, async-profiler, JFR) before optimizing.
- **Allocations**: Reduce short-lived object churn in hot paths; reuse buffers or use primitive collections where it matters.
- **N+1**: Avoid N+1 queries in persistence layers; use batch loading, JOINs, or DTO projections.
- **Caching**: Cache only after measuring; consider cache invalidation and size limits from the start.

## Testing

- **JUnit 5** (or TestNG): Parameterized tests for multiple inputs; descriptive display names.
- **Mocking**: Mock only boundaries (DB, HTTP, file system); prefer real or in-memory implementations where practical.
- **Assertions**: Use AssertJ for fluent, readable assertions and failure messages.
- **Test design**: One logical assertion per test when possible; arrange-act-assert; avoid shared mutable state between tests.

## Code style and structure

- **Packages**: By feature or layer, not by type (e.g. `order`, `payment` vs. `services`, `dtos` everywhere).
- **Naming**: Verbs for methods, nouns for types; avoid abbreviations except widely known (e.g. `id`, `url`).
- **Methods**: Short and focused; extract when logic or nesting grows.
- **Visibility**: Minimum necessary (private by default; package-private for internal use).

## Common pitfalls to avoid

- **Mutable static state**: Makes testing and concurrency hard; prefer injectable dependencies.
- **Leaking resources**: Use try-with-resources for `Closeable`/`AutoCloseable`.
- **Equals/hashCode inconsistency**: Override both when overriding one; include same set of fields.
- **Catching `Exception` or `Throwable`**: Catch specific types; let programming errors propagate.
- **Raw types**: Use generics; avoid raw `List`, `Map`, etc.

## Reference

For detailed examples (concurrency snippets, testing templates, API design patterns, and Maven/Gradle notes), see [reference.md](reference.md).
