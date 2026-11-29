
class Solution(object):
    def maxCoins(self, piles):
        piles.sort(reverse=True)

        n = len(piles) // 3
        c = 0

        for i in range(1, 2*n, 2):
            c += piles[i]

        return c
