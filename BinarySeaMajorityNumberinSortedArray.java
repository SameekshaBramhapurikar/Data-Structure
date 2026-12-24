//wihtout target 
class Solution {
    public boolean isMajority(int[] arr) {
             
             int n=arr.length;
             
             if(n==0)
             {
                 return false;
             }
             
             int target=arr[n/2];
             int left=0;
             int right=n/2;
             int firstIndex=-1;


             while(left <= right)
             {
                 int mid=left+(right-left)/2;

                 if(arr[mid] == target)
                 {
                     firstIndex=mid;
                     right=mid-1;
                 }
                 else
                 {
                     left=mid+1;
                 }
             }

             if(firstIndex==-1)
             {
                 return false;
             }

             int endIndex=firstIndex+(n/2);

             return endIndex<n && arr[endIndex]==target;
    }
}


//with target
class Solution {
    public boolean isMajorityElement(int[] nums, int target) {

        int n=nums.length;
        int left=0;
        int right=n-1;
        int firstIndex=-1;

        if(n==0)
        {
            return false;
        }

        while(left < right)
        {
            int mid=left+(right-left)/2;

            if(nums[mid] == target)
            {
                firstIndex=mid;
                right=mid-1;
            }
            else if (nums[mid] < target)
            {
                left=mid+1;
            }
            else 
            {
                right=mid-1;
            }
        }

        if(firstIndex==-1)
        {
            return false;
        }

        int endIndex=firstIndex+(n/2);

        return endIndex<n && nums[endIndex]==target;
    }
}
