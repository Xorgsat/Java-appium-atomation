# Common Testing Errors

## Overview

This guide covers frequently encountered Flutter testing errors and their solutions.

## Layout Errors

### 'A RenderFlex overflowed...'

**Cause:** Yellow and black stripes indicate overflow when a child widget is too large for its parent (Row/Column).

**Solution:** Wrap the overflowing widget in `Expanded` or `Flexible`.

```dart
// Problem
Row(
  children: [
    Icon(Icons.message),
    Column(
      children: [
        Text('Title'),
        Text('Very long text that overflows...'),
      ],
    ),
  ],
)

// Solution
Row(
  children: [
    Icon(Icons.message),
    Expanded(
      child: Column(
        children: [
          Text('Title'),
          Text('Very long text that fits...'),
        ],
      ),
    ),
  ],
)
```

### 'Vertical viewport was given unbounded height'

**Cause:** ListView or other scrollable widget inside Column without height constraints.

**Solution:** Wrap in `Expanded` or use `shrinkWrap: true`.

```dart
// Problem
Column(
  children: [
    Text('Header'),
    ListView(children: [ListTile(title: Text('Item')), ...]),
  ],
)

// Solution 1: Expanded
Column(
  children: [
    Text('Header'),
    Expanded(child: ListView(children: [...])),
  ],
)

// Solution 2: shrinkWrap
Column(
  children: [
    Text('Header'),
    ListView(shrinkWrap: true, children: [...]),
  ],
)
```

### 'An InputDecorator...cannot have an unbounded width'

**Cause:** TextField or TextFormField inside Row without width constraints.

**Solution:** Wrap in `Expanded` or `SizedBox`.

```dart
// Problem
Row(children: [TextField()])

// Solution
Row(children: [Expanded(child: TextFormField())])
```

## Widget Lifecycle Errors

### 'setState called during build'

**Cause:** Calling `setState` (or methods that call it like `showDialog`) directly in the `build` method.

**Solution:** Use `WidgetsBinding.instance.addPostFrameCallback` or Navigator API.

```dart
// Problem
Widget build(BuildContext context) {
  showDialog(context: context, ...);
  return Center(child: Text('Show Dialog'));
}

// Solution
Widget build(BuildContext context) {
  WidgetsBinding.instance.addPostFrameCallback((_) {
    showDialog(context: context, ...);
  });
  return Center(child: Text('Show Dialog'));
}
```

## Parent Widget Errors

### 'Incorrect use of ParentData widget'

**Cause:** Using widgets that require specific parent widgets in wrong context.

| Widget     | Expected Parent     | Solution                    |
|-----------|---------------------|-----------------------------|
| Flexible  | Row, Column, Flex   | Ensure parent is Row/Column |
| Expanded  | Row, Column, Flex   | Ensure parent is Row/Column |
| Positioned| Stack               | Wrap in Stack               |
| TableCell | Table               | Ensure parent is Table      |

## Testing-Specific Errors

### 'WidgetTester.pumpWidget() called with a widget that doesn't include a MaterialApp'

**Solution:** Wrap widget in MaterialApp.

```dart
// Problem
await tester.pumpWidget(MyWidget());

// Solution
await tester.pumpWidget(
  MaterialApp(home: MyWidget()),
);
```

### 'No Finder found'

**Cause:** Widget not found in tree at time of test.

**Solutions:**

- Use correct text/content
- Use `await tester.pumpAndSettle()` for async operations
- Use correct finder type (e.g. `find.byType(TextButton)` not `ElevatedButton`)

## Plugin/Platform Errors

### 'MissingPluginException'

**Cause:** Plugin not registered or mock not set up in tests.

**Solution:** Mock the method channel in tests (see [Mocking Guide](mocking.md)).

## Async Errors

### 'TimeoutException'

**Cause:** Async operation not completing or `pumpAndSettle()` waiting indefinitely.

**Solutions:**

- Increase timeout: `timeout: const Timeout(Duration(minutes: 1))`
- Use `pump()` instead of `pumpAndSettle()` if animation loops

## Debugging Tips

- **Verbose:** `flutter test --verbose`
- **Screenshot:** `await tester.takeScreenshot('debug-state');`
- **Widget tree:** `debugDumpApp();`
- **Type-safe access:** `tester.widget<Text>(find.byType(Text))`
