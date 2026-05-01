using System;
using System.Collections.Generic;
using System.Linq;

namespace PersonenDaten
{
    internal class Program
    {
        static void Main(string[] args){
            string[] menuItems = {
                "-1- Person hinzufügen",
                "-2- Alle Personendaten Zeigen",
                "-3- Personen nach bestimmten Alter Zeigen",
                "-0- Programm beenden" };
            int userChoice = -1;
            long age, phone;
            string userInput, name, surname;
            List<object[]> persons = new List<object[]>(10);
            // Schleife, um gesamte Programm durchzuführen
            do{
                MyList(menuItems);            //Methode aufrufen um, die Menüliste Erzeugen
                userInput = Console.ReadLine();
                if (!string.IsNullOrEmpty(userInput) && CheckInt(userInput))  //prüfen ob, die Eingabe nicht leer und ganze Zahl ist
                {
                    userChoice = int.Parse(userInput);   // Die Eingabe von String in Integer umwandeln
                    if(userChoice >= 0 && userChoice <= 3)
                    {
                        switch (userChoice)     // Die Eingabe switchen
                        {
                            case 1:  // Person hinzufügen
                            {
                                if (persons.Count < 10)
                                {   // Meine Methoden aufrufen und die Eingaben in Variablen speichern 
                                    name = AddNameOrSurname("Geben Sie bitte die Vorname ein");
                                    surname = AddNameOrSurname("Geben Sie bitte die Nachname ein");
                                    age = AddPhoneOrAge("Geben Sie bitte den Alter ein",1);
                                    phone = AddPhoneOrAge("Geben Sie bitte Telefonnummer ein", 2);
                                    persons.Add(new object[] {name,surname, age, phone});
                                }
                                else
                                {  // Fehlermeldung, wenn die Liste voll ist
                                    Console.WriteLine("Speicherplatz ist Voll");
                                }    
                                break;
                            }
                            case 2: // Alle Personendaten zeigen
                            {
                                foreach (var person in persons)
                                {
                                    Console.WriteLine(string.Join(" ||  ",person));
                                }
                                break;
                            }
                            case 3: // Personen nach bestimmten Alter zeigen
                            {
                                while (true) 
                                { 
                                    Console.WriteLine("Geben Sie bitte Altergrenze Ein");
                                    userInput= Console.ReadLine();
                                    if (CheckInt(userInput))
                                    {
                                        userChoice = int.Parse(userInput);
                                        break;
                                    }
                                }
                                foreach (object[] person in persons)
                                {
                                    if (int.Parse(person[2].ToString()) < userChoice)
                                        {
                                        Console.WriteLine(string.Join(" ||  ", person));
                                    }
                                    
                                }
                                break;
                            }
                        }
                    }
                    else
                    {
                        Console.WriteLine("Geben Sie bitte eine gültige Menüwahl ein");
                    }
                }
                else
                {
                    Console.WriteLine("Geben Sie bitte nur ganze Zahl ein");
                }


            } while (userChoice != 0);
        }

        // Eine Methode, um Menüliste zu erzeugen
        public static void MyList(string[] myArray)
        {
            for (int i = 0; i < myArray.Length; i++)
            {
                Console.WriteLine(myArray[i]);
            }
        }

        // Eine Methode, um Integer zu prüfen
        public static bool CheckInt(string myValue)
        {
            // TryParse versucht die String Wert in Long umzuwandeln 
            return long.TryParse(myValue, out long number);
        }

        // Methode, um Text zu prüfen
        public static bool CheckName(string myValue)
        {
            if(!string.IsNullOrEmpty(myValue) && myValue.All(char.IsLetter))
            {
                return true;
            }
            return false;
        }

        // Methode, um Vorname oder Nachname hinzufügen
        public static string AddNameOrSurname(string userRequest)
        {
            string myValue;
            while(true)
            {
                Console.WriteLine(userRequest);
                myValue = Console.ReadLine();
                if (CheckName(myValue))
                {
                    break;
                }
                else
                {
                    Console.WriteLine("Geben Sie bitte einegültige Name ein (nur Buchstaben)");
                }
            }
            return myValue;
        }

        // Methode, um Telfon oder Alter hinzufügen
        public static long AddPhoneOrAge(string userRequest, int myChoice)
        {
            long number;
            while (true)
            {
                Console.WriteLine(userRequest);
                string userInput = Console.ReadLine();
                if (CheckInt(userInput))
                {
                    number = long.Parse(userInput);
                    if(myChoice == 1 && number > 1 && number < 100)
                    {
                        break;
                    }
                    if(myChoice == 2 && userInput.Length < 14 && userInput.Length > 6)
                    {
                        break;
                    }
                }
            }
            return number;
        }
    }
    
}
