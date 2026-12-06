package org.texttechnologylab.data;

import java.text.ParseException;
import java.util.Date;
import java.util.List;

/**
 * Interface for a speech
 * @author Giuseppe Abrami
 */
public interface Speech extends ParliamentObject {

    /**
     * Return the Text of the speech
     * @return
     */
    public String getText();

    /**
     * Return the Speaker
     * @return
     */
    public Speaker getSpeaker();

    /**
     * Get the period
     * @return
     */
    public int getWP();

    /**
     * Get the Date
     * @return
     * @throws ParseException
     */
    public Date getDate() throws ParseException;

    /**
     * Get the protocolID
     * @return
     */
    public int getProtocolID();
}
