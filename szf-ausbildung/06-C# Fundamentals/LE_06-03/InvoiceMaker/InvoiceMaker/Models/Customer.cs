
namespace InvoiceMaker.Models
{
    public class Customer
    {
        public string Name { get; set; }
        public string Number { get; set; }
        public Customer(){}
        public Customer(string name, string number)
        {
            Name = name;
            Number = number;
        }

        public override string ToString()
        {
            return $"{Name},{Number}";
        }
    }
}
