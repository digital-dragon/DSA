function getRandomInt(max) {
  return Math.floor(Math.random() * max);
}

const arraySize = getRandomInt(50);
const arr = [];

for (let i =  0; i < arraySize; i++) {
    arr.push(getRandomInt(1000))
}


function insertionSort() {
    const arrSize = arr.length;
    for (let i = 1; i < arrSize; i++) {
        const currValue = arr[i];
        let index = i;
        for (let j = i - 1; j >= 0; j--) {
            if (arr[j] > currValue) {
                arr[j+1] = arr[j];
                index = j;
                // arr[j] = currValue;
            } else {
                break;
            }
        }
        arr[index] = currValue;
    }
}

console.log("Before insertion sort");
console.log(arr.join())

insertionSort();
console.log("After insertion sort");
console.log(arr.join())