package handlers;

import utilities.UrlExtractUtlities;

public class RootHandler extends AbstractHandler {
	
	
	
	public RootHandler(String request) {
		super("/",request);
	}

	@Override
	public boolean areConditionsMatched() {
		return urlToHandle.contentEquals(new UrlExtractUtlities(request).getUrlFromRequestString());
	}

	@Override
	public String getResponse() {
		return getResponseStatusLine()+"\r\n\r\n";
	}
}
