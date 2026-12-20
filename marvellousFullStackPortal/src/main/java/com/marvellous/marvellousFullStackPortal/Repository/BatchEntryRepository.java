package com.marvellous.marvellousFullStackPortal.Repository;

import com.marvellous.marvellousFullStackPortal.Entity.BatchEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BatchEntryRepository extends MongoRepository<BatchEntry,ObjectId>
{
    // Nothing
}
