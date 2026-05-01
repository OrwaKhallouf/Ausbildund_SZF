using System.ComponentModel;

namespace KundenVerwatung.ViewModels
{
    public class BaseViewModel: INotifyPropertyChanged
    {
        public event PropertyChangedEventHandler PropertyChanged;
        protected void OnPropertyChanged(string proberty)
        {
            PropertyChanged?.Invoke(this, new PropertyChangedEventArgs(proberty));
        }
    }
}
