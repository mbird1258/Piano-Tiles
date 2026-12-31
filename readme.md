

https://github.com/user-attachments/assets/e276c117-f988-46bf-b4f7-f82630e5a231

# Piano Tiles

Rhythm game built in Java with libGDX, inspired by the phone game that goes by the same name.

## Run

run `./gradlew run --args "[name] [scorerInd] [healthBarInd]"` from the folder

Requires JDK 25

### Adding songs

Audio: `src/main/assets/songs/[name].wav`

Beatmap: `src/main/assets/songs/[name].csv`

## Design principles

### Unit tests

Unit tests cover the behavior of lowest-level, 'worker' classes, establishing clear behavior that all worker classes of a set type (ex. notes or health rules) should follow. These tests don't rely on external classes except where strictly necessary, meaning that the behavior of a worker class purely belongs to itself. This improves modularity by ensuring new implementations of interfaces or abstract classes fulfill every role they're meant to fulfill, allowing one worker class to be easily swapped out for another.

### Abstraction and polymorphism

`Note` is an `abstract sealed` class that gets extended by `ShortNote` and `LongNote`, allowing outside code to interface with all notes without needing to know which it is dealing with, even though the underlying classes have different behaviour.

`Scorer` is an interface that allows for any amount of new scorers to be made without needing to modify existing code (other than a few lines). The same goes for `HealthBar`, which governs health increase/decrease and death rules.

### Encapsulation/access control

Fields are all `private final` if possible, with access strictly restricted to getter functions.

Data is stored in immutable records where possible, and a defensive copy is made of `beatmap` to unlink the backend's changes to each note's internal state from what the frontend sees.

### SOLID

**Single responsibility:** At the bottom level, each class only has a single role holding logic, such as how a note is scored or the exact scoring function to use for it. Everything above that is an orchestrator class, choosing when to call worker classes, aggregating their results, and exposing only the useful information to any higher level orchestrator classes.

**Open/Closed:** New classes, such as new note types or new health rules, have corresponding interfaces that they can implement, giving them a template to follow and requiring minimal change in the codebase to incorporate them.

**Liskov substitution:** Any health bar or note type works where the overarching `HealthBar` or `Note` is expected, with basic behaviour enforced in the input and return type of methods, as well as in the unit tests.

**Interface segregation:** No class is forced to have any methods it doesn't use as a result of implementing an interface.

**Dependency inversion:** Orchestrator classes all work against worker interfaces rather than discrete worker classes, with actual, discrete worker classes defined in the highest level orchestrator class `Engine` (whose role is to parse the command lane arguments and initialize the backend and frontend with the correct worker classes) or in the beatmap .csv file.
