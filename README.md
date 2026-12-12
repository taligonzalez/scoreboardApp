# TAMU-CSCE-314 Programming Languages Scoreboard App Final Project


## Description
Scoreboard app for TAMU CSCE 314 Final Project


This program is a scoreboard application that uses Model-View-Controller (MVC) design, SceneBuilder FXML view, and CSS styling.
This application is meant to simulate a sports scoreboard (e.g American football) and the Model-View-Controller design process is
implemented by having the model be the backend of the application that handles the logic via score/last action tracking and input
handling, the view be the user interface which includes the SceneBuilder FXML file and the CSS stylesheet, and the controller connects
the model and the view together.

## Installation
- [Java Installation Link](https://www.oracle.com/java/technologies/downloads/)
- [JavaFX Installation Link](https://www.oracle.com/java/technologies/downloads/javafx/)
- [SceneBuilder Installation Link](https://gluonhq.com/products/scene-builder/)

### Technology Requirements
- JDK 17+
- JavaFX 17+
- VSCode or IDE of choice (VSCode recommended)
- Extension Pack for Java (VSCode extension) from Microsoft

Runs with the Play or Run Java button


## Tech Stack
- Java
- JavaFX
- SceneBuilder
- CSS

## Repository Contents
> [!NOTE]
> Under Construction

## Model API Summary
### SET TEAMS
This function sets the 2 team names for Home and Away. There is an internal function that changes the profile pictures to the A&M or
TU logo if Aggies or Longhorns, ignoring case, is entered in the Home or Away text fields.

### POINTS
Depending on the button clicked and the team selected, the points buttons will add the score listed to the team selected and display it
on the scoreboard. Home is the default team selected. Points cannot be added until both team names have been set and the SET TEAMS button
has been pushed.

### LAST ACTION
This function displays the team name, points added and the last action that occcured. 

### UNDO
This function undoes the last action, subtracts the points from the score, and displays the new score.

### CLEAR
This function clears the score and the last action panel. This function does not clear the team names.


## Model API Unit Tests
Uses the technology requirements listed above. Run the file ScoreBoardTests.java through the Run button in VSCode to test the Model API.

## Limitations
No limitations have been seen when debugging and testing occured.
