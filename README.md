🧪 How to run (Windows or Linux, same steps)

Save files:

UdpServer.java

UdpClient.java

Compile:

javac UdpServer.java UdpClient.java


Run server (one terminal):

java UdpServer


Run client (another terminal):

java UdpClient 127.0.0.1 9000


You should see:

On server:
Client: Hello from client

On client:
Server: Hello from server

If you want, next I can give you a multi-message version (loop server) or add timeout / error handling for viva points 😏

How to Run

1️⃣ Save files:

UdpTrigServer.java
UdpTrigClient.java


2️⃣ Compile:

javac UdpTrigServer.java UdpTrigClient.java


3️⃣ Run server:

java UdpTrigServer


4️⃣ Run client in another terminal:

java UdpTrigClient 127.0.0.1 9001

👍 Example I/O

Client input:

sin 30 deg


Server reply:

Result: 0.500000


Client input:

tan 45 deg


Reply:

Result: 1.000000


Type quit to stop.