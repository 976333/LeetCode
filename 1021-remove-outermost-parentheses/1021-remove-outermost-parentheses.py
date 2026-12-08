class Solution:
    def removeOuterParentheses(self, s: str) -> str:

        partision_list = []

        temp = ""
        count = 0

        for i in range(0,len(s)):
            if s[i]=="(":
                temp+="("
                count+=1
            elif s[i]==")":
                temp+=")"
                count-=1
            if count==0:
                partision_list.append(temp)
                temp=""
        
        print(partision_list)

        result = ""

        for i in range(0,len(partision_list)):
            result+=partision_list[i][1:-1]

        return result

    
        