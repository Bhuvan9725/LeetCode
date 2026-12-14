class Solution:
    def findNumbers(self, nums: list[int]) -> int:
        count=0
        for n in nums:
            if len(str(n))%2==0:
                count=count+1
        return count
        