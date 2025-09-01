package com.example.demo.service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;



@Service
public class FileUploadService {
	
	@Value("${file.path.upload.images}")
	private String FILE_PATH;
    
	private int MAX_FILE_IMAGES = 5*1024*1024;
    private final int MAX_PDF_SIZE = 10 * 1024 * 1024;
    
    @Value("${file.path.upload.pdfs}")
    private String PDF_UPLOAD_PATH;
	
    public void handleFileUpload(MultipartFile file) throws Exception {
    	
    	String fileName = StringUtils.cleanPath(file.getOriginalFilename());
        String fileType = StringUtils.getFilenameExtension(fileName);
        String[] allowedFileStrings = {"png","jpg","gif"};
        boolean isAllowed = Arrays.stream(allowedFileStrings).anyMatch(fileType :: equals);
        if(isAllowed == false) {
        	throw new Exception("uploaded file not allowed: "+fileType);
        }
        
        if(file.getSize() > MAX_FILE_IMAGES) {
        	throw new Exception("Max upload size 5Mb");
        }
        
        String uploadName = UUID.randomUUID().toString()+"."+fileType;
        
        Path filePath = Paths.get(FILE_PATH,uploadName);
        
        Files.copy(file.getInputStream(),filePath);
        
    }
    
    public void handlePdfUpload(MultipartFile file) throws Exception {
        // Validate filename
        String fileName = StringUtils.cleanPath(file.getOriginalFilename());
        String fileType = StringUtils.getFilenameExtension(fileName);
        
        // Allowed PDF extensions
        String[] allowedTypes = {"pdf"};
        boolean isAllowed = Arrays.stream(allowedTypes).anyMatch(fileType::equalsIgnoreCase);
        
        if (!isAllowed) {
            throw new Exception("Only PDF files are allowed. Uploaded file type: " + fileType);
        }

        // Validate file size
        if (file.getSize() > MAX_PDF_SIZE) {
            throw new Exception("Max PDF upload size is 10MB");
        }

        // Generate a unique filename
        String uploadName = UUID.randomUUID() + ".pdf"; // Force .pdf extension
        
        // Save the file
        Path filePath = Paths.get(PDF_UPLOAD_PATH, uploadName);
        Files.copy(file.getInputStream(), filePath);
    }
    
    
}
