import java.util.HashMap;
import java.util.Map;

public class CurrencyConverter {
    private Map<String, Double> exchangeRates;

    public CurrencyConverter(){
        exchangeRates = new HashMap<>();
        exchangeRates.put("USD", 1.0);
        exchangeRates.put("EUR", 0.85);
        exchangeRates.put("JPY", 110.0);
        exchangeRates.put("FCA", 560.2);
    }

    public Double convert(String fromCurrency, String toCurrency, Double amount) throws UnknownExchangeRateException{
        if (!exchangeRates.containsKey(fromCurrency) || !exchangeRates.containsKey(toCurrency)) throw new UnknownExchangeRateException("the exchangerate is not find for"+ fromCurrency+ " and "+ toCurrency);
         Double rate = exchangeRates.get(toCurrency) / exchangeRates.get(fromCurrency);
         return amount * rate;
    }
}
