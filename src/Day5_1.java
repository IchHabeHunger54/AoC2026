void main() throws IOException {
    List<String> input = Arrays.stream(Files.readAllLines(Path.of("input/day5.txt"))
        .getFirst()
        .split(" "))
        .map(s -> s.substring(1, s.length() - 1))
        .toList();
    Set<Integer> results = new HashSet<>(Set.of(0));
    IntStream.range(0, 3)
        .forEach(_ -> results.stream()
            .map(value -> input.stream()
                .map(op -> op.length() == 1
                    ? Integer.valueOf(value * 10 + Integer.parseInt(op))
                    : op.charAt(0) == '*'
                    ? Integer.valueOf(value * Integer.parseInt(op.substring(1)))
                    : op.charAt(0) == '/'
                    ? Integer.valueOf(value / Integer.parseInt(op.substring(1)))
                    : op.charAt(1) == '-' && op.charAt(2) == '>'
                    ? Integer.valueOf(Integer.parseInt(String.valueOf(value).replace(op.charAt(0), op.charAt(3))))
                    : "oct".equals(op)
                    ? Integer.valueOf(Integer.parseInt(Integer.toOctalString(value)))
                    : "bksp".equals(op)
                    ? Integer.valueOf(value / 10)
                    : value)
                .toList())
            .toList()
            .forEach(results::addAll));
    System.out.println(results.stream()
        .mapToInt(e -> e)
        .sum());
}