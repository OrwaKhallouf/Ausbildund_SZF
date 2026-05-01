using GoldDiggerAPI.Models;
using System.Data;
using MySql.Data.MySqlClient;
namespace GoldDiggerAPI.Services
{
    public class GoldRecordRepository : IGoldRecordsRepository
    {
        private readonly DatabaseService _databaseConnector;
        public GoldRecordRepository(DatabaseService databaseConnector)
        {
            _databaseConnector = databaseConnector;
        }
        public async Task<int> CreateNewRecord(GoldRecord record)
        {
            using (var connection = _databaseConnector.CreateConnection()) // Verbindung mit mysql
            {
                await connection.OpenAsync();
                string query = @"INSERT INTO gold_records (location, amount, created_on, notes) VALUES (@Location, @Amount, @CreatedOn, @Notes)";
                using (var command = new MySqlCommand(query, connection))
                {
                    command.Parameters.AddWithValue("@Location", record.Location);
                    command.Parameters.AddWithValue("@Amount", record.Amount);
                    command.Parameters.AddWithValue("@CreatedOn", record.CreatedOn);
                    command.Parameters.AddWithValue("@Notes", record.Notes);
                    await command.ExecuteScalarAsync();
                }
                using (var idCmd = new MySqlCommand("SELECT LAST_INSERT_ID();", connection))
                {
                    var result = await idCmd.ExecuteScalarAsync();
                    int insertedId = Convert.ToInt32(result);
                    return insertedId;
                }
            }
        }
        public async Task<bool> DeleteRecord(int id)
        {
            using (var connection = _databaseConnector.CreateConnection())
            {
                await connection.OpenAsync();
                string query = "DELETE FROM gold_records WHERE id = @Id";
                using (var command = new MySqlCommand(query, connection))
                {
                    command.Parameters.AddWithValue("@Id",id);
                    return await command.ExecuteNonQueryAsync() > 0;
                }
            }
        }
        public async Task<IEnumerable<GoldRecord>> GetAllGoldRecord()
        {
            List<GoldRecord> goldRecord = new List<GoldRecord>();
            using (var connection = _databaseConnector.CreateConnection())
            {
                await connection.OpenAsync();
                string query = "SELECT * FROM gold_records";
                using (var command = new MySqlCommand(query, connection))
                using (var reader = await command.ExecuteReaderAsync()) //Mit Reader jede Zeile lesen
                {
                    while (await reader.ReadAsync())
                    {
                        goldRecord.Add(new GoldRecord
                        {
                            Id = reader.GetInt32("id"),
                            Location = reader.GetString("location"),
                            Amount = reader.GetDouble("amount"),
                            CreatedOn = reader.GetDateTime("created_on"),
                            Notes = reader.GetString("notes")
                        });
                    }
                }
            }
            return goldRecord;
        }
        public async Task<GoldRecord?> GetById(int id)
        {
            using (var connection = _databaseConnector.CreateConnection())
            {
                await connection.OpenAsync();
                string query = "SELECT * FROM gold_records WHERE id = @Id";
                using (var command = new MySqlCommand(query, connection))
                { 
                    command.Parameters.AddWithValue("@Id", id);
                    using (var reader = await command.ExecuteReaderAsync())
                    {
                    
                        if (await reader.ReadAsync())
                        {
                            return new GoldRecord
                            {
                                Id = reader.GetInt32("id"),
                                Location = reader.GetString("location"),
                                Amount = reader.GetDouble("amount"),
                                CreatedOn = reader.GetDateTime("created_on"),
                                Notes = reader.GetString("notes")
                            };
                        }       
                    }
                }
            }
            return null;
        }
        public async Task<bool> UpdateRecord(int id, GoldRecord record)
        {
            using (var connection = _databaseConnector.CreateConnection())
            {
                await connection.OpenAsync();
                string query = @"UPDATE gold_records SET location = @Location, amount = @Amount, created_on = @CreatedOn, notes = @Notes WHERE id = @Id";
                using (var command = new MySqlCommand(query, connection))
                {
                    command.Parameters.AddWithValue("@Id", id);
                    command.Parameters.AddWithValue("@Location", record.Location);
                    command.Parameters.AddWithValue("@Amount", record.Amount);
                    command.Parameters.AddWithValue("@CreatedOn", record.CreatedOn);
                    command.Parameters.AddWithValue("@Notes", record.Notes);
                    return await command.ExecuteNonQueryAsync() > 0;
                }
            }
        }
    }
}

