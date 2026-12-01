package in.ashokit.service;



import in.ashokit.dto.InventoryResponse;
import in.ashokit.entity.Inventory;
import in.ashokit.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    @Transactional(readOnly = true)
    public List<InventoryResponse> isInStock(List<String> skuCode) {

        List<Inventory> lstInventory = inventoryRepository.findBySkuCodeIn(skuCode);

        List<InventoryResponse> lstInventoryResponse = lstInventory
                .stream()
                .map(inventory -> {
                    InventoryResponse inventoryResponse = new InventoryResponse();
                    inventoryResponse.setSkuCode(inventory.getSkuCode());
                    inventoryResponse.setIsInStock(inventory.getQuantity() > 0);
                    inventoryResponse.setQuantity(inventory.getQuantity());
                    return inventoryResponse;
                })
                .toList();

        return lstInventoryResponse;
    }
}
