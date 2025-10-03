"""
Contains ssolution to problems that may require exhaustive searches, such as knapstack,travelling salesman and their
derivatives etc
"""

def generatePowerSet(array:set):
    n = len(array)
    p_set = [[]] #empty set is an element of every set
    for element in array:
        e_set = [element]
        c_copy = shallow_copy(e_set)
        p_set.append(c_copy)
        for sub_elem in array:
            if sub_elem == element:
                continue
            e_set.append(sub_elem)
            c_copy = shallow_copy(e_set)
            p_set.append(c_copy)
    return p_set

def shallow_copy(array:list):
    c_array = []
    for element in array:
        c_array.append(element)
    return c_array
