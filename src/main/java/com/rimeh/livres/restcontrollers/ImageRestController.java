package com.rimeh.livres.restcontrollers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.rimeh.livres.LivreDTO;
import com.rimeh.livres.entities.Image;
import com.rimeh.livres.entities.Livre;
import com.rimeh.livres.service.ImageService;
import com.rimeh.livres.service.LivreService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

@RestController
@RequestMapping("/api/image")
@CrossOrigin(origins = "*")
public class ImageRestController {

	@Autowired
	private ImageService imageService;
	
	@Autowired
	LivreService livreService;

	@PostMapping("/upload")
	public Image uploadImage(@RequestParam("image") MultipartFile file) throws IOException {
		return imageService.uplaodImage(file);
	}

	@GetMapping("/get/info/{id}")
	public Image getImageDetails(@PathVariable("id") Long id) throws IOException {
		return imageService.getImageDetails(id);
	}

	@GetMapping(value = "/load/{id}", produces = MediaType.IMAGE_JPEG_VALUE)
	public ResponseEntity<byte[]> getImage(@PathVariable("id") Long id) throws IOException {
		return imageService.getImage(id);
	}

	@DeleteMapping("/delete/{id}")
	public void deleteImage(@PathVariable("id") Long id) {
		imageService.deleteImage(id);
	}

	@PutMapping("/update")
	public Image updateImage(@RequestParam("image") MultipartFile file) throws IOException {
		return imageService.uplaodImage(file);
	}

	@PostMapping(value = "/uplaodImageLiv/{idLiv}")
	public Image uploadMultiImages(@RequestParam("image") MultipartFile file, @PathVariable("idLiv") Long idLiv)
			throws IOException {
		return imageService.uplaodImageLiv(file, idLiv);
	}

	@RequestMapping(value = "/getImagesLiv/{idLiv}", method = RequestMethod.GET)
	public List<Image> getImagesLiv(@PathVariable("idLiv") Long idLiv) throws IOException {
		return imageService.getImagesParLiv(idLiv);
	}
	
	/*@RequestMapping(value = "/uploadFS/{id}", method = RequestMethod.POST)
	public void uploadImageFS(@RequestParam("image") MultipartFile file,
	                          @PathVariable("id") Long id) throws IOException {

	    LivreDTO livreDTO = livreService.getLivre(id);
	    livreDTO.setImagePath(id + ".jpg"); 
	    Files.write(
	        Paths.get(System.getProperty("user.home") + "/images/" + livreDTO.getImagePath()),
	        file.getBytes()
	    );

	    livreService.saveLivre(livreDTO);
	}
	@RequestMapping(value = "/loadfromFS/{id}", method = RequestMethod.GET,
            produces = MediaType.IMAGE_JPEG_VALUE)
public byte[] getImageFS(@PathVariable("id") Long id) throws IOException {
LivreDTO l = livreService.getLivre(id);

// ✅ Vérifier que imagePath n'est pas null
if (l.getImagePath() == null) {
    return new byte[0]; // retourner image vide
}

return Files.readAllBytes(
    Paths.get(System.getProperty("user.home") + "/images/" + l.getImagePath())
);
}*/
}