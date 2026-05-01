using System;
using System.Globalization;
using System.Linq;
using System.Text.RegularExpressions;

namespace EventManagement.Operations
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

        // Eine Methode, um Text zu prüfen
        public static bool CheckText(string myValue)
        {
            if (!string.IsNullOrWhiteSpace(myValue) && myValue.All(char.IsLetter)) return true;
            else Console.WriteLine("Ungültige Eingabe, Geben Sie bitte nur Buchstaben ein\n");
            return false;
        }
        // Eine Methode, um Email zu prüfen
        public static bool CheckEmail(string email)
        {
            string pattern = @"^[^@\s]+@[^@\s]+\.[^@\s]+$";
            if (Regex.IsMatch(email, pattern)) return true;
            else Console.WriteLine("Ungültige E-Mail Adresse\n");
            return false;
        }
        // Methode, um Datum zu prüfen
        public static bool CheckDate(string myValue)
        {
            string format = "dd.MM.yyyy";
            // Kulturinformation (welche Sprache)
            CultureInfo provider = CultureInfo.InvariantCulture;
            // DateTimeStyles : Kein automatisches Konvertieren und Keine zusätzlichen Regeln
            if (DateTime.TryParseExact(myValue, format, provider, DateTimeStyles.None, out _)) return true;

            else Console.WriteLine("Ungültiges Datum!");
            return false;
            
        }
    }
}
