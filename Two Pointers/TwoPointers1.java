//Given a sorted array find the no.of pairs which is equal to k
import java.util.*;
public class TwoPointers1{
  static int noOfPairs(int[] arr,int k){
    int st=0;
    int end=arr.length-1;
    int ans=0;
    while(st<end){
      if(arr[st]+arr[end]==k){
        if(arr[st]!=arr[end]){
          int ele1=arr[st];
          int ele2=arr[end];
          int c1=0;
          int c2=0;
          while(arr[st]==ele1){
            c1++;
            st++;
          }
          while(arr[end]==ele2){
            c2++;
            end--;
          }
          ans=ans+c1*c2;
        }
        else{
          int ele1=arr[st];
          int c1=0;
          while(arr[st]==ele1){
            c1++;
            st++;
          }
          ans=ans+c1;
        }
      }
      else if(arr[st]+arr[end]>k){
        end--;
      }
      else if(arr[st]+arr[end]<k){
        st++;
      }
    }
    return ans;
  }
  public static void main(String[] args) {
    int[] arr={1,4,4,5,5,5,6,6,11};
    int k=10;
    int n=noOfPairs(arr,k);
    System.out.println(n);
  }
}