
using FlexiDriveFuhrpark.Models.VehicleModels;
using FlexiDriveFuhrpark.Models.AbstractAndInterface;
using FlexiDriveFuhrpark.Models.MyEnum;
using FlexiDriveFuhrpark.Operations;
using System;
using System.Collections.Generic;

namespace FlexiDriveFuhrpark
{
    internal class Program
    {
        static void Main(string[] args)
        { // Notwendige Variablen und Elemente
            List<Vehicle> vehicleList = new List<Vehicle>();
            Car car;
            Truck truck;
            Motorcycle motorcycle;
            VehicleType vehicleType;
            string[] menuListItems = { "  -1- Fahrzeug Hinzufügen",
                "  -2- Alle Fahrzeuge zeigen",
                "  -3- Mietpreis berechnen",
                "  -0- Programm beenden" };
            string userInput;
            int userChoice = -1;
            do
            { // Menüliste zeigen und Benutzer Wahl valiedieren und speichern
                ParkManager.MyList(menuListItems); // Meine Methode aufrufen
                while (true)
                {
                    userInput = Console.ReadLine();
                    if (Validity.CheckInt(userInput))
                    {
                        userChoice = int.Parse(userInput);
                        break;
                    }
                }
                if (userChoice >= 0 && userChoice <= 3)
                { // Benutzer Wahl switchen
                    switch (userChoice)
                    {
                        case 1: // Fahrzeug hinzufügen
                            vehicleType = ParkManager.GetEnumValue<VehicleType>("Wählen Sie bitte ein Fahrzeugtype nummer aus");
                            switch (vehicleType)
                            { // Fahrzeugtyp switchen
                                case VehicleType.PKW:        // Meine Methode Aufrufen, um Fahrzeug nach passenden Typ zu erzeugen
                                    car = (Car)ParkManager.AddVehicle(1, vehicleType);
                                    vehicleList.Add(car);
                                    break;
                                case VehicleType.LKW:
                                    truck = (Truck)ParkManager.AddVehicle(2, vehicleType);
                                    vehicleList.Add(truck);
                                    break;
                                case VehicleType.Motorrad:
                                    motorcycle = (Motorcycle)ParkManager.AddVehicle(3, vehicleType);
                                    vehicleList.Add(motorcycle);
                                    break;
                            }
                            break;
                        case 2: // Fahrzeuge zeigen
                            ParkManager.ShowItems(vehicleList);
                            break;
                            
                        case 3: // Mitepreis berechnen
                            double rentPrice = 0;
                            int days= 0;
                            ParkManager.ShowItems(vehicleList); // Meine Methode aufrufen, um alle Fahrzeuge zu zeigen
                            // Meine Methode aufrufen, um Benutzer Wahl zu speichern
                            int vehicleChoice = ParkManager.UserChoice("Wählen Sie bitte die Fahrzeugnummer aus\n", vehicleList.Count);
                            Vehicle vehicle = vehicleList[vehicleChoice - 1]; // Benutzer gewählte Fahzeug
                            while (true)
                            {
                                Console.WriteLine("Geben Sie bitte die Tage ein\n");
                                userInput = Console.ReadLine();
                                if (Validity.CheckInt(userInput))
                                {
                                    days = int.Parse(userInput);
                                    break;
                                }
                            }
                            switch (vehicle)
                            { // Fahzeug switshen und die Miete nach passenden Farzeug berechnen  
                                case Car carRent:
                                    rentPrice = carRent.RentPriceCalculate(days);
                                    Console.WriteLine($"PKW Mietpreis für {days} Tage ist: {rentPrice:F2} €");
                                    break;
                                case Truck truckRent:
                                    rentPrice = truckRent.RentPriceCalculate(days);
                                    Console.WriteLine($"LKW Mietpreis für {days} Tage ist: {rentPrice:F2} €");
                                    break;
                                case Motorcycle motorcycleRent:
                                    rentPrice = motorcycleRent.RentPriceCalculate(days);
                                    Console.WriteLine($"Motorrad Mietpreis für {days} Tage ist: {rentPrice:F2} €");
                                    break;
                                default:
                                    Console.WriteLine("Fahrzeugtyp nicht erkannt.");
                                    break;
                            }
                            break;

                    }
                }
                    else Console.WriteLine("Geben Sie bitte eine gültige Menüwahl ein\n");
                
            }while (userChoice != 0);
        }
    }
}
