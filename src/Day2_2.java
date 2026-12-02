void main() throws IOException {
    System.out.println(Files.readAllLines(Path.of("input/day2.txt"))
        .getFirst()
        .chars()
        .mapToObj(c -> switch (c) {
            case 'r' -> 0;
            case 'o' -> 1;
            case 'y' -> 2;
            case 'g' -> 3;
            case 'b' -> 4;
            case 'v' -> 5;
            default -> throw new IllegalArgumentException();
        })
        .sorted(Comparator.<Integer>comparingInt(e -> e == 0 ? 6 : e).reversed())
        .<Integer>gather(Gatherer.ofSequential(
            () -> new AtomicInteger(0),
            (state, element, downstream) -> {
                downstream.push(element == state.get() ? 6 : (element + 6 - state.get()) % 6);
                state.set(element);
                return true;
            }
        ))
        .mapToInt(e -> e)
        .sum());
}