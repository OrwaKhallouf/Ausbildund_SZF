using GoldDiggerAPI.Models;
namespace GoldDiggerAPI.Services
{
    public interface IGoldRecordsRepository
    {
        Task<IEnumerable<GoldRecord>> GetAllGoldRecord();
        Task<GoldRecord?> GetById(int id);
        Task<int> CreateNewRecord(GoldRecord record);
        Task<bool> DeleteRecord(int id);
        Task<bool> UpdateRecord(int id,GoldRecord record);
    }
}
