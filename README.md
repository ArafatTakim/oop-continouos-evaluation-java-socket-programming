\# OOP Lab — Continuous Evaluation

\## Experiment: Bidirectional Client-Server Communication Using Java Socket Programming



\### Course Information

\- \*\*Course:\*\* Object-Oriented Programming Lab

\- \*\*Experiment Type:\*\* Continuous Evaluation

\- \*\*Programming Language:\*\* Java

\- \*\*Java Version:\*\* 21



\### Objective

To implement a client-server communication system using Java Socket Programming, enabling two independent applications to exchange messages over a TCP connection.



\### Description

This experiment demonstrates bidirectional communication between a client and a server running on the same computer.



The server listens for incoming connections on port `5000`, while the client establishes a connection using the localhost IP address (`127.0.0.1`).



Multithreading is used to allow both the client and server to send and receive messages independently.



\### Technologies and Concepts

\- Java 21

\- TCP/IP Networking

\- `ServerSocket` and `Socket`

\- `InputStream` and `OutputStream`

\- `BufferedReader` and `PrintWriter`

\- Java Multithreading

\- Full-Duplex Communication



\### Project Structure



```text

SocketProgramming/

│

├── Server.java

├── Client.java

├── README.md

└── .gitignore

```



\### Implementation



\*\*Server (`Server.java`):\*\*

\- Creates a server socket on port 5000.

\- Waits for an incoming client connection.

\- Accepts the connection using `accept()`.

\- Receives messages from the client.

\- Sends messages independently using a separate execution thread.



\*\*Client (`Client.java`):\*\*

\- Establishes a TCP connection with the server.

\- Sends messages to the server.

\- Receives messages independently using a separate execution thread.



\### How to Compile and Run



\*\*1. Compile both Java files:\*\*



```powershell

javac Server.java Client.java

```



\*\*2. Start the server:\*\*



Open a terminal and execute:



```powershell

java Server

```



\*\*3. Start the client:\*\*



Open another terminal in the same directory and execute:



```powershell

java Client

```



\*\*4. Test communication:\*\*



Both applications can now independently send and receive messages through the established TCP connection.



\### Learning Outcomes

After completing this experiment, the following concepts were explored:



1\. Understanding basic client-server architecture.

2\. Establishing TCP connections using Java sockets.

3\. Transmitting data through input and output streams.

4\. Understanding blocking operations in socket programming.

5\. Implementing concurrent message transmission and reception using multithreading.

6\. Understanding full-duplex communication.



\### Author

\*\*Arafat Rahman Takim\*\*



Department of Computer Science and Engineering  

University of Dhaka

