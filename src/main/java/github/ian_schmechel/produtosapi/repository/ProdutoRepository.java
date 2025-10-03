package github.ian_schmechel.produtosapi.repository;

import github.ian_schmechel.produtosapi.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, String> {
}
