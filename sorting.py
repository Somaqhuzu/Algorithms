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

if __name__ == '__main__':
    string = [2,41,51,12,51,2,-2,3,51-1,5]
    print(sequential_sort(string))
