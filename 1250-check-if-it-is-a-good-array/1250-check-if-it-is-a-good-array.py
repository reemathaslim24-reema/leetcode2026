class Solution(object):
    def isGoodArray(self, nums):
        n=len(nums)
        g=nums[0]
        for i in range(1,n):
             a=g
             b=nums[i]
             while b!=0:
                a,b=b,a%b
             g=a
        return g==1
        
        