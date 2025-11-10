package com.mysalescpny.sales.controller;

import com.mysalescpny.sales.model.Sale;
import com.mysalescpny.sales.service.SaleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sales")
public class SaleController {

    private final SaleService saleService;

    public SaleController(SaleService saleService) {
        this.saleService = saleService;
    }

    @GetMapping
    public List<Sale> getSales() {
        return saleService.getAllSales();
    }

    @GetMapping("/total")
    public double getTotalRevenue() {
        return saleService.getTotalRevenue();
    }

    @PostMapping
    public Sale addSale(@RequestBody Sale sale) {
        return saleService.saveSale(sale);
    }

}
