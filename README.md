# MP3 Fast-Copy Utility
A lightweight Java command-line tool designed to copy large files, such as MP3s, using the modern **java.nio** package for optimized performance.

## 📂 Project Structure
The project is split into two classes to separate the User Interface from the File Logic:
- `Main.java` : Handles user interaction, collects file paths via `Scanner`, and converts raw text into `Path` objects.
- `copyFiles.java`: Contains the core logic for the file transfer using `StandardCopyOption`.

## 🛠️ How It Works

### 1. Path Handling
The program uses `input.nextLine()` to ensure that file names with spaces (very common in music libraries) are captured entirely. It then utilizes the `Paths.get()` method:

````
Path sourcePath = Paths.get(sourceString);
````

This converts a simple String into a structured `Path` object that is compatible with modern Java file utilities.

### 2. Optimized Copying
The `copyFile` method uses the `REPLACE_EXISTING` option. This ensures that if a file with the same name already exists at the destination, it is overwritten rather than throwing an error.

### 3. Error Resilience 
The code is wrapped in a `try-catch` block. This prevents the application from crashing if:
* The source file is not found.
* The destination path is read-only.
* The disk is full.

## 📋 Usage

### 1. Compile the files:

````
javac Main.java copyFiles.java
````

### 2. Run the application:

````
java Main
````

### 3. Input the paths:
* Source: `C:\Music\source.mp3`
* Destination: `D:\Backups\destination.mp3`

**Note: Ensure you have Java 7 or higher installed to support the java.nio.file package features used in this project.**