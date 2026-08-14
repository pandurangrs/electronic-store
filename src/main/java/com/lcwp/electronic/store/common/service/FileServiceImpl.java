package com.lcwp.electronic.store.common.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.lcwp.electronic.store.common.exception.BadApiRequest;
import com.lcwp.electronic.store.common.util.UuidUtil;

@Service
public class FileServiceImpl implements FileService {

	Logger logger = LoggerFactory.getLogger(FileServiceImpl.class);

	@Override
	public String uploadFile(MultipartFile file, String path) throws IOException {

		String originalFilename = file.getOriginalFilename();
		logger.info("File name: {}", originalFilename);

		String fileName = UuidUtil.getUuid().toString();
		String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
		String fileNameWithExtension = fileName + extension;
		logger.info("File name with extension: {}", fileNameWithExtension);

		String fullPathWithFileName = path + File.separator + fileNameWithExtension;

		if (extension.equalsIgnoreCase(".png") || extension.equalsIgnoreCase(".jpg")
				|| extension.equalsIgnoreCase(".jpeg")) {

			File folder = new File(path);

			if (!folder.exists()) {
				// create the folder
				folder.mkdirs();
			}

			Files.copy(file.getInputStream(), Paths.get(fullPathWithFileName));

			return fileNameWithExtension;

		} else {
			throw new BadApiRequest("File with this " + extension + " is not allowed");
		}
	}

	@Override
	public InputStream getResource(String path, String name) throws FileNotFoundException {

		String fullPath = path + File.separator + name;
		InputStream inputStream = new FileInputStream(fullPath);
		return inputStream;
	}

}
