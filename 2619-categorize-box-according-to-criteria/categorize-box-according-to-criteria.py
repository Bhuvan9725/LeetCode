class Solution:
    def categorizeBox(self, length: int, width: int, height: int, mass: int) -> str:
        bulky=False
        product=length*width*height
        if length>=10000 or width>=10000 or height>=10000 or product>=1000000000:
            bulky=True
        Heavy=True if mass>=100 else False
        if bulky and Heavy:
            cat="Both"
        elif not bulky and not Heavy:
            cat="Neither"
        elif bulky and not Heavy:
            cat="Bulky"
        elif Heavy and not bulky:
            cat="Heavy"
        
        return cat

        