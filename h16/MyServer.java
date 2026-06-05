package com.huawei.classroom.student.h16;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class MyServer {
	private ServerSocket serverSocket;

	public void startListen(int port) {
		new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					serverSocket = new ServerSocket(port);
					Socket clientSocket = serverSocket.accept();
					BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
					PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
					String inputLine;
					while ((inputLine = in.readLine()) != null) {
						if ("bye".equals(inputLine)) {
							break;
						}
						out.println(inputLine);
					}
					in.close();
					out.close();
					clientSocket.close();
					serverSocket.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}).start();
	}
}
