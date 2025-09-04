

package com.mycompany.series;

/**
 *
 * @author lab_services_student
 */
public class SeriesModel {
    public String SeriesId;
    public String SeriesName;
    public String SeriesAge;
    public String SeriesNumberOfEpisodes;

    public SeriesModel(String id, String name, String age, String episodes) {
        this.SeriesId = id;
        this.SeriesName = name;
        this.SeriesAge = age;
        this.SeriesNumberOfEpisodes = episodes;
    }

    
    public String toString() {
        return "Series ID: " + SeriesId +
                "\nSeries Name: " + SeriesName +
                "\nAge Restriction: " + SeriesAge +
                "\nNumber of Episodes: " + SeriesNumberOfEpisodes;
    }
}
    

