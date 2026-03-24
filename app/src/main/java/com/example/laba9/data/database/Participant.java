package com.example.laba9.data.database;
import org.greenrobot.greendao.annotation.Entity;
import org.greenrobot.greendao.annotation.Id;
import org.greenrobot.greendao.annotation.Index;
import org.greenrobot.greendao.annotation.Property;
import org.greenrobot.greendao.annotation.Generated;

import java.util.Date;

@Entity(
        indexes = {
                @Index(value = "name", unique = true),
                @Index(value = "monsterId")  // Индекс для быстрого поиска
        }
)
public class Participant {
    @Id
    private Long id;

    private String name;
    private String type;
    private Date createdDate;


    @Property(nameInDb = "MONSTER_ID")
    private Long monsterId;

    @Generated(hash = 79128262)
    public Participant(Long id, String name, String type, Date createdDate, Long monsterId) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.createdDate = createdDate;
        this.monsterId = monsterId;
    }

    @Generated(hash = 1852702658)
    public Participant() {
    }

    // Геттеры и сеттеры
    public Long getId() { return this.id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return this.name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return this.type; }
    public void setType(String type) { this.type = type; }

    public Date getCreatedDate() { return this.createdDate; }
    public void setCreatedDate(Date createdDate) { this.createdDate = createdDate; }

    public Long getMonsterId() { return this.monsterId; }
    public void setMonsterId(Long monsterId) { this.monsterId = monsterId; }
}
