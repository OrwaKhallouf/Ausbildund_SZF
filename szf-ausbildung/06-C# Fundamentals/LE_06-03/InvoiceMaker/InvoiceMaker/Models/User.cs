
namespace InvoiceMaker.Models
{
    public class User
    {
        public string UserName { get; set; }
        public string Password { get; set; }
        public User(string userName, string password)
        {
            UserName = userName;
            Password = password;
        }
        public override string ToString()
        {
            return $"{UserName}{Password}";
        }
    }
}
