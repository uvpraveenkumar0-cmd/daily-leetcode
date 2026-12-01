// class Solution {
//     public int[] intersect(int[] nums1, int[] nums2) {

//        int n1 = nums1.length;
//        int n2 =nums2.length;
//        int arr[] = new int[Math.min(n1,n2)];
//        int count=0;
//        for(int i=0;i<n1;i++)
//        {
//         for(int j=0;j<n2;j++)
//         {
//             if(nums2[j]==nums1[i])
//             {
//                 arr[count++]=nums2[j];
//                 nums2[j]=-1;//ensure that already visited
//                  break;
//             }
//         }
//        }

     
       
//        return Arrays.copyOf(arr,count);
//     }
// }
// class Solution
//  {
//     public int[] intersect(int[] nums1, int[] nums2) 
//     {
//         Arrays.sort(nums1);
//         Arrays.sort(nums2);

//         int left = 0, right = 0, count = 0;
//         int[] res = new int[Math.min(nums1.length, nums2.length)];

//         while (left < nums1.length && right < nums2.length)
//         {
//             if (nums1[left] == nums2[right]) 
//             {
//                 res[count++] = nums1[left];
//                 left++;
//                 right++;
//             } else if 
//             (nums1[left] < nums2[right]) {
//                 left++;
//             } else
//              {
//                 right++;
//             }
//         }

//         return Arrays.copyOf(res, count);
//     }
// }

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int[] freq = new int[1001];

        for (int num : nums1){
            freq[num]++;
        }

        int[] temp = new int[Math.min(nums1.length, nums2.length)];
        int count = 0;

        for (int num : nums2){
            if (freq[num] > 0){
                temp[count] = num;
                count++;
                freq[num]--;
            }
        }

        int[] result = Arrays.copyOf(temp, count);
        return result;
    }
}