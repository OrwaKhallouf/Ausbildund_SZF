using FlexiDriveFuhrpark.Models.MyEnum;
using FlexiDriveFuhrpark.Models.VehicleModels;
using FlexiDriveFuhrpark.Models.AbstractAndInterface;
using System;
using System.Collections.Generic;

namespace FlexiDriveFuhrpark.Operations
{
    class ParkManager
    {
        // Eine Methode, um Menüliste zu erzeugen
        public static void MyList(string[] myArray)
        {
            for (int i = 0; i < myArray.Length; i++)
            {
                Console.WriteLine(myArray[i]);
            }
        }

        // Eine Methode, um Enum Elemente zu zeigen
        public static void ShowEnumItems<T>() where T : Enum
        {
            var values = Enum.GetValues(typeof(T));
            int i = 1;
            foreach (var value in values)
            {
                Console.WriteLine($"{i}___{value}");
                i++;
            }
        }

        // Eine Methode, um Liste Elemente zu zeigen
        public static void ShowItems<T>(List<T> items)
        {
            for (int i= 0;i < items.Count; i++)
            {
                Console.WriteLine($"{i + 1}___{items[i]}");
            }
        }
        // Methode, um Enum in Array umzuwandeln
        public static Array EnumArray<T>()where T : Enum
        {
            Array enumArray = Enum.GetValues(typeof(T));
            return enumArray;
        }
        // Methode , um Enum Element zu bekommen
        public static T GetEnumValue<T>(string userRequest) where T : Enum
        {
            ShowEnumItems<T>();
            Array myEnumArray = EnumArray<T>();
            int carTypeChoice = UserChoice(userRequest, myEnumArray.Length);
            T enumItem = (T)myEnumArray.GetValue(carTypeChoice - 1);
            return enumItem;
        }

        // Eine Methode, die die Benutzer Wahl zurückgibt
        public static int UserChoice(string myInput, int myValue)
        {
            int inputInt;
            while (true)
            {
                Console.WriteLine(myInput + "\n");
                string userInput = Console.ReadLine();
                if (Validity.CheckInt(userInput))
                {
                    inputInt = int.Parse(userInput);
                    if (inputInt > 0 && inputInt <= myValue)
                    {
                        break;
                    }
                    else
                    {
                        Console.WriteLine("Geben Sie bitte eine Zahl zwischen 1 und {0} ein\n",myValue);
                    }
                }
                else
                {
                    Console.WriteLine("Bitte nur ganze Zahl eingeben\n");
                }
            }
            return inputInt;
        }
      
        public static Vehicle AddVehicle(int myChoice, VehicleType model)
        {// String Array für Benutzer Anfragen
            string[] myVehicleArray = {"Geben Sie bitte die Marke ein",
                "Geben Sie bitte das Baujahr ein",
                "Geben Sie Bitte die Kennzeichen Nummer ein",
                "Geben Sie Bitte den Triebstoff Kapazität ein",
                "Geben Sie bitte die Sitze anzahl ein",
                "Geben Sie bitte Nummer den oberen Fahrzeugtypen Liste ein",
                "Geben Sie Bitte die Kapazität ein z.b(2344,34)",
                "Geben Sie bitte die Achsanzahl ein",
                "Geben Sie bitte Nummer den oberen Motorradtypen Liste ein"
                };
            string mark = "";
            string licensePlate = "";
            string userInput= "";
            CarType carType= default;
            MotorcycleType motorcycleType = default;
            int manufactureYear = 0;
            int numberOfSeats = 0;
            int numberOfAxles= 0;
            double capacity = 0; 
            double fuelCapacity=0;
            do
            { // Gemeinsame Variablen Validieren und speichern
                Console.WriteLine(myVehicleArray[0]);
                mark = Console.ReadLine();
            } while (!Validity.CheckText(mark));

            while(true)
            {
                Console.WriteLine(myVehicleArray[1]);
                userInput = Console.ReadLine();
                if (Validity.CheckInt(userInput))
                {
                    manufactureYear = int.Parse(userInput);
                    break;
                }
                
            }
            do
            {
                Console.WriteLine(myVehicleArray[2]);
                licensePlate = Console.ReadLine();
            } while (!Validity.CheckLicensePlate(licensePlate));

            while (true)
            {
                Console.WriteLine(myVehicleArray[3]);
                userInput = Console.ReadLine();
                if (Validity.CheckDouble(userInput))
                {
                    fuelCapacity = double.Parse(userInput);
                    break;
                }
            }
            switch (myChoice)
            {
                case 1:
                    {// PKW 
                        while (true)
                        { // Weitere Eingaben Validieren dann in Variablen speichern
                            Console.WriteLine(myVehicleArray[4]);
                            userInput = Console.ReadLine();
                            if (Validity.CheckInt(userInput))
                            {
                                numberOfSeats = int.Parse(userInput);
                                break;
                            }
                        }
                        carType = GetEnumValue<CarType>(myVehicleArray[5]);
     
                        // Neu PKW erzeugen
                        return new Car(mark, model, manufactureYear, licensePlate, fuelCapacity, numberOfSeats, carType);
                    }
                case 2:
                    {// LKW
                        while (true)
                        {// Weitere Eingaben Validieren dann in Variablen speichern
                            Console.WriteLine(myVehicleArray[6]);
                            userInput = Console.ReadLine();
                            if (Validity.CheckDouble(userInput))
                            {
                                capacity = double.Parse(userInput);
                                break;
                            }
                        }
                        while (true)
                        {
                            Console.WriteLine(myVehicleArray[7]);
                            userInput = Console.ReadLine();
                            if (Validity.CheckInt(userInput))
                            {
                                numberOfAxles = int.Parse(userInput);
                                break;
                            }
                        }// Neu LKW erzeugen
                        return new Truck(mark, model, manufactureYear, licensePlate, fuelCapacity, capacity, numberOfAxles);
                    }
                case 3:
                    {// Motorrad
                        motorcycleType = GetEnumValue<MotorcycleType>(myVehicleArray[8]);
                        return new Motorcycle(mark, model, manufactureYear, licensePlate, fuelCapacity, motorcycleType);
                    }
            }
            throw new ArgumentException("Ungültige Fahrzeugauswahl");
        }
        
    }
}
