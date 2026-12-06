package ru.netology.stats;

public class StatsService {

    public int minMonth(int[] sales) {
        int minMonth = 0;

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) {
                minMonth = i;

            }
        }
        return minMonth + 1;
    }

    public int maxMonth(int[] sales) {
        int maxMonth = 0;

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) {
                maxMonth = i;
            }
        }
        return maxMonth + 1;
    }

    public long calculateAmountSale(long[] sales) { //сумма продаж за год
        long amountSale = 0; //создаем переменную для записи суммы продаж, первоначально кладем туда ноль
        for (long sale : sales) { //в ячейке сначала лежит ноль, перебираем их до тех пор, пока достигнем конца, каждый рах прибавляя одно следующее значение
            amountSale += sale; //сумма всех продаж равна последовательному суммрованию значений 12 месяцев
        }
        return amountSale; //выводим значение суммы продаж
    }

    public long calculateAverageSale(long[] sales) {
        return calculateAmountSale(sales) / sales.length;
    }

    public int calculateMonthsBellowAverage(long[] sales) {
        long average = calculateAverageSale(sales);
        int counter = 0;
        for (long sale : sales) {
            if (sale < average) {
                counter++;
            }
        }
        return counter;
    }

    public int calculateMonthsAdobeAverage(long[] sales) {
        long average = calculateAverageSale(sales);
        int counter = 0;
        for (long sale : sales) {
            if (sale > average) {
                counter++;
            }
        }
        return counter;
    }
}
