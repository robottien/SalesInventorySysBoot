package com.mysalescpny.sales.service;

import com.mysalescpny.sales.model.Sale;
import com.mysalescpny.sales.repository.SaleRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SaleService {

    private final SaleRepository saleRepository;

    public SaleService(SaleRepository saleRepository) {
        this.saleRepository = saleRepository;
    }

    public List<Sale> getAllSales() {
        return saleRepository.findAll();
    }

    public Sale saveSale(Sale sale) {
        return saleRepository.save(sale);
    }

    public double getTotalRevenue() {
        return saleRepository.findAll()
                .stream()
                .mapToDouble(Sale::getTotal)
                .sum();
    }
}
