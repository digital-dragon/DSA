function getRandomInt(max) {
  return Math.floor(Math.random() * max);
}

const arraySize = getRandomInt(50);
const arr = [];

for (let i =  0; i < arraySize; i++) {
    arr.push(getRandomInt(1000))
}

function selectionSort() {
    const arrSize = arr.length;
    for (let i = 0; i < arrSize; i++) {
        let minValue = arr[i];
        let minPosition = i;
        for (let j = i + 1; j < arrSize; j++) {
            if (arr[j] < minValue) {
                minValue = arr[j];
                minPosition = j;
            }
        }
        if (i != minPosition) {
            arr[minPosition] = arr[i];
            arr[i] = minValue;
        }
    }
}

console.log("Before selection sort");
console.log(arr.join())

selectionSort();
console.log("After selection sort");
console.log(arr.join())