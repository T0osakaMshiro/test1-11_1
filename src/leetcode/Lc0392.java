package leetcode;

public class Lc0392 {

    public boolean isSubsequence(String s, String t) {
    int n = s.length();
    int m = t.length();
    int i = 0,j = 0;
    while (i<n&&j<m){
        while(j<m&&t.charAt(j)!=s.charAt(i)){
            j++;
        }
        if(j>=m){
            break;
        }
        if(i<n&&t.charAt(j)==s.charAt(i)){
            i++;
            j++;
        }
    }
    if(i==n){
        return true;
    }
    else {
        return false;
    }
    }
}
