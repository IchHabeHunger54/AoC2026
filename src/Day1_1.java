void main() throws IOException {
    System.out.println(Files.readAllLines(Path.of("input/day1.txt"))
        .stream()
        .map(Integer::parseInt)
        .collect(Collectors.toMap(e -> e, _ -> 1, Integer::sum))
        .entrySet()
        .stream()
        .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
        .limit(3)
        .map(Map.Entry::getKey)
        .reduce(1, (a, b) -> a * b));
}