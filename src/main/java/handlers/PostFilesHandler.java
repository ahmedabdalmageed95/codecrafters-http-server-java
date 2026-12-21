package handlers;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import http.HttpStatusCode;
import utilities.UrlExtractUtlities;
public class PostFilesHandler extends AbstractHandler {

	private String directory;
	private UrlExtractUtlities urlExtractor;
	public PostFilesHandler(String request,String directory) {
		super("/files/", request);
		this.directory=directory;
		urlExtractor=new UrlExtractUtlities(request);
	}

	@Override
	public boolean areConditionsMatched() {
		return super.areConditionsMatched()&& request.toLowerCase().contains("post");
	}
	
	
	@Override
	public String getResponse() {
		createFile(directory, getFileName());
		return getResponseStatusLine();
	}
	
	private String getFileName() {
		return urlExtractor.getUrlParameter();
	}
	
	private void createFile(String directory,String fileName) {
		Path path=Path.of(directory+"/"+fileName);
		try {
			Files.writeString(path,getContent());
		} catch (IOException e) {
			e.getMessage();
		}
	}
	
	private String getContent() {
		  int bodyStart = request.indexOf("\r\n\r\n");

		    if (bodyStart == -1) {
		        throw new IllegalArgumentException("Invalid HTTP POST request, no body provided");
		    }

		    return request.substring(bodyStart + 4);
	}
	
	@Override
	 protected  String getResponseStatusLine() {
		  return httpVersion+ HttpStatusCode.CREATED.getCode()+" "+HttpStatusCode.CREATED.getReasonPhrase()+"\r\n\r\n";
	  }

}
