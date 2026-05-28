// Вывод:
// Number=1
// Number=11
// Number=1.11
// Number=11.11
//
// Integer = 1
// int = 11
// Float = 1.1100
// Number=11.11

// Почему:
// В цикле (1) переменная n имеет тип Number (ссылка на Number)
// Компилятор выбирает метод printNum(Number n), так как тип ссылки Number
//
// При прямых вызовах (2) используется фактический тип аргумента:
// Integer -> printNum(Integer i)
// 11 (int) -> printNum(int i)
// 1.11f (float -> автобоксинг в Float) -> printNum(Float f)
// 11.11 (double -> Number) -> printNum(Number n)