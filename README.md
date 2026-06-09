# Rezerwacja Wizyty

Aplikacja Android demonstrująca przekazywanie danych między aktywnościami oraz odbieranie wyników. Projekt stworzony na potrzeby zadania zaliczeniowego.

## Temat: Rezerwacja wizyty

### Główne funkcjonalności
- **Formularz w MainActivity:**
  - `EditText`: Imię i nazwisko
  - `EditText`: Data wizyty (z klawiaturą typu date)
  - `CheckBox`: Wybór dodatkowej opcji (Usługa VIP)
  - Walidacja danych (wymagane pola tekstowe)
  - Przycisk przenoszący do podsumowania, przekazujący dane przez `Intent.putExtra()`

- **Podsumowanie w SummaryActivity:**
  - Odczyt danych przez `getIntent().get...Extra()`
  - Wyświetlenie przekazanych wartości (Imię, Data, Status VIP)
  - Dwa przyciski: **✅ Potwierdź** i **❌ Anuluj**
  - Zwrócenie odpowiedniego wyniku (`RESULT_OK` / `RESULT_CANCELED`) przez `setResult()` i zakończenie (`finish()`)

- **Odbiór wyniku:**
  - Odbiór powrotny w `MainActivity` z wykorzystaniem `ActivityResultLauncher`
  - Wyskakujący komunikat `Toast` informujący o statusie potwierdzenia rezerwacji

### Technologie
- Java
- Android SDK
- Minimum SDK 24 (zgodnie ze standardem Android Studio)

### Kompilacja i uruchomienie
Aby uruchomić aplikację:
1. Otwórz projekt w Android Studio.
2. Zbuduj i uruchom za pomocą przycisku **Run** (`Shift + F10`) na emulatorze lub podłączonym urządzeniu Android.
