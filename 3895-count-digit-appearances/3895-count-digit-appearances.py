class Solution(object):
    def countDigitOccurrences(self, nums, digit):
        """
        :type nums: List[int]
        :type digit: int
        :rtype: int
        """
        c=0
        for a in nums:
            s = str(a)
            c+= s.count(str(digit))
        return c