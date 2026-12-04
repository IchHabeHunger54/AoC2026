void main() throws IOException {
    System.out.println(Files.readAllLines(Path.of("input/day4.txt"))
        .stream()
        .mapToInt(original -> {
            int originalLength = original.length();
            Deque<String> deque = new ArrayDeque<>();
            deque.push("");
            while (!deque.isEmpty()) {
                String current = deque.pop();
                int currentLength = current.length();
                if (currentLength > 0 && IntStream.range(0, originalLength).allMatch(i -> original.charAt(i) == '?' || original.charAt(i) == current.charAt(i % currentLength))) {
                    return currentLength;
                }
                (original.charAt(current.length()) == '?' ? Stream.of('r', 'o', 'y', 'g', 'b', 'v') : Stream.of(original.charAt(current.length())))
                    .map(c -> current + c)
                    .forEach(deque::addLast);
            }
            throw new RuntimeException();
        })
        .sum());
}