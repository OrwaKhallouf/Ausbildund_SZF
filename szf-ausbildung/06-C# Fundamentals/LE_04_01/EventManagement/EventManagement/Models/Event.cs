
namespace EventManagement.Models
{
    public class Event
    {
        public string Name { get; set; }
        public string Date { get; set; }
        public string Location { get; set; }

        public Event(string name, string date, string place)
        {
            Name = name;
            Date = date;
            Location = place;
        }
    }
}
