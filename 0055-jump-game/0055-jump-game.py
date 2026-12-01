class Solution(object):
    def canJump(self, nums):
        """
        :type nums: List[int]
        :rtype: bool
        """
        i=0
        maxi = 0
        while i< len(nums):
            if i>maxi:
                break
            if maxi<(i+nums[i]):
                maxi = i+nums[i]
            i+=1
        if maxi>=len(nums)-1:
            return True
        else:
            return False