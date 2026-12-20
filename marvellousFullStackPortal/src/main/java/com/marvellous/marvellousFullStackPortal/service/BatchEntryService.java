package com.marvellous.marvellousFullStackPortal.service;

import com.marvellous.marvellousFullStackPortal.Entity.BatchEntry;
import com.marvellous.marvellousFullStackPortal.Repository.BatchEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class BatchEntryService
{
    @Autowired
    private BatchEntryRepository batchEntryRepository;

    // c-> Creat-> POST
    // U->UPDATE -> PUT
    public void saveEntry(BatchEntry batchEntry)
    {
        batchEntryRepository.save(batchEntry);
    }

    // R->READ -> GET
    public List<BatchEntry> getAll()
    {
        return batchEntryRepository.findAll();
    }

    // R->READ -> GET
    public Optional<BatchEntry>findById(ObjectId id)
    {
       return batchEntryRepository.findById(id);
    }

    // ->DELETE ->DELETE
    public void deleteById(ObjectId id)
    {
        batchEntryRepository.deleteById(id);
    }
}
