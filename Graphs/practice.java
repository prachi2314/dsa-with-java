import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

class Node{
    int data;
    Node left;
    Node next;
    Node(int data){
        this.data = data;
        left = null;
        next = null;
    }
}
public class practice {
    public static void main(String[] args) {
        System.out.println(fact(5));
    }

    static void freq(String s){
        HashMap<Character, Integer> map = new HashMap<>();

        for(int i=0; i< s.length(); i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }
        System.out.println(map);
    }

    static void add(int[] arr, int target){
        HashSet<Integer> hr = new HashSet<>();
        for(int i=0; i<arr.length; i++){
            if (!hr.contains(i)) {
                hr.add(i);
            }
        }
    }

    static boolean isIdentical(Node root1, Node root2){
        if(root1 == null && root2 == null){
            return true;
        }

        if(root1.left.data == root2.left.data && root1.right.data == root2.right.data){
            return true;
        }

        return false;
    }
    
    static void inorder(Node root){
        if(root == null){
            return;
        }

        inorder(root.left);
        System.out.println(root.data);
        inorder(root.right);
    }

    

    static boolean sum(int[] arr, int target){
        int low = 0;
        int high = arr.length;

        while (low < arr.length) {
            if (arr[low]+ arr[high] == target) {
                return true;
            }else{
                high++;
            }
            low++;
        }
        
        return false;
        
    }

    static int fact(int n){
        if(n==0){
            return n;
        }

        return n * fact(n-1);
    }


    static int sumDigi(int n){
        if(n==0){
            return n;
        }

        return n%sumDigi(n/10);
    }

    static void rev(String s){
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            System.out.println(ch);
        }

    }

    static int rotten(int[][] arr){
        Queue<int[]> qr = new LinkedList<>();
        int fresh = 0;
        int min = 0;

        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){

                if (arr[i][j] == 2) {
                    qr.offer(new int[]{i,j});
                }else if(arr[i][j] == 1){
                    fresh++;
                }
            }
        }


        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        while (!qr.isEmpty() && fresh>0) {
            int size = qr.size();

            for(int p=0; p<size; p++){
                int[] pos = qr.poll();
                int row = pos[0];
                int col = pos[1];

                for(int d=0; d<4; d++){
                    int newR = row + dr[d];
                    int newC = col + dc[d];

                    if(newR > 0 && newR < arr.length &&
                        newC > 0 && newC <arr[0].length){
                        if(arr[newR][newC] == 1){
                            arr[newR][newC] = 2;
                            fresh--;
                            qr.offer(new int[]{newR, newC});
                        }
                    }
                }
            }
            min++;
        }
        
        return fresh == 0 ? min : -1;
    }

    public int isIsland(int[][] arr){
        
        int isIsland = 0;
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                if(arr[i][j] == 1){
                    isIsland++;
                    Queue<int[]> qr = new LinkedList<>();
                    qr.offer(new int[]{i, j});
                    arr[i][j] = '0';

                    while(!qr.isEmpty()){
                        int[] pos = qr.poll();

                        int row = pos[0];
                        int col = pos[1];

                        for(int d=0; d<4; d++){
                            int newR = row + dr[d];
                            int newC = col + dc[d];

                            if(newR>= 0 && newR<arr.length &&
                                newC >= 0 && newC < arr[0].length){
                                    if(arr[newR][newC] == 1){
                                        arr[newR][newC] = 0;
                                        qr.offer(new int[]{newR, newC});
                                    }
                            }
                        }

                    }
                }

            }
        }
        return isIsland;
    }

    public static boolean sumPairs(int[] arr, int target){
        int l = 0;
        int r = arr.length-1;

        for(int i=0; i<arr.length-1; i++){
            int sum = arr[l] + arr[r];
            if (sum == target ) {
                return  true;
            }
            l++;
            r--;
        }
        return  false;
    }

    public static Node middle(Node head){
        Node curr = head;
        Node slow = curr;
        Node fast = curr;

        while(curr != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow==fast){
                return fast;
            }
        }
        return slow;
    }

    public static int sumPrefix(int[] arr){
        int sum = 0;

        for(int i=1; i<arr.length-2; i++){
            sum =+ arr[i];
        }
        return sum;
    }

    public static boolean isPalindrome(String s){
        int l = 0;
        int r = s.length()-1;
        while(l < r){
            if (s.charAt(l) != s.charAt(r)) {
                return false;
            }
        }
        return true;
    }

    public static Node delNth(Node head){
        Node slow = head; 
        Node fast = head;

        while(fast.next != null && fast.next.next != null){
            
            slow = slow.next;
            fast = fast.next.next;

            if(fast.next == null){
                slow.next = fast;
            }
        }
        return head;
    }

    public static int greatest(int n){
        Stack<Integer> st = new ArrayList<>();

        for(int i=0; i<n; i++){
            st.add(n);
        }
    }

    public static int maxHeight(Node root){
        if(root == null){
            return 0;
        }

        int left = maxHeight(root.left);
        int right = maxHeight(root.right);

        return 1 + Math.max(left, right);
    }
    
}
