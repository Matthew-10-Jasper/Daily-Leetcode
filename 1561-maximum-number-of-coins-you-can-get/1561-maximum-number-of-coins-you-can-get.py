class Solution(object):
    def maxCoins(self, piles):
        """
        :type piles: List[int]
        :rtype: int
        """
        n=len(piles)//3
        piles.sort(reverse = True)
        c=0
        i=1
        while i<len(piles)-n:
            c+=piles[i]
            i+=2
        return c

        