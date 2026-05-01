
using System;
using System.Linq;

namespace FlexiDriveFuhrpark.Operations
{
    class Validity
    {
        // Eine Methode, um Integer zu prüfen
        public static bool CheckInt(string myValue)
        {
            // TryParse versucht die String Wert in Integer umzuwandeln 
            if (int.TryParse(myValue, out _)) return true;
            else Console.WriteLine("Geben Sie bitte nur ganze Zahl ein\n");
            return false;
        }

        // Eine Methode, um Double zu prüfen
        public static bool CheckDouble(string myValue)
        {
            // TryParse versucht die String Wert in Double umzuwandeln 
            if (double.TryParse(myValue, out _)) return true;
            else Console.WriteLine("Geben Sie bitte eine gültige Zahl ein z.b (35.5)\n");
            return false;
        }

        // Eine Methode, um Kennzeichen Eingabe zu prüfen 
        public static bool CheckLicensePlate(string myValue)
        {
            if (myValue.Length >= 5) return true;
            else Console.WriteLine("Geben Sie bitte eine gültige Kennzeichen ein\n");
            return false;
        }

        // Eine Methode, um Text zu prüfen
        public static bool CheckText(string myValue)
        {
            if (!string.IsNullOrWhiteSpace(myValue) && myValue.All(char.IsLetter)) return true;
            else Console.WriteLine("Ungültige Eingabe, Geben Sie bitte nur Buchstaben ein\n");
            return false;
        }
       
    }
}
