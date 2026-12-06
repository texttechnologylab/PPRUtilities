package org.texttechnologylab.data;

import java.util.Date;
import java.util.List;
import java.util.Set;

/**
 * Interface for a Speaker
 * @author Giuseppe Abrami
 */
public interface Speaker extends ParliamentObject {

    /**
     * Return the name of the Speaker
     * @return
     */
    public String getName();

    /**
     * Return the first Name of the Speaker
     * @return
     */
    public String getFirstName();

    /**
     * Return the profession of the Speaker
     * @return
     */
    public String getProfession();

    /**
     * Get the Birthday of the Speaker
     * @return
     */
    public Date getBirthday();

    /**
     * Get the Date of Death of the Speaker
     * @return
     */
    public Date getDateofDeath();

    /**
     * Get the academic title of the Speaker
     * @return
     */
    public String getAcademicTitle();

    /**
     * Get the party of the Speaker
     * @return
     */
    public String getParty();

    /**
     * Return the speaker's terms in parliament
     * @return
     */
    public Set<Integer> getPeriods();

    /**
     * Return the speaker's speeches in parliament
     * @return
     */
    public List<Speech> getSpeeches();

}
