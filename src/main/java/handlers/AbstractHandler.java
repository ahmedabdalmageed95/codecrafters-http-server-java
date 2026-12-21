package handlers;
import http.HttpStatusCode;
import utilities.UrlExtractUtlities;
public abstract class AbstractHandler {

	protected String urlToHandle;
	protected String request;
	protected final String httpVersion="HTTP/1.1 ";
	protected AbstractHandler(String urlToHandle,String request) {
		this.urlToHandle = urlToHandle;
		this.request=request;
	}
	
	
	
	public boolean areConditionsMatched() {
		return new UrlExtractUtlities(request).getUrlFromRequestString().startsWith(urlToHandle);
	}
	
	
	
	 protected  String getResponseStatusLine() {
		  return httpVersion+ HttpStatusCode.OK.getCode()+" "+HttpStatusCode.OK.getReasonPhrase();
	  }
	 abstract public String getResponse();
	 
	 
}
