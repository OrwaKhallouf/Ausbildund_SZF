import re
from datetime import datetime, date

class Validity:
    @staticmethod
    def is_valide(my_input,pattern_position):                                # Eine Funktion, um Eingaben zu prüfen
        pattern = [r"^\s*[A-Za-zäöüÄÖÜß\s]{1,}\s*$",
                   r"^\s*([A-Za-zäöüÄÖÜß\s]+)\s+(\d+[A-Za-z]?)\s*,\s*(\d{4})\s+([A-Za-zäöüÄÖÜß\s]+)\s*$",
                   r"^\+?\d{8,19}$",                                         # Regex Liste für erlaubte zeichen
                   r"^(?!.*\.\.)(?!\.)(?!.*\.$)[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$",
                   r"^\d{5,15}$"]
        match_ = re.fullmatch(pattern[pattern_position],my_input)            # Die Eingabe mit dem regex vergleichen
        if match_:
            return True
        else:
            print("Ungültige Eingabe")
            return False

    @staticmethod
    def is_valide_date(my_date):
        try:
            if isinstance(my_date, date):
                return my_date < date.today()
            elif isinstance(my_date, str):
                try:
                    parsed = datetime.strptime(my_date, "%d.%m.%Y").date()
                except ValueError:
                    # Versuche ISO-Format (von HTML-Input)
                    parsed = datetime.strptime(my_date, "%Y-%m-%d").date()
                return parsed < date.today()
            else:
                return False
        except Exception as e:
            print("Fehler in is_valide_date:", e)
            return False