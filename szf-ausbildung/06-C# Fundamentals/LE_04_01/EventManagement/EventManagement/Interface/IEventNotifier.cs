using EventManagement.Models;

namespace EventManagement.Interface
{
    public interface IEventNotifier
    {
        void Notify(Event myEvent, Participant participant);
    }
}
