import random
array_size = random.randint(0, 50)
elements = []

for i in range(array_size):
    elements.append(random.randint(0, 1000))

def swap(index1, index2):
    tmp = elements[index1]
    elements[index1] = elements[index2]
    elements[index2] = tmp

def bubble_sort():
    for i in range(array_size -1):
        for j in range(0, array_size - 1 - i):
            if (elements[j] > elements[j+1]):
                swap(j, j+1)

bubble_sort()

def is_sorted():
    for i in range(array_size - 1):
        if (elements[i] > elements[i+1]):
            return False
        return True
print("\n*****************")
for element in elements:
    print(element, end=" ", sep=" ")

print("Is sorted ", is_sorted())