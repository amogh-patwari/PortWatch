package com.amogh.portwatch.service;


import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;


import org.springframework.stereotype.Service;

@Service
public class PortWatchService {

    public boolean isUp(int portNumber){

        try{
            Socket socket=new Socket();
            socket.connect(new InetSocketAddress("localhost", portNumber),500);
            return true;

        } catch (IOException e) {
            return false;
        }




    }






}
