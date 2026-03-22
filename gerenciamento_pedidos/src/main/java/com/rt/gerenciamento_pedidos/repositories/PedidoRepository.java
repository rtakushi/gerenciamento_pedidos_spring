package com.rt.gerenciamento_pedidos.repositories;

import com.rt.gerenciamento_pedidos.models.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
