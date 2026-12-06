package org.texttechnologylab.data;

import org.json.JSONObject;

/**
 * Top-Class for the ParliamentaryService
 * @author Giuseppe Abrami
 */
public interface ParliamentObject extends Comparable<ParliamentObject>, JSONDocument {
    public String getID();
    public String toString();
}
