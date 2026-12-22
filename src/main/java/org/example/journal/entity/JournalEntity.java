package org.example.journal.entity;

import lombok.Data;
import lombok.NonNull;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document
@Data
public class JournalEntity {
    @Id
    private ObjectId id;

    @NonNull
    private String name;
    @NonNull
    private String description;

    private LocalDate date;
}
