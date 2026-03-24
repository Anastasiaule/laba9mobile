package com.example.laba9.data.database;

import org.greenrobot.greendao.AbstractDaoSession;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.identityscope.IdentityScopeType;
import org.greenrobot.greendao.internal.DaoConfig;

import java.util.Map;

public class DaoSession extends AbstractDaoSession {
    private final DaoConfig participantDaoConfig;
    private final DaoConfig monsterDaoConfig; // Добавляем MonsterDao

    private final ParticipantDao participantDao;
    private final MonsterDao monsterDao; // Добавляем MonsterDao

    public DaoSession(Database db, IdentityScopeType type, Map<Class<? extends org.greenrobot.greendao.AbstractDao<?, ?>>, DaoConfig> daoConfigMap) {
        super(db);

        participantDaoConfig = daoConfigMap.get(ParticipantDao.class).clone();
        participantDaoConfig.initIdentityScope(type);

        monsterDaoConfig = daoConfigMap.get(MonsterDao.class).clone();
        monsterDaoConfig.initIdentityScope(type);

        participantDao = new ParticipantDao(participantDaoConfig, this);
        monsterDao = new MonsterDao(monsterDaoConfig, this);

        registerDao(Participant.class, participantDao);
        registerDao(Monster.class, monsterDao); // Регистрируем Monster
    }

    public void clear() {
        participantDaoConfig.clearIdentityScope();
        monsterDaoConfig.clearIdentityScope();
    }

    public ParticipantDao getParticipantDao() {
        return participantDao;
    }

    public MonsterDao getMonsterDao() {
        return monsterDao; // Добавляем геттер для MonsterDao
    }
}