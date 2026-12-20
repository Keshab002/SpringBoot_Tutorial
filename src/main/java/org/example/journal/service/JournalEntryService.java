package org.example.journal.service;

import org.bson.types.ObjectId;
import org.example.journal.entity.JournalEntity;
import org.example.journal.repository.JournalEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryService {

    @Autowired
    JournalEntryRepository journalEntryRepository;

    public List<JournalEntity> getAllJournals()
    {
        return journalEntryRepository.findAll();
    }

    public List<JournalEntity> createJournals(List<JournalEntity> journalEntity)
    {
        journalEntity.stream().map((currentJournal) -> {
                if(currentJournal != null)
                    currentJournal.setDate(LocalDate.now());
                return currentJournal;}).toList();
        return journalEntryRepository.saveAll(journalEntity);
    }

    public Optional<JournalEntity> getJournalById(ObjectId id){
        return journalEntryRepository.findById(id);
    }

    public boolean deleteJournalById(ObjectId id){
        if(id != null)
        {
            journalEntryRepository.deleteById(id);
            return true;
        }

        return false;
    }

    public JournalEntity updateJournalById(ObjectId id, JournalEntity newEntity){
        JournalEntity old = journalEntryRepository.findById(id).orElse(null);
        if(old != null && newEntity != null)
        {
            if(newEntity.getName() != null && !newEntity.getName().equals(old.getName()))
                old.setName(newEntity.getName());
            if(newEntity.getDescription() != null && !newEntity.getDescription().equals(old.getDescription()))
                old.setDescription(newEntity.getDescription());

            return journalEntryRepository.save(old);
        }
        return null;
    }
}
