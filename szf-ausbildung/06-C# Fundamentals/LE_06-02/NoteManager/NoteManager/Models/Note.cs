
namespace NoteManager.Models
{
    public class Note
    {
       
        public string Title { get; set; }
        public string Description { get; set; }
        public Note(string title, string description)
        {
            Description = description;
            Title = title;
        }
        public override string ToString()
        {
            return $"{Title}:{Description}";
        }
    }
}
