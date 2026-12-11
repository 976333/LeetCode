class Solution:
    def passThePillow(self, n: int, time: int) -> int:
        count = 1
        direction = 1

        for _ in range(time):
            count += direction
            if count == n or count == 1:
                direction *= -1

        return count
