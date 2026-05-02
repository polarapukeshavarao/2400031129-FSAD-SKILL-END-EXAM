package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;

@Service
public class TransportService 
{
    @Autowired
    private TransportRepository repo;

    // Add Transport
    public Transport addTransport(Transport t)
    {
        if(t.getTransportId() == 0)
        {
            throw new RuntimeException("Transport ID must not be null or zero");
        }
        return repo.save(t);
    }

    // Delete Transport
    public String deleteTransport(int id)
    {
        if(repo.existsById(id))
        {
            repo.deleteById(id);
            return "Transport Deleted Successfully";
        }
        else
        {
            return "Transport Not Found";
        }
    }
}