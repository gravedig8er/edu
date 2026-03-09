package edu.tcpudp;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class SocketServerRunner {

    public static void main(String[] args) throws IOException {
        try (ServerSocket serverSocket = new ServerSocket(7777);
             Socket accept = serverSocket.accept();
             DataOutputStream dataOutputStream = new DataOutputStream(accept.getOutputStream());
             DataInputStream dataInputStream = new DataInputStream(accept.getInputStream())) {
                System.out.println("Client request: " + dataInputStream.readUTF());
        }

        String string = "Asdasd";
        if (string.equals("asdasd")) {
            System.out.println("okay");
        }
    }

}
