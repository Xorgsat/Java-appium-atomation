# Plugin Testing Guide

## Overview

Flutter plugins require special testing strategies because they include native code. This guide covers testing plugin packages with Dart, native, and integration tests.

## Test Types for Plugins

| Type             | Tests              | Runs On           | Purpose                        |
|------------------|--------------------|-------------------|--------------------------------|
| Dart Unit        | Single classes     | Dart VM           | Test Dart code in isolation    |
| Dart Widget      | UI components      | Test environment  | Test widget behavior           |
| Dart Integration | Dart + Native bridge | Device/Emulator | Test full plugin functionality |
| Native Unit      | Native code        | Native test env   | Test native code in isolation  |
| Native UI        | Native UI + Flutter| Device/Emulator   | Test native UI interactions    |

## Project Structure

```
my_plugin/
├── lib/
├── android/src/test/
├── ios/
├── example/
│   ├── integration_test/
│   └── lib/
├── test/
└── pubspec.yaml
```

## Dart Unit Tests

### Mocking Platform Channels in Unit Tests

```dart
import 'package:flutter/services.dart';
import 'package:flutter_test/flutter_test.dart';
import 'package:my_plugin/my_plugin.dart';

void main() {
  TestWidgetsFlutterBinding.ensureInitialized();

  late MyPlugin plugin;

  setUp(() {
    TestDefaultBinaryMessengerBinding.instance.defaultBinaryMessenger
        .setMockMethodCallHandler(
      const MethodChannel('com.example.my_plugin'),
      (MethodCall methodCall) async {
        if (methodCall.method == 'getNativeValue') {
          return 42;
        }
        return null;
      },
    );

    plugin = MyPlugin();
  });

  tearDown(() {
    TestDefaultBinaryMessengerBinding.instance.defaultBinaryMessenger
        .setMockMethodCallHandler(
      const MethodChannel('com.example.my_plugin'),
      null,
    );
  });

  test('gets value from native side', () async {
    final result = await plugin.getNativeValue();
    expect(result, 42);
  });
}
```

## Dart Integration Tests

### Setup

Add to `example/pubspec.yaml`:

```yaml
dev_dependencies:
  integration_test:
    sdk: flutter
  flutter_test:
    sdk: flutter
  my_plugin:
    path: ../
```

### Basic Integration Test

```dart
// example/integration_test/my_plugin_test.dart
import 'package:flutter_test/flutter_test.dart';
import 'package:integration_test/integration_test.dart';
import 'package:my_plugin_example/main.dart';

void main() {
  IntegrationTestWidgetsFlutterBinding.ensureInitialized();

  testWidgets('plugin works in real app', (tester) async {
    await tester.pumpWidget(const MyApp());

    final plugin = MyPlugin();
    final result = await plugin.getNativeValue();

    expect(result, greaterThan(0));
  });
}
```

### Run Integration Tests

```bash
cd example
flutter test integration_test/

# Or with driver
flutter drive --target=integration_test/my_plugin_test.dart
```

## Testing Error Handling

### Native Error Handling

```dart
testWidgets('handles native errors', (tester) async {
  TestDefaultBinaryMessengerBinding.instance.defaultBinaryMessenger
      .setMockMethodCallHandler(
    const MethodChannel('com.example.my_plugin'),
    (MethodCall methodCall) async {
      if (methodCall.method == 'failingMethod') {
        throw PlatformException(
          code: 'ERROR',
          message: 'Native error occurred',
        );
      }
      return null;
    },
  );

  final plugin = MyPlugin();

  expect(
    () => plugin.failingMethod(),
    throwsA(isA<PlatformException>()),
  );
});
```

## Best Practices

1. **Test at each layer** - Dart, native, and integration
2. **Mock platform channels** - In Dart unit tests
3. **Test error cases** - Native failures, network issues
4. **Use integration tests** - Test full plugin functionality
5. **Test on real devices** - For platform-specific features
6. **Keep tests isolated** - Each test should be independent
7. **Test all platforms** - Android, iOS, web, desktop
8. **Document platform limitations** - Note platform-specific behavior
