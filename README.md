# Java Multithreading Download Manager

A console-based Java application that simulates downloading multiple files simultaneously using multithreading. Each file download runs in a separate thread, demonstrating concurrent execution and thread management in Java.

## Features

- Download multiple files concurrently
- Separate thread for each download
- Displays download progress
- Simulates download delays
- Demonstrates Java multithreading concepts

## Technologies Used

- Java
- Multithreading
- OOP

## Project Structure

```
src/
├── Main.java
├── DownloadTask.java
└── DownloadManager.java
```

## How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com/your-username/Java-Multithreading-Download-Manager.git
   ```

2. Open the project in your preferred Java IDE.

3. Compile and run `Main.java`.

## Sample Output

```text
Downloading File1...
Downloading File2...
Downloading File3...

File1: 100%
File2: 100%
File3: 100%

All downloads completed.
```

## Concepts Used

- Thread Creation
- Thread Lifecycle
- Concurrent Execution
- Synchronization (if implemented)
- Object-Oriented Programming
