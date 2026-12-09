class Solution:
    def getLeastFrequentDigit(self, n: int) -> int:

        count = 9999999999

        curr = str(n)
        result = 999999999999

        for i in range(0,len(curr)):
            temp = 0
            for j in range(0,len(curr)):
                if curr[i]==curr[j]:
                    temp+=1
            if temp < count or (temp == count and int(curr[i]) < result):
                count = temp
                result = int(curr[i])

        return result
