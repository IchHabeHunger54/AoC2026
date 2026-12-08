void main() throws IOException {
    System.out.println(find("SHOVEL", Files.readAllLines(Path.of("input/day7.txt"))
        .stream()
        .map(s -> s.split(" "))
        .map(Arrays::asList)
        .collect(Collectors.toMap(List::getFirst, s -> s.subList(2, s.size()), (first, _) -> first))));
}

record Pos(int x, int y) {
    Pos add(Pos that) {
        return new Pos(this.x + that.x, this.y + that.y);
    }

    Pos subtract(Pos that) {
        return new Pos(this.x - that.x, this.y - that.y);
    }

    @Override
    public String toString() {
        return x + "," + y;
    }
}

Pos find(String search, Map<String, List<String>> map) {
    List<String> instructions = map.get(search);
    if ("at".equals(instructions.getFirst())) {
        String[] split = instructions.get(1).split(",");
        return new Pos(Integer.parseInt(split[0]), Integer.parseInt(split[1]));
    }
    if ("between".equals(instructions.getFirst())) {
        Pos a = find(instructions.get(1), map);
        Pos distance = find(instructions.get(3), map).subtract(a);
        return a.add(new Pos(distance.x / 2, distance.y / 2));
    }
    if ("from".equals(instructions.get(1))) {
        String[] split = instructions.getFirst().split(",");
        return new Pos(Integer.parseInt(split[0]), Integer.parseInt(split[1])).add(find(instructions.get(2), map));
    }
    throw new IllegalArgumentException();
}