
namespace EventManagement.Models
{
    public class Participant
    {
        public string Name { get; set; }
        public string Email { get; set; }

        public Participant(string name, string email)
        {
            Name = name;
            Email = email;
        }
    }
}
