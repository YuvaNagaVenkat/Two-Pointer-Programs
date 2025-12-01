//minimize the absolute difference
public class TwoPointers2{
  static int minimumAbsDif(int[] a,int[] b,int[] c){
    int i=0,j=0,k=0;
    int res=Integer.MAX_VALUE;
    while(i<a.length && j<b.length &&k<c.length){
      int tmin=Math.min(a[i],b[j]);
      int fmin=Math.min(tmin,c[k]);
      int tmax=Math.max(a[i],b[j]);
      int fmax=Math.max(tmax,c[k]);
      if(Math.abs(fmax-fmin)<res){
        res=Math.abs(fmax-fmin);
      }
      if(a[i]==fmin) i++;
      else if(a[j]==fmin) j++;
      else k++;
    }
    return res;
  }
  public static void main(String[] args) {
    int[] a={1,4,5,6,8,10};
    int[] b={6,9,15};
    int[] c={2,3,6,6};
    int d=minimumAbsDif(a,b,c);
    System.out.println(d);
  }
}
