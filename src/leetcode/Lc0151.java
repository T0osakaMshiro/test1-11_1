package leetcode;

public class Lc0151 {
    public String reverseWords(String s){
         char[] arr = s.toCharArray();
         int n = s.length();
         int read = 0;
         int write = 0;
         while (read<n){
          while (read<n&&arr[read]==' '){
              read++;
          }
          if(read>=n){
              break;
          }
          if(write>0){
              arr[write++]=' ';
          }
          while(read<n&&arr[read]!=' '){
              arr[write++] = arr[read++];
          }
         }
        swap(arr,0,write-1);
         read=0;
         int start = 0;
         while (read<write){
             while(read<write&&arr[read]!=' '){
                 read++;
             }
             swap(arr,start,read-1);
             start=++read;
         }
         read = 0;
         int count = 0;
         while(read<write){
             while(read<write&&arr[read]==' '){
                 read++;
             }
             while(read<write&&arr[read]!=' '){
                 arr[count++]=arr[read++];
             }
         }
         String s1 = new String(arr,0,count);
         return s1;
    }

    public static void swap(char[] arr, int left, int right) {
        while (left < right) {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
}