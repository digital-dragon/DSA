function getRandomInt(max) {
  return Math.floor(Math.random() * max);
}

const arrSize = 100;

const arraySize1 = getRandomInt(arrSize);
const arr1 = [];

for (let i =  0; i < arraySize1; i++) {
    arr1.push(getRandomInt(1000))
}

const arraySize2 = getRandomInt(arrSize);
const arr2 = [];

for (let i =  0; i < arraySize2; i++) {
    arr2.push(getRandomInt(1000))
}

function mergeArrays(leftArray, rightArray) {
    let i = 0;
    let j = 0;
    let arr = [];

    while(i < leftArray.length && j < rightArray.length) {
        if (leftArray[i] < rightArray[j]) {
            arr.push(leftArray[i]);
            i++;
        } else {
            arr.push(rightArray[j]);
            j++;
        }
    }

    while(i < leftArray.length) {
        arr.push(leftArray[i]);
            i++;
    }

    while(j < rightArray.length) {
        arr.push(rightArray[j]);
            j++;
    }
    return arr;
}

function mergeSort(arr) {
    if (arr.length < 2) return arr;
    if (arr.length == 2) {
        if (arr[0] > arr[1]) {
            const temp = arr[0];
            arr[0] = arr[1];
            arr[1] = temp;
        }
        return arr;
    }

    const mid = Math.floor(arr.length / 2);
    const leftArray = arr.slice(0, mid);
    const rightArray = arr.slice(mid);


    return mergeArrays(mergeSort(leftArray), mergeSort(rightArray));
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

const returnArr = mergeSort(arr1);
console.log(mergeSort(returnArr).join());
console.log(isSorted(returnArr));