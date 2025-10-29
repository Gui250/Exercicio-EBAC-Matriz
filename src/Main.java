public class Main {
    public static void main(String[] args) {
        int[][] matriz = new int[3][3];
        matriz[0][0] = 1;
        matriz[0][1] = 2;
        matriz[0][2] = 10;

        matriz[1][0] = 40;
        matriz[1][1] = 50;
        matriz[1][2] = 60;

        matriz[2][0] = 80;
        matriz[2][1] = 90;
        matriz[2][2] = 100;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
        }
    }
}