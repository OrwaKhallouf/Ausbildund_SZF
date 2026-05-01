using System.Globalization;
using System.Text.RegularExpressions;
using System.Windows.Controls;

namespace KundenVerwatung.Controllers
{
    public class CustomerController : ValidationRule
    {
        public string ValidationType { get; set; }

        public override ValidationResult Validate(object value, CultureInfo cultureInfo)
        {
            string input = value as string ?? string.Empty;

            switch (ValidationType)
            {
                //Name: nur Buchstaben und Leerzeichen
                case "NameText":
                    if (!Regex.IsMatch(input, @"^[A-Za-zÄÖÜäöüß\s]+$"))
                        return new ValidationResult(false, "Nur Buchstaben (keine Zahlen oder Sonderzeichen) erlaubt.");
                    break;

                //BuildingNumber: nur Zahl oder Zahl + Buchstabe (z. B. 12 oder 12A)
                case "BuildingNumber":
                    if (!Regex.IsMatch(input, @"^[0-9]+[A-Za-z]?$"))
                        return new ValidationResult(false, "Nur Zahl oder Zahl mit Buchstabe erlaubt (z. B. 12 oder 12A).");
                    break;

                //PostCode: 4 oder 5 Ziffern
                case "PostCode":
                    if (!Regex.IsMatch(input, @"^\d{4,5}$"))
                        return new ValidationResult(false, "Postleitzahl muss 4 oder 5 Ziffern enthalten.");
                    break;

                //Email: gültiges E-Mail-Format
                case "Email":
                    if (!Regex.IsMatch(input, @"^[\w\.-]+@[\w\.-]+\.\w{2,}$"))
                        return new ValidationResult(false, "Bitte eine gültige E-Mail-Adresse eingeben.");
                    break;

            }

            return ValidationResult.ValidResult;
        }
    }
}
