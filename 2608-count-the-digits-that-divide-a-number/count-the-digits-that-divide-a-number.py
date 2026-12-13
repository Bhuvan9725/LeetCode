class Solution:
    def countDigits(self, num: int) -> int:
        count=0
        x=num
        while x>0:
            lastdigit=x%10
            x//=10
            if num%lastdigit==0:
                count=count+1
        return count