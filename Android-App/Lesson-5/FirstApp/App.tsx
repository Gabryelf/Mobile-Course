import { useState } from 'react';
import { Button, FlatList, StyleSheet, Text, TextInput, View } from 'react-native';

export default function App() {
  const [items, setItems] = useState<string[]>(['Купить хлеб', 'Сделать лабу']);
  const [text, setText] = useState('');

  const add = () => {
    setItems([...items, text]);
    setText('');
  };

  return (
    <View style={styles.container}>
      <View style={styles.row}>
        <TextInput style={styles.input} placeholder="Новая задача" value={text} onChangeText={setText} />
        <Button title="Добавить" onPress={add} disabled={!text.trim()} />
      </View>
      <FlatList
        data={items}
        keyExtractor={(item, i) => String(i)}
        renderItem={({ item }) => <Text style={styles.item}>{item}</Text>}
      />
    </View>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, padding: 24, paddingTop: 60, gap: 16 },
  row: { flexDirection: 'row', gap: 8, alignItems: 'center' },
  input: { flex: 1, borderWidth: 1, borderColor: '#ccc', borderRadius: 8, padding: 10 },
  item: { paddingVertical: 8, fontSize: 18 },
});

