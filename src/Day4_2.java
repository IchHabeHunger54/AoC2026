void main() throws IOException {
    String original = String.join("", Files.readAllLines(Path.of("input/day4.txt"))).replace("?", "_");
    IntStream.range(1, original.length())
        .filter(length -> {
            Deque<String> deque = new ArrayDeque<>();
            deque.push(original.substring(0, length));
            while (!deque.isEmpty()) {
                String current = deque.pop();
                if (IntStream.range(1, Math.ceilDiv(original.length(), length))
                    .anyMatch(i -> IntStream.range(0, length)
                        .anyMatch(j -> {
                            char originalChar = length * i + j >= original.length() ? '_' : original.charAt(length * i + j);
                            char currentChar = current.charAt(j);
                            return originalChar != '_' && currentChar != '_' && originalChar != currentChar;
                        })))
                    continue;
                if (!current.contains("_")) return true;
                Stream.of("r", "o", "y", "g", "b", "v")
                    .map(s -> current.replaceFirst("_", s))
                    .forEach(deque::push);
            }
            return false;
        })
        .findFirst()
        .ifPresent(System.out::println);
}