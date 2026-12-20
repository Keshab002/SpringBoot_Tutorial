//package org.example.journal.controller;
//
//import org.example.journal.entity.JournalEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/journal")
//public class JournalController {
//    // write now no database is connected so storing data in inLine Memory
//    HashMap<Long, JournalEntity> journals = new HashMap<>(Map.of(
//            1L, new JournalEntity(1L, "First Journal", "Today was great!"),
//            2L, new JournalEntity(2L, "Second Journal", "Learned Java today."),
//            3L, new JournalEntity(3L, "Third Journal", "Went for a walk.")
//    ));
//
//    @GetMapping("/getAllJournals")
//    public JournalEntity[] getAllJournals(){
//        return journals.values().toArray(new JournalEntity[0]);
//    }
//
//    @PostMapping("/addJournal")
//    public JournalEntity addJournalEntry(@RequestBody JournalEntity journal)
//    {
//        journals.put(journal.getId(), journal);
//        return journals.get(journal.getId());
//    }
//
//    @PutMapping("/updateJournal")
//    public JournalEntity updateJournalEntry(@RequestBody JournalEntity journal)
//    {
//        journals.replace(journal.getId(), journal);
//        return journals.get(journal.getId());
//    }
//
//    @DeleteMapping("/deleteJournal/{id}")
//    public Map<String, String> deleteJournalEntry(@PathVariable Long id) {
//        journals.remove(id);
//        return Map.of("message", "Entry Successfully Deleted!!!!!!!!");
//    }
//}
