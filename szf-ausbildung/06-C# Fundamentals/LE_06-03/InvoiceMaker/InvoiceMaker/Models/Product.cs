
namespace InvoiceMaker.Models
{
    public class Product
    {
        public string Description { get; set; }
        public double Price { get; set; }
        public Product() { }
        public Product(string description, double price)
        {
            Description = description;
            Price = price;
        }

        public override string ToString()
        {
            return $"{Description},{Price}";
        }
    }
}
