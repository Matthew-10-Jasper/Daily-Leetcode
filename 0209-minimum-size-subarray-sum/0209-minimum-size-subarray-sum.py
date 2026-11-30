class Solution(object):
    def minSubArrayLen(self, target, nums):
        mi = float('inf')
        i = 0
        j = 0
        to = 0

        while j < len(nums):
            to += nums[j]

            while to >= target:
                mi = min(mi, j-i+1)
                to -= nums[i]
                i += 1

            j += 1

        return 0 if mi == float('inf') else mi