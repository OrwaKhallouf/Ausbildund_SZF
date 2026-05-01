using KundenVerwatung.Models;
using MySql.Data.MySqlClient;
using System.Configuration;
using System.Threading.Tasks;

namespace KundenVerwatung.DatabaseManager
{
    public class UserDatabaseManager
    {
        private string connectionRoot;
        public UserDatabaseManager()
        {
            connectionRoot = ConfigurationManager.ConnectionStrings["MySqlConnection"].ConnectionString;
        }
        public bool ValidateUser(string userName, string password)
        {
            string query = "SELECT * FROM users WHERE user_name = @userName AND password = @password";
            using (var connection = new MySqlConnection(connectionRoot))
            {
                connection.Open();
                using(var command = new MySqlCommand(query,connection))
                {
                    command.Parameters.AddWithValue("@userName", userName);
                    command.Parameters.AddWithValue("@password", password);
                    using (var reader = command.ExecuteReader())
                    {
                        if (reader.HasRows)
                        {
                            return true;
                        }
                        else
                        {
                            return false;
                        }
                    }
                }
            }
        }
        public void CreateUser(User user)
        {
            string query = "INSERT INTO users VALUES(@id,@userName,@password)";
            using (var connection = new MySqlConnection(connectionRoot))
            {
                connection.Open();
                using (var command = new MySqlCommand(query,connection))
                {
                    command.Parameters.AddWithValue("@id", user.Id);
                    command.Parameters.AddWithValue("@userName", user.UserName);
                    command.Parameters.AddWithValue("@password", user.Password);
                    command.ExecuteNonQuery();
                }
            }
        }
        public async Task<bool> ValidateUserAsync(string userName, string password)
        {
            string query = "SELECT * FROM users WHERE user_name = @userName AND password = @password";

            using (var connection = new MySqlConnection(connectionRoot))
            {
                await connection.OpenAsync();
                using (var command = new MySqlCommand(query, connection))
                {
                    command.Parameters.AddWithValue("@userName", userName);
                    command.Parameters.AddWithValue("@password", password);

                    using (var reader = await command.ExecuteReaderAsync())
                    {
                        return reader.HasRows;
                    }
                }
            }
        }
        public async Task CreateUserAsync(User user)
        {
            string query = "INSERT INTO users (id, user_name, password) VALUES(@id,@userName,@password)";

            using (var connection = new MySqlConnection(connectionRoot))
            {
                await connection.OpenAsync();
                using (var command = new MySqlCommand(query, connection))
                {
                    command.Parameters.AddWithValue("@id", user.Id);
                    command.Parameters.AddWithValue("@userName", user.UserName);
                    command.Parameters.AddWithValue("@password", user.Password);

                    await command.ExecuteNonQueryAsync();
                }
            }
        }
    }
}
