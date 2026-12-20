package org.example.journal.controller;

import org.bson.types.ObjectId;
import org.example.journal.entity.JournalEntity;
import org.example.journal.service.JournalEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/journal")
public class JournalControllerV2 {

    @Autowired
    JournalEntryService journalEntryService;

    @GetMapping
    public List<JournalEntity> getAllJournals(){
        return journalEntryService.getAllJournals();
    }

    @PostMapping
    public List<JournalEntity> addJournalEntry(@RequestBody List<JournalEntity> journal)
    {
        return journalEntryService.createJournals(journal);
    }

    @PutMapping("/{id}")
    public JournalEntity updateJournalEntryById(@RequestBody JournalEntity journal, @PathVariable ObjectId id)
    {
        return journalEntryService.updateJournalById(id, journal);
    }

    @GetMapping("/{id}")
    public JournalEntity getJournalEntryById(@PathVariable ObjectId id)
    {
        return journalEntryService.getJournalById(id).orElse(null);
    }


    @DeleteMapping("/{id}")
    public Map<String, String> deleteJournalEntry(@PathVariable ObjectId id) {

        if(journalEntryService.deleteJournalById(id))
        {
            return Map.of("message", "Journal with {{id}} is successfully deleted".replace("{{id}}", String.valueOf(id)));
        }

        return Map.of("message","Journal Not Found");
    }
}
