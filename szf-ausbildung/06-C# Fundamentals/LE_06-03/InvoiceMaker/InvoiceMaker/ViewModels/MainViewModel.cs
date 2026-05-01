using InvoiceMaker.Operations;
using InvoiceMaker.Models;
using System.Windows.Input;


namespace InvoiceMaker.ViewModels
{
    public class MainViewModel: BaseViewModel
    {
        private Invoice _invoice = new Invoice();
        private FileManager _fileManager = new FileManager();
        private string _customerName;
        private string _customerNumber;
        private string _productDescription;
        private string _quantity;
        private string _price;
        private double _totalPrice;


        public string CustomerName
        {
            get =>  _invoice.Customer.Name; 
            set
            {
                if (_customerName != value)
                {
                    _customerName = value;
                    _invoice.Customer.Name = value;
                    OnPropertyChanged(nameof(CustomerName));
                }

            }
        }
        public string CustomerNumber
        {
            get => _invoice.Customer.Number;
            set
            {
                if (_customerNumber != value)
                {
                    _customerNumber = value;
                    _invoice.Customer.Number = value;
                    OnPropertyChanged(nameof(CustomerNumber));
                }
            }
        }
        public string ProductDescription
        {
            get => _invoice.Product.Description;
            set 
            {
                if (_productDescription != value)
                {
                    _productDescription = value;
                    _invoice.Product.Description = value;
                    OnPropertyChanged(nameof(ProductDescription));
                }
            }
        }
        public string Quantity
        {
            get => _quantity;
            set
            {
                if (_quantity != value)
                {
                    _quantity = value;
                    OnPropertyChanged(nameof(Quantity));
                }
            }
        }
        public string Price
        {
            get => _price;
            set
            {
                if (_price != value)
                {
                    _price = value;
                    OnPropertyChanged(nameof(Price));
                }
            }
        }
       
        public double TotalPrice
        {
            get => _totalPrice;
            set
            {
                _totalPrice = value;
                OnPropertyChanged(nameof(TotalPrice));
            }
        }
        public ICommand CalculateCommand { get; }
        public ICommand SaveCommand { get; }
        public MainViewModel()
        {
            CalculateCommand = new RelayCommand(Calculate);
            SaveCommand = new RelayCommand(Save);
        }
        private void Calculate()
        {
            if (double.TryParse(Price, out double price) && int.TryParse(Quantity, out int quantity))
            {
                _invoice.Product.Price = price;
                _invoice.Quantity = quantity;
                TotalPrice = _invoice.CalculateTotal();   
            }
            else
            {
                TotalPrice = 0;
            }
        }
        private async void Save()
        {
            await _fileManager.SaveInvoice(_invoice);
        }

    }
}
