package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class RecommendGameCoverDb_ implements EntityInfo<RecommendGameCoverDb> {
    public static final Property<RecommendGameCoverDb>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<RecommendGameCoverDb> __CURSOR_FACTORY = null;
    public static final Class<RecommendGameCoverDb> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<RecommendGameCoverDb> __ID_PROPERTY = null;
    public static final RecommendGameCoverDb_ __INSTANCE = null;
    public static final Property<RecommendGameCoverDb> displayTimes = null;
    public static final Property<RecommendGameCoverDb> gameId = null;
    public static final Property<RecommendGameCoverDb> id = null;
    public static final Property<RecommendGameCoverDb> videoUrl = null;

    @Internal
    static final class a implements io.objectbox.internal.c<RecommendGameCoverDb> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(RecommendGameCoverDb r3) {
            return b(r3);
        }

        public long b(RecommendGameCoverDb r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = RecommendGameCoverDb.class;
        __CURSOR_FACTORY = new RecommendGameCoverDbCursor.a();
        __ID_GETTER = new a();
        RecommendGameCoverDb_ r0 = new RecommendGameCoverDb_();
        __INSTANCE = r0;
        Property<RecommendGameCoverDb> r9 = new Property(r0, 0, 1, Long.TYPE, "id", true, "id");
        id = r9;
        Property<RecommendGameCoverDb> r7 = new Property(r0, 1, 2, String.class, "gameId");
        gameId = r7;
        Property<RecommendGameCoverDb> r8 = new Property(r0, 2, 3, String.class, "videoUrl");
        videoUrl = r8;
        Property<RecommendGameCoverDb> r10 = new Property(r0, 3, 5, Integer.TYPE, "displayTimes");
        displayTimes = r10;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r10};
        __ID_PROPERTY = r9;
    }

    public RecommendGameCoverDb_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<RecommendGameCoverDb>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<RecommendGameCoverDb> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "RecommendGameCoverDb";
    }

    @Override // io.objectbox.EntityInfo
    public Class<RecommendGameCoverDb> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 19;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "RecommendGameCoverDb";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<RecommendGameCoverDb> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<RecommendGameCoverDb> getIdProperty() {
        return __ID_PROPERTY;
    }
}
