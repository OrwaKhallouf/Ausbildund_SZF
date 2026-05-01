using ExchangeAPI.APIManager;
using ExchangeAPI.Models;
using System;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.ComponentModel;
using System.Linq;
using System.Threading.Tasks;
using System.Windows.Input;

namespace ExchangeAPI.ViewModels
{
    public class ViewModel : INotifyPropertyChanged
    {
        private ObservableCollection<CurrencyRate> _currencies;
        private List<string> _currenciesList;
        private Manager manager = new Manager();
        private string _errorMessage;
        private string _currency;
        private string _apiString;
        private string _selectedFrom;
        private string _selectedTo;
        private decimal _convertedValue;
        private decimal _amount;
        public event PropertyChangedEventHandler PropertyChanged;
        protected void OnPropertyChanged(string proberty)
        {
            PropertyChanged?.Invoke(this, new PropertyChangedEventArgs(proberty));
        }
        public ViewModel()
        {
            ShowAPIDataCommand = new RelayCommand(LoadAllAPIData);
            ConvertCommand = new RelayCommand(() => Task.Run(() => ConvertCurrencies()));
            _ = LoadCurrencyRate();
            _= LoadCurreciesList();
        }
        public string ErrorMessage
        {
            get => _errorMessage;
            set
            {
                _errorMessage = value;
                OnPropertyChanged(nameof(ErrorMessage));
            }
        }
        public ObservableCollection<CurrencyRate> Currencies 
        {
            get => _currencies;
            set
            {
                _currencies = value;
                OnPropertyChanged(nameof(Currencies));
            }
        }
        
        public List<string> CurrenciesList
        {
            get => _currenciesList;
            set
            {
                _currenciesList = value;
                OnPropertyChanged(nameof(CurrenciesList));
            }
        }
        public string Currency 
        {
            get => _currency;
            set
            {
                _currency = value;
                OnPropertyChanged(nameof(Currency));
            }
        }
        public string APIString
        {
            get => _apiString;
            set
            {
                _apiString = value;
                OnPropertyChanged(nameof(APIString));
            }
        }
        public string SelectedFromCurrency
        {
            get => _selectedFrom;
            set
            {
                _selectedFrom = value;
                OnPropertyChanged(nameof(SelectedFromCurrency));
            }
        }
        public string SelectedToCurrency
        {
            get => _selectedTo;
            set
            {
                _selectedTo = value;
                OnPropertyChanged(nameof(SelectedToCurrency));
            }
        }
        public decimal ConvertedValue
        {
            get => _convertedValue;
            set
            {
                _convertedValue = value;
                OnPropertyChanged(nameof(ConvertedValue));
            }
        }
        public decimal Amount
        {
            get => _amount;
            set
            {
                _amount = value;
                OnPropertyChanged(nameof(Amount));
            }
        }
        public ICommand ConvertCommand { get; set; }
        public ICommand ShowAPIDataCommand { get; set; }
        // Währung und Wert aufrufen
        private async Task LoadCurrencyRate()
        {
            try
            {
                Currencies = await manager.GetCurrencyRate();
                ErrorMessage = "";
            }
            catch(Exception ex){ErrorMessage = ex.Message;}
        }
        // Währungsnamen aufrufen
        private async Task LoadCurreciesList()
        {
            try
            {
                CurrenciesList = await manager.GetCurrencies();
                ErrorMessage = "";
            }
            catch (Exception ex) { ErrorMessage = ex.Message;}
        }
        // API Struktur aufrufen
        public async Task LoadAllAPIData()
        {
            try
            {
                APIString = await manager.GetApiData();
                ErrorMessage = "";
            }catch(Exception ex){ErrorMessage = ex.Message;}
        }
        //Konvert Methode
        public void ConvertCurrencies()
        {
            if (Currencies == null || Currencies.Count == 0)
                return;

            var fromRate = Currencies.FirstOrDefault(c => c.Currency == SelectedFromCurrency)?.Rate;
            var toRate = Currencies.FirstOrDefault(c => c.Currency == SelectedToCurrency)?.Rate;

            if (fromRate == null || toRate == null || Amount <= 0)
                return;
            decimal result = Amount / fromRate.Value * toRate.Value;
            ConvertedValue = Math.Round(result, 4);
        }
    }

}