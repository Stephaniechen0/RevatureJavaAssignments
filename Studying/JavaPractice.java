import java.util.*;

public class JavaPractice {
    // sum of digits
    public static void q1() {
        Scanner scan = new Scanner(System.in);

        long num = scan.nextLong();
        if (num < 0) {
            num *= -1;
        }

        long sum = 0;
        while (num > 0) {
            sum += (num % 10);
            num /= 10;
        }

        System.out.println(sum);
    }

    // first non-repeating character
    public static void q2() {
        Scanner scan = new Scanner(System.in);
        
        String str = scan.nextLine();

        Map<Character, Integer> mp = new HashMap<>();
        for (Character c : str.toCharArray()) {
            mp.put(c, mp.getOrDefault(c, 0) + 1);
        }

        for (Character c : str.toCharArray()) {
            if (mp.getOrDefault(c, 0) == 1) {
                System.out.println(c + " is the first non-repeating character.");
                break;
            }
        }
    }

    // most frequent element
    public static void q3() {
        Scanner scan = new Scanner(System.in);

        String str = scan.nextLine();

        Map<Character, Integer> mp = new HashMap<>();
        for (Character c : str.toCharArray()) {
            mp.put(c, mp.getOrDefault(c, 0) + 1);
        }

        char most = 'a';
        int amount = 0;
        for (Map.Entry<Character, Integer> entry : mp.entrySet()) {
            if (entry.getValue() > amount) {
                most = entry.getKey();
                amount = entry.getValue();
            }
        }

        System.out.println(most + " has " + amount + " characters.");
    }

    // number frequency
    public static void q4() {
        Scanner scan = new Scanner(System.in);

        String numStr = scan.nextLine();

        ArrayList<Integer> nums = new ArrayList<>();
        for (String n : numStr.split(" ")) {
            nums.add(Integer.parseInt(n));
        }

        Map<Integer, Integer> mp = new HashMap<>();
        for (Integer i : nums) {
            mp.put(i, mp.getOrDefault(i, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : mp.entrySet()) {
            System.out.println(entry.getKey() + " has " + entry.getValue() + " elements.");
        }
    }

    // find prime
    public static void q5() {
        Scanner scan = new Scanner(System.in);

        int num = scan.nextInt();
        if (num < 0) {
            num *= -1;
        }

        boolean prime = true;
        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                prime = false;
                break;
            }
        }

        if (prime) {
            System.out.println("Prime.");
        } else {
            System.out.println("Not prime.");
        }
    }

    // greatest common denominator
    public static void q6() {
        Scanner scan = new Scanner(System.in);

        int N = scan.nextInt();
        int M = scan.nextInt();

        int min = 0;
        if (N < M) {
            min = N;
        } else {
            min = M;
        }

        for (int i = min; i >= 1; i--) {
            if (M % i == 0 && N % i == 0) {
                System.out.println(i + " is the gcd.");
                break;
            }
        }

        // Set<Integer> s = new HashSet<>();
        // if (N == 1) {
        //     s.add(1);
        // } else {
        //     for (int i = 1; i <= N / 2; i++) {
        //         if (N % i == 0) {
        //             s.add(i);
        //             s.add(N);
        //         }
        //     }
        // }
        // for (int i = M; i >= 1; i--) {
        //     if (M % i == 0 && s.contains(i)) {
        //         System.out.println(i + " is the GCD.");
        //         break;
        //     } 
        // }
    }
    
    // least common multiple
    public static void q7() {
        Scanner scan = new Scanner(System.in);

        int N = scan.nextInt();
        int M = scan.nextInt();

        if (N == 0 || M == 0) {
            System.out.println("0 is the lcm.");
        } else {
            int max = 0;
            if (N > M) {
                max = N;
            } else {
                max = M;
            }

            for (int i = max; ; i += max) {
                if (i % M == 0 && i % N == 0) {
                    System.out.println(i + " is the lcm.");
                    break;
                }
            }
        }
    }

