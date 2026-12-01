void main() throws IOException {
    System.out.println(Files.readAllLines(Path.of("input/day1.txt"))
        .stream()
        .map(Integer::parseInt)
        .collect(Collectors.toMap(e -> e, _ -> 1, Integer::sum))
        .entrySet()
        .stream()
        .sorted(Map.Entry.comparingByValue())
        .map(Map.Entry::getKey)
        .toList()
        .reversed()
        .stream()
        .limit(3)
        .reduce(1, (a, b) -> a * b));
}