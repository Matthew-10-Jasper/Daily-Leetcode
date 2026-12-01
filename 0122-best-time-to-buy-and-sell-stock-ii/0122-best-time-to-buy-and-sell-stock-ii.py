class Solution(object):
    def maxProfit(self, nums):
        """
        :type prices: List[int]
        :rtype: int
        """
        c=0
        for i in range(len(nums)-1):
            if nums[i]<nums[i+1]:
                c+= nums[i+1]-nums[i]
        return c
        