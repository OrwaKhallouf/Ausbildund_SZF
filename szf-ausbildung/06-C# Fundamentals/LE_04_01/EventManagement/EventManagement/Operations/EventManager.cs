using EventManagement.Models;
using EventManagement.Interface;
using System.Collections.Generic;

using System;


namespace EventManagement.Operations
{
    class EventManager
    {
        public Event Event { get; set; }
        public List<Participant> participants { get; set; } = new List<Participant>();
        private IEventNotifier notifier;

        public EventManager(Event myEvent, IEventNotifier notifier)
        {
            Event = myEvent;
            this.notifier = notifier;
        }
        // Delegate Difinieren
        public delegate void ParticipantAddedHandler(object sender, Participant participant);
        // Event difinieren
        public event ParticipantAddedHandler ParticipantAdded;
        // Methide , um Teilnehmer*innen hinzufügen
        public void AddParticipant(Participant participant)
        {
            participants.Add(participant);
            ParticipantAdded?.Invoke(this, participant);// Event auslösen
            notifier.Notify(Event, participant);        // Benachrichtigung schicken
        }

        // Eine Methode, um Menüliste zu erzeugen
        public static void MyList(string[] myArray)
        {
            for (int i = 0; i < myArray.Length; i++)
            {
                Console.WriteLine(myArray[i]);
            }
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
                        Console.WriteLine("Geben Sie bitte eine Zahl zwischen 1 und {0} ein\n", myValue);
                    }
                }
                else
                {
                    Console.WriteLine("Bitte nur ganze Zahl eingeben\n");
                }
            }
            return inputInt;
        }
        public static string AddValue(int myChoice,string userRequest)
        {
            string userInput;
            while (true)
            {
                Console.WriteLine(userRequest);
                userInput = Console.ReadLine();
                switch (myChoice)
                {
                    case 1:
                        if (Validity.CheckText(userInput)) return userInput;
                        break;
                    case 2:
                        if (Validity.CheckDate(userInput)) return userInput;
                        break;
                    case 3:
                        if (Validity.CheckEmail(userInput)) return userInput;
                        break;
                }
            }
        }
    }
}
