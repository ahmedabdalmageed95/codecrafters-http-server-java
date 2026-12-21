package utilities;

import java.util.Map;
import java.util.LinkedHashMap;

public class ResponseHeaderFormatter {
 private final String contentTypeKey="\r\nContent-Type: ";
 private final String contentLengthKey="\r\nContent-Length: ";
 
 private Map<String,String> headerParameters= new LinkedHashMap<>();
 
 public ResponseHeaderFormatter setContentTypeValue(String contentTypeValue) {
	 headerParameters.putIfAbsent(contentTypeKey, contentTypeValue);
	 return this;
 }
 
 public ResponseHeaderFormatter setContentLngthValue(String contentLngthValue) {
	 headerParameters.putIfAbsent(contentLengthKey, contentLngthValue);
	 return this;
 }
 
 public String getResponseHeaders() {
	 	final String newLine="\r\n\r\n";
		return contentTypeKey+headerParameters.get(contentTypeKey)+contentLengthKey+headerParameters.get(contentLengthKey)+newLine;
	}
 
}
