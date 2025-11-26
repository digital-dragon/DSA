import random
import math
array_size = random.randint(0, 50)
elements = []

for i in range(array_size):
    elements.append(random.randint(0, 1000))

def swap(index1, index2):
    tmp = elements[index1]
    elements[index1] = elements[index2]
    elements[index2] = tmp

for element in elements:
    print(element, end=" ", sep=" ")

def quick_sort(lowIndex, highIndex):

    if (lowIndex >= highIndex):
        return
    lp = lowIndex
    rp = highIndex
    pivot = elements[highIndex]

    while (lp < rp):
        while (elements[lp] <= pivot and lp < rp):
            lp = lp + 1
        while (elements[rp] >= pivot and lp < rp):
            rp = rp - 1

        swap(lp, rp)

    swap(lp, highIndex)
    quick_sort(lowIndex, lp - 1)
    quick_sort(lp + 1, highIndex)

def is_sorted():
    for i in range(array_size - 1):
        if (elements[i] > elements[i+1]):
            return False
        return True
    
quick_sort(0, array_size - 1)
print("\n*****************")
for element in elements:
    print(element, end=" ", sep=" ")

print("Is sorted ", is_sorted())