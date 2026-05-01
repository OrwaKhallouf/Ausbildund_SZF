using EventManagement.Interface;
using EventManagement.Models;

using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace EventManagement.Operations
{
    class EmailNotifier : IEventNotifier
    {
        public void Notify(Event myEvent, Participant participant)
        {
            Console.WriteLine($"E-Mail an {participant.Email}: Einladung zu {myEvent.Name}");
        }   

        
    }
}
