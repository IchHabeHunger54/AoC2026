void main() throws IOException {
    List<String> input = Arrays.stream(Files.readAllLines(Path.of("input/day5.txt"))
        .getFirst()
        .split(" "))
        .map(s -> s.substring(1, s.length() - 1))
        .toList();
    Set<Long> results = new HashSet<>(Set.of(0L));
    int previousSize = 0;
    while (results.size() > previousSize) {
        previousSize = results.size();
        Set<Long> current = new HashSet<>();
        for (long previous : results) {
            for (String in : input) {
                long newValue = modify(previous, in);
                if (newValue < 10000) {
                    current.add(newValue);
                }
            }
        }
        results.addAll(current);
    }
    System.out.println(results.stream().mapToLong(e -> e).sum());
}

long modify(long value, String s) {
    if (s.length() == 1) {
        return value * 10 + Long.parseLong(s);
    } else if (s.charAt(0) == '*') {
        return value * Long.parseLong(s.substring(1));
    } else if (s.charAt(0) == '/') {
        return value / Long.parseLong(s.substring(1));
    } else if (s.charAt(1) == '-' && s.charAt(2) == '>') {
        return Long.parseLong(String.valueOf(value).replace(s.charAt(0), s.charAt(3)));
    } else if ("oct".equals(s)) {
        return Long.parseLong(Long.toOctalString(value));
    } else if ("bksp".equals(s)) {
        return value / 10;
    }
    return value;
}