package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class LikeDb_ implements EntityInfo<LikeDb> {
    public static final Property<LikeDb>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<LikeDb> __CURSOR_FACTORY = null;
    public static final Class<LikeDb> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<LikeDb> __ID_PROPERTY = null;
    public static final LikeDb_ __INSTANCE = null;
    public static final Property<LikeDb> id = null;
    public static final Property<LikeDb> uid = null;

    @Internal
    static final class a implements io.objectbox.internal.c<LikeDb> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(LikeDb r3) {
            return b(r3);
        }

        public long b(LikeDb r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = LikeDb.class;
        __CURSOR_FACTORY = new LikeDbCursor.a();
        __ID_GETTER = new a();
        LikeDb_ r0 = new LikeDb_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<LikeDb> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<LikeDb> r7 = new Property(r0, 1, 2, r10, "uid");
        uid = r7;
        __ALL_PROPERTIES = new Property[]{r9, r7};
        __ID_PROPERTY = r9;
    }

    public LikeDb_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<LikeDb>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<LikeDb> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "LikeDb";
    }

    @Override // io.objectbox.EntityInfo
    public Class<LikeDb> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 7;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "LikeDb";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<LikeDb> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<LikeDb> getIdProperty() {
        return __ID_PROPERTY;
    }
}
