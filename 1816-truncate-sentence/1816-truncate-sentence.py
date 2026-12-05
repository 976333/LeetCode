class Solution:
    def truncateSentence(self, s: str, k: int) -> str:

        result = s.split()
        temp = ""
        count = 1
        for i in range (0,len(result)):
            if count ==k:
                temp+=result[i]
                break
            else:
                temp+=result[i]+" "
            count+=1


        return temp

        