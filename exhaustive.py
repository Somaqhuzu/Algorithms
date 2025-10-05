from collections import deque

"""
Contains solutions to problems that may require exhaustive searches, such as knapstack,travelling salesman and their
derivatives etc
"""

def generatePowerSet(array:deque):
    n = len(array)
    if( n == 0):
        return [[]]
    elem = array[0]
    sub_p_set = generatePowerSet(array[1:])
    p_set = [[elem] + subset for subset in sub_p_set]
    return sub_p_set + p_set

def generatePermutations(array:deque):
    n = len(array)
    if (n == 0):
        return [[]]
    results = []
    for i in range(n):
        start = array[i]
        rest = array[:i] + array[i+1:]
        for perm in generatePermutations(rest):
            results.append([start] + perm)
    return results

    
def shallow_copy(array:list):
    c_array = []
    for element in array:
        c_array.append(element)
    return c_array
