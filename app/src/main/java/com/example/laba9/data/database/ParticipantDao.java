package com.example.laba9.data.database;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;

import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.internal.DaoConfig;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;

import java.util.List;

public class ParticipantDao extends AbstractDao<Participant, Long> {
    public static final String TABLENAME = "PARTICIPANT";
    private DaoSession daoSession;

    public static class Properties {
        public final static Property Id = new Property(0, Long.class, "id", true, "_id");
        public final static Property Name = new Property(1, String.class, "name", false, "NAME");
        public final static Property Type = new Property(2, String.class, "type", false, "TYPE");
        public final static Property CreatedDate = new Property(3, java.util.Date.class, "createdDate", false, "CREATED_DATE");
        public final static Property MonsterId = new Property(4, Long.class, "monsterId", false, "MONSTER_ID"); // НОВОЕ СВОЙСТВО
    }

    public ParticipantDao(DaoConfig config) {
        super(config);
    }

    public ParticipantDao(DaoConfig config, DaoSession daoSession) {
        super(config, daoSession);
    }

    public static void createTable(Database db, boolean ifNotExists) {
        String constraint = ifNotExists ? "IF NOT EXISTS " : "";
        db.execSQL("CREATE TABLE " + constraint + "\"PARTICIPANT\" (" +
                "\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ," +
                "\"NAME\" TEXT UNIQUE ," +
                "\"TYPE\" TEXT NOT NULL ," +
                "\"CREATED_DATE\" INTEGER NOT NULL ," +
                "\"MONSTER_ID\" INTEGER," + // НОВАЯ КОЛОНКА
                "FOREIGN KEY (\"MONSTER_ID\") REFERENCES \"MONSTER\"(\"_id\") ON DELETE SET NULL);"); // FOREIGN KEY
    }

    public static void dropTable(Database db, boolean ifExists) {
        String sql = "DROP TABLE " + (ifExists ? "IF EXISTS " : "") + "\"PARTICIPANT\"";
        db.execSQL(sql);
    }

    @Override
    protected final void bindValues(DatabaseStatement stmt, Participant entity) {
        stmt.clearBindings();

        Long id = entity.getId();
        if (id != null) {
            stmt.bindLong(1, id);
        }
        stmt.bindString(2, entity.getName());
        stmt.bindString(3, entity.getType());
        stmt.bindLong(4, entity.getCreatedDate().getTime());

        // ПРИВЯЗКА monsterId
        Long monsterId = entity.getMonsterId();
        if (monsterId != null) {
            stmt.bindLong(5, monsterId);
        } else {
            stmt.bindNull(5);
        }
    }

    @Override
    protected final void bindValues(SQLiteStatement stmt, Participant entity) {
        stmt.clearBindings();

        Long id = entity.getId();
        if (id != null) {
            stmt.bindLong(1, id);
        }
        stmt.bindString(2, entity.getName());
        stmt.bindString(3, entity.getType());
        stmt.bindLong(4, entity.getCreatedDate().getTime());

        // ПРИВЯЗКА monsterId
        Long monsterId = entity.getMonsterId();
        if (monsterId != null) {
            stmt.bindLong(5, monsterId);
        } else {
            stmt.bindNull(5);
        }
    }

    @Override
    public Long readKey(Cursor cursor, int offset) {
        return cursor.isNull(offset + 0) ? null : cursor.getLong(offset + 0);
    }

    @Override
    public Participant readEntity(Cursor cursor, int offset) {
        Participant entity = new Participant(
                cursor.isNull(offset + 0) ? null : cursor.getLong(offset + 0),
                cursor.getString(offset + 1),
                cursor.getString(offset + 2),
                new java.util.Date(cursor.getLong(offset + 3)),
                cursor.isNull(offset + 4) ? null : cursor.getLong(offset + 4) // monsterId
        );
        return entity;
    }

    @Override
    public void readEntity(Cursor cursor, Participant entity, int offset) {
        entity.setId(cursor.isNull(offset + 0) ? null : cursor.getLong(offset + 0));
        entity.setName(cursor.getString(offset + 1));
        entity.setType(cursor.getString(offset + 2));
        entity.setCreatedDate(new java.util.Date(cursor.getLong(offset + 3)));
        entity.setMonsterId(cursor.isNull(offset + 4) ? null : cursor.getLong(offset + 4)); // monsterId
    }

    @Override
    protected final Long updateKeyAfterInsert(Participant entity, long rowId) {
        entity.setId(rowId);
        return rowId;
    }

    @Override
    public Long getKey(Participant entity) {
        if (entity != null) {
            return entity.getId();
        } else {
            return null;
        }
    }

    @Override
    public boolean hasKey(Participant entity) {
        return entity.getId() != null;
    }

    @Override
    protected final boolean isEntityUpdateable() {
        return true;
    }

    @Override
    public long insert(Participant entity) {
        return super.insert(entity);
    }

    public List<Participant> loadAll() {
        return super.loadAll();
    }

    public Participant load(Long key) {
        return super.load(key);
    }

    public void update(Participant entity) {
        super.update(entity);
    }

    public void delete(Participant entity) {
        super.delete(entity);
    }

    public void deleteAll() {
        super.deleteAll();
    }


    public Participant getParticipantByName(String name) {
        List<Participant> list = queryBuilder()
                .where(Properties.Name.eq(name))
                .list();
        return list.isEmpty() ? null : list.get(0);
    }

    public List<Participant> getParticipantsByMonsterId(Long monsterId) {
        return queryBuilder()
                .where(Properties.MonsterId.eq(monsterId))
                .list();
    }


    public List<Participant> getAllMonsterParticipants() {
        return queryBuilder()
                .where(Properties.MonsterId.isNotNull())
                .list();
    }

    public List<Participant> getAllPlayerParticipants() {
        return queryBuilder()
                .where(Properties.MonsterId.isNull())
                .list();
    }

    public Participant getParticipantWithMonster(Long participantId) {
        Participant participant = load(participantId);
        if (participant != null && participant.getMonsterId() != null) {
            // Загружаем связанного монстра через DaoSession
            MonsterDao monsterDao = daoSession.getMonsterDao();
            Monster monster = monsterDao.load(participant.getMonsterId());
        }
        return participant;
    }


    public void deleteParticipantsByMonsterId(Long monsterId) {
        List<Participant> participants = getParticipantsByMonsterId(monsterId);
        for (Participant participant : participants) {
            delete(participant);
        }
    }
}
