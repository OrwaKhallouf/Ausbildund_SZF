namespace KundenVerwatung.Models
{
    public class Customer
    {
        public int Id { get; set; }
        public string Name { get; set; }
        public string Surname { get; set; }
        public string Street { get; set; }
        public string BuildingNumber { get; set; }
        public string PostCode { get; set; }
        public string City { get; set; }
        public string Email { get; set; }
        public Customer(int id, string name, string surname, string street, string buildingNumber, string postCode, string city, string email)
        {
            Id = id;
            Name = name;
            Surname = surname;
            Street = street;
            BuildingNumber = buildingNumber;
            PostCode = postCode;
            City = city;
            Email = email;
        }
        public Customer(string name, string surname, string street, string buildingNumber, string postCode, string city, string email)
        {
            Name = name;
            Surname = surname;
            Street = street;
            BuildingNumber = buildingNumber;
            PostCode = postCode;
            City = city;
            Email = email;
        }
        public Customer()
        {

        }
        public override string ToString()
        {
            return $"{Name},{Surname},{Street},{BuildingNumber},{PostCode},{City},{Email}";
        }
    }
}
