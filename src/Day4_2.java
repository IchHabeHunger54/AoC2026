void main() throws IOException {
    String original = String.join("", Files.readAllLines(Path.of("input/day4.txt"))).replace("?", "_");
    for (int i = 1; i < original.length(); i++) {
        String padded = original + (original.length() % i == 0 ? "" : "_".repeat(i - original.length() % i));
        if (matches(original.substring(0, i), padded)) {
            System.out.println(i);
            break;
        }
    }
}

boolean matches(String pattern, String original) {
    Deque<String> deque = new ArrayDeque<>();
    deque.push(pattern);
    outer:
    while (!deque.isEmpty()) {
        String current = deque.pop();
        for (int i = 1; i < original.length() / current.length(); i++) {
            if (!matchesWithWildcard(current, original.substring(current.length() * i, current.length() * (i+1))))
                continue outer;
        }
        if (!current.contains("_")) return true;
        Stream.of("r", "o", "y", "g", "b", "v")
            .map(s -> current.replaceFirst("_", s))
            .forEach(deque::push);
    }
    return false;
}

boolean matchesWithWildcard(String a, String b) {
    return IntStream.range(0, a.length()).allMatch(i -> a.charAt(i) == '_' || b.charAt(i) == '_' || a.charAt(i) == b.charAt(i));
}