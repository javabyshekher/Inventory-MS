package in.ashokit.controller;



import in.ashokit.dto.InventoryResponse;
import in.ashokit.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
@RefreshScope
public class InventoryRestController {

    private final InventoryService inventoryService ;


//    eg: http://localhost:8091/api/inventory/stock?skuCode=iphone_13&skuCode=iphone_14
    @GetMapping("/stock")
    public ResponseEntity<List<InventoryResponse>> isInStock(@RequestParam List<String> skuCode) {
        List<InventoryResponse> inventoryResponseList = inventoryService.isInStock(skuCode);
        return new ResponseEntity<>(inventoryResponseList, HttpStatus.OK);
    }
}
