package es.upm.dit.aled.exams;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;

@WebServlet("/calculadora")
public class ServletCalculadora extends HttpServlet {
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		InputStream file=request.getResourceAsStream("baja.html");
		InputStreamReader isr= new InputStreamReader(file);
		BufferedReader html= new BufferedReader(isr);
		
		String pagina="",line;
		while((line=html.readLine())!=null) {
			pagina+=line;
		}
		
		int num1=request.getParameter("numero1");
		int num2=request.getParameter("numero2");
		String operacion=request.getParameter("operacion");
		
		int resultado=0;
		
		if(operacion.equals("sumar")) {
			resultado=num1+num2;
		}else if(operacion.equals("restar")) {
			resultado=num1-num2;
		}
		
		pagina=pagina.replace("<h2></h2", "<h2>El resultado es: " + resultado + "</h2>");
		
		PrintWriter pw=response.getWriter();
		response.setContentType("text/html");
		pw.println(pagina);
		pw.close();
	}
}
