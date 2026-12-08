void main() throws IOException {
    int[][] coords = new int[][]{{47, 30}, {29, 59}, {56, 35}};
    Set<int[]> pairs = new HashSet<>(Files.readAllLines(Path.of("input/day6.txt"))
        .stream()
        .map(s -> s.split("-"))
        .map(s -> Arrays.stream(s[1].split(","))
            .map(Integer::parseInt)
            .map(i -> new int[]{Math.min(Integer.parseInt(s[0]), i), Math.max(Integer.parseInt(s[0]), i)})
            .toArray(int[][]::new))
        .flatMap(Arrays::stream)
        .toList());
    Map<Integer, Set<Integer>> nodes = pairs.stream()
        .flatMapToInt(Arrays::stream)
        .distinct()
        .boxed()
        .collect(Collectors.toMap(i -> i, i -> pairs.stream()
            .filter(e -> e[0] == i || e[1] == i)
            .map(e -> e[0] == i ? e[1] : e[0])
            .collect(Collectors.toSet())));
    Set<Integer> outline = nodes.entrySet()
        .stream()
        .filter(e -> e.getValue().size() < 4)
        .map(Map.Entry::getKey)
        .collect(Collectors.toSet());
    int first = outline.stream()
        .filter(e -> nodes.get(e).size() == 2)
        .findFirst()
        .orElseThrow();
    int second = first;
    List<Integer> visited = new ArrayList<>(List.of(first));
    do {
        second = findNode(outline, nodes, visited, List.of(second));
    } while (nodes.get(second).size() > 2);
    int[][] grid = new int[(int) Math.sqrt(nodes.size())][(int) Math.sqrt(nodes.size())];
    grid[0] = visited.stream()
        .mapToInt(e -> e)
        .toArray();
    IntStream.range(1, grid.length)
        .forEach(y -> {
            grid[y][0] = findNode(nodes.keySet(), nodes, visited, List.of(grid[y - 1][0]));
            IntStream.range(1, grid[y].length)
                .forEach(x -> grid[y][x] = findNode(nodes.keySet(), nodes, visited, List.of(grid[y - 1][x], grid[y][x - 1])));
        });
    int[] pos1 = search(grid, 1);
    int[] pos2 = search(grid, 2);
    int[] pos3 = search(grid, 3);
    System.out.println("Position of 1: " + pos1[0] + "/" + pos1[1]);
    System.out.println("Position of 2: " + pos2[0] + "/" + pos2[1]);
    System.out.println("Position of 3: " + pos3[0] + "/" + pos3[1]);
}

int findNode(Collection<Integer> collection, Map<Integer, Set<Integer>> nodes, Collection<Integer> visited, Collection<Integer> neighbors) {
    int result = collection.stream()
        .filter(e -> nodes.get(e).containsAll(neighbors))
        .filter(e -> !visited.contains(e))
        .findFirst()
        .orElseThrow();
    visited.add(result);
    return result;
}

int[] search(int[][] array, int toFind) {
    return IntStream.range(0, array.length)
        .mapToObj(y -> IntStream.range(0, array[y].length)
            .filter(x -> array[y][x] == toFind)
            .mapToObj(x -> new int[]{x, y}))
        .flatMap(Function.identity())
        .findFirst()
        .orElseThrow();
}