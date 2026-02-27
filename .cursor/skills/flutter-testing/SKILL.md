---
name: flutter-testing
description: Comprehensive Flutter testing guidance covering unit tests, widget tests, and integration tests. Use when working with Flutter applications to write unit tests for functions/methods/classes, create widget tests to verify UI components, develop integration tests for end-to-end testing, mock dependencies and plugin interactions, debug common testing errors, test Flutter plugins with native code, and run tests in different build modes (debug, profile, release).
---

# Flutter Testing

## Overview

This skill provides comprehensive guidance for testing Flutter applications across all test types. Flutter testing falls into three categories:

- **Unit tests** - Test individual functions, methods, or classes in isolation
- **Widget tests** (component tests) - Test single widgets and verify UI appearance and behavior
- **Integration tests** - Test complete apps or large parts to verify end-to-end functionality

A well-tested Flutter app has many unit and widget tests for code coverage, plus enough integration tests to cover important use cases.

### Test Type Trade-offs

| Tradeoff | Unit | Widget | Integration |
|-------------------|--------|--------|-------------|
| Confidence | Low | Higher | Highest |
| Maintenance cost | Low | Higher | Highest |
| Dependencies | Few | More | Most |
| Execution speed | Quick | Quick | Slow |

### Build Modes for Testing

Flutter supports three build modes with different implications for testing:

- **Debug mode** - Use during development with hot reload. Assertions enabled, debugging enabled, but performance is janky
- **Profile mode** - Use for performance analysis. Similar to release mode but with some debugging features enabled
- **Release mode** - Use for deployment. Assertions disabled, optimized for speed and size

## Quick Start

### Unit Tests

Unit tests test a single function, method, or class. Mock external dependencies and avoid disk I/O or UI rendering.

```dart
import 'package:test/test.dart';
import 'package:my_app/counter.dart';

void main() {
  test('Counter value should be incremented', () {
    final counter = Counter();
    counter.increment();
    expect(counter.value, 1);
  });
}
```

Run with: `flutter test`

### Widget Tests

Widget tests test single widgets to verify UI appearance and interaction.

```dart
import 'package:flutter/material.dart';
import 'package:flutter_test/flutter_test.dart';

void main() {
  testWidgets('MyWidget has a title and message', (tester) async {
    await tester.pumpWidget(const MyWidget(title: 'T', message: 'M'));

    final titleFinder = find.text('T');
    final messageFinder = find.text('M');

    expect(titleFinder, findsOneWidget);
    expect(messageFinder, findsOneWidget);
  });
}
```

### Integration Tests

Integration tests test complete apps on real devices or emulators.

```dart
import 'package:flutter_test/flutter_test.dart';
import 'package:integration_test/integration_test.dart';
import 'package:my_app/main.dart';

void main() {
  IntegrationTestWidgetsFlutterBinding.ensureInitialized();

  testWidgets('tap button, verify counter', (tester) async {
    await tester.pumpWidget(const MyApp());
    expect(find.text('0'), findsOneWidget);

    await tester.tap(find.byKey(const ValueKey('increment')));
    await tester.pumpAndSettle();

    expect(find.text('1'), findsOneWidget);
  });
}
```

Run with: `flutter test integration_test/`

## Testing Workflow Decision Tree

1. **What are you testing?**
   - Single function/class → [Unit Tests](references/unit-testing.md)
   - Single widget/component → [Widget Tests](references/widget-testing.md)
   - Complete user flow → [Integration Tests](references/integration-testing.md)

2. **Does it depend on plugins/native code?**
   - Yes → See Plugins in Tests below or [Plugin Testing](references/plugin-testing.md)

3. **Need to mock dependencies?**
   - Yes → See [Mocking Guide](references/mocking.md)

4. **Encountering errors?**
   - See [Common Testing Errors](references/common-errors.md)

## Unit Tests

Unit tests verify the correctness of a unit of logic under various conditions.

### When to Use Unit Tests

