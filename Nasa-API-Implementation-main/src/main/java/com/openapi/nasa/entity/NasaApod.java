package com.openapi.nasa.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Entity
@Table(name="apod")
@Builder
public class NasaApod {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)

    @Column(name="apod_id")
    private int id;

    @Column(name="apod_copyright")
    @Size(min=1, message = "is required")
    private String copyright;

    @Column(name="apod_date")
    @NotNull(message="is required")
    @Size(min=1,message="is required" )
    private String date;


    @Column(name="apod_explaination", columnDefinition = "TEXT")
    @Lob
    @NotNull(message="is required")
    @Size(min=1, message="is required")
    private String explanation;


    @Column(name="apod_hd_url")
    @Size(min =1, message="is required")
    private String hdurl;

    @NotNull(message="is required")
    @Column(name="apod_title")
    @Size(min=1,message="is required")
    private String title;


    @Column(name="apod_url")
    @NotNull(message = "is required")
    @Size(min=1, message = "is required")
    private String url;

    public NasaApod(){}


    public NasaApod(int id, String copyright, String date, String explanation, String title, String hdurl, String url) {
        this.id = id;
        this.copyright = copyright;
        this.date = date;
        this.explanation = explanation;
        this.title = title;
        this.hdurl = hdurl;
        this.url = url;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCopyright() {
        return copyright;
    }

    public void setCopyright(String copyright) {
        this.copyright = copyright;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explaination) {
        this.explanation = explaination;
    }

    public String getHdurl() {
        return hdurl;
    }

    public void setHdurl(String hdurl) {
        this.hdurl = hdurl;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override
    public String toString() {
        return "NasaApod{" +
                "id=" + id +
                ", copyright='" + copyright + '\'' +
                ", date='" + date + '\'' +
                ", explanation='" + explanation + '\'' +
                ", hdurl='" + hdurl + '\'' +
                ", title='" + title + '\'' +
                ", url='" + url + '\'' +
                '}';
    }
}
