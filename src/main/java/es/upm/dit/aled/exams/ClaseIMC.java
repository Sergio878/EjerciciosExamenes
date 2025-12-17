package es.upm.dit.aled.exams;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;

@WebServlet("/imc")
public class ClaseIMC extends HttpServlet{
	
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		InputStream file = getServletContext().getResourceAsStream("/imc.html");
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);
		PrintWriter out = response.getWriter();
		String pagina = "", linea;
		while((linea = html.readLine()) != null)
			pagina += linea;
		response.setContentType("text/html");
		out.println(pagina);
		out.close();
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws
	ServletException, IOException {
		InputStream file = getServletContext().getResourceAsStream("/imc.html");
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);
		PrintWriter out = response.getWriter();
		String pagina = "", linea;
		while((linea = html.readLine()) != null)
			pagina += linea;
		Float peso = Float.parseFloat(request.getParameter("peso"));
		Float altura = Float.parseFloat(request.getParameter("altura"));
		Float imc = peso/(altura*altura);
		
		String msj="El IMC calculado es " + imc + " - " + " normal", color="green";
		if(imc>30) {
			msj="El IMC calculado es " + imc + " - " + " obesidad";
			color="red";
		}
		else if(imc<30 && imc>25) {
			msj="El IMC calculado es " + imc + " - " + " sobrepeso";
			color="orange";
		}
		pagina=pagina.replace("<h2></h2>", "<h2 style=\"color: " + color + "\">" + msj + "</h2>");
	
		response.setContentType("text/html");
		out.println(pagina);
		out.close();
	
	}
}
