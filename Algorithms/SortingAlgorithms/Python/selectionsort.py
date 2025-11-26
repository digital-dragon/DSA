import random
array_size = random.randint(0, 50)
elements = []

for i in range(array_size):
    elements.append(random.randint(0, 1000))

for element in elements:
    print(element, end=" ", sep=" ")

def is_sorted():
    for i in range(array_size - 1):
        if (elements[i] > elements[i+1]):
            return False
        return True

def swap(index1, index2):
    tmp = elements[index1]
    elements[index1] = elements[index2]
    elements[index2] = tmp

def selection_sort():
    for i in range(array_size):
        min_value = elements[i]
        min_index = i
        for j in range(i + 1, array_size):
            if elements[j] < min_value:
                min_value = elements[j]
                min_index = j
        swap(i, min_index)

selection_sort()

print("\n*****************")
for element in elements:
    print(element, end=" ", sep=" ")
    
print("\n")

print("Is sorted ", is_sorted())