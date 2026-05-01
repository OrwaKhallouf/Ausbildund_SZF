using System;
using System.IO;
using System.Windows;
using System.Collections.Generic;
using System.Threading.Tasks;
using System.Text.Json;
using NoteManager.Models;

namespace NoteManager.Operations
{
    public class FileManager
    {
        
        private readonly string fileName = "Notes.json";
        // Methode, um Notizen zu speichern
        public async Task SaveNotes(List<Note> notes)
        {
            try
            {
                using (FileStream createStream = File.Create(fileName))
                {           // Ein Objekt (notes) wird in Ziel file asynchron geschrieben
                    await JsonSerializer.SerializeAsync(createStream, notes,
                    new JsonSerializerOptions { WriteIndented = true });
                }           //WriteIndented bestimmt, ob das JSON gut formatiert (mit Einrückungen und Zeilenumbrüchen) geschrieben wird.
            }
            catch (Exception exception)
            {               // Fehlermeldung
                MessageBox.Show($"Fehler Beim Speichern: {exception.Message}", "Fehler", MessageBoxButton.OK);
            }
        }
        // Methode, um Notizen zu laden
        public async Task<List<Note>> LoadNotesFromFile()
        {
            try
            {
                if (File.Exists(fileName))
                {
                    using (FileStream openStream = File.OpenRead(fileName))
                    {           // Asynchron JSON Datei aus einem Stream einlesen und sie in ein Objekt wandeln
                        var notes = await JsonSerializer.DeserializeAsync<List<Note>>(openStream);
                        return notes ?? new List<Note>(); //?? prüft, ob der linke Wert null ist
                    }                                     // Wenn nicht null, wird der linke Wert zurückgegeben.
                }                                         //Wenn null, wird der rechte Wert zurückgegeben.
            }
            catch (Exception exception)
            {                   // Fehlermeldung
                MessageBox.Show($"Fehler Beim Notizenladen: {exception.Message}", "Fehler", MessageBoxButton.OK);
            }
            return new List<Note>();
        }
        
    }
}
