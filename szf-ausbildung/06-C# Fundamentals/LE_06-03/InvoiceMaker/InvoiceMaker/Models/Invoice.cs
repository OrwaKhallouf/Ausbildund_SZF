
namespace InvoiceMaker.Models
{
    public class Invoice
    {
        public Customer Customer { get; set; }
        public Product Product { get; set; }
        public int Quantity { get; set; }
        public double Price { get; set; }
        public Invoice()
        {
            Customer = new Customer();
            Product = new Product();
        }
        public Invoice( Customer customer, Product product, int quantity, double price)
        {
            Customer = customer;
            Product = product;
            Quantity = quantity;
            Price = price;
        }

        public double CalculateTotal()
        {
            double price = Product.Price * Quantity;   
            double tax = price * 0.20;               
            double totalPrise = price + tax;             
            return totalPrise;
        }
        public override string ToString()
        {
            return $"{Customer},{Product},{Quantity},{Price}";
        }
    }
}
