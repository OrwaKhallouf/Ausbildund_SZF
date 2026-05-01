namespace GoldDiggerAPI.Models
{
    public class GoldRecord
    {
        public int Id { get; set; }
        public string? Location { get; set; }
        public double Amount { get; set; }
        public DateTime CreatedOn { get; set; }
        public string? Notes { get; set; }
        
    }
}
