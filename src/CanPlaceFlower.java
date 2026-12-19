public class CanPlaceFlower {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int i = 0, place = 0;

        while (i < flowerbed.length) {
            int emptyLeftPlot = i == 0 ? 0 : flowerbed[i - 1];
            int emptyRightPlot = i == flowerbed.length - 1 ? 0 : flowerbed[i + 1];
            if (flowerbed[i] == 0 && emptyLeftPlot == 0 && emptyRightPlot == 0) {
                place++;
                i += 2;
            } else if (flowerbed[i] == 1) {
                i += 2;
            } else {
                i += 3;
            }
            if (place >= n) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        CanPlaceFlower canPlaceFlower = new CanPlaceFlower();
        int[] flowerbed1 = {1, 0, 0, 0, 1};
        int n1 = 1;
        System.out.println("Can place flowers: " + canPlaceFlower.canPlaceFlowers(flowerbed1, n1)); // true

        int[] flowerbed2 = {1, 0, 0, 0, 1};
        int n2 = 2;
        System.out.println("Can place flowers: " + canPlaceFlower.canPlaceFlowers(flowerbed2, n2)); // false
    }
}
