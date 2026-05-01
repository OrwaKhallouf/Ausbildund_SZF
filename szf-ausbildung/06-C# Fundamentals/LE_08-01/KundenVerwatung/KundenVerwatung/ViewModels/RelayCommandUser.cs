using System;
using System.Collections.Generic;
using System.Linq;
using System.Windows.Input;
using System.Text;
using System.Threading.Tasks;

namespace KundenVerwatung.ViewModels
{
    internal class RelayCommandUser : ICommand
    {
        private readonly Action _execute;          // Methode, die ausgeführt wird
        private readonly Func<bool> _canExecute;   // Optional: Prüfung, ob Command ausführbar ist

        public RelayCommandUser(Action execute, Func<bool> canExecute = null)
        {
            _execute = execute ?? throw new ArgumentNullException(nameof(execute));
            _canExecute = canExecute;
        }

        // Event, das die UI informiert, wenn sich CanExecute ändert
        public event EventHandler CanExecuteChanged
        {
            add => CommandManager.RequerySuggested += value;
            remove => CommandManager.RequerySuggested -= value;
        }

        // Gibt an, ob der Command ausgeführt werden darf
        public bool CanExecute(object parameter) => _canExecute == null || _canExecute();

        // Führt die Methode aus
        public void Execute(object parameter) => _execute();
    }
}

