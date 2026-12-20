package org.example.journal.repository;

import org.bson.types.ObjectId;
import org.example.journal.entity.JournalEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JournalEntryRepository extends MongoRepository<JournalEntity, ObjectId> {
}
