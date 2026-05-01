using KundenVerwatung.Models;
using System.Threading.Tasks;
using System;
using System.Configuration;
using MySql.Data.MySqlClient;
using System.Collections.ObjectModel;

namespace KundenVerwatung.DatabaseManager
{
    public class CustomerDatabaseManager
    {
        private string connectionRoot;
        public CustomerDatabaseManager()
        {
            connectionRoot = ConfigurationManager.ConnectionStrings["MySqlConnection"].ConnectionString;
        }
        public async Task<ObservableCollection<Customer>> GetCustomers()
        {
            ObservableCollection<Customer> customers = new ObservableCollection<Customer>();
            string query = "SELECT * FROM customers";
            using (var connection = new MySqlConnection(connectionRoot))
            {
                await connection.OpenAsync();
                using (var command = new MySqlCommand(query, connection))
                using (var reader = await command.ExecuteReaderAsync())
                {
                    while (await reader.ReadAsync())
                    {
                        customers.Add(new Customer
                        {
                            Id = (int)Convert.ToInt64(reader["id_customer"]),
                            Name = reader["customer_name"].ToString(),
                            Surname = reader["surname"].ToString(),
                            Street = reader["street"].ToString(),
                            BuildingNumber = reader["building_number"].ToString(),
                            PostCode = reader["postcode"].ToString(),
                            City = reader["city"].ToString(),
                            Email = reader["email"].ToString()
                        });
                    }
                }
            }
            return customers;
        }
        public async Task CreateCustomer(Customer customer)
        {
            string query = @"INSERT INTO customers 
                            (customer_name, surname, street, building_number, postcode, city, email)
                            VALUES(@name,@surname,@street,@buildingNumber,@postcode,@city,@email)";
            using (var connection = new MySqlConnection(connectionRoot))
            {
                await connection.OpenAsync();
                using (var command = new MySqlCommand(query,connection))
                {
                    command.Parameters.AddWithValue("@name", customer.Name);
                    command.Parameters.AddWithValue("@surname", customer.Surname);
                    command.Parameters.AddWithValue("@street", customer.Street);
                    command.Parameters.AddWithValue("@buildingNumber", customer.BuildingNumber);
                    command.Parameters.AddWithValue("@postcode", customer.PostCode);
                    command.Parameters.AddWithValue("@city", customer.City);
                    command.Parameters.AddWithValue("@email", customer.Email);
                    await command.ExecuteNonQueryAsync();
                }
            }
        }
        public async Task UpdateCustomer(Customer customer)
        {
            string query = @"UPDATE customers SET
                            customer_name = @name,
                            surname = @surname,
                            street = @street,
                            building_number = @buildingNumber,
                            postcode = @postcode,
                            city = @city,
                            email = @email
                            WHERE id_customer = @id";

            using (var connection = new MySqlConnection(connectionRoot))
            {
                await connection.OpenAsync();
                using (var command = new MySqlCommand(query,connection))
                {
                    command.Parameters.AddWithValue("@id", customer.Id);
                    command.Parameters.AddWithValue("@name", customer.Name);
                    command.Parameters.AddWithValue("@surname", customer.Surname);
                    command.Parameters.AddWithValue("@street", customer.Street);
                    command.Parameters.AddWithValue("@buildingNumber", customer.BuildingNumber);
                    command.Parameters.AddWithValue("@postcode", customer.PostCode);
                    command.Parameters.AddWithValue("@city", customer.City);
                    command.Parameters.AddWithValue("@email", customer.Email);
                    await command.ExecuteNonQueryAsync();
                }
            }
        }
        public async Task DeleteCustomer(Customer customer)
        {
            string query = "DELETE FROM customers WHERE id_customer = @id";
            using (var connection = new MySqlConnection(connectionRoot))
            {
                await connection.OpenAsync();
                using (var command = new MySqlCommand(query,connection))
                {
                    command.Parameters.AddWithValue("@id", customer.Id);
                    await command.ExecuteNonQueryAsync();
                }
            }
        }
    }
}
