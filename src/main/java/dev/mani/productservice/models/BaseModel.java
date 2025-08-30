package dev.mani.productservice.models;

import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Data;
import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;

import java.util.UUID;

@Data
@MappedSuperclass
public class BaseModel {
	@Id
	@GeneratedValue(generator = "uuid_gen")
	@GenericGenerator(name = "uuid_gen", strategy = "uuid2")
	@Column(columnDefinition = "binary(16)", nullable = false, unique = true, updatable = false)
	private UUID id;
}
