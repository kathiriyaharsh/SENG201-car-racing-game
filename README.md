# Cross Country Car Racing Game - SENG201 Project
A Java-based game where players buy and maintain cars to enter races and earn prize money over a racing season.


## Author
- Harsh Kathiriya

## Getting Started

### Prerequisites
- JDK >= 21
- Gradle

## Building and Running the Game

### Option 1: Using the Terminal
1. **Clone the repository**
   ```
   git clone https://eng-git.canterbury.ac.nz/hka104/seng_201.git
   cd seng_201
   ```

2. **Build the project**

   Using Gradle:
   ```
   ./gradlew build
   ```

3. **Run the application**

   Using Gradle wrapper:
   ```
   ./gradlew run
   ```

### Option 2: Importing into IntelliJ IDEA


1. **Open IntelliJ IDEA**
   <br></br>
2. **Click on Clone Repository**
   <br></br>
3. **Clone the repository**
   ```
   https://eng-git.canterbury.ac.nz/hka104/seng_201.git
   ```
4. **Run the application**
   - Open terminal in IntelliJ (Alt + F12)
   - Run `./gradlew run` to run the app.
     <br></br>
     Alternatively:
   - Locate the App class (in `src/main/java/App`)
   - Right-click on the App class file
   - Select `Run 'App.main()'`

## Build and Run Jar
1. Open a command line interface inside the project directory and run `./gradlew jar` to create a packaged Jar.
2. The Jar file is located at build/libs/hka104_CrossCountryRacingGame.jar. Navigate to the build/libs/ directory
3. Run the command `java -jar hka104_CrossCountryRacingGame.jar` to open the application.

## Run Tests
1. Open a command line interface inside the project directory and run `./gradlew test` to run the tests.
2. Test results should be printed to the command line

