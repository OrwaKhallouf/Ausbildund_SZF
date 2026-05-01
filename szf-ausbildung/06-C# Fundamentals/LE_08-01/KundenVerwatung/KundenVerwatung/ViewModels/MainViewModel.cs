using KundenVerwatung.DatabaseManager;
using KundenVerwatung.Models;
using System.Threading.Tasks;
using System.Collections.ObjectModel;
using System.Windows.Input;

namespace KundenVerwatung.ViewModels
{
    public class MainViewModel : BaseViewModel
    {
        private CustomerDatabaseManager _customerDatabaseManager; 
        private Customer _customer = new Customer();
        private ObservableCollection<Customer> _customers;

        public Customer SelectedCustomer
        {
            get => _customer;
            set
            {
                _customer = value ?? new Customer();
                OnPropertyChanged(nameof(SelectedCustomer));
            }
        }
        public ObservableCollection<Customer> Customers
        {
            get => _customers;
            set
            {
                _customers = value;
                OnPropertyChanged(nameof(Customers));
            }
        }
        public ICommand EditCommand { get; }
        public ICommand SaveCommand { get; }
        public ICommand DeleteCommand { get; }
        public MainViewModel()
        {
            _customerDatabaseManager = new CustomerDatabaseManager();
            EditCommand = new RelayCommand(Edit);
            SaveCommand = new RelayCommand(Save);
            DeleteCommand = new RelayCommand(Delete);
            _ =LoadCustomers();
        }
        private async Task LoadCustomers()
        {
            Customers = await _customerDatabaseManager.GetCustomers();
        }
        private async Task Save()
        {
            await _customerDatabaseManager.CreateCustomer(SelectedCustomer);
            await LoadCustomers();
            SelectedCustomer = new Customer();
        }
        private async Task Delete()
        {
            if (SelectedCustomer == null || SelectedCustomer.Id <= 0)
                return;
            await _customerDatabaseManager.DeleteCustomer(SelectedCustomer);
            await LoadCustomers();
        }
        private async Task Edit()
        {
            if (SelectedCustomer == null || SelectedCustomer.Id <= 0)
                return;
            await _customerDatabaseManager.UpdateCustomer(SelectedCustomer);
            await LoadCustomers();
        }
    }
}
