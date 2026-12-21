package utilities;

public class UrlExtractUtlities {
	private String request;
	
	public UrlExtractUtlities(String request) {
		this.request = request;
	}

	public String getUrlParameter() {
		 String [] urlParts=getUrlParts();
		 return urlParts[urlParts.length-1];
	 }
	 
	 private String[] getUrlParts() {
		 String urlFromRequest=getUrlFromRequestString();
		 return urlFromRequest.split("/");
	 }
	 
	 public String getUrlFromRequestString() {
		 String[] requestLines=request.split(" ");
		 return requestLines.length<2?"":requestLines[1];
	 }
}
