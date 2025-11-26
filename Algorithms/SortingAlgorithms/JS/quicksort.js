function getRandomInt(max) {
  return Math.floor(Math.random() * max);
}

const arrSize = 50;

const arraySize1 = getRandomInt(arrSize);
const arr1 = [];

for (let i =  0; i < arraySize1; i++) {
    arr1.push(getRandomInt(1000))
}

function quickSort(arr, firstIndex, lastIndex) {

    if (firstIndex >= lastIndex) {
        return;
    }
    let pivot = arr[lastIndex];
    let leftPointer = firstIndex;
    let rightPointer = lastIndex;

    while(leftPointer < rightPointer) {
        while (arr[leftPointer] <= pivot && leftPointer < rightPointer) {
            leftPointer++
        }
        while (arr[rightPointer] >= pivot && leftPointer < rightPointer) {
            rightPointer--;
        }

        swap(arr, leftPointer, rightPointer);
    }

    swap(arr, leftPointer, lastIndex);

    quickSort(arr, firstIndex, leftPointer - 1);
    quickSort(arr, leftPointer + 1, lastIndex);
}

function swap(arr, firstIndex, lastIndex) {
    const temp = arr[firstIndex];
    arr[firstIndex] = arr[lastIndex];
    arr[lastIndex] = temp;
}

function isSorted(arr) {
    for(let k = 0; k < arr.length - 1; k++) {
        if (arr[k] > arr[k+1]) {
            console.log(k, k+1, arr[k] , arr[k+1])
            return false;
        }
    }
    return true;
}

console.log(arr1.join());

quickSort(arr1, 0, arr1.length - 1);

console.log(arr1.join());
console.log(isSorted(arr1));



