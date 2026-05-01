using EventManagement.Models;
using EventManagement.Operations;
using System;

namespace EventManagement
{
    internal class Program
    {
        static void Main(string[] args)
        {
            string[] menuListItems = { "  -1- Veranstaltung Hinzufügen",
                "  -2- Teilnehmer*in Hinzufügen",
                "  -0- Programm beenden" };
            string userInput;
            int userChoice = -1;
            string eventName, eventDate, eventPlace;
            string name, email;
            EventManager myEventManager = null;
            do
            {
                EventManager.MyList(menuListItems); // Meine Methode aufrufen
                while (true)
                {
                    userInput = Console.ReadLine();
                    if (Validity.CheckInt(userInput))
                    {
                        userChoice = int.Parse(userInput);
                        break;
                    }
                }
                if (userChoice >= 0 && userChoice <= 2)
                { // Benutzer Wahl switchen
                    switch (userChoice)
                    {
                        case 1:
                            // Veranstaltung hinzufügen
                            eventName = EventManager.AddValue(1, "Geben Sie bitte Veranstaltungsname ein\n");
                            eventDate = EventManager.AddValue(2, "Geben Sie bitte Veranstaltungsdatum in Form (tt.mm.jjjj) ein\n");
                            eventPlace = EventManager.AddValue(1, "Geben Sie bitte Veranstaltungsort ein\n");
                            Event myEvent = new Event(eventName, eventDate, eventPlace);
                            EmailNotifier notifier = new EmailNotifier();
                            myEventManager = new EventManager(myEvent, notifier);
                            break;

                        case 2:
                            // Teilnehmer*in hinzufügen (nur wenn eine Veranstaltung existiert)
                            if (myEventManager == null)
                            {
                                Console.WriteLine("Bitte zuerst eine Veranstaltung hinzufügen.");
                                break;
                            }
                            name = EventManager.AddValue(1, "Geben Sie bitte Teilnehmer*in Name ein\n");
                            email = EventManager.AddValue(3, "Geben Sie bitte Teilnehmer*in E-Mail Adresse ein\n");

                            // Lambda Expression
                            myEventManager.ParticipantAdded += (sender, participant) =>
                            {
                                Console.WriteLine($"Neu Teilnehmer*in hinzugefügt : {participant.Name}");
                            };
                            Participant myParticipant = new Participant(name, email);
                            myEventManager.AddParticipant(myParticipant);
                            break;
                    }

                }
            } while (userChoice != 0);
        }
    }
}
