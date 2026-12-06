package org.texttechnologylab.data;

import org.json.JSONObject;

/**
 * Interface for Serializing to JSON
 * @author Giuseppe Abrami
 */
public interface JSONDocument {
    JSONObject toJSON();
}
