using System.Windows;
using System.Collections.Generic;
using System.Windows.Controls;
using NoteManager.Models;

namespace NoteManager.Operations
{
    internal class LayoutManager
    {
        private readonly ListBox _listBox;
        public LayoutManager(ListBox listBox)
        {
            _listBox = listBox;
        }
        // Methode, um Listbox Inhalt zu aktualisieren
        public void RefreshList(List<Note> notes)
        {
            _listBox.Items.Clear();
            for (int i = 0; i < notes.Count; i++)
            {
                var item = new ListBoxItem
                {
                    Content = new TextBlock
                    {
                        Text = $"{i + 1}. {notes[i].Title.ToUpper()}:\n{notes[i].Description}",
                        TextWrapping = TextWrapping.Wrap
                    }
                };
                _listBox.Items.Add(item);
            }
        }
       
    }
}
