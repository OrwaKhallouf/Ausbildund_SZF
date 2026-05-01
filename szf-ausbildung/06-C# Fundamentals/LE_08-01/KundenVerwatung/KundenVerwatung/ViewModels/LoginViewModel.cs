using KundenVerwatung.DatabaseManager;
using KundenVerwatung.Models;
using KundenVerwatung.Views;
using System.Linq;
using System.Threading.Tasks;
using System.Windows.Input;

namespace KundenVerwatung.ViewModels
{
    public class LoginViewModel : BaseViewModel
    {
        private UserDatabaseManager _userDatabaseManager;
        private string _userName;
        private string _password;
        private string _errorMessageLogin;
        public string UserName
        {
            get => _userName;
            set
            {
                _userName = value;
                OnPropertyChanged(nameof(UserName));
            }
        }
        public string Password
        {
            get => _password;
            set
            {
                _password = value;
                OnPropertyChanged(nameof(Password));
            }
        }
        public string ErrorMessageLogin
        {
            get => _errorMessageLogin;
            set
            {
                _errorMessageLogin = value;
                OnPropertyChanged(nameof(ErrorMessageLogin));
            }
        }
        public ICommand LoginCommand { get; }
        public ICommand RegisterCommand { get; }
        public LoginViewModel()
        {
            _userDatabaseManager = new UserDatabaseManager();
            LoginCommand = new RelayCommand(LoginAsync);
            RegisterCommand = new RelayCommandUser(Register);
        }
        private void Login()
        {
            if (_userDatabaseManager.ValidateUser(UserName, Password))
            {
                var mainWindow = new MainWindow();
                mainWindow.Show();
                App.Current.Windows.OfType<LoginView>().FirstOrDefault().Close();
            }
            else ErrorMessageLogin = "Ungültig Benutzername oder Passwort";
        }
        private void Register()
        {
            User user = new User(UserName, Password);
            _userDatabaseManager.CreateUser(user);
        }
        private async Task LoginAsync()
        {
            bool isValid = await _userDatabaseManager.ValidateUserAsync(UserName, Password);
            if (isValid)
            {
                var mainWindow = new MainWindow();
                mainWindow.Show();
                App.Current.Windows.OfType<LoginView>().FirstOrDefault()?.Close();
            }
            else
            {
                ErrorMessageLogin = "Ungültig Benutzername oder Passwort";
            }
        }
    }
}
