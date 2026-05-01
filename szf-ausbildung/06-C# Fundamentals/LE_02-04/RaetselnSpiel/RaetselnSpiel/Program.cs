using System;
using System.Collections.Generic;

namespace RaetselnSpiel
{
    internal class Program
    {
        static void Main(string[] args)
        {
            string[] menuItems = {
                "               ___  Wilkommen bei Rätseln Spiel  ___",
                "   Sie Werden verschidene Rätsels lösen",
                "   Bei jede richtige Lösung erhalten Sie zwei pluspunke und bei jede falsche Lösung einen Minuspunkt",
                " ",
                "   ___  Wählen Sie bitte Rätselart ein ___",
                "       -1- Mathematische Rätseln",
                "       -2- Logische Rätseln",
                "       -0- Spiel beenden" };

            List<(string question, int solution)> puzzelItems = new List<(string, int)>
            {
                ("Vier Personen (1, 2, 7, 12 Minuten) müssen über eine Brücke bei Nacht.\n" +
                " Max 2 Personen gleichzeitig, Lampe nötig. Wie schaffen sie es in 17 Minuten?\n" +
                    "-1)    1 + 2, 1 zurück, 7 + 12, 2 zurück, 1 + 2\n" +
                    "-2)    1 + 12, 1 zurück, 1 + 7, 1 zurück, 1 + 2\n" +
                    "-3)    1 + 2, 2 zurück, 7 + 12, 1 zurück, 1 + 2\n" +
                    "-4)    1 + 7, 1 zurück, 1 + 12, 1 zurück, 1 + 2\n", 1),
                ("Monty Hall: Du wählst Tür A. Moderator öffnet eine andere Tür mit einer Ziege. Solltest du wechseln?\n" +
                    "-1)    Nein, bleibt bei 1/3 Chance\n"+
                    "-2)    Ja, Wechsel erhöht Gewinnchance auf 2 / 3\n"+
                    "-3)    Egal, Chance ist immer 50 / 50\n"+
                    "-4)    Nur wenn Moderator vertraulich ist\n",2),
                ("Fuchs, Gans, Körner: Was ist die korrekte Reihenfolge (verkürzt)?\n"+
                    "-1)    Gans rüber, Gans zurück, Fuchs rüber, Körner rüber, Gans rüber\n"+
                    "-2)    Gans rüber, Fuchs rüber, Gans zurück, Körner rüber, Gans rüber\n"+
                    "-3)    Fuchs rüber, Gans rüber, Fuchs zurück, Körner rüber, Gans rüber\n"+
                    "-4)    Körner rüber, Gans rüber, Fuchs rüber, Gans zurück, Körner rüber\n",2),
                ("Zwei Türen, zwei Wächter (einer lügt, einer sagt Wahrheit).\n" +
                "Du darfst eine Frage an einen Wächter stellen, um die sichere Tür zu finden. Welche Frage?\n"+
                    "-1)    Ist links die richtige Tür ?\n"+
                    "-2)    Ist rechts nicht die richtige Tür?\n"+
                    "-3)    Würdest du lügen, wenn ich frage ob links richtig ist ?\n"+
                    "-4)    Wenn ich den anderen frage, würde der die linke Tür empfehlen?\n",4),
                ("Drei Personen bekommen je einen Hut aus 2 schwarzen und 1 weiß (zufällig).\n" +
                " Wer kann sicher seine eigene Farbe sagen, wenn alle sehen? (klassische Variante)\n"+
                    "-1)     Der, der zwei schwarze sieht\n"+
                    "-2)    Der, der zwei weiße sieht\n"+
                    "-3)    Keiner kann sicher etwas sagen\n"+
                    "-4)    Alle können sofort ihre Farbe sagen\n",1),
                ("Wenn du drei Schalter hast, die ein/aus sein können, wie viele unterschiedliche Zustände gibt es?\n"+
                    "-1)    3 Zustände\n"+
                    "-2)    6 Zustände\n"+
                    "-3)     8 Zustände\n"+
                    "-4)    9 Zustände\n",3)
            };
            // Lokale Variablen für gesamte Programm
            int userChoice = -1, pointCounter = 0, userAnswer = 0;
            string userInput;
            Random rand = new Random();
            do {
                MyList(menuItems);            //Methode aufrufen um, die Menüliste zu erzeugen
                userInput = Console.ReadLine();
                if (!string.IsNullOrEmpty(userInput) && CheckInt(userInput))  //prüfen ob, die Eingabe nicht leer und ganze Zahl ist
                {
                    userChoice = int.Parse(userInput);   // Die Eingabe von String in Integer umwandeln
                    if (userChoice >= 0 && userChoice <= 2)
                    {
                        switch (userChoice)     // Die Eingabe switchen
                        {
                            case 1:             // Mathematische Rätseln
                            {                   // Mathematische Rätseln Variablen 
                                int firstNumber = rand.Next(1, 31);
                                int SecoundNumber = rand.Next(1, 31);
                                int result = 0;
                                string[] operatoren = { "+", "-", "*", "/" };
                                string oper = operatoren[rand.Next(operatoren.Length)];
                                
                                switch (oper) { 
                                    case "+": result = firstNumber + SecoundNumber; break;
                                    case "-": result = firstNumber - SecoundNumber; break;
                                    case "*": result = firstNumber * SecoundNumber; break;
                                    case "/":
                                        // Division durch 0 verhindern und Double Ergebnis vermeiden
                                        while (SecoundNumber == 0 || firstNumber % SecoundNumber != 0) SecoundNumber = rand.Next(1, 51);
                                        result = firstNumber / SecoundNumber;
                                        break;
                                }
                                Console.WriteLine("     {0}  {1}  {2}  = ?      " +
                                    "   Geben Sie die richtige Anwort ein", firstNumber, oper, SecoundNumber);
                                userInput = Console.ReadLine();
                                // Benutzer Eingabe validieren
                                if (CheckInt(userInput)){
                                    userAnswer = int.Parse(userInput);
                                }else {
                                        MyMessage(2);
                                    }
                                // Die Eingabe prüfen und die Punkte anpassen
                                if (userAnswer == result){
                                    pointCounter = pointCounter + 2;
                                    MyMessage(3);
                                }
                                else {
                                        pointCounter = pointCounter - 1;
                                        MyMessage(4);
                                }
                            }
                            break;
                            case 2:         // Logische Rätseln
                            {
                                var puzzel = puzzelItems[rand.Next(puzzelItems.Count)];
                                Console.WriteLine(puzzel.question);
                                userInput = Console.ReadLine();
                                if (CheckInt(userInput))
                                { // Die Eingabe prüfen und die Punkte anpassen
                                    userAnswer = int.Parse(userInput);
                                    if(userAnswer >=1 && userAnswer <= 4)
                                    {
                                        if (userAnswer == puzzel.solution) 
                                        {
                                            pointCounter = pointCounter + 2;
                                                MyMessage(3);
                                            }
                                        else
                                        {
                                            pointCounter = pointCounter - 1;
                                                MyMessage(4);
                                            }
                                    }
                                    else
                                    {
                                            MyMessage(1);
                                        }
                                }
                                else
                                {
                                        MyMessage(2);
                                    }
                            }
                            break;
                        }
                    }
                    else
                    {
                        MyMessage(1);
                    }
                }
                else
                {
                    MyMessage(2);
                }
                Console.WriteLine("Sie haben ( {0} ) Punkte",pointCounter);
            } while(userChoice != 0);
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
            // TryParse versucht die String Wert in Integer umzuwandeln 
            return int.TryParse(myValue, out int number);
        }
        // Methode, um Meldungen zu zeigen
        public static void MyMessage(int myChoice)
        {
            string[] messages = {"Geben Sie bitte eine gültige Menüwahl ein",
                "Geben Sie bitte nur ganze Zahl ein",
                "Richtig Sie erhalten zwei Punkte",
                "Falsch Sie verlieren einen Punk"};
            switch (myChoice)
            {
                case 1: Console.WriteLine(messages[0]); break;
                case 2: Console.WriteLine(messages[1]); break;
                case 3: Console.WriteLine(messages[2]); break;
                case 4: Console.WriteLine(messages[3]); break;
            }
        }
        
    }
}
