import random
array_size = random.randint(0, 50)
elements = []

for i in range(array_size):
    elements.append(random.randint(0, 1000))

for i in range(array_size, -1, -1):
    print(i, end=" ", sep=" ")

print("\n*****************")

for element in elements:
    print(element, end=" ", sep=" ")

print("\n*****************")

def is_sorted():
    for i in range(array_size - 1):
        if (elements[i] > elements[i+1]):
            return False
        return True
    
def insertion_sort():
    for i in range(1, array_size):
        active_number = elements[i]
        active_index = i
        for j in range(i - 1, -1, -1):
            if (elements[j] > active_number):
                elements[j+1] = elements[j]
                active_index = j
        elements[active_index] = active_number


insertion_sort()

print("\n*****************")
for element in elements:
    print(element, end=" ", sep=" ")
    
print("\n")

print("Is sorted ", is_sorted())
        