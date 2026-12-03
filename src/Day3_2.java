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
                downstream.push(IntStream.rangeClosed(1, Math.max(element.x, element.y))
                    .mapToLong(i -> IntStream.range(0, i)
                        .filter(j -> state.contains(new Coord(element.x - i + j, element.y - j))
                            && state.contains(new Coord(element.x - i + 2 * j, element.y - i))
                            && state.contains(new Coord(element.x + j, element.y - i + j)))
                        .count())
                    .sum());
                return true;
            }
        ))
        .mapToLong(e -> e)
        .sum());
}