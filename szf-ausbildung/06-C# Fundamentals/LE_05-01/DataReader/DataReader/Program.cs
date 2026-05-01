using System;
using System.Threading.Tasks;


namespace DataReader
{
    internal class Program
    {
        static async Task Main(string[] args)
        {
            string[] menuListItems = { "Datei mit Progress Einlesen",
                "  -1- Datei Erstellen und einlesen",
                "  -0- Programm beenden" };
            int userChoice = -1;
            string userInput;
            do
            {
                Operation.MyList(menuListItems);
                while (true)
                {
                    userInput = Console.ReadLine();
                    if (Operation.CheckInt(userInput))
                    {
                        userChoice = int.Parse(userInput);
                        break;
                    }
                }
                if (userChoice == 1)
                {
                    await Operation.CreateTestFileAsync();
                    await Operation.ReadFileWithProgressAsync();
                }
                else Console.WriteLine("Drücken Sie bitte 1 oder 0\n");

            } while (userChoice != 0);




        }
    }
}
