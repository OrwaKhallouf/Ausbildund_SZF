using System;
using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;
using System.Windows;
using System.Windows.Controls;


namespace KundenFilter
{
    /// <summary>
    /// Interaction logic for MainWindow.xaml
    /// </summary>
    public partial class MainWindow : Window
    {
        private List<Customer> customers = new List<Customer>();
        private Random random = new Random();
        public MainWindow()
        {
            InitializeComponent();
        }
        // Methode, um Daten zu generieren
        public async Task GenerateData()
        {
            await Task.Run(() =>
            {
                string[] names = { "Anna Müller", "Max Schmidt", "Lisa Weber",
                "Tom Fischer", "Sarah Mayer", "Paul Wgner",
                "Julia Becker", "Kevin Schulz", "Maria Hoffmann",
                "David Richter","Josef Fink","Veronika Lechner" };
                string[] cities = { "Graz", "Wien", "Linz", "Salzburg", "Berlin",
                "München", "Hamburg", "Köln", "Frankfurt", "Düsseldorf" };
                string[] categories = { "Elektronik", "Bücher", "Kleidung", "Lebensmittel", "Haushalt" };
                for (int i = 0; i < names.Length; i++)
                {
                    customers.Add(new Customer
                    { // Zufall Werte Generieren
                        Name = names[random.Next(names.Length)],
                        Age = random.Next(18, 65),
                        City = cities[random.Next(cities.Length)],
                        ProductCategorie = categories[random.Next(categories.Length)],
                        OrderDate = DateTime.Now.AddDays(random.Next(1, 365)),
                        Price = Math.Round((decimal)(random.NextDouble() * 200 + 10), 2)
                    });
                }
            });
        }
        public async void btnGenerateData_Click(object sender, RoutedEventArgs routed)
        {
            customers.Clear();
            await GenerateData();
            ApplyFilter();
        }
        public void cmbFilter_SelectionChanged(object sender, SelectionChangedEventArgs e)
        {
            ApplyFilter();
        }
        public void ApplyFilter()
        {
            if(customers.Count == 0) return;
            int filterIndex = cmbFilter.SelectedIndex; // Benutzer Wahl aus ComboBox
            object query = null;
            object method = null;

            switch (filterIndex) // Benutzer Wahl switchen
            {
                case 0: //Kunden Aus Bestimmter Stadt
                    string city = "Berlin";
                    query = (from customer in customers
                             where customer.City == city
                             select customer).ToList();
                    method = customers.Where(customer => customer.City == city).ToList();
                    break;

                case 1: //Kunden Junger als 30
                    query = (from customer in customers
                             where customer.Age < 30
                             select customer).ToList();
                    method = customers.Where(customer => customer.Age > 30).ToList();
                    break;

                case 2: //Bestellwert über 100 €
                    query = (from customer in customers
                             where customer.Price > 100
                             select customer).ToList();
                    method = customers.Where(customer => customer.Price > 100).ToList();
                    break;

                case 3: //Elektronik Käufer
                    query = (from customer in customers
                            where customer.ProductCategorie == "Elektronik"
                            select customer).ToList();
                    method = customers.Where(customer => customer.ProductCategorie == "Elektronik").ToList();
                    break;

                case 4: //Bestellt nach 01.01.2023
                    DateTime date = new DateTime(2023, 1, 1);
                    query = (from customer in customers
                             where customer.OrderDate > date
                             select customer).ToList();
                    method=customers.Where(customer => customer.OrderDate > date).ToList();
                    break;

                case 5: //Nach Name sortieren
                    query = (from customer in customers
                             orderby customer.Name
                             select customer).ToList();
                    method =customers.OrderBy(customer => customer.Name).ToList();
                    break;

                case 6: //Nach Stadt groupieren
                    query = (from customer in customers
                             group customer by customer.City into cityGroup
                             select new
                             {
                                 City = cityGroup.Key,
                                 Customers = cityGroup.ToList(),
                                 Quantity = cityGroup.Count()
                             }).ToList();
                    method = customers.GroupBy(customer => customer.City).Select(group => new
                    {
                        City = group.Key,
                        Customers = group.ToList(),
                        Quantity = group.Count()
                    }).ToList();
                    break;

                case 7: //Drei älteste Kunden
                    query = (from customer in customers
                             orderby customer.Age descending
                             select customer).Take(3).ToList();
                    method = customers.OrderByDescending(customer => customer.Age).Take(3).ToList();
                    break;
            }
            // Daten nach passenden Filter in TabControl zeigen
            dgQuery.ItemsSource = (System.Collections.IEnumerable)query;
            dgMethod.ItemsSource = (System.Collections.IEnumerable)method;
        }
    }
}
