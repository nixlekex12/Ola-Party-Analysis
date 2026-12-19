package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class GameSaveDataDBBean_ implements EntityInfo<GameSaveDataDBBean> {
    public static final Property<GameSaveDataDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<GameSaveDataDBBean> __CURSOR_FACTORY = null;
    public static final Class<GameSaveDataDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<GameSaveDataDBBean> __ID_PROPERTY = null;
    public static final GameSaveDataDBBean_ __INSTANCE = null;
    public static final Property<GameSaveDataDBBean> context = null;
    public static final Property<GameSaveDataDBBean> id = null;
    public static final Property<GameSaveDataDBBean> key = null;
    public static final Property<GameSaveDataDBBean> ts = null;
    public static final Property<GameSaveDataDBBean> value = null;

    @Internal
    static final class a implements io.objectbox.internal.c<GameSaveDataDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(GameSaveDataDBBean r3) {
            return b(r3);
        }

        public long b(GameSaveDataDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = GameSaveDataDBBean.class;
        __CURSOR_FACTORY = new GameSaveDataDBBeanCursor.a();
        __ID_GETTER = new a();
        GameSaveDataDBBean_ r0 = new GameSaveDataDBBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<GameSaveDataDBBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<GameSaveDataDBBean> r7 = new Property(r0, 1, 2, String.class, "key");
        key = r7;
        Property<GameSaveDataDBBean> r8 = new Property(r0, 2, 3, String.class, "value");
        value = r8;
        Property<GameSaveDataDBBean> r11 = new Property(r0, 3, 4, String.class, "context");
        context = r11;
        Property<GameSaveDataDBBean> r12 = new Property(r0, 4, 5, r10, "ts");
        ts = r12;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11, r12};
        __ID_PROPERTY = r9;
    }

    public GameSaveDataDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<GameSaveDataDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<GameSaveDataDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "GameSaveDataDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<GameSaveDataDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 14;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "GameSaveDataDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<GameSaveDataDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<GameSaveDataDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
