void main() throws IOException {
    List<String> input = Files.readAllLines(Path.of("input/day8.txt"));
    StringBuilder passwordBuilder = new StringBuilder(input.getFirst().split(" ")[1]);
    long start = Integer.parseInt(input.get(1).split(" ")[2]);
    long length = Integer.parseInt(input.get(2).split(" ")[2]);
    for (int i = 0; passwordBuilder.length() < start + length; i++) {
        passwordBuilder.append(new StringBuilder(passwordBuilder.substring(i, i * 2 + 1)).reverse());
    }
    String password = passwordBuilder.toString();
    System.out.println("Start password: " + password);
    start += 100_000_000_000_000L;
    for (long i = start - 1; i < start + length - 1; i++) {
        System.out.println("char: " + getChar(password, i));
    }
}

char getChar(String seed, long position) {
    if (position < seed.length()) return seed.charAt((int) position);
    long invertedSum = invertedGaussianSum(position);
    long gaussianSum = gaussianSum(invertedSum);
    long difference = gaussianSum - position;
/*
    System.out.println("Inverted sum of " + position + ": " + invertedSum);
    System.out.println("Gaussian sum of inverted sum of " + position + ": " + gaussianSum);
    System.out.println("Difference: " + difference);
*/
    return getChar(seed, invertedSum * 2 - difference);
}

long gaussianSum(long x) {
    return (x * x + x) / 2;
}

long invertedGaussianSum(long x) {
    return (long) Math.ceil(Math.sqrt(2 * x - .25) - .5);
}