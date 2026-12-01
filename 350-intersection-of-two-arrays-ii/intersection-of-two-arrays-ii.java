class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {

       int n1 = nums1.length;
       int n2 =nums2.length;
       int arr[] = new int[Math.min(n1,n2)];
       int count=0;
       for(int i=0;i<n1;i++)
       {
        for(int j=0;j<n2;j++)
        {
            if(nums2[j]==nums1[i])
            {
                arr[count++]=nums2[j];
                nums2[j]=-1;
                 break;
            }
        }
       }

     
       
       return Arrays.copyOf(arr,count);
    }
}