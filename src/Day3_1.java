void main() throws IOException {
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
                downstream.push(IntStream.rangeClosed(1, Math.min(element.x, element.y))
                    .filter(i -> state.contains(new Coord(element.x - i, element.y - i)) && state.contains(new Coord(element.x, element.y - i)) && state.contains(new Coord(element.x - i, element.y)))
                    .count());
                state.add(element);
                return true;
            }
        ))
        .mapToLong(e -> e)
        .sum());
}

static class Coord {
    int x;
    int y;

    Coord(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof Coord coord && x == coord.x && y == coord.y);
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}