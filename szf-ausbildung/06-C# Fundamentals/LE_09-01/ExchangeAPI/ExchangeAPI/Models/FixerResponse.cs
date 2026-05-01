using System.Collections.Generic;

namespace ExchangeAPI.Models
{
    public class FixerResponse
    {
        public bool Success { get; set; }
        public string Base { get; set; }
        public Dictionary<string, decimal> Rates { get; set; }
        public FixerResponse(Dictionary<string, decimal> keyValues)
        {
            Rates = keyValues;

        }
    }
}
