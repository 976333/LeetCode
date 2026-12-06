class Solution:
    def kidsWithCandies(self, candies: list[int], extraCandies: int) -> list[bool]:
        

        result = []

        max= 0

        for i in range(0,len(candies)):
            if candies[i]>max:
                max=candies[i]
        
        for i in range(0,len(candies)):
            if candies[i]+extraCandies>=max:
                result.append(True)
            else:
                result.append(False)
        
        return result

            