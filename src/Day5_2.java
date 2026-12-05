void main() throws IOException {
    List<String> input = Arrays.stream(Files.readAllLines(Path.of("input/day5.txt"))
        .getFirst()
        .split(" "))
        .map(s -> s.substring(1, s.length() - 1))
        .toList();
    Set<Integer> results = new HashSet<>(Set.of(0));
    int previousSize = 0;
    while (results.size() > previousSize) {
        previousSize = results.size();
        Set<Integer> current = new HashSet<>();
        for (int previous : results) {
            for (String in : input) {
                int newValue = modify(previous, in);
                if (newValue < 10000) {
                    current.add(newValue);
                }
            }
        }
        results.addAll(current);
    }
    System.out.println(results.stream().mapToInt(e -> e).sum());
}

int modify(int value, String s) {
    if (s.length() == 1) {
        return value * 10 + Integer.parseInt(s);
    } else if (s.charAt(0) == '*') {
        return value * Integer.parseInt(s.substring(1));
    } else if (s.charAt(0) == '/') {
        return value / Integer.parseInt(s.substring(1));
    } else if (s.charAt(1) == '-' && s.charAt(2) == '>') {
        return Integer.parseInt(String.valueOf(value).replace(s.charAt(0), s.charAt(3)));
    } else if ("oct".equals(s)) {
        return Integer.parseInt(Integer.toOctalString(value));
    } else if ("bksp".equals(s)) {
        return value / 10;
    }
    return value;
}