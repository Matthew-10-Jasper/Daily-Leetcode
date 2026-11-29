class Solution(object):
    def minOperations(self, n):
        """
        :type n: int
        :rtype: int
        """
        c=0
        for i in range(n):
            c+= abs((2*i + 1)-(2*(n//2) + 1))//2
        return c