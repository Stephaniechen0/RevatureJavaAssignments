import java.util.Scanner;
import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;
import java.util.Map;
import java.util.HashMap;

public class JavaPractice {
    // second largest number
    public static void q1() {
        Scanner scan = new Scanner(System.in);

        String numsString = scan.nextLine();
        ArrayList<Integer> numsArr = new ArrayList<>();

        for (String num : numsString.split(" ")) {
            numsArr.add(Integer.parseInt(num));
        }
        System.out.println(numsArr);

        // second largest num
        if (numsArr.isEmpty()) {
            System.out.println("Empty");
        } else if (numsArr.size() == 1) {
            System.out.println("Only one number: " + numsArr.get(0));
        } else {
            int first = numsArr.get(0);
            int second = 0;

            if (numsArr.get(1) > first) {
                second = first;
                first = numsArr.get(1);
            } else {
                second = numsArr.get(1);
            }

            for (int i = 2; i < numsArr.size(); i++) {
                if (numsArr.get(i) > first) {
                    second = first;
                    first = numsArr.get(i);
                } else if (numsArr.get(i) > second) {
                    second = numsArr.get(i);
                }
            }

            System.out.println("The second largest number is: " + second);
        }
    }

    // reverse an array
    public static void q2() {
        Scanner scan = new Scanner(System.in);
        String numString = scan.nextLine();

        ArrayList<Integer> numArr = new ArrayList<>();

        for (String num : numString.split(" ")) {
            numArr.add(Integer.parseInt(num));
        }
        System.out.println(numArr);

        int length = numArr.size() - 1;
        for (int i = 0; i < numArr.size() / 2; i++) {
            int temp = numArr.get(i);
            numArr.set(i, numArr.get(length - i));
            numArr.set(length - i, temp);
        }
        System.out.println(numArr);
    }

    // remove duplicates from array
    public static void q3() {
        Scanner scan = new Scanner(System.in);

        String numStr = scan.nextLine();
        ArrayList<Integer> numArr = new ArrayList<>();

        for (String n : numStr.split(" ")) {
            numArr.add(Integer.parseInt(n));
        }
        System.out.println(numArr);

        Set<Integer> hs = new HashSet<>();
        ArrayList<Integer> newArr = new ArrayList<>();
        for (int i = 0; i < numArr.size(); i++) {
            if (!hs.contains(numArr.get(i))) {
                newArr.add(numArr.get(i));
                hs.add(numArr.get(i));
            }
        }
        System.out.println(newArr);
    }

    // find the missing number
    public static void q4() {
        Scanner scan = new Scanner(System.in);

        int N = scan.nextInt();
        scan.nextLine();
        String numStr = scan.nextLine();
        ArrayList<Integer> numArr = new ArrayList<>();

        for (String num : numStr.split(" ")) {
            numArr.add(Integer.parseInt(num));
        }

        Set<Integer> hs = new HashSet<>();
        for (int i = 0; i < numArr.size(); i++) {
            hs.add(numArr.get(i));
        }

        for (int i = 1; i <= N; i++) {
            if (!hs.contains(i)) {
                System.out.println(i + " is missing.");
                break;
            }
        }
    }

    // find common elements
    public static void q5() {
        Scanner scan = new Scanner(System.in);

        String num1 = scan.nextLine();
        String num2 = scan.nextLine();

        Map<Integer, Integer> mp = new HashMap<>();
        for (String n : num1.split(" ")) {
            int num = Integer.parseInt(n);
            mp.put(num, mp.getOrDefault(num, 1));
        }

        ArrayList<Integer> arr = new ArrayList<>();
        for (String n : num2.split(" ")) {
            int num = Integer.parseInt(n);
            if (mp.getOrDefault(num, 0) >= 1) {
                arr.add(num);
            }
        }
        System.out.println(arr);
    }

    // move zeroes to end of array
    public static void q6() {
        Scanner scan = new Scanner(System.in);

        String numStr = scan.nextLine();

        ArrayList<Integer> arr = new ArrayList<>();
        for (String n : numStr.split(" ")) {
            arr.add(Integer.parseInt(n));
        }

        int len = arr.size();
        int numZeroes = 0;
        for (int i = 0; i < len; i++) {
            if (arr.get(i) == 0) {
                for (int j = i; j < len - numZeroes - 1; j++) {
                    arr.set(j, arr.get(j + 1));
                    if (j == len - numZeroes - 2) {
                        arr.set(j + 1, 0);
                    }
                }   
                numZeroes++;
            }
        }
        System.out.println(arr);
    }

    // rotate an array to right by k positions
    public static void q7() {
        Scanner scan = new Scanner(System.in);

        int k = scan.nextInt();
        scan.nextLine();
        String word = scan.nextLine();
        System.out.println(k + " " + word);

        StringBuilder sb = new StringBuilder();

        int len = word.length();
        int finalLen = k % len;
        System.out.println(finalLen);
        sb.append(word.substring(finalLen, len));
        sb.append(word.substring(0, finalLen));
        System.out.println(sb.toString());

    }



    public static void sorting() {
        Scanner scan = new Scanner(System.in);

        scan.nextLine();
        String numStr = scan.nextLine();
        ArrayList<Integer> arr = new ArrayList<>();

        for (String num : numStr.split(" ")) {
            arr.add(Integer.parseInt(num));
        }

        ArrayList<Integer> numArr = arr;

        // bubble sort
        int len = numArr.size();
        for (int i = 0; i < len - 1; i++) {
            for (int j = 0; j < len - 1 - i; j++) {
                if (numArr.get(j) > numArr.get(j + 1)) {
                    int temp = numArr.get(j);
                    numArr.set(j, numArr.get(j + 1));
                    numArr.set(j + 1, temp);
                }
            }
        }
        System.out.println(numArr);
    }

    public static void main(String[] args) {
        q7();
    }   
}
