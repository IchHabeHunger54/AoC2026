void main() throws IOException {
    record Pair(int a, int b) {}

    List<Pair> input = Files.readAllLines(Path.of("input/day6.txt"))
        .stream()
        .map(s -> s.split("-"))
        .map(s -> {
            int a = Integer.parseInt(s[0]);
            return Arrays.stream(s[1].split(","))
                .map(Integer::parseInt)
                .map(i -> new Pair(Math.min(a, i), Math.max(a, i)))
                .toArray(Pair[]::new);
        })
        .flatMap(Arrays::stream)
        .toList();
    Set<Pair> pairs = new HashSet<>(input);
    Set<Integer> lights = pairs.stream()
        .flatMap(e -> Stream.of(e.a, e.b))
        .collect(Collectors.toSet());
    while (lights.size() > 1) {
        Set<Integer> toRemove = pairs.stream()
            .flatMap(e -> Stream.of(e.a, e.b))
            .collect(Collectors.toMap(e -> e, _ -> 1, Integer::sum))
            .entrySet()
            .stream()
            .filter(e -> e.getValue() < 3)
            .map(Map.Entry::getKey)
            .collect(Collectors.toSet());
        pairs.removeIf(e -> toRemove.contains(e.a) || toRemove.contains(e.b));
        lights.removeIf(toRemove::contains);
    }
    System.out.println(lights.stream().findFirst().orElseThrow());
}