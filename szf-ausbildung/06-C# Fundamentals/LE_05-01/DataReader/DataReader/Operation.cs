using System;
using System.IO;
using System.Collections.Generic;
using System.Threading.Tasks;

namespace DataReader
{
    class Operation
    {
        public static async Task CreateTestFileAsync()      //Die Methode ist public und static und gibt einen Task zurück
        {
            string fileName = "test.txt";
            if (!File.Exists(fileName))                     //Prüfung, ob die Datei bereits existiert
            {
                try
                {   //Der using-Block stellt sicher, dass der StreamWriter nach dem Schreiben freigegeben wird.
                    using (StreamWriter writer = new StreamWriter(fileName))
                    {
                        for (int i = 1; i < 10000; i++)
                        {   // await sorgt, dass der Schreibvorgang für jede Zeile abgeschlossen wird
                            await writer.WriteLineAsync($"Zeile{i}: Beispieltext für die asynchrone Programmieren in C#.");
                        }
                    }
                    Console.WriteLine("Datei wurde erfolgreich erstellt");
                }
                catch (Exception exeption)
                {
                    Console.WriteLine($"Fehler beim Erstellen der Datei:{exeption.Message}");
                }
            }
        }
        // Eine Methode, um eine Datei asynchron einzulesen und gleichzeitig eine Fortschrittsanzeige („Datei wird geladen …“) anzuzeigen
        public static async Task ReadFileWithProgressAsync()
        {
            string fileName = "test.txt"; // Datei Name difinieren
            try
            {
                if (!File.Exists(fileName)) ////Prüfung, ob die Datei bereits existiert
                {
                    throw new FileNotFoundException($"Die Datei {fileName} wurde nnicht gefunden");
                }
                Console.WriteLine("Start");
                await Task.Delay(500);          //500 ms Pause
                Task<string[]> fileReadingTask = ReadFileAsync(fileName);           //Die Datei wird über ReadFileAsync() asynchron eingelesen 
                Task progressTask = ShowProgress(fileReadingTask);                  //Gleichzeitig wird die Methode ShowProgress() gestartet
                await Task.WhenAll(fileReadingTask,progressTask);                   //wartet, bis beide Tasks abgeschlossen sind
                string[] fileContent = await fileReadingTask;                       // alle Zeilen (string[]) übernehmen.
                Console.WriteLine("Datei erfolgreich eingelesen");
                await Task.Delay(1000);         // 1000 ms Pause
                DisplayFileContent(fileContent);                                    // Dateiinhalt zeigen

            }
            catch (FileNotFoundException exeption)              //Datei existiert nicht.
            {
                Console.WriteLine($"Datei Fehler: {exeption.Message}");
            }
            catch (DirectoryNotFoundException exeption)         //Ordner nicht vorhanden.
            {
                Console.WriteLine($"Verzeichnis Fehler: {exeption.Message}");
            }
            catch(PathTooLongException exeption)                //Pfad zu lang
            {
                Console.WriteLine($"Pfad zu lang: {exeption.Message}");
            }
            catch (Exception exeption)
            {
                Console.WriteLine($"Fehler: {exeption.Message}");
            }
        }
        // Eine Methode, um Menüliste zu erzeugen
        public static void MyList(string[] myArray)
        {
            for (int i = 0; i < myArray.Length; i++)
            {
                Console.WriteLine(myArray[i]);
            }
        }
        public static async Task<string[]> ReadFileAsync(string fileName)
        {
            var lines = new List<string>();
            using (StreamReader reader = new StreamReader(fileName))        //Datei nach dem Lesen korrekt geschlossen wird
            {
                string line;
                while ((line = await reader.ReadLineAsync()) != null)       // Schleife wird mit ReadLineAsync() jede Zeile einzeln asynchron gelesen
                {
                    lines.Add(line);
                }
            }
            return lines.ToArray();
        }
        // Methode um, alle 500 ms Meldung zu zeigen
        public static async Task ShowProgress(Task fileTask)
        {
            while (!fileTask.IsCompleted)
            {
                Console.WriteLine("Datei wird geladen ... !");
                await Task.Delay(500);
            }
        }
        // Methode um, Inhalt zu zeigen
        public static void DisplayFileContent(string[] content)
        {
            if(content.Length > 0)
            {
                Console.WriteLine("Erste 5 Zeilen:");
                for (int i = 0; i < content.Length; i++)
                {
                    Console.WriteLine(content[i]);
                }
            }
            else
            {
                Console.WriteLine("Die Datei ist leer\n");
            }
            
        }

        // Eine Methode, um Integer zu prüfen
        public static bool CheckInt(string myValue)
        {
            // TryParse versucht die String Wert in Integer umzuwandeln 
            if (int.TryParse(myValue, out _)) return true;
            else Console.WriteLine("Geben Sie bitte nur ganze Zahl ein\n");
            return false;
        }
    }
}
