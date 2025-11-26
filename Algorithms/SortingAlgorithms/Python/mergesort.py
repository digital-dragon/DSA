import random
import math
array_size = random.randint(0, 50)
elements = []

for i in range(array_size):
    elements.append(random.randint(0, 1000))

for element in elements:
    print(element, end=" ", sep=" ")

def swap(index1, index2, input_array):
    tmp = input_array[index1]
    input_array[index1] = input_array[index2]
    input_array[index2] = tmp

def merge_arrays(input_array1, input_array2):
    len1 = len(input_array1)
    len2 = len(input_array2)
    i = 0
    j = 0

    output_array = []

    while (i < len1 and j < len2):
        if (input_array1[i] < input_array2[j]):
            output_array.append(input_array1[i])
            i = i + 1
        else:
            output_array.append(input_array2[j])
            j = j + 1

    while (i < len1):
        output_array.append(input_array1[i])
        i = i + 1

    while (j < len2):
        output_array.append(input_array2[j])
        j = j + 1

    return output_array

def merge_sort(input_array):
    if (len(input_array) < 2):
        return input_array
    
    if (len(input_array) == 2):
        if (input_array[1] < input_array[0]):
            swap(0,1,input_array)
        return input_array 
    
    mid = math.floor(len(input_array)/2)

    leftArray = input_array[:mid]
    rightArray = input_array[mid:]

    print("\nleft Array")

    for element in leftArray:
        print(element, end=" ", sep=" ")

    print("\n")

    print("right Array")

    for element in rightArray:
        print(element, end=" ", sep=" ")


    return merge_arrays(merge_sort(leftArray), merge_sort(rightArray))

result = merge_sort(elements)

print("\n")

print("input Array")

def is_sorted():
    for i in range(array_size - 1):
        if (result[i] > result[i+1]):
            return False
        return True

for element in result:
    print(element, end=" ", sep=" ")

print("\n is array sorted ", is_sorted())



