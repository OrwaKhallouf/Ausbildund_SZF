using System;
using System.Windows;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace EmpolyeeManager.Operations
{
    public class Validity
    {
        // Eine Methode, um Text zu prüfen
        public static bool CheckText(string myValue)
        {
            if (!string.IsNullOrWhiteSpace(myValue) && myValue.All(char.IsLetter)) return true;
            else MessageBox.Show("Ungültige Eingabe, Geben Sie bitte nur Buchstaben für die Name ein");
            return false;
        }
        // Eine Methode, um Integer zu prüfen
        public static bool CheckInt(string myValue)
        {
            // TryParse versucht die String Wert in Integer umzuwandeln 
            if (int.TryParse(myValue, out _)) return true;
            else MessageBox.Show("Geben Sie bitte nur ganze Zahl für Alter ein");
            return false;
        }
    }
}
