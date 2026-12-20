Public class LinearSearch{
  public static void main(String[] args) {
    int[] arr = { 10, 20, 30, 40, 50,}:
    int search = 40;
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] == search) {
        System.out.println("Found at index: " + i);
        return;
      }
    }
    System.out.println("Not Found");
  }
}