- Testing business logic functions
- Validating data transformations
- Testing state management logic
- Mocking external services/API calls

### Key Concepts

- Use `package:test/test.dart`
- Mock dependencies using Mockito or similar
- Avoid file I/O or UI rendering
- Fast execution, high maintainability

### Advanced Unit Testing

For mocking dependencies, plugin interactions, and complex scenarios, see [Unit Testing Reference](references/unit-testing.md).

## Widget Tests

Widget tests verify widget UI appearance and behavior in a test environment.

### When to Use Widget Tests

- Testing widget rendering
- Verifying user interactions (taps, drags, scrolling)
- Testing different orientations
- Validating widget state changes

### Widget Testing Patterns

#### Finding Widgets

```dart
// By text
final titleFinder = find.text('Title');

// By widget type
final buttonFinder = find.byType(ElevatedButton);

// By key
final fabFinder = find.byKey(const ValueKey('increment'));

// By widget instance
final myWidgetFinder = find.byWidget(myWidgetInstance);
```

#### User Interactions

```dart
// Tap
await tester.tap(buttonFinder);

// Drag
await tester.drag(listFinder, const Offset(0, -300));

// Enter text
await tester.enterText(fieldFinder, 'Hello World');

// Scroll
await tester.fling(listFinder, const Offset(0, -500), 10000);
await tester.pumpAndSettle();
```

### Advanced Widget Testing

For scrolling, complex interactions, and performance testing, see [Widget Testing Reference](references/widget-testing.md).

## Integration Tests

Integration tests test complete apps or large parts on real devices or emulators.

### When to Use Integration Tests

- Testing complete user flows
- Verifying multiple screens/pages
- Testing navigation flows
- Performance profiling

### Advanced Integration Testing

For performance profiling, CI integration, and complex scenarios, see [Integration Testing Reference](references/integration-testing.md).

## Plugins in Tests

When testing code that uses plugins, mock the platform channel calls in unit/widget tests. See [Plugin Testing Reference](references/plugin-testing.md) for full guidance.

## Common Testing Errors

- **RenderFlex overflow** — Wrap overflowing widget in `Expanded` or `Flexible`.
- **Unbounded height** — Wrap ListView in `Expanded` or use `shrinkWrap: true`.
- **setState during build** — Use `addPostFrameCallback` or Navigator API.

For more errors and solutions, see [Common Errors Reference](references/common-errors.md).

## Testing Best Practices

1. **Test Pyramid** - More unit/widget tests, fewer integration tests
2. **Descriptive Test Names** - Names should clearly describe what and why
3. **Arrange-Act-Assert** - Structure tests with clear sections
4. **Avoid Test Interdependence** - Each test should be independent
5. **Mock External Dependencies** - Keep tests fast and reliable
6. **Run Tests in CI** - Automate testing on every push

## Running Tests

- **All tests:** `flutter test`
- **Specific file:** `flutter test test/widget_test.dart`
- **Integration:** `flutter test integration_test/`
- **Coverage:** `flutter test --coverage`
- **Platform:** `flutter test --platform android|ios|chrome`

## Reference Files

- [Unit Testing Guide](references/unit-testing.md) - In-depth unit testing patterns and mocking strategies
- [Widget Testing Guide](references/widget-testing.md) - Widget finding, interactions, and advanced scenarios
- [Integration Testing Guide](references/integration-testing.md) - End-to-end testing and performance profiling
- [Mocking Guide](references/mocking.md) - Mocking dependencies and plugin interactions
- [Common Errors](references/common-errors.md) - Solutions for frequent testing errors
- [Plugin Testing](references/plugin-testing.md) - Testing Flutter plugins with native code

## External Resources

- [Flutter Testing Documentation](https://docs.flutter.dev/cookbook/testing)
- [flutter_test package](https://pub.dev/packages/flutter_test)
- [Mockito package](https://pub.dev/packages/mockito)
- [Integration Test package](https://pub.dev/packages/integration_test)
