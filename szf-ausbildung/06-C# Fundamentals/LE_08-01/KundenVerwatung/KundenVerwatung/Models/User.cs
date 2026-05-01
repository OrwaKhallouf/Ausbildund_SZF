using System;

namespace KundenVerwatung.Models
{
    public class User
    {
        public string Id { get; }
        public string UserName { get; set; }
        public string Password { get; set; }
        public User( string userName, string password)
        {
            Id = Guid.NewGuid().ToString();
            UserName = userName;
            Password = password;
        }
        public User(string id, string userName , string password)
        {
            Id = id;
            UserName = userName;
            Password = password;

        }

        public override string ToString()
        {
            return $"{UserName}{Password}";
        }
    }
}
