package com.example.laba9.data.database;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.internal.DaoConfig;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import java.util.List;

public class MonsterDao extends AbstractDao<Monster, Long> {
    public static final String TABLENAME = "MONSTER";

    public static class Properties {
        public final static Property Id = new Property(0, Long.class, "id", true, "_id");
        public final static Property Name = new Property(1, String.class, "name", false, "NAME");
        public final static Property Type = new Property(2, String.class, "type", false, "TYPE");
        public final static Property Health = new Property(3, Integer.class, "health", false, "HEALTH");
        public final static Property Damage = new Property(4, Integer.class, "damage", false, "DAMAGE");
        public final static Property Description = new Property(5, String.class, "description", false, "DESCRIPTION");
    }

    public MonsterDao(DaoConfig config) {
        super(config);
    }

    public MonsterDao(DaoConfig config, DaoSession daoSession) {
        super(config, daoSession);
    }

    public static void createTable(Database db, boolean ifNotExists) {
        String constraint = ifNotExists ? "IF NOT EXISTS " : "";
        db.execSQL("CREATE TABLE " + constraint + "\"MONSTER\" (" +
                "\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ," +
                "\"NAME\" TEXT UNIQUE ," +
                "\"TYPE\" TEXT NOT NULL ," +
                "\"HEALTH\" INTEGER NOT NULL ," +
                "\"DAMAGE\" INTEGER NOT NULL ," +
                "\"DESCRIPTION\" TEXT);");
    }

    public static void dropTable(Database db, boolean ifExists) {
        String sql = "DROP TABLE " + (ifExists ? "IF EXISTS " : "") + "\"MONSTER\"";
        db.execSQL(sql);
    }

    @Override
    protected void bindValues(DatabaseStatement stmt, Monster entity) {
        stmt.clearBindings();
        Long id = entity.getId();
        if (id != null) stmt.bindLong(1, id);
        stmt.bindString(2, entity.getName());
        stmt.bindString(3, entity.getType());
        stmt.bindLong(4, entity.getHealth());
        stmt.bindLong(5, entity.getDamage());
        String description = entity.getDescription();
        if (description != null) stmt.bindString(6, description);
    }

    @Override
    protected void bindValues(SQLiteStatement stmt, Monster entity) {
        stmt.clearBindings();
        Long id = entity.getId();
        if (id != null) stmt.bindLong(1, id);
        stmt.bindString(2, entity.getName());
        stmt.bindString(3, entity.getType());
        stmt.bindLong(4, entity.getHealth());
        stmt.bindLong(5, entity.getDamage());
        String description = entity.getDescription();
        if (description != null) stmt.bindString(6, description);
    }

    @Override
    public Long readKey(Cursor cursor, int offset) {
        return cursor.isNull(offset + 0) ? null : cursor.getLong(offset + 0);
    }

    @Override
    public Monster readEntity(Cursor cursor, int offset) {
        return new Monster(
                cursor.isNull(offset + 0) ? null : cursor.getLong(offset + 0),
                cursor.getString(offset + 1),
                cursor.getString(offset + 2),
                cursor.getInt(offset + 3),
                cursor.getInt(offset + 4),
                cursor.isNull(offset + 5) ? null : cursor.getString(offset + 5)
        );
    }

    @Override
    public void readEntity(Cursor cursor, Monster entity, int offset) {
        entity.setId(cursor.isNull(offset + 0) ? null : cursor.getLong(offset + 0));
        entity.setName(cursor.getString(offset + 1));
        entity.setType(cursor.getString(offset + 2));
        entity.setHealth(cursor.getInt(offset + 3));
        entity.setDamage(cursor.getInt(offset + 4));
        entity.setDescription(cursor.isNull(offset + 5) ? null : cursor.getString(offset + 5));
    }

    @Override
    protected Long updateKeyAfterInsert(Monster entity, long rowId) {
        entity.setId(rowId);
        return rowId;
    }

    @Override
    public Long getKey(Monster entity) {
        if (entity != null) return entity.getId();
        return null;
    }

    @Override
    public boolean hasKey(Monster entity) {
        return entity.getId() != null;
    }

    @Override
    protected boolean isEntityUpdateable() {
        return true;
    }

    public Monster getMonsterByName(String name) {
        List<Monster> list = queryBuilder()
                .where(Properties.Name.eq(name))
                .list();
        return list.isEmpty() ? null : list.get(0);
    }


    public boolean deleteMonsterByName(String name) {
        Monster monster = getMonsterByName(name);
        if (monster != null) {
            delete(monster);
            return true;
        }
        return false;
    }
}