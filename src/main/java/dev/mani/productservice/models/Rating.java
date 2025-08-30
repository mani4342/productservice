package dev.mani.productservice.models;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Entity
public class Rating extends BaseModel {
	private double rate;
	private int count;	
}
