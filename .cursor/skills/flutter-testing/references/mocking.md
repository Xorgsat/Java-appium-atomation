# Mocking Guide

## Overview

Mocking replaces real dependencies with test doubles to isolate code and make tests deterministic. This guide covers mocking strategies for Flutter tests.

## When to Mock

- Testing code that depends on external services (APIs, databases)
- Isolating components for unit tests
- Simulating error conditions and edge cases
- Making tests faster and more reliable
- Testing code that uses plugins

## Using Mockito

### Setup

Add to `pubspec.yaml`:

```yaml
dev_dependencies:
  build_runner: ^2.10.4
  mockito: ^5.6.1
```

### Generate Mocks

```dart
import 'package:mockito/annotations.dart';
import 'package:mockito/mockito.dart';

@GenerateMocks([ApiClient, UserRepository])
void main() {}
```

Generate mocks:

```bash
flutter pub run build_runner build
```

### Basic Mocking

```dart
import 'package:mockito/annotations.dart';
import 'package:mockito/mockito.dart';

@GenerateMocks([ApiService])
void main() {
  late MockApiService mockApiService;
  late MyService myService;

  setUp(() {
    mockApiService = MockApiService();
    myService = MyService(mockApiService);
  });

  test('calls API and returns data', () async {
    // Arrange
    when(mockApiService.fetchData())
        .thenAnswer((_) async => {'data': 'value'});

    // Act
    final result = await myService.getData();

    // Assert
    expect(result['data'], 'value');
    verify(mockApiService.fetchData()).called(1);
  });
}
```

## Mockito Features

### Returning Values

```dart
when(mockService.getData()).thenReturn('value');
when(mockService.getUser(id)).thenReturn(User(id: id, name: 'Test'));
when(mockService.getList()).thenReturn([1, 2, 3]);
```

### Throwing Errors

```dart
when(mockService.getData()).thenThrow(Exception('Network error'));
when(mockService.saveData(data)).thenThrow(FormatException('Invalid data'));
```

### Async Responses

```dart
when(mockService.fetchData()).thenAnswer((_) async => 'async data');
when(mockService.loadUser(id)).thenAnswer((_) async => Future.delayed(
  const Duration(milliseconds: 100),
  () => User(id: id),
));
```

### Verification

```dart
verify(mockService.getData()).called(1);
verifyNever(mockService.otherMethod());
verifyInOrder([
  mockService.first(),
  mockService.second(),
  mockService.third(),
]);
```

## Mocking Platform Channels

```dart
import 'package:flutter/services.dart';

void main() {
  TestWidgetsFlutterBinding.ensureInitialized();

  setUp(() {
    TestDefaultBinaryMessengerBinding.instance.defaultBinaryMessenger
        .setMockMethodCallHandler(
      const MethodChannel('com.example.app/channel'),
      (MethodCall methodCall) async {
        switch (methodCall.method) {
          case 'getBatteryLevel':
            return 85;
          case 'openUrl':
            return true;
          default:
            throw MissingPluginException();
        }
      },
    );
  });

  tearDown(() {
    TestDefaultBinaryMessengerBinding.instance.defaultBinaryMessenger
        .setMockMethodCallHandler(
      const MethodChannel('com.example.app/channel'),
      null,
    );
  });

  test('gets battery level', () async {
    final platform = MethodChannel('com.example.app/channel');
    final result = await platform.invokeMethod('getBatteryLevel');
    expect(result, 85);
  });
}
```

## Best Practices

1. **Mock at boundaries** - Mock external dependencies, not internal logic
2. **Avoid over-mocking** - Only mock what's necessary for the test
3. **Verify interactions** - Ensure mocks are called correctly
4. **Use specific matchers** - Avoid `any` when possible
5. **Clear expectations** - Make test intentions clear
6. **Reset mocks** - Use setUp/tearDown to clean up
7. **Test real behavior** - Verify expected outcomes, not implementation
8. **Keep mocks simple** - Complex mocks indicate design issues
