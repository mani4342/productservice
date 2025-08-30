package dev.mani.productservice.models;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Data;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import java.util.List;

@Data
@Entity
public class Category extends BaseModel{
	private String name;
	@OneToMany(mappedBy = "category")
//	@Fetch(FetchMode.SUBSELECT)
	private List<Product> products;
}
