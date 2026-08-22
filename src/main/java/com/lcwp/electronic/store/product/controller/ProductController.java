package com.lcwp.electronic.store.product.controller;

import java.io.IOException;
import java.io.InputStream;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.lcwp.electronic.store.common.constant.UrlMapping;
import com.lcwp.electronic.store.common.service.FileService;
import com.lcwp.electronic.store.common.util.ImageResponse;
import com.lcwp.electronic.store.common.util.PageableResponse;
import com.lcwp.electronic.store.product.dto.ProductDto;
import com.lcwp.electronic.store.product.model.ProductModel;
import com.lcwp.electronic.store.product.service.ProductService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(UrlMapping.BASE_URL)
public class ProductController {

	private final ProductService productService;

	@Value("${product.profile.image.path}")
	private String productImagePath;

	private final FileService fileService;

	// create
	@PostMapping(UrlMapping.PRODUCT)
	public ResponseEntity<ProductModel> createProduct(@RequestBody ProductDto productDto) {
		log.info("creating product");
		ProductModel productModel = productService.createProduct(productDto);
		return new ResponseEntity<>(productModel, HttpStatus.CREATED);
	}

	// get all
	@GetMapping(UrlMapping.PRODUCT)
	public ResponseEntity<PageableResponse<ProductModel>> getAll(
			@RequestParam(required = false, defaultValue = "20") int pageSize,
			@RequestParam(required = false, defaultValue = "1") int pageNumber,
			@RequestParam(required = false, defaultValue = "name") String sortBy,
			@RequestParam(required = false, defaultValue = "desc") String sortDir) {
		PageableResponse<ProductModel> pageableResponse = productService.getAll(pageSize, pageNumber, sortBy, sortDir);
		return new ResponseEntity<>(pageableResponse, HttpStatus.OK);
	}

	// get all live
	@GetMapping(UrlMapping.GET_LIVE_PRODUCT)
	public ResponseEntity<PageableResponse<ProductModel>> getAllLiveProducts(
			@RequestParam(required = false, defaultValue = "20") int pageSize,
			@RequestParam(required = false, defaultValue = "1") int pageNumber,
			@RequestParam(required = false, defaultValue = "name") String sortBy,
			@RequestParam(required = false, defaultValue = "desc") String sortDir) {
		PageableResponse<ProductModel> pageableResponse = productService.getAllLiveProducts(pageSize, pageNumber,
				sortBy, sortDir);
		return new ResponseEntity<>(pageableResponse, HttpStatus.OK);
	}

	// get product using uud
	@GetMapping(UrlMapping.PRODUCT_UUID)
	public ResponseEntity<ProductModel> getProduct(@PathVariable String productUuid) {
		ProductModel productModel = productService.getProduct(productUuid);
		return new ResponseEntity<>(productModel, HttpStatus.OK);
	}

	// upate product
	@PutMapping(UrlMapping.PRODUCT_UUID)
	public ResponseEntity<ProductModel> updateProduct(@RequestBody ProductDto productDto,
			@PathVariable String productUuid) {
		ProductModel productModel = productService.updateProduct(productDto, productUuid);
		return new ResponseEntity<>(productModel, HttpStatus.OK);

	}

	// delete
	@DeleteMapping(UrlMapping.PRODUCT_UUID)
	public ResponseEntity<String> deleteProduct(@PathVariable String productUuid) {
		productService.deleteProduct(productUuid);
		return new ResponseEntity<>("Product Deleted Successfully.", HttpStatus.OK);
	}

	@PostMapping(UrlMapping.UPLOAD_PRODUCT_IMAGE)
	public ResponseEntity<ImageResponse> uploadProductImage(@PathVariable String productUuid,
			@RequestParam MultipartFile file) throws IOException {

		log.info("Upload product file {}", file.getOriginalFilename());
		String uploadFile = fileService.uploadFile(file, productImagePath);

		ProductModel productModel = productService.updateProductImage(productUuid, uploadFile);

		ImageResponse imageResponse = ImageResponse.builder().imageName(productModel.getImageUrl())
				.message("Image uploaded successfully.").status(HttpStatus.OK).build();
		return new ResponseEntity<>(imageResponse, HttpStatus.OK);
	}

	@GetMapping(UrlMapping.SERVE_PRODUCT_IMAGE)
	public ResponseEntity<byte[]> serveProductImage(@PathVariable String productUuid, HttpServletResponse response)
			throws IOException {
		log.info("Serve product images with this productuuid {}", productUuid);

		ProductModel productModel = productService.getProduct(productUuid);

		InputStream resource = fileService.getResource(productImagePath, productModel.getImageUrl());

		StreamUtils.copy(resource, response.getOutputStream());

		return new ResponseEntity<>(HttpStatus.OK);
	}

}
