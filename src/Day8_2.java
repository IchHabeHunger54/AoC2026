void main() throws IOException {
    List<String> input = Files.readAllLines(Path.of("input/day8.txt"));
    String seed = input.getFirst().split(" ")[1];
    long start = 100_000_000_000_000L + Integer.parseInt(input.get(1).split(" ")[2]);
    long length = Integer.parseInt(input.get(2).split(" ")[2]);
    for (long i = start; i < start + length; i++) {
        System.out.print(getChar(seed, i));
    }
}

char getChar(String seed, long position) {
    if (position < seed.length()) return seed.charAt((int) position);
    long invertedSum = invertedGaussianSum(position - seed.length());
    return getChar(seed, invertedSum * 2 - (position - gaussianSum(invertedSum)));
}

long gaussianSum(long x) {
    return x * x + x;
}

long invertedGaussianSum(long x) {
    return (long) (Math.sqrt(2 * x - .25) - .5);
}