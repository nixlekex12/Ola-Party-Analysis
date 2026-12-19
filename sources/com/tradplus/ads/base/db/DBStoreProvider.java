package com.tradplus.ads.base.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.tradplus.ads.base.db.api.cache.Store;
import com.tradplus.ads.base.db.api.cache.StoreProvider;
import com.tradplus.ads.base.db.dao.AdSourceFrenquencyDao;
import com.tradplus.ads.base.db.dao.AdUnitConfigDao;
import com.tradplus.ads.base.db.dao.AdUnitFrenquencyDao;
import com.tradplus.ads.base.db.dao.BaseDao;
import com.tradplus.ads.base.db.dao.EventAdxDao;
import com.tradplus.ads.base.db.dao.EventCrossDao;
import com.tradplus.ads.base.db.dao.EventDao;
import com.tradplus.ads.base.db.dao.KVEntityDao;
import com.tradplus.ads.base.db.dao.SimplifyEventDao;
import com.tradplus.ads.base.db.dao.TrackDao;
import com.tradplus.ads.base.db.dao.UvaEcpmConfigDao;
import com.tradplus.ads.base.db.entity.AdSourceFrenquency;
import com.tradplus.ads.base.db.entity.AdUnitConfig;
import com.tradplus.ads.base.db.entity.AdUnitFrenquency;
import com.tradplus.ads.base.db.entity.Event;
import com.tradplus.ads.base.db.entity.EventAdx;
import com.tradplus.ads.base.db.entity.EventCross;
import com.tradplus.ads.base.db.entity.EventSimplify;
import com.tradplus.ads.base.db.entity.KVEntity;
import com.tradplus.ads.base.db.entity.Tracks;
import com.tradplus.ads.base.db.entity.UvaEcpmConfig;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class DBStoreProvider implements StoreProvider<String> {
    private static HashMap<Class<?>, DaoOwner> daosMap;
    private static volatile SQLiteDatabase database;

    /* JADX INFO: renamed from: com.tradplus.ads.base.db.DBStoreProvider$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class DaoOwner<T extends BaseDao> {
        private volatile BaseDao<T> baseDao;
        private final Class<? extends BaseDao> daoClass;

        /* JADX WARN: Multi-variable type inference failed */
        private DaoOwner(Class<T> r1) {
            this.daoClass = r1;
        }

        /* synthetic */ DaoOwner(Class r1, AnonymousClass1 r2) {
            this(r1);
        }

        static /* synthetic */ BaseDao access$100(DaoOwner r0, SQLiteDatabase r1) {
            return r0.getBaseDao(r1);
        }

        private BaseDao<T> getBaseDao(SQLiteDatabase r6) {
            if (this.baseDao != null) goto L28;
            monitor-enter(this);
        L24:
            th = move-exception;
            throw th;
        L6:
            if (this.baseDao == null) goto L29;
        L22:
            monitor-exit(this);     // Catch: Throwable -> L24
            goto L28
        L29:
            if (r6 != null) goto L12;
            this.baseDao = this.daoClass.getConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L14 Throwable -> L24
            BaseDao<T> r7 = this.baseDao;     // Catch: Exception -> L14 Throwable -> L24
            monitor-exit(this);     // Catch: Throwable -> L24
            return r7;
        L12:
            this.baseDao = this.daoClass.getDeclaredConstructor(new Class[]{SQLiteDatabase.class}).newInstance(new Object[]{r6});     // Catch: Exception -> L14 Throwable -> L24
        L17:
            if (this.baseDao != null) goto L22;
            this.baseDao = this.daoClass.getConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Throwable -> L20
        L20:
            th = move-exception;
            th.printStackTrace();     // Catch: Throwable -> L24
        L14:
            e = move-exception;
            e.printStackTrace();     // Catch: Throwable -> L24
        L28:
            return this.baseDao;
        }
    }

    static {
        HashMap<Class<?>, DaoOwner> r0 = new HashMap();
        daosMap = r0;
        AnonymousClass1 r3 = null;
        r0.put(AdSourceFrenquency.class, new DaoOwner(AdSourceFrenquencyDao.class, r3));
        daosMap.put(AdUnitConfig.class, new DaoOwner(AdUnitConfigDao.class, r3));
        daosMap.put(AdUnitFrenquency.class, new DaoOwner(AdUnitFrenquencyDao.class, r3));
        daosMap.put(Event.class, new DaoOwner(EventDao.class, r3));
        daosMap.put(EventSimplify.class, new DaoOwner(SimplifyEventDao.class, r3));
        daosMap.put(EventCross.class, new DaoOwner(EventCrossDao.class, r3));
        daosMap.put(EventAdx.class, new DaoOwner(EventAdxDao.class, r3));
        daosMap.put(KVEntity.class, new DaoOwner(KVEntityDao.class, r3));
        daosMap.put(UvaEcpmConfig.class, new DaoOwner(UvaEcpmConfigDao.class, r3));
        daosMap.put(Tracks.class, new DaoOwner(TrackDao.class, r3));
    }

    private DBStoreProvider(Context r3) {
        if (database == null) goto L5;
        return;
    L5:
        monitor-enter(DBStoreProvider.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (database == null) goto L16;
    L9:
        monitor-exit(DBStoreProvider.class);     // Catch: Throwable -> L11
        return;
    L16:
        database = new TradPlusDB(r3.getApplicationContext()).getDatabase();     // Catch: Throwable -> L15
        goto L9
    }

    public static DBStoreProvider create(Context r1) {
        return new DBStoreProvider(r1);
    }

    @Override // com.tradplus.ads.base.db.api.cache.StoreProvider
    public <V> Store<String, V> getStore(Class<V> r2) {
        return DaoOwner.access$100(daosMap.get(r2), database);
    }
}
