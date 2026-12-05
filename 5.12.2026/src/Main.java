void main() {
    int [] sayilar ={17, 45, 39, 72, 10, 54, 81, 40, 65, 37};
    int n = sayilar.length;
    int i = 0;
    while (i < n) {
        for (int j = 0; j < n - i - 1; j++) {
            if (sayilar[j] > sayilar[j + 1]) {
                int gecici = sayilar[j];
                sayilar[j] = sayilar[j + 1];
                sayilar[j + 1] = gecici;
            }
        }
        i++;
    }
    for (int sayi : sayilar) {
        System.out.print(sayi + " ");
    }
}