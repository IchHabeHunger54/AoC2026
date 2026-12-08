void main() throws IOException {
    System.out.println(find("X", Files.readAllLines(Path.of("input/day7.txt"))
        .stream()
        .map(s -> s.split(" "))
        .map(Arrays::asList)
        .map(ArrayList::new)
        .peek(e -> e.remove(1))
        .sorted((a, b) -> {
            if (a.contains("at") && !b.contains("at")) return -1;
            if (!a.contains("at") && b.contains("at")) return 1;
            if (a.contains("from") && !b.contains("from")) return -1;
            if (!a.contains("from") && b.contains("from")) return 1;
            if (a.size() != b.size()) return Integer.compare(a.size(), b.size());
            for (int i = 0; i < a.size(); i++) {
                int compare = a.get(i).compareTo(b.get(i));
                if (compare != 0) return compare;
            }
            return 0;
        })
        .collect(Collectors.toMap(List::getFirst, s -> {
            List<List<String>> list = new ArrayList<>();
            list.add(s);
            return list;
        }, (a, b) -> {
            a.addAll(b);
            return a;
        }))));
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

Pos find(String search, Map<String, List<List<String>>> map) {
    for (List<String> instructions : map.getOrDefault(search, List.of())) {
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
    }
    throw new IllegalArgumentException();
}