    // string compression (aaabbcccc → a3b2c4)
    public static void q8() {
        Scanner scan = new Scanner(System.in);
        String str = scan.nextLine();

        StringBuilder sb = new StringBuilder();

        Character c = str.charAt(0);
        int count = 1;
        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == c) {
                count++;
            } else {
                sb.append(c);
                sb.append(count);
                c = str.charAt(i);
                count = 1;
            }
            if (i == str.length() - 1) {
                sb.append(c);
                sb.append(count);
            }
        }
        System.out.println(sb.toString());
    }
    
    // two sum
    public static void q9() {
        Scanner scan = new Scanner(System.in);

        int target = scan.nextInt();
        scan.nextLine();
        String numStr = scan.nextLine();

        ArrayList<Integer> arr = new ArrayList<>();
        for (String s : numStr.split(" ")) {
            arr.add(Integer.parseInt(s));
        }

        Map<Integer, Integer> mp = new HashMap<>();

        for (Integer i : arr) {
            mp.put(target - i, i);
        }

        for (Integer i : arr) {
            if (mp.getOrDefault(i, null) != null) {
                System.out.println(i + " and " + mp.get(i) + " are a two sum of " + target);
                break;
            }
        }
        
    }

    // perfect number: positive integer, equal to the sum of its proper divisors (not including itself)
    public static void q10() {
        Scanner scan = new Scanner(System.in);

        int num = scan.nextInt();

        int sum = 0;
        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                sum += i;
            }
        }

        if (sum != num) {
            System.out.println("Not perfect.");
        } else {
            System.out.println("Perfect.");
        }
    }

    // second largest number
    public static void q11() {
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
            int first = Integer.MIN_VALUE;
            int second = Integer.MIN_VALUE;

            for (int i = 0; i < numsArr.size(); i++) {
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
    public static void q12() {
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

    // armstrong number: number that equals sum of each of its digits raised to power of the total number of digits
    public static void q13() {
        Scanner scan = new Scanner(System.in);

        int num = scan.nextInt();

        int digits = 0;
        int copy = num;
        
        while (copy > 0) {
            digits++;
            copy /= 10;
        }

        int sum = 0;
        copy = num;
        while (copy > 0) {
            int curr = copy % 10;
            sum += Math.pow(curr, digits);
            copy /= 10;
        }

        if (sum == num) {
            System.out.println("Armstrong number.");
        } else {
            System.out.println("Not armstrong number.");
        }
    }

    // fibonacci
    public static void q14() {
        Scanner scan = new Scanner(System.in);

        int num = scan.nextInt();

        if (num == 1) {
            System.out.print(0);
        } else {
            int one = 0;
            int two = 1;
            System.out.print(0 + " ");
            System.out.print(1 + " ");

            for (int i = 2; i < num; i++) {
                int newNum = one + two;
                System.out.print(newNum + " ");
                one = two;
                two = newNum;
            }
        }
    }

    // find the missing number
    public static void q15() {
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

    // rotate an array to right by k positions
    public static void q16() {
        Scanner scan = new Scanner(System.in);

        int k = scan.nextInt();
        scan.nextLine();
        String word = scan.nextLine();
        System.out.println(k + " " + word);

        StringBuilder sb = new StringBuilder();

        int len = word.length();
        int finalLen = k % len;
        System.out.println(finalLen);
        sb.append(word.substring(len - finalLen, len));
        sb.append(word.substring(0, len - finalLen));
        System.out.println(sb.toString());
    }
    
    // move zeroes to end of array
    public static void q17() {
        Scanner scan = new Scanner(System.in);

        String numStr = scan.nextLine();

        ArrayList<Integer> arr = new ArrayList<>();
        for (String n : numStr.split(" ")) {
            arr.add(Integer.parseInt(n));
        }

        int len = arr.size();        
        int index = 0;

        for (int i = 0; i < len; i++) {
            if (arr.get(i) != 0) {
                arr.set(index, arr.get(i));
                index++;
            }
        }

        while (index < len) {
            arr.set(index, 0);
            index++;
        }

        System.out.println(arr);
    }

    // find common/duplicate elements
    public static void q18() {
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

    // remove duplicates from array
    public static void q19() {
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
    
    // number pattern using nested loops
    public static void q20() {
        Scanner scan = new Scanner(System.in);

        int rows = scan.nextInt();
        int numPadding = rows + rows - 1;

        for (int i = 1; i <= rows; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j <= (numPadding / 2) - i; j++) {
                sb.append(" ");
            }
            System.out.print(sb.toString());
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    // merge arrays
    public static void q21() {
        Scanner scan = new Scanner(System.in);

        String numStr1 = scan.nextLine();
        String numStr2 = scan.nextLine();

        ArrayList<Integer> arr = new ArrayList<>();

        for (String s : numStr1.split(" ")) {
            arr.add(Integer.parseInt(s));
        }
        for (String s : numStr2.split(" ")) {
            arr.add(Integer.parseInt(s));
        }
        System.out.println(arr.toString());

    }

    // union: unique elements from both arrays
    public static void q22() {
        Scanner scan = new Scanner(System.in);

        String numStr1 = scan.nextLine();
        String numStr2 = scan.nextLine();

        ArrayList<Integer> arr1 = new ArrayList<>();
        for (String s : numStr1.split(" ")) {
            arr1.add(Integer.parseInt(s));
        }
        ArrayList<Integer> arr2 = new ArrayList<>();
        for (String s : numStr2.split(" ")) {
            arr2.add(Integer.parseInt(s));
        }
        // System.out.println(arr1);
        // System.out.println(arr2);

        // ORDERED
        ArrayList<Integer> newArr = new ArrayList<>();
        Set<Integer> st = new HashSet<>();
        for (Integer i : arr1) {
            if (!st.contains(i)) {
                newArr.add(i);
                st.add(i);
            }
        }
        for (Integer i : arr2) {
            if (!st.contains(i)) {
                newArr.add(i);
                st.add(i);
            }
        }
        System.out.println(newArr);

        // UNORDERED
        // Set<Integer> st = new HashSet<>();
        // for (Integer i : arr1) {
        //     st.add(i);
        // }
        // for (Integer i : arr2) {
        //     st.add(i);
        // }
        // System.out.println(st.toString());
    }

    // intersection: elements that appear in both arrays
    public static void q23() {
        Scanner scan = new Scanner(System.in);

        String numStr1 = scan.nextLine();
        String numStr2 = scan.nextLine();

        ArrayList<Integer> arr1 = new ArrayList<>();
        for (String s : numStr1.split(" ")) {
            arr1.add(Integer.parseInt(s));
        }
        ArrayList<Integer> arr2 = new ArrayList<>();
        for (String s : numStr2.split(" ")) {
            arr2.add(Integer.parseInt(s));
        }

        Set<Integer> st = new HashSet<>();
        ArrayList<Integer> newArr = new ArrayList<>();
        for (Integer i : arr1) {
            if (!st.contains(i)) {
                st.add(i);
            }
        }
        for (Integer i : arr2) {
            if (st.contains(i)) {
                newArr.add(i);
            }
        }
        System.out.println(newArr);
    }

    public static void frequency() {
        Scanner scan = new Scanner(System.in);

        String numStr = scan.nextLine();
        int k = scan.nextInt();

        List<Integer> lst = new ArrayList<>();

        for (String s : numStr.split(" ")) {
            lst.add(Integer.parseInt(s));
        }

        Map<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < lst.size(); i++) {
            mp.put(lst.get(i), mp.getOrDefault(lst.get(i), 0) + 1);
        }
        // System.out.println(mp);

        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> mp.get(b) - mp.get(a));
        pq.addAll(mp.keySet());
        // System.out.println(pq);

        for (int i = 0; i < k; i++) {
            System.out.print(pq.poll());
            if (i != k - 1) {
                System.out.print(" ");
            }
        }

    }

    public static void main(String[] args) {
        frequency();
    }   
}
