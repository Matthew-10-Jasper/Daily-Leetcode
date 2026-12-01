class Solution(object):
    def canCompleteCircuit(self, gas, cost):
        """
        :type gas: List[int]
        :type cost: List[int]
        :rtype: int
        """
        i=0
        tank = start = 0
        total = 0
        while(i<len(gas)):
            dif = gas[i]-cost[i]
            total+=dif
            tank+=dif
            if(tank<0):
                start=i+1
                tank = 0
            i+=1
        return start if total>=0 else -1