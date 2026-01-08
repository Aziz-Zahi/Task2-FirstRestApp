package pl.edu.vistula.FirstRestAPI.product.repostory;
import org.springframework.stereotype.Repository;
import pl.edu.vistula.FirstRestAPI.product.domain.Product;
import java.util.Optional;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.edu.vistula.FirstRestAPI.product.domain.Product;

@Repository

public interface ProductRepostory extends JpaRepository<Product, Long> {

}