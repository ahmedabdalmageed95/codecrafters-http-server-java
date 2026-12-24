package handlers;

import utilities.UrlExtractUtlities;

public class EchoHandler extends AbstractHandler {

	private String responseBody;
	public EchoHandler(String request) {
		super("/echo/",request);
		System.out.println(request);
		responseBody= new UrlExtractUtlities(request).getUrlParameter();
	}
	
	public String getResponse() {
		return getResponseStatusLine()+getResponseHeaders()+responseBody;
	}
	 protected String getResponseHeaders() {
		  Integer urlStringLength=responseBody.length();
		  return "\r\nContent-Type: text/plain\r\nContent-Length: "+urlStringLength+"\r\n\r\n";
	  }
	 

	 
}
