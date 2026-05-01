using MySql.Data.MySqlClient;
namespace GoldDiggerAPI.Services

{
    public class DatabaseService
    {
        private readonly string _connectionString;
        public DatabaseService(IConfiguration configuration)
        {
            _connectionString = configuration.GetConnectionString("MyConnection");
        }
        public MySqlConnection CreateConnection()
        {
            var connection = new MySqlConnection(_connectionString);
            return connection;
        }
    }
}
