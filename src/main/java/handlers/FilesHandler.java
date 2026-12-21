package handlers;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import utilities.ResponseHeaderFormatter;
import utilities.UrlExtractUtlities;

public class FilesHandler extends AbstractHandler {

	private String directory;
	public FilesHandler( String request,String directory) {
		super("/files/", request);
		this.directory=directory;
	}

	@Override
	public boolean areConditionsMatched() {
		return super.areConditionsMatched()&& new File(getFilePath()).exists();
	}
	@Override
	public String getResponse() {
		return getResponseStatusLine()+getResponseHeaders()+getFileContent();
	}
	
	private String getResponseHeaders() {
				return new ResponseHeaderFormatter().setContentLngthValue(Integer.toString(getFileContent().length()).toString())
				.setContentTypeValue("application/octet-stream")
				.getResponseHeaders();
	}
	
	private String getFileContent() {
		File file = new File(getFilePath());
		if(file.exists()) {
			return getFileContent(getFilePath());
		}
		return directory;
	}

	private String getFilePath() {
		return directory+"/"+new UrlExtractUtlities(request).getUrlParameter();
	}
	
	private String getFileContent(String path) {
		String fileContent="";
		try  {
			fileContent=Files.readString(Path.of(path));
		} catch (IOException e) {
			e.getMessage();
		}
		return fileContent;
	}
	
	

}
