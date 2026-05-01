namespace ExchangeAPI.Models
{
    public class CurrencyRate
    {
        public string Currency { get; set; }
        public decimal Rate { get; set; }
        public string BaseCurrency { get; set; }
        public CurrencyRate(string currency, decimal rate)
        {
            Currency = currency;
            Rate = rate;
        }
        public CurrencyRate(string currency, decimal rate, string baseCurrency)
        {
            Currency = currency;
            Rate = rate;
            BaseCurrency = baseCurrency;
        }

        public override string ToString()
        {
            return $"{Currency},{Rate},{BaseCurrency}";
        }
    }
}
