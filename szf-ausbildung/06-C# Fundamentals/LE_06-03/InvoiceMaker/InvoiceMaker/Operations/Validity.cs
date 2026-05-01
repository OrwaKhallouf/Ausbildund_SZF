using System.Globalization;
using System.Text.RegularExpressions;
using System.Windows.Controls;


namespace InvoiceMaker.Operations
{
    public class Validity : ValidationRule
    {
        public string ValidationType { get; set; }

        public override ValidationResult Validate(object value, CultureInfo cultureInfo)
        {
            string input = value as string ?? string.Empty;

            switch (ValidationType)
            {
                case "Int":
                    if (!int.TryParse(input, out int i) || i <= 0)
                        return new ValidationResult(false, "Bitte eine positive ganze Zahl eingeben.");
                    break;

                case "Double":
                    if (!double.TryParse(input, NumberStyles.Any, CultureInfo.GetCultureInfo("de-DE"), out double d) || d <= 0)
                        return new ValidationResult(false, "Bitte eine positive Zahl eingeben.");
                    break;

                case "CustomerNumber":
                    if (!Regex.IsMatch(input, @"^KU-\d{4}$"))
                        return new ValidationResult(false, "Format muss 'KU-xxxx' sein.");
                    break;

                case "Required":
                    if (string.IsNullOrWhiteSpace(input))
                        return new ValidationResult(false, "Dieses Feld darf nicht leer sein.");
                    break;
            }

            return ValidationResult.ValidResult;
        }
    }
}
