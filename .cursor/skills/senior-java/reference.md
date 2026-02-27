# Senior Java — Reference

Detailed patterns and examples for use when the main skill is applied.

## Immutability and records

```java
// Prefer records for DTOs (Java 16+)
public record OrderItem(String sku, int quantity, Money unitPrice) {}

// Immutable value type with validation
public final class Money {
    private final BigDecimal amount;
    private final Currency currency;

    public Money(BigDecimal amount, Currency currency) {
        this.amount = Objects.requireNonNull(amount).setScale(2, RoundingMode.HALF_UP);
        this.currency = Objects.requireNonNull(currency);
    }
}
```

## Optional and null safety

```java
// Return Optional for "may be absent"; avoid Optional as field or parameter
public Optional<User> findById(UUID id) { ... }

// Caller handles absence
userRepo.findById(id).orElseThrow(() -> new NotFoundException("User " + id));
userRepo.findById(id).ifPresent(this::sendWelcome);
```

## Concurrency examples

```java
// Bounded executor for I/O or CPU work
ExecutorService executor = Executors.newFixedThreadPool(
    Runtime.getRuntime().availableProcessors(),
    r -> { Thread t = new Thread(r); t.setName("worker-" + t.getId()); return t; });

// CompletableFuture composition
CompletableFuture<Order> order = fetchOrder(id);
CompletableFuture<Inventory> inventory = order.thenCompose(o -> checkInventory(o.items()));
CompletableFuture<Result> result = order.thenCombine(inventory, this::validateAndReserve);

// Concurrent map for caches
ConcurrentHashMap<Key, Value> cache = new ConcurrentHashMap<>();
cache.computeIfAbsent(key, k -> expensiveLoad(k));
```

## Testing templates

```java
// JUnit 5 parameterized
@ParameterizedTest(name = "{0}")
@CsvSource({ "1,true", "0,false", "-1,false" })
void isValidQuantity(int qty, boolean expected) {
    assertThat(validator.isValidQuantity(qty)).isEqualTo(expected);
}

// AssertJ
assertThat(list).hasSize(2).extracting(Item::id).containsExactly(id1, id2);
assertThatThrownBy(() -> service.delete(null)).isInstanceOf(IllegalArgumentException.class);
```

## API design

- **Method naming**: `getX` for guaranteed non-null; `findX` / `loadX` for may-be-absent (return `Optional` or throw).
- **Parameters**: Prefer up to 3–4 parameters; use builder or parameter object beyond that.
- **Overloading**: Avoid same number of parameters with similar types; use distinct names (e.g. `fromString` / `fromId`) if needed.

## Maven / Gradle

- **Dependency scope**: `compile`/`implementation` for API; `test`/`testImplementation` for tests only.
- **BOM**: Use BOMs (e.g. Spring Boot, Selenium) for consistent versions.
- **Plugins**: Compiler and surefire/failsafe versions aligned with Java version; use modern versions for security and features.

## Spring (when applicable)

- **Constructor injection**: Single constructor can be implicit; avoids `@Autowired` on field.
- **Profiles**: Use `@Profile` and `application-{profile}.yml` for env-specific config.
- **Transactions**: Prefer `@Transactional` at service boundary; keep transactions short; avoid cross-service transactions when possible.
