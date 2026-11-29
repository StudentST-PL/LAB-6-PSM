# Laboratorium 6 – Zegar światowy

## Zadanie 1 – Cykl życia aktywności i stos

**Co dzieje się w Logcacie przy przejściu między ekranami i powrocie?**
Po kliknięciu „Pokaż czas” `MainActivity` wywołuje `onPause()`, a następnie uruchamia się `TimeActivity` (`onCreate()` -> `onStart()` -> `onResume()`). Dopiero gdy nowy ekran jest już widoczny, `MainActivity` przechodzi w `onStop()`, ale nie jest niszczona – zostaje w pamięci pod spodem na stosie. Po kliknięciu przycisku Wstecz `TimeActivity` jest zamykana (`onPause()` -> `onStop()` -> `onDestroy()`), a `MainActivity` wraca na wierzch (`onRestart()` -> `onStart()` -> `onResume()`).

**Co dzieje się podczas obrotu ekranu?**
Przy zmianie orientacji ekranu system niszczy bieżącą aktywność (`onPause()` -> `onStop()` -> `onDestroy()`) i tworzy ją od nowa (`onCreate()` -> `onStart()` -> `onResume()`), żeby dopasować widok do nowych wymiarów. Stos aktywności nie zmienia swojej kolejności – na wierzchu zostaje ta sama aktywność, a przekazane strefy z `Intent` oraz zaznaczenia z `rememberSaveable` zostają zachowane.

---

## Zadanie 2 – Strefy czasowe i lokalizacja

**Dlaczego identyfikatory IANA (np. `Europe/Warsaw`) są lepsze niż `UTC+1`?**
Sztywne przesunięcie `UTC+1` nie uwzględnia zmiany czasu na letni i zimowy. Nazwa regionu z bazy IANA zawiera reguły zmian czasu dla danego miejsca, więc system sam wie, kiedy dodać lub odjąć godzinę.

**Dlaczego różnica czasu między Polską a USA zmienia się na kilka tygodni w roku?**
Europa i USA zmieniają czas w inne niedziele. W USA czas letni zaczyna się wcześniej (w drugą niedzielę marca) i kończy później (w pierwszą niedzielę listopada), a w Europie zmiana wypada w ostatnią niedzielę marca i ostatnią niedzielę października. Przez te kilka tygodni różnica między Warszawą a Nowym Jorkiem wynosi 5 godzin zamiast standardowych 6.

**Jak aplikacja dopasowuje format daty i godziny do języka urządzenia?**
Używamy `DateTimeFormatter` z `FormatStyle` (`MEDIUM` dla godziny i `FULL` dla daty) oraz domyślnych ustawień regionalnych telefonu (`Locale.getDefault()`). Dzięki temu na polskim systemie godzina wyświetla się w formacie 24-godzinnym (np. `14:30:05`), a po zmianie języka na angielski (USA) automatycznie zmienia się na format 12-godzinny z `AM/PM` i angielskimi nazwami dni tygodnia.

---

## Zadanie 3 – Odświeżanie zegara co sekundę

**Jak działa tykanie zegara i dlaczego zatrzymuje się w tle?**
Odświeżanie działa w korutynie uruchomionej przez `LaunchedEffect`, wewnątrz której używamy `repeatOnLifecycle(Lifecycle.State.STARTED)`. Pętla pobiera aktualny czas i wylicza opóźnienie do kolejnej pełnej sekundy, żeby zegar się nie rozjeżdżał. Gdy aplikacja schodzi do tła (`onStop()`), `repeatOnLifecycle` automatycznie przerywa pętlę, dzięki czemu aplikacja nie zużywa procesora i baterii, gdy nikt na nią nie patrzy. Po powrocie do aplikacji odświeżanie rusza od nowa.

---

## Zadanie 4 – Jedna aktywność i Navigation 3

**Co zmienia się w Logcacie i na stosie po przejściu na Navigation 3?**
W aplikacji jest teraz tylko jedna aktywność (`MainActivity`), a oba ekrany są zwykłymi funkcjami `@Composable` przełączanymi przez `NavDisplay`. Przy przejściu do zegarów i powrocie przyciskiem Wstecz w Logcacie nie pojawiają się żadne logi z cyklu życia aktywności (`onPause()`, `onStop()` itp.) – zmienia się jedynie zawartość listy `backStack` w pamięci aplikacji.

**Kiedy druga aktywność nadal jest potrzebna?**
Osobna aktywność jest konieczna wtedy, gdy dany ekran ma stanowić niezależny punkt wejścia do aplikacji z zewnątrz – np. po kliknięciu skrótu na pulpicie, po tapnięciu w powiadomienie systemowe albo podczas obsługi akcji z innej aplikacji (np. udostępnianie pliku czy otwarcie linku). Przydaje się też przy trybie Picture-in-Picture (PiP), żeby zmniejszyć do małego okienka tylko jeden konkretny ekran, a nie całą aplikację.
