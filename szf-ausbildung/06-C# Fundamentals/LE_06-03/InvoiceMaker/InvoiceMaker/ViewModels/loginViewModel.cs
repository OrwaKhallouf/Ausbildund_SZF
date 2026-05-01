using System.Windows.Input;

namespace InvoiceMaker.ViewModels
{
    public class LoginViewModel : BaseViewModel
    {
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
        public LoginViewModel()
        {
            LoginCommand = new RelayCommand(Login);
        }
        private void Login()
        {
            if(UserName == "admin12321" && Password == "password65456")
            {
                ErrorMessageLogin = "";
                var mainWindow = new MainWindow();
                mainWindow.Show();
                App.Current.Windows[0].Close();
            }
            else ErrorMessageLogin = "Ungültige Benutzername oder Passwort";
            UserName = "";
            Password = "";
        }

    }
}
