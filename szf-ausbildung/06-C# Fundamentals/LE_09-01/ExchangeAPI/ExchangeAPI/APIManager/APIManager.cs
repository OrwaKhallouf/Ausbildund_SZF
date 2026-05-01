using ExchangeAPI.Models;
using Newtonsoft.Json;
using System;
using System.Configuration;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.Net.Http;
using System.Threading.Tasks;

namespace ExchangeAPI.APIManager
{
    public class Manager
    {
        private string _apiUrl;
        private string _apiKey;
        private string _responseAnswer;
        public Manager()
        {
            _apiUrl = ConfigurationManager.AppSettings["FixerApiBaseUrl"];
            _apiKey = ConfigurationManager.AppSettings["FixerApiKey"];
        }
        private string url => $"{_apiUrl}?access_key={_apiKey}";
        // Methode um, Währung und ihrem Wert zu holen 
        public async Task<ObservableCollection<CurrencyRate>> GetCurrencyRate()
        {
            ObservableCollection<CurrencyRate> result = new ObservableCollection<CurrencyRate>();
            using (HttpClient client = new HttpClient())
            {
                try
                {
                    HttpResponseMessage response = await client.GetAsync(url);
                    response.EnsureSuccessStatusCode();
                    string responseAnswer = await response.Content.ReadAsStringAsync();
                    var data = JsonConvert.DeserializeObject<FixerResponse>(responseAnswer);
                    if(data != null && data.Success)
                    {
                        result.Clear();
                        string baseCurrency = data.Base;
                        foreach (var currencyRate in data.Rates)
                        {
                            result.Add(new CurrencyRate(currencyRate.Key,currencyRate.Value,baseCurrency));
                        }
                    }
                }
                catch(Exception exception)
                {
                    throw new Exception("API Fehler: " + exception.Message);
                }
                
            }
            return result;
        }
        // Methode um, die Währungsnamen zu holen
        public async Task<List<string>> GetCurrencies()
        {
            List<string> resultKey = new List<string>();
            using (HttpClient client = new HttpClient())
            {
                try
                {
                    HttpResponseMessage response = await client.GetAsync(url);
                    response.EnsureSuccessStatusCode();
                    string responseAnswer = await response.Content.ReadAsStringAsync();
                    var data = JsonConvert.DeserializeObject<FixerResponse>(responseAnswer);
                    if (data != null && data.Success)
                    {
                        foreach (var currencyRate in data.Rates)
                        {
                            resultKey.Add(currencyRate.Key);
                        }
                    }
                }
                catch (Exception exception)
                {
                    throw new Exception("API Fehler: " + exception.Message);
                }

            }
            return resultKey;
        }
        // Methode um, Gesamt API Struktur zu holen
        public async Task<string> GetApiData()
        {
            using (HttpClient client = new HttpClient())
            {
                try
                {
                    HttpResponseMessage response = await client.GetAsync(url);
                    response.EnsureSuccessStatusCode();
                    _responseAnswer = await response.Content.ReadAsStringAsync();
                }
                catch (Exception exception)
                {
                    throw new Exception("API Fehler: " + exception.Message);
                }

            }
            return _responseAnswer;
        } 

    }
}
