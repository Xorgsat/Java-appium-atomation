# Integration Testing Guide

## Overview

Integration tests test complete apps or large parts of apps on real devices or emulators. They verify that all widgets and services work together as expected and can measure performance.

## When to Write Integration Tests

- Testing complete user flows across multiple screens
- Verifying navigation between pages
- Testing state persistence
- Validating real device behavior (sensors, camera, etc.)
- Performance profiling and benchmarking
- Testing platform-specific features

## Setup

### Add Dependency

Add to `pubspec.yaml`:

```yaml
dev_dependencies:
  integration_test:
    sdk: flutter
  flutter_test:
    sdk: flutter
```

### Create Test Driver

Create `test_driver/integration_test.dart`:

```dart
import 'package:integration_test/integration_test_driver.dart';

Future<void> main() => integrationDriver();
```

## Test Structure

### Basic Integration Test

```dart
import 'package:flutter/material.dart';
import 'package:flutter_test/flutter_test.dart';
import 'package:integration_test/integration_test.dart';
import 'package:my_app/main.dart';

void main() {
  IntegrationTestWidgetsFlutterBinding.ensureInitialized();

  testWidgets('app launches and displays home', (tester) async {
    await tester.pumpWidget(const MyApp());

    expect(find.text('Home Screen'), findsOneWidget);
  });
}
```

### Running Integration Tests

```bash
# Run on all devices
flutter test integration_test/

# Run on specific device
flutter test -d integration_test/

# Run specific test file
flutter test integration_test/my_test.dart

# Run with driver
flutter drive --target=integration_test/my_test.dart
```

## Testing User Flows

### Multi-Screen Navigation

```dart
testWidgets('complete user flow from login to dashboard', (tester) async {
  await tester.pumpWidget(const MyApp());

  // Login screen
  expect(find.text('Login'), findsOneWidget);

  // Enter credentials
  await tester.enterText(find.byKey(const Key('username')), 'user@example.com');
  await tester.enterText(find.byKey(const Key('password')), 'password123');

  // Tap login
  await tester.tap(find.byKey(const Key('login-button')));
  await tester.pumpAndSettle();

  // Dashboard screen
  expect(find.text('Dashboard'), findsOneWidget);
  expect(find.text('Welcome, user@example.com'), findsOneWidget);
});
```

## Performance Testing

### Measuring Frame Time

```dart
testWidgets('measure scrolling performance', (tester) async {
  await tester.pumpWidget(const MyApp());
  await tester.pumpAndSettle();

  final timeline = await tester.trace(() async {
    await tester.fling(
      find.byType(ListView),
      const Offset(0, -1000),
      5000,
    );
    await tester.pumpAndSettle();
  });

  // Analyze frame times
  final frameTimings = timeline.frames.map((frame) => frame.duration).toList();
  final averageFrameTime = frameTimings.reduce((a, b) => a + b) / frameTimings.length;

  // Should run at 60fps (16.67ms per frame max)
  expect(averageFrameTime.inMilliseconds, lessThan(17));
});
```

## Best Practices

1. **Test critical user paths** - Focus on important flows
2. **Keep tests independent** - Each test should be standalone
3. **Use descriptive names** - Explain what the test does
4. **Wait for async operations** - Use `pumpAndSettle()`
5. **Test real behavior** - Verify actual device behavior, not mocks
6. **Measure performance** - Track frame times, memory, and build counts
7. **Test edge cases** - Offline, errors, empty states
8. **Keep tests fast** - Avoid unnecessary delays

## CI/CD Integration

### GitHub Actions

```yaml
name: Integration Tests

on: [push, pull_request]

jobs:
  test:
    runs-on: macos-latest

    steps:
      - uses: actions/checkout@v2
      - uses: subosito/flutter-action@v2
        with:
          flutter-version: '3.19.0'

      - name: Get dependencies
        run: flutter pub get

      - name: Run integration tests
        run: flutter test integration_test/
```
