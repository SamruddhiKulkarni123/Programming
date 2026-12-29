# Concurrent FTP Server in Java

A multithreaded file transfer application built with Java sockets. One server handles several clients at the same time, and each client can list, upload, download and manage files from the command line.

> **Note:** This project uses its own simple command protocol over TCP. It is inspired by FTP but does not implement the standard FTP protocol, so it does not work with FTP clients such as FileZilla.

## Features

- Handles multiple clients concurrently, with one thread per client
- Uploads and downloads files of any type as raw bytes, in 1 KB chunks
- Checks whether a file exists and shows its size and details
- Renames and deletes files on the server

## Tech Stack

- Java 8 or later
- `java.net` (`ServerSocket`, `Socket`)
- `java.io` (data and file streams)
- Multithreading (`Thread` with a lambda expression)

## Project Structure

```
.
├── Server/
│   └── Server.java    # Accepts connections and executes client commands
├── Client/
│   └── Client.java    # Command line client
└── README.md
```

## How It Works

1. The server listens on port `9000`.
2. For every client that connects, the server starts a new thread.
3. The client sends a text command, and the server replies on the same connection.
4. For file transfers, the file size is sent first, followed by the file's bytes.

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/SamruddhiKulkarni123/Programming.git
cd Programming/Java_Programming/CompetitiveProgramming/Projects/Concurrent_FTP_Server
```

### 2. Start the server

Open a terminal in the project folder:

```bash
cd Server
javac Server.java
java Server
```

### 3. Start the client

Open a second terminal in the project folder:

```bash
cd Client
javac Client.java
java Client
```

To connect more clients, open another terminal and run `java Client` from the `Client` folder.

Files on the server are stored in the `Server` folder. Downloads are saved in the `Client` folder.

## Commands

| Command | Description |
|---|---|
| `LIST` | List the files on the server |
| `EXISTS <FileName>` | Check whether a file exists |
| `INFO <FileName>` | Show name, size and read/write permissions |
| `SIZE <FileName>` | Show the file size in bytes |
| `GET <FileName>` | Download a file, saved as `Download_<FileName>` |
| `PUT <FileName>` | Upload a file to the server |
| `DELETE <FileName>` | Delete a file from the server |
| `RENAME <OldFileName> <NewFileName>` | Rename a file on the server |
| `QUIT` | Disconnect from the server |

Commands are not case-sensitive. File names are.

## Sample Session

```
-------------------------------------
----- Marvellous Client Started -----
-------------------------------------
Connection with Server is suucesful
Connected to Marvellous Server

Enter command :
PUT notes.txt
File uploaded succesfully

Enter command :
SIZE notes.txt
-------------------------------------
File size is : 128 bytes
-------------------------------------
```

(The command menu that appears before each prompt is left out here.)

## Limitations

- No login or authentication
- No encryption, so data travels as plain text
- File paths are not validated, so a client can access files outside the server folder. Run it only on your own machine or a trusted network
- File names containing spaces are not supported
- `PUT` overwrites a server file with the same name without asking
- The client counter is not thread-safe
- The client connects only to `127.0.0.1`

## Future Improvements

- User authentication
- Restrict all file operations to one server directory
- Encrypted connections using SSL/TLS
- Thread pool using `ExecutorService`
- Configurable server address and port

## Author

**Samruddhi** ([SamruddhiKulkarni123](https://github.com/SamruddhiKulkarni123))

