package org.example.journal.controller;

import org.bson.types.ObjectId;
import org.example.journal.entity.JournalEntity;
import org.example.journal.service.JournalEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<List<JournalEntity>> getAllJournals(){
        return new ResponseEntity<>(journalEntryService.getAllJournals(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<List<JournalEntity>> addJournalEntry(@RequestBody List<JournalEntity> journal)
    {
        return new ResponseEntity<>(journalEntryService.createJournals(journal), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<JournalEntity> updateJournalEntryById(@RequestBody JournalEntity journal, @PathVariable ObjectId id)
    {
        JournalEntity updated = journalEntryService.updateJournalById(id, journal);
        if (updated != null) {
            return new ResponseEntity<>(updated, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/{id}")
    public ResponseEntity<JournalEntity> getJournalEntryById(@PathVariable ObjectId id)
    {
        return journalEntryService.getJournalById(id)
                .map(entry -> new ResponseEntity<>(entry, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteJournalEntry(@PathVariable ObjectId id) {

        if(journalEntryService.deleteJournalById(id))
        {
            return new ResponseEntity<>(
                    Map.of("message", "Journal with " + id + " is successfully deleted"),
                    HttpStatus.OK);
        }

        return new ResponseEntity<>(Map.of("message", "Journal Not Found"), HttpStatus.NOT_FOUND);
    }
}
