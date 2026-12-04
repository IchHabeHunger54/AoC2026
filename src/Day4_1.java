void main() throws IOException {
    System.out.println(Files.readAllLines(Path.of("input/day4.txt"))
        .stream()
        .mapToInt(s -> check(s, ""))
        .sum());
}

int check(String original, String current) {
    int currentLength = current.length();
    int originalLength = original.length();
    if (currentLength >= originalLength) return originalLength;
    if (!current.isEmpty() && IntStream.range(0, originalLength).allMatch(i -> original.charAt(i) == '?' || original.charAt(i) == current.charAt(i % currentLength))) {
        return currentLength;
    }
    if (original.charAt(currentLength) == '?') {
        return Stream.of('r', 'o', 'y', 'g', 'b', 'v')
            .mapToInt(c -> check(original, current + c))
            .min()
            .orElse(Integer.MAX_VALUE);
    } else {
        return check(original, current + original.charAt(currentLength));
    }
}