using EmpolyeeManager.Operations;
using EmpolyeeManager.Models;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Data;
using System.Windows.Documents;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using System.Windows.Navigation;
using System.Windows.Shapes;

namespace EmpolyeeManager
{
    /// <summary>
    /// Interaction logic for MainWindow.xaml
    /// </summary>
    public partial class MainWindow : Window
    {
        public MainWindow()
        {
            InitializeComponent();
            
        }
        // Eventhandler beim Knopf Klicken
        public async void Button_Click(object sender, RoutedEventArgs e)
        {
            string name = txtName.Text;
            string age = txtAge.Text;
            if(Validity.CheckText(name) && Validity.CheckInt(age))
            {
                await Task.Delay(1000);
                Person person = new Person(name,int.Parse(age));
                txtOutput.Text = $"Herzlich Willkommen {person.Name}\nIhr Alter ist {person.Age} Jahre";
            }
            txtName.Clear();
            txtAge.Clear();
            txtName.Focus();
        }
    }
}
