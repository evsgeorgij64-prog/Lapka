# Лапка (Lapka)

**Лапка** — это лёгкий, читаемый и по-кошачьи уютный скриптовый язык программирования, написанный на Java.

## Установка

1. Скачайте установщик `Lapka-2027.1.exe` со страницы Releases.
2. Запустите установщик и следуйте инструкциям.
3. Перезагрузите компьютер (для обновления PATH).

## Запуск

    lapka file.lap

Без аргументов:

    lapka
    # Используй "lapka file.lap"

## Пример

    пусть числа = новый_массив(3, 7, 2, 9, 4)
    пусть индекс = 1
    пусть максимум = числа[0]

    пока индекс < длина(числа) {
        если числа[индекс] > максимум
            максимум = числа[индекс]
        индекс = индекс + 1
    }

    мяу("Максимум: ", максимум)

Вывод:

    максимум: 9.0!

## Возможности

- Переменные и константы (`пусть`, `ЛАПКА`, `ЗОЛ_СЕЧ`, `ЭЙЛЕР`, `ПИ`)
- Числа, строки, булевы значения (`истина`/`ложь`)
- Арифметика: `+ - * / % ^`, скобки, приоритеты
- Сравнения, логические `и`/`или`
- Ветвление `если`/`иначе`
- Циклы `пока`, `повторять`
- `прервать` / `дальше`
- Пользовательские `лапа` (функции) и `вернуть`
- Одномерные массивы (`новый_массив`, индексация, `длина`)
- Системные лапы: `син`, `кос`, `корень`, `модуль`, `тан`, `атан`, `лог`, `сказать`, `мяу`, `ввод`, `как_число`, `как_строка`
- Комментарии `#` и `#* ... *#`
- Ошибки с указанием строки и колонки

## Расширение файлов

`.lap`

## Лицензия

MIT License

Copyright (c) 2026 Evsik Evs

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
