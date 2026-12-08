void main() throws IOException {
    int[][] coords = new int[][]{{47, 30}, {29, 59}, {56, 35}};
    Set<int[]> pairs = Files.readAllLines(Path.of("input/day6.txt"))
        .stream()
        .map(s -> s.split("-"))
        .map(s -> Arrays.stream(s[1].split(","))
            .map(Integer::parseInt)
            .map(i -> new int[]{Math.min(Integer.parseInt(s[0]), i), Math.max(Integer.parseInt(s[0]), i)})
            .toArray(int[][]::new))
        .flatMap(Arrays::stream)
        .collect(Collectors.toSet());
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
    int corner = outline.stream()
        .filter(e -> nodes.get(e).size() == 2)
        .findFirst()
        .orElseThrow();
    List<Integer> visited = new ArrayList<>(List.of(corner));
    do {
        corner = findNode(outline, nodes, visited, List.of(corner));
    } while (nodes.get(corner).size() > 2);
    int[][] grid = new int[(int) Math.sqrt(nodes.size())][(int) Math.sqrt(nodes.size())];
    grid[0] = visited.stream()
        .mapToInt(i -> i)
        .toArray();
    IntStream.range(1, grid.length)
        .forEach(y -> {
            grid[y][0] = findNode(nodes.keySet(), nodes, visited, List.of(grid[y - 1][0]));
            IntStream.range(1, grid[y].length)
                .forEach(x -> grid[y][x] = findNode(nodes.keySet(), nodes, visited, List.of(grid[y - 1][x], grid[y][x - 1])));
        });
    Stream.<UnaryOperator<int[][]>>concat(
        IntStream.rangeClosed(0, 3)
            .mapToObj(i -> a -> rotate(a, i)),
        IntStream.rangeClosed(0, 3)
            .mapToObj(i -> a -> mirror(rotate(a, i))))
        .map(op -> op.apply(grid))
        .map(array -> new int[][]{search(array, 1), search(array, 2), search(array, 3), search(array, 2026)})
        .filter(p -> Arrays.equals(subtract(p[0], p[1]), subtract(coords[0], coords[1])))
        .filter(p -> Arrays.equals(subtract(p[1], p[2]), subtract(coords[1], coords[2])))
        .filter(p -> Arrays.equals(subtract(p[2], p[0]), subtract(coords[2], coords[0])))
        .findFirst()
        .map(pos -> (pos[3][0] + coords[0][0] - pos[0][0]) + "," + (pos[3][1] + coords[0][1] - pos[0][1]))
        .ifPresent(System.out::println);
}

static int findNode(Collection<Integer> collection, Map<Integer, Set<Integer>> nodes, Collection<Integer> visited, Collection<Integer> neighbors) {
    int result = collection.stream()
        .filter(e -> nodes.get(e).containsAll(neighbors))
        .filter(e -> !visited.contains(e))
        .findFirst()
        .orElseThrow();
    visited.add(result);
    return result;
}

static int[] search(int[][] array, int toFind) {
    return IntStream.range(0, array.length)
        .mapToObj(y -> IntStream.range(0, array[y].length)
            .filter(x -> array[y][x] == toFind)
            .mapToObj(x -> new int[]{x, y}))
        .flatMap(Function.identity())
        .findFirst()
        .orElseThrow();
}

static int[][] rotate(int[][] array, int times) {
    int[][] result = new int[array.length][array.length];
    IntStream.range(0, array.length)
        .forEach(y -> System.arraycopy(array[y], 0, result[y], 0, array.length));
    int length = result.length - 1;
    IntStream.range(0, times)
        .flatMap(_ -> IntStream.range(0, array.length / 2))
        .forEach(i -> IntStream.range(i, length - i)
            .forEach(j -> {
                int temp = result[i][j];
                result[i][j] = result[j][length - i];
                result[j][length - i] = result[length - i][length - j];
                result[length - i][length - j] = result[length - j][i];
                result[length - j][i] = temp;
            }));
    return result;
}

static int[][] mirror(int[][] array) {
    return Arrays.stream(array)
        .map(a -> IntStream.range(0, a.length)
            .map(i -> a[a.length - 1 - i])
            .toArray())
        .toArray(int[][]::new);
}

static int[] subtract(int[] a, int[] b) {
    return new int[]{a[0] - b[0], a[1] - b[1]};
}