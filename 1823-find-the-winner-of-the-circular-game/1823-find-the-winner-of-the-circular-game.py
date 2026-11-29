class Solution(object):
    def findTheWinner(self, n, k):
        """
        :type n: int
        :type k: int
        :rtype: int
        """
        c=0
        for i in range(1,n+1):
            c = (c+k)%i
        return c+1
        