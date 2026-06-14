package review01;

import java.util.Scanner;

public class ReviewArray03_02 {
    public static void main(String[] args) {
        int[] arData = new int[7];
        int max, maxSecond;
        Scanner sc = new Scanner(System.in);

        System.out.println("정수 7개를 입력하세요.");

        for (int i = 0; i < arData.length; i++) {
            arData[i] = sc.nextInt();
        }

        // 처음 두 개로 최대 / 두 번째 최대 정리
        if (arData[0] > arData[1]) {
            max = arData[0];
            maxSecond = arData[1];
        } else {
            max = arData[1];
            maxSecond = arData[0];
        }

        // 나머지 값 비교하며 갱신
        for (int i = 2; i < arData.length; i++) {
            if (arData[i] > max) {
                maxSecond = max;
                max = arData[i];
            } 
            else if (arData[i] > maxSecond) {
                maxSecond = arData[i];
            }
        }

        System.out.println("최대값: " + max + " , 두 번째로 큰 값: " + maxSecond);
    }
}