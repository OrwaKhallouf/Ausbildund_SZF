using System.ComponentModel;

namespace InvoiceMaker.ViewModels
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
