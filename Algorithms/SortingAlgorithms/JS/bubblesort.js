function getRandomInt(max) {
  return Math.floor(Math.random() * max);
}

const arraySize = getRandomInt(50);
const arr = [];

for (let i =  0; i < arraySize; i++) {
    arr.push(getRandomInt(1000))
}

function bubbleSort() {
    for (let i = 0; i < arraySize - 1; i++) {
        for (let j = 0; j < arraySize - 1 - i; j++) {
            const first = arr[j];
            const second = arr[j+1];
            if (first > second) {
                arr[j] = second;
                arr[j+1] = first;
            }
        }
    }
}

bubbleSort();
console.log(arr.join())