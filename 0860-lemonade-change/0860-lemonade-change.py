class Solution(object):
    def lemonadeChange(self, bills):
        """
        :type bills: List[int]
        :rtype: bool
        """
        if bills[0]!=5:
            return False
        f=t=0
        for i in bills:
            if i==5:
                f+=1
            elif i==10:
                t+=1
                f-=1
            else:
                if t==0:
                    f-=3
                else:
                    t-=1
                    f-=1
            if f<0 or t<0:
                return False
        return True
        