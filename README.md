# Plant Growth Tracker

A simple console application written in Java to record and monitor the growth of plants. Plant data is saved to a text file, so your records are still there the next time you run the program.

## Features

- Add a plant with an ID, name, initial height and current height
- View all plant records
- Search for a plant by ID
- Calculate the average growth of all plants
- Find the plant with the highest growth
- Save records to a file and load them automatically on startup
- Input checks: duplicate IDs, invalid heights and non-numeric input are handled

## Tech Used

- Java
- OOP (a `PlantRecord` class with fields and methods)
- `ArrayList` for storing records
- File handling (`FileWriter`, `Scanner`) for saving and loading data
- Exception handling

## How to Run

1. Make sure Java (JDK) is installed.
2. Download or clone this repository.
3. Open a terminal in the project folder and run:

```
javac PlantGrowthTracker.java
java PlantGrowthTracker
```

Run the program from the project folder so that `plants.txt` is read from and saved to the same place.

## Menu

```
===== PLANT GROWTH MONITORING SYSTEM =====
1. Add Plant
2. View All Plants
3. Search Plant
4. Calculate Average Growth
5. Find Highest Growth
6. Exit
7. Save Plant Records
```

## Data Format

Plants are stored in `plants.txt`, one plant per line:

```
ID,Name,InitialHeight,CurrentHeight
101,rose,5.0,12.0
```

## Screenshot

![Program running](screenshot.png)

*(Replace `screenshot.png` with the name of your screenshot file after uploading it.)*

## Future Improvements

- Update and delete plant records
- Track growth over multiple dates
- Add a simple GUI

## About

This is a personal project built to practise Java, file handling and OOP concepts.
