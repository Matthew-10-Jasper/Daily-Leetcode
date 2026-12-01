class Solution(object):
    def jump(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        i=0
        maxi=0
        curend=0
        jumps=0
        while i<len(nums)-1:
            maxi = max(maxi, i+nums[i])
            if i==curend:
                jumps+=1
                curend = maxi
            i+=1
        return jumps