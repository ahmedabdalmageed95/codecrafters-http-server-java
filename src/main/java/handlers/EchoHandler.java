package handlers;

import utilities.UrlExtractUtlities;

public class EchoHandler extends AbstractHandler {

	public EchoHandler(String request) {
		super("/echo/",request);
	}
	
	public String getResponse() {
		String responseBody= new UrlExtractUtlities(request).getUrlParameter();
		return getResponseStatusLine()+getResponseHeaders(responseBody.length())+responseBody;
	}
	 protected String getResponseHeaders(int urlLength) {
		  return "\r\nContent-Type: text/plain\r\nContent-Length: "+urlLength+"\r\n\r\n";
	  }
	 

	 
}
