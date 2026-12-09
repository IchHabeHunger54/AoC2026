void main() throws IOException {
    List<String> input = Files.readAllLines(Path.of("input/day8.txt"));
    StringBuilder password = new StringBuilder(input.getFirst().split(" ")[1]);
    int start = Integer.parseInt(input.get(1).split(" ")[2]);
    int length = Integer.parseInt(input.get(2).split(" ")[2]);
    for (int i = 0; password.length() < start + length; i++) {
        password.append(new StringBuilder(password.substring(i, i * 2 + 1)).reverse());
    }
    System.out.println(password.substring(start - 1, start + length - 1));
}