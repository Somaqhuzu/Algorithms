"""
Module for developing and analysing sorting algorithms.
1. Brute Force: Sequential Sorting, Selection Sort
2. Divide and Conquer: Merge Sort, Bubble Sort

Given an array of elements, sort them with respect to a certain measurable
"""

def sequential_sort(array:list):
    """
    Brute Force Approach
    """
    n = len(array)
    k = 0 #index pointer/counter
    for i in range(n):
        for l in range(n):
            if array[i] > array[l]:
                m = array[l]
                array[l] = array[i]
                array[i] = m
    return array

def selection_sort(array:list):
    """
    Brute-Force
    """
    n = len(array)
    for i in range(n) :
        min_index = i #index of smallest i'th element
        for j in range(i + 1, n):
            if array[j] > array[min_index]:
                min_index = j
        array[i] = array[min_index]
    return array

def bubble_sort(array:list):
    """Brute Force"""
    n = len(array)
    for i in range(n):
        for j in range(n-1):
            if array[j] < array[j + 1]:
                m = array[j]
                array[j] = array[j+1]
                array[j + 1] = m
    return array

def insert_sort(array:list):
    """
    Decrease and Conquer
    """
    n = len(array)
    for i in range(1,n):
        v = array[i]
        j = i - 1
        while (j>=0 and array[j] > v):
            array[j + 1] = array[j]
            j = j - 1
        array[j + 1] = v
    return array
def merge_sort(array:list):
    """
    Divide and conquer approach
    """
    if(len(array) == 2):
        if (array[1] > array[0]):
            m = array[1]
            array[1] = array[0]
            array[0] = m
        return array
    if(len(array) > 2):
        #divide and conquer
        n = len(array)//2
        left = merge_sort(array[n:])
        right = merge_sort(array[:n])

        l = 0
        r = 0
        for i in range(len(array)): #order in descending order
            if( len(right) == r ): #entire rhs in the array, therefore fill the remaining positions with left hand side 
                if( len(left) > l):
                    array[i] = left[l]
                    l += 1
                else:
                    break
            elif( len(left) == l): #entire rhs in the array, therefore fill the remaining positions with left hand side 
                if( len(right) > r):
                    array[i] = right[r]
                    r += 1
                else:
                    break
            elif(left[l] > right[r]):
                array[i] = left[l]
                l += 1
            elif(left[l] < right[r]):
                array[i] = right[r]
                r += 1
            elif(left[l] == right[r]): # left[l] == right[]
                array[i] = left[l]
                l += 1
                i += 1
                array[i] = right[r]
                r += 1
    return array

if __name__ == '__main__':
    string = [2,41,51,12,51,2,-2,3,51-1,5]
    print(sequential_sort(string))
