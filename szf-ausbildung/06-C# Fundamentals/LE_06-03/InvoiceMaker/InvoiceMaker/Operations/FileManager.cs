using System;
using System.Text;
using System.Threading.Tasks;
using InvoiceMaker.Models;

namespace InvoiceMaker.Operations
{
    public class FileManager
    {
        public FileManager()
        {

        }
        public string GenerateInvoiceText(Invoice invoice)
        {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.AppendLine("----- Rechnung -----");
            stringBuilder.AppendLine($"Kunde: {invoice.Customer.Name}");
            stringBuilder.AppendLine($"Kundennummer: {invoice.Customer.Number}");
            stringBuilder.AppendLine($"Produkt: {invoice.Product.Description}");
            stringBuilder.AppendLine($"Menge: {invoice.Quantity}");
            stringBuilder.AppendLine($"Preis pro Stück: {invoice.Product.Price} €");
            stringBuilder.AppendLine($"Gesamtpreis: {invoice.CalculateTotal():C2}");
            stringBuilder.AppendLine("-------------------");
            stringBuilder.AppendLine($"Datum: {DateTime.Now:dd.MM.yyyy}");
            return stringBuilder.ToString();
        }
        public async Task SaveInvoice(Invoice invoice)
        {
            try
            {
                string invoiceText = GenerateInvoiceText(invoice);
                
                string folderPath = System.IO.Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.MyDocuments), "WPFBau Rechnungen");
                System.IO.Directory.CreateDirectory(folderPath);

                string fileName = $"Rechnung_{invoice.Customer.Number}_{DateTime.Now:yyyyMMdd_HHmmss}.txt";
                string path = System.IO.Path.Combine(folderPath, fileName);

                // Datei asynchron speichern
                await Task.Run(() =>
                {
                    System.IO.File.WriteAllText(path, invoiceText);
                });

                System.Windows.MessageBox.Show($"Rechnung gespeichert:\n{path}", "Erfolg", System.Windows.MessageBoxButton.OK, System.Windows.MessageBoxImage.Information);
            }
            catch (Exception ex)
            {
                System.Windows.MessageBox.Show($"Fehler beim Speichern: {ex.Message}", "Fehler", System.Windows.MessageBoxButton.OK, System.Windows.MessageBoxImage.Error);
            }
        }
    }
}
