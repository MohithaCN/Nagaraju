public class array2
{
    static void main(String[] args)
    {
        int a[]={12,2,3,5};
        int sum=0;
        int avg=0;
        for(int i=0;i<a.length;i++)
        {
            sum = sum+a[i];
            avg=sum/a.length;   //int avg=sum/a.lenght
        }
        System.out.println(sum);
        System.out.println(avg);
    }
}
