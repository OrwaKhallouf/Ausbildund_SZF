using System.Collections.Generic;
using System.Threading.Tasks;
using System.Windows;
using NoteManager.Operations;
using NoteManager.Models;

namespace NoteManager
{
    /// <summary>
    /// Interaction logic for MainWindow.xaml
    /// </summary>
    public partial class MainWindow : Window
    {
        private List<Note> notes = new List<Note>();        // Liste, um alle Notizen zu speichern
        private readonly FileManager fileManager = new FileManager();
        private LayoutManager layoutManager;
        public MainWindow()
        {
            InitializeComponent();                          // GUI zusammenbauen
            layoutManager = new LayoutManager(txtOutput);
            _ = LoadNotesAsync();                           // Gespeicherten Notizen aus der Datei laden
        }
        public async Task LoadNotesAsync()
        {
            notes = await fileManager.LoadNotesFromFile();  //Notizen aus file einlesen
            await Task.Delay(1500);                         // Halbe Sekunde warten
            layoutManager.RefreshList(notes);               //alle geladenen Notizen in der ListBox zeigen
        }

        public async void Add_Click(object sender, RoutedEventArgs e)
        {                                                   // Titel und Inhalt aus den Textboxen einlesen
            string title = txtNoteTitle.Text.Trim();
            string description = txtNoteContent.Text.Trim();
                                                            // Prüfen, ob beide nicht leer sind
            if (!string.IsNullOrWhiteSpace(title) && !string.IsNullOrEmpty(description))
            {                                               // Eine Notiz mit den eingelesenen Werten erstellen
                Note note = new Note(title, description);
                notes.Add(note);
                await Task.Delay(1500);                     // 1 Sekunde warten
                layoutManager.RefreshList(notes);           // Daten im Listbox Aktualisieren
                txtNoteTitle.Clear();
                txtNoteContent.Clear();                     // Textfelder entleeren
                await fileManager.SaveNotes(notes);         // Notiz in die Datei speichern
            }                                               // Fehlermeldung
            else MessageBox.Show("Titel und Beschreibung dürfen nicht leer sein", "Fehler", MessageBoxButton.OK, MessageBoxImage.Error);
        }

        public async void Delete_Click(object sender, RoutedEventArgs e)
        {
            if (txtOutput.SelectedIndex != -1)              // Prüfen, ob eine Notiz in der ListBox ausgewählt ist
            {                                               // Fragt den Benutzer, ob er sie wirklich löschen möchte
                MessageBoxResult result = MessageBox.Show("Möchten Sie wirklich die ausgewählte Notiz löschen", "Notiz löschen", MessageBoxButton.YesNo,MessageBoxImage.Question);
                if (result == MessageBoxResult.Yes)
                {                                           // Benutzer Antwort Prüfen und Notiz von der Liste Löschen, wenn die Antwort Ja ist 
                    notes.RemoveAt(txtOutput.SelectedIndex);
                    await Task.Delay(1500);
                    layoutManager.RefreshList(notes);       // Daten im Listbox Aktualisieren
                    await fileManager.SaveNotes(notes);     // Liste nach dem Löschen wieder speichern
                }
            }                                               // Fehlermeldung
            else MessageBox.Show("Wählen Sie bitte eine Notiz zu löschen", "Notiz löschen", MessageBoxButton.OK,MessageBoxImage.Error);
        }

        public async void DeleteAll_Click(object sender, RoutedEventArgs e)
        {
            if (notes.Count != 0)
            {                                               // Fragt den Benutzer, ob er sie wirklich löschen möchte
                MessageBoxResult result = MessageBox.Show("Möchten Sie wirklich alle Notizen löschen", "Alle Notizen löschen", MessageBoxButton.YesNo, MessageBoxImage.Question);
                if (result == MessageBoxResult.Yes)
                {                                           // Benutzer Antwort Prüfen und Liste entleeren, wenn die Antwort Ja ist
                    notes.Clear();
                    await Task.Delay(1500);
                    layoutManager.RefreshList(notes);       // Daten im Listbox Aktualisieren
                    await fileManager.SaveNotes(notes);     //Leere Liste nach dem Löschen wieder speichern
                }
            }
            else MessageBox.Show("Es gibt keine Notizen zu löschen", "Fehler", MessageBoxButton.OK,MessageBoxImage.Error);
            
        }

    }
}
