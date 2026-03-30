# Electricity Usage & Bill Analyzer

A small Java CLI to track appliances, estimate monthly electricity usage and cost, and show simple energy-saving insights.

## Compile & Run (requires JDK)

From project root (where `src` sits), run:

```powershell
javac -d out src\**\*.java
java -cp out app.Main
```

Data is persisted to `data/saved_appliances.csv` between runs.

## Features
- Add appliances (name, wattage, hours/day)
- View saved appliances
- Monthly bill estimate (30-day month)
- Top power-drainer insight
- Save & load CSV data

Feel free to ask me to add tests, packaging (Jar), or enhancements like unit selection, better insights, or a TUI.
