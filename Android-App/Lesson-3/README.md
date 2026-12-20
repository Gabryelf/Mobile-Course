# Урок 3. Список
Любое приложение — это список чего-то. Простейший вариант:

```kotlin
@Composable
fun TodoList(modifier: Modifier = Modifier) {
    var items by remember { mutableStateOf(listOf("Купить хлеб", "Сделать лабу")) }
    var newText by remember { mutableStateOf("") }

    Column(
        modifier = modifier.fillMaxSize().padding(24.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = newText,
                onValueChange = { newText = it },
                modifier = Modifier.weight(1f),
                label = { Text("Новая задача") }
            )
            Button(
                onClick = {
                    items = items + newText
                    newText = ""
                },
                enabled = newText.isNotBlank()
            ) {
                Text("Добавить")
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn {
            items(items) { task ->
                Text(
                    text = task,
                    modifier = Modifier.padding(vertical = 8.dp),
                    fontSize = 18.sp
                )
            }
        }
    }
}
```
## Пояснения:

LazyColumn — список с «ленивым» рендером: рисует только видимые элементы. В вебе ближайшая аналогия — виртуализация списка. Это правило: любой длинный список — только LazyColumn, обычный Column для списков не масштабируется.
items + newText — в Kotlin списки неизменяемые, «добавить» значит «создать новый список из старого плюс элемент». Это поначалу странно, но именно поэтому перерисовка и срабатывает.
weight(1f) — поле растягивается, занимая всё свободное место в строке, как flex: 1.
