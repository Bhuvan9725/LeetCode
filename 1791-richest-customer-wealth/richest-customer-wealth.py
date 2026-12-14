class Solution:
    def maximumWealth(self, accounts: list[list[int]]) -> int:
        maxw=0
        for i in range(len(accounts)):
            total=sum(accounts[i])
            maxw=max(maxw,total)
        return maxw

        