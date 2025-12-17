package es.upm.dit.aled.exams;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class PruebaDelServerSocket {
	public static void main(String[]args) throws Exception{
		//1. Prepara la conexión:
		ServerSocket sc= new ServerSocket(5678);

		//2. Espera a que le llegue una petición:
		Socket cliente=sc.accept(); //Esto devuelve un Socket de cliente y ya puedo hablar con el cliente
		
		//3. Crea flujos de entrada
		InputStream is=cliente.getInputStream();
		InputStreamReader isr=new InputStreamReader(is);
		BufferedReader bfr=new BufferedReader(isr);

		//4. Lee la primera línea de la cabecera HTTP y extrae la ruta al recurso solicitado
		String ruta= bfr.readLine();//con esto extrae la ruta

		//5. Abre un flujo de escritura al cliente que le pidió
		InputStream file=new FileInputStream(ruta);
		OutputStream os= cliente.getOutputStream();
		
		//6. Escribe los bytes y se lo manda al cliente
		byte[] bytes= new byte[4096];//esto no es más que un cajón (array) con 4096 bytes
		//int bytesLeidos;
		while((file.read(bytes))!=-1){//devuelve el número de bytes leídos en el array
			os.write(bytes);
		}
		os.flush();
		
		//7. Cierra las conexiones
		file.close();
		sc.close();
	}
}
