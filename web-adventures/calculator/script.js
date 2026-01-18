document.addEventListener('DOMContentLoaded', function() {
    const result = document.getElementById('result');
    const buttons = document.querySelectorAll('button');

    let currentInput = '';
    let currentOperator = '';
    let previousInput = '';

    buttons.forEach(button => {
        button.addEventListener('click', function() {
            const value = this.value;

            if (this.classList.contains('number')) {
                currentInput += value;
                result.value = currentInput;
            } else if (this.classList.contains('operator')) {
                if (currentInput !== '') {
                    if (previousInput !== '') {
                        calculate();
                    } else {
                        previousInput = currentInput;
                    }
                    currentInput = '';
                }
                currentOperator = value;
            } else if (this.classList.contains('decimal')) {
                if (!currentInput.includes('.')) {
                    currentInput += value;
                    result.value = currentInput;
                }
            } else if (this.classList.contains('clear')) {
                clear();
            } else if (this.classList.contains('equals')) {
                if (currentInput !== '' && previousInput !== '') {
                    calculate();
                }
            }
        });
    });

    function calculate() {
        let calculation;
        const prev = parseFloat(previousInput);
        const current = parseFloat(currentInput);

        switch(currentOperator) {
            case '+':
                calculation = prev + current;
                break;
            case '-':
                calculation = prev - current;
                break;
            case '*':
                calculation = prev * current;
                break;
            case '/':
                calculation = prev / current;
                break;
            default:
                return;
        }

        result.value = calculation;
        previousInput = calculation.toString();
        currentInput = '';
    }

    function clear() {
        result.value = '';
        currentInput = '';
        previousInput = '';
        currentOperator = '';
    }
});
