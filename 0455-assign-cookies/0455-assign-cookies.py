class Solution(object):
    def findContentChildren(self, g, s):
        """
        :type g: List[int]
        :type s: List[int]
        :rtype: int
        """
        g.sort()
        s.sort()
        j=i=0
        c=0
        while i<len(g):
            if j==len(s):
                break
            if g[i]>s[j]:
                j+=1
            elif g[i]<=s[j]:
                s.remove(s[j])
                c+=1
                i+=1
        return c