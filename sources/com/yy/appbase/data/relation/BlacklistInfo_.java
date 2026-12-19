package com.yy.appbase.data.relation;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.internal.b;
import io.objectbox.internal.c;

/* JADX INFO: loaded from: classes5.dex */
public final class BlacklistInfo_ implements EntityInfo<BlacklistInfo> {
    public static final Property<BlacklistInfo>[] __ALL_PROPERTIES = null;
    public static final b<BlacklistInfo> __CURSOR_FACTORY = null;
    public static final Class<BlacklistInfo> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<BlacklistInfo> __ID_PROPERTY = null;
    public static final BlacklistInfo_ __INSTANCE = null;
    public static final Property<BlacklistInfo> blacked = null;
    public static final Property<BlacklistInfo> id = null;
    public static final Property<BlacklistInfo> timestamp = null;
    public static final Property<BlacklistInfo> uid = null;

    @Internal
    static final class a implements c<BlacklistInfo> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(BlacklistInfo r3) {
            return b(r3);
        }

        public long b(BlacklistInfo r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = BlacklistInfo.class;
        __CURSOR_FACTORY = new BlacklistInfoCursor.a();
        __ID_GETTER = new a();
        BlacklistInfo_ r0 = new BlacklistInfo_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<BlacklistInfo> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<BlacklistInfo> r7 = new Property(r0, 1, 2, r10, "uid");
        uid = r7;
        Property<BlacklistInfo> r8 = new Property(r0, 2, 3, r10, "timestamp");
        timestamp = r8;
        Property<BlacklistInfo> r11 = new Property(r0, 3, 4, Boolean.TYPE, "blacked");
        blacked = r11;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11};
        __ID_PROPERTY = r9;
    }

    public BlacklistInfo_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<BlacklistInfo>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public b<BlacklistInfo> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "BlacklistInfo";
    }

    @Override // io.objectbox.EntityInfo
    public Class<BlacklistInfo> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 60;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "BlacklistInfo";
    }

    @Override // io.objectbox.EntityInfo
    public c<BlacklistInfo> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<BlacklistInfo> getIdProperty() {
        return __ID_PROPERTY;
    }
}
