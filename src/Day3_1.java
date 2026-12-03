void main() throws IOException {
    record Coord(int x, int y) {}

    System.out.println(Files.readAllLines(Path.of("input/day3.txt"))
        .stream()
        .map(String::chars)
        .map(IntStream::boxed)
        .map(Stream::toList)
        .<Coord>gather(Gatherer.ofSequential(
            () -> new AtomicInteger(0),
            (state, element, downstream) -> {
                IntStream.range(0, element.size())
                    .filter(i -> element.get(i) == '#')
                    .mapToObj(i -> new Coord(i, state.get()))
                    .forEach(downstream::push);
                state.incrementAndGet();
                return true;
            }
        ))
        .<Long>gather(Gatherer.ofSequential(
            HashSet::new,
            (state, element, downstream) -> {
                state.add(element);
                downstream.push(IntStream.rangeClosed(1, Math.min(element.x, element.y))
                    .filter(i -> state.contains(new Coord(element.x - i, element.y - i))
                        && state.contains(new Coord(element.x, element.y - i))
                        && state.contains(new Coord(element.x - i, element.y)))
                    .count());
                return true;
            }
        ))
        .mapToLong(e -> e)
        .sum());
}