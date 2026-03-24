package com.example.laba9.data.database;
import org.greenrobot.greendao.annotation.Entity;
import org.greenrobot.greendao.annotation.Id;
import org.greenrobot.greendao.annotation.Index;
import org.greenrobot.greendao.annotation.ToMany;
import org.greenrobot.greendao.annotation.Generated;

import java.util.List;

@Entity(
        indexes = {
                @Index(value = "name", unique = true)
        }
)
public class Monster {
    @Id
    private Long id;

    private String name;
    private String type;
    private int health;
    private int damage;
    private String description;

    @ToMany(referencedJoinProperty = "monsterId")
    private List<Participant> participants;

    @Generated(hash = 1043525490)
    public Monster(Long id, String name, String type, int health, int damage,
                   String description) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.health = health;
        this.damage = damage;
        this.description = description;
    }

    @Generated(hash = 1150337756)
    public Monster() {
    }
    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getHealth() {
        return this.health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getDamage() {
        return this.damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
