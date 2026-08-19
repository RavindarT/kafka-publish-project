package org.example.service;

import org.example.kafka.OrderProducer;
import org.example.model.OrderEvent;
import org.example.repository.CustomDirectQuery;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    public CustomDirectQuery customDirectQuery;

    @Autowired
    public OrderProducer orderProducer;

   public  List<String>  getEmployees() throws SQLException {

        OrderEvent orderEvent = new OrderEvent();
        orderEvent.setOrderId(1L);
        orderEvent.setStatus("started hi");

        orderProducer.send(orderEvent);
        return customDirectQuery.getAllUsernames();
    }
}
