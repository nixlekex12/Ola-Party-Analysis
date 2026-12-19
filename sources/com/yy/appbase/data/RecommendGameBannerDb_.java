package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class RecommendGameBannerDb_ implements EntityInfo<RecommendGameBannerDb> {
    public static final Property<RecommendGameBannerDb>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<RecommendGameBannerDb> __CURSOR_FACTORY = null;
    public static final Class<RecommendGameBannerDb> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<RecommendGameBannerDb> __ID_PROPERTY = null;
    public static final RecommendGameBannerDb_ __INSTANCE = null;
    public static final Property<RecommendGameBannerDb> gameId = null;
    public static final Property<RecommendGameBannerDb> id = null;
    public static final Property<RecommendGameBannerDb> imgUrl = null;
    public static final Property<RecommendGameBannerDb> jumpUri = null;
    public static final Property<RecommendGameBannerDb> pushTimes = null;
    public static final Property<RecommendGameBannerDb> recommendTimes = null;

    @Internal
    static final class a implements io.objectbox.internal.c<RecommendGameBannerDb> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(RecommendGameBannerDb r3) {
            return b(r3);
        }

        public long b(RecommendGameBannerDb r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = RecommendGameBannerDb.class;
        __CURSOR_FACTORY = new RecommendGameBannerDbCursor.a();
        __ID_GETTER = new a();
        RecommendGameBannerDb_ r0 = new RecommendGameBannerDb_();
        __INSTANCE = r0;
        Property<RecommendGameBannerDb> r9 = new Property(r0, 0, 1, Long.TYPE, "id", true, "id");
        id = r9;
        Property<RecommendGameBannerDb> r7 = new Property(r0, 1, 2, String.class, "gameId");
        gameId = r7;
        Property<RecommendGameBannerDb> r8 = new Property(r0, 2, 3, String.class, "imgUrl");
        imgUrl = r8;
        Property<RecommendGameBannerDb> r10 = new Property(r0, 3, 4, String.class, "jumpUri");
        jumpUri = r10;
        Class r12 = Integer.TYPE;
        Property<RecommendGameBannerDb> r11 = new Property(r0, 4, 5, r12, "recommendTimes");
        recommendTimes = r11;
        Property<RecommendGameBannerDb> r13 = new Property(r0, 5, 6, r12, "pushTimes");
        pushTimes = r13;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r10, r11, r13};
        __ID_PROPERTY = r9;
    }

    public RecommendGameBannerDb_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<RecommendGameBannerDb>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<RecommendGameBannerDb> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "RecommendGameBannerDb";
    }

    @Override // io.objectbox.EntityInfo
    public Class<RecommendGameBannerDb> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 18;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "RecommendGameBannerDb";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<RecommendGameBannerDb> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<RecommendGameBannerDb> getIdProperty() {
        return __ID_PROPERTY;
    }
}
