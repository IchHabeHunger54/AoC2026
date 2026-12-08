void main() throws IOException {
    Set<int[]> pairs = Files.readAllLines(Path.of("input/day6.txt"))
        .stream()
        .map(s -> s.split("-"))
        .map(s -> Arrays.stream(s[1].split(","))
            .map(Integer::parseInt)
            .map(i -> new int[]{Math.min(Integer.parseInt(s[0]), i), Math.max(Integer.parseInt(s[0]), i)})
            .toArray(int[][]::new))
        .flatMap(Arrays::stream)
        .collect(Collectors.toSet());
    Set<Integer> lights = pairs.stream()
        .flatMapToInt(Arrays::stream)
        .boxed()
        .collect(Collectors.toSet());
    while (lights.size() > 1) {
        Set<Integer> toRemove = pairs.stream()
            .flatMapToInt(Arrays::stream)
            .boxed()
            .collect(Collectors.toMap(e -> e, _ -> 1, Integer::sum))
            .entrySet()
            .stream()
            .filter(e -> e.getValue() < 4)
            .map(Map.Entry::getKey)
            .collect(Collectors.toSet());
        pairs.removeIf(e -> Arrays.stream(e).anyMatch(toRemove::contains));
        lights.removeIf(toRemove::contains);
    }
    System.out.println(lights.stream().findFirst().orElseThrow());
}