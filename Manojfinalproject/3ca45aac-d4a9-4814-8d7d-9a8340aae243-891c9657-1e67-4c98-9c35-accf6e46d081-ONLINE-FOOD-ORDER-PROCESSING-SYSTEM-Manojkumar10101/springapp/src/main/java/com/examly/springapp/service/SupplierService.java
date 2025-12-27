package com.examly.springapp.service;

import com.examly.springapp.model.Supplier;
import java.util.List;

public interface SupplierService {

    Supplier addSupplier(Supplier supplier);

    List<Supplier> getAllSuppliers();

    Supplier updateSupplier(int id, Supplier supplier);
}
