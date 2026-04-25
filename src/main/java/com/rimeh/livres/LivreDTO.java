package com.rimeh.livres;


import java.util.Date;
import java.util.List;

import com.rimeh.livres.entities.Image;
import com.rimeh.livres.entities.Theme;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LivreDTO {
	private Long idLivre;
	private String nomLivre;
	private String auteur;
	private Double prixLivre;
	private Date datedepublication;
	private String email;
	private Theme theme;
	private List<Image> images;
	private String imagePath;
	//private String nomthe;
}
