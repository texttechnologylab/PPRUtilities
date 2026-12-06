package org.texttechnologylab.data;

import org.bson.Document;

/**
 * Central factory for creating objects.
 * @author Giuseppe Abrami
 */
public interface ParliamentFactory {
    /**
     * Create a Speaker based on a database-entry
     * @param bsonDocument
     * @return
     */
    Speaker getSpeaker(Document bsonDocument);

    /**
     * Create a Speech based on a database-entry
     * @param bsonDocument
     * @return
     */
    Speech getSpeech(Document bsonDocument);
}
