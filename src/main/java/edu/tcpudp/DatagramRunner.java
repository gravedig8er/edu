package edu.tcpudp;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

public class DatagramRunner {

    public static void main(String args[]) throws SocketException {
        try (DatagramSocket datagramSocket = new DatagramSocket()) {
            byte[] bytes = new byte[512];
            InetAddress inetAddress = InetAddress.getByName("localhost");
            DatagramPacket datagramPacket = new DatagramPacket(bytes, bytes.length, inetAddress, 7777);
            datagramSocket.send(datagramPacket);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}