package com.portafolio.shorturl.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name="links")
public class Link {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private String originalUrl;
    private String code;
    private long visits = 0;
    public Link() {}
    public Link(String originalUrl, String code) { this.originalUrl = originalUrl; this.code = code; }
    public Long getId() { return id; }
    public String getOriginalUrl() { return originalUrl; }
    public void setOriginalUrl(String v) { this.originalUrl = v; }
    public String getCode() { return code; }
    public void setCode(String v) { this.code = v; }
    public long getVisits() { return visits; }
    public void setVisits(long v) { this.visits = v; }
}
