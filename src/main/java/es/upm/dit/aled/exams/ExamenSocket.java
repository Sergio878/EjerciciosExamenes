package es.upm.dit.aled.exams;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class ExamenSocket {
	public static void main(String[]args) {
		ServerSocket sc;
		try {
			sc=new ServerSocket(8888);
			
			Socket s=sc.accept();
			InputStream entrada= s.getInputStream();
			InputStreamReader isr= new InputStreamReader(entrada);
			BufferedReader html= new BufferedReader(isr);
			
			String line=html.readLine();
			String respuesta="error";
			//Vemos si se puede, es decir, si lo que recibe es un entero
			try {
				int entero=Integer.parseInt(line);
				respuesta=entero+1+"";
			}catch(Exception e) {}
			
			OutputStream salida= s.getOutputStream();
			PrintWriter out=new PrintWriter(salida);
			out.println(respuesta);
			out.close();
			s.close();
			sc.close();
		} catch (IOException e) {
			System.out.println("No puedo levantar el servidor");
		}
	}
}
