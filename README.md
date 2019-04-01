# edibuls

A Java Swing desktop app for managing school classes and students, with Excel import/export for class rosters.

**Stack:** Java, Swing, Eclipse WindowBuilder

## What this is

A desktop application for organizing classes and student rosters: create and manage classes, add students, and import or export each class's roster to Excel. Built with Java Swing, laid out with Eclipse's WindowBuilder GUI designer (MigLayout/GroupLayout).

## Quickstart

```text
Open in Eclipse (File > Import > Existing Projects into Workspace).
Run Edibul.java as a Java Application.
```

## How it works

`Edibul.java` is the main application window with a card-based navigation layout. `Class_manger.java` handles per-class views and the Excel import/export actions. `Classes_Manager.java` is a small helper class.

## Result

A working desktop CRUD app for class and student management, with functioning Excel import/export per class.

## Limitations

This is early work (2019), built entirely with Swing's drag-and-drop designer rather than hand-structured UI code, so the layout code is verbose and generated rather than clean. There's no automated test coverage and no packaged build (Maven/Gradle), it's an Eclipse project as originally built.

## Links

- [Full write-up / case study](#)
