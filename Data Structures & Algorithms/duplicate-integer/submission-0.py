class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:
        myList = []

        for number in nums:
            if number in myList:
                return True
                exit()
            
            myList.append(number)
        return False

        
            
        
        