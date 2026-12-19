package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class GameResultDBBean_ implements EntityInfo<GameResultDBBean> {
    public static final Property<GameResultDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<GameResultDBBean> __CURSOR_FACTORY = null;
    public static final Class<GameResultDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<GameResultDBBean> __ID_PROPERTY = null;
    public static final GameResultDBBean_ __INSTANCE = null;
    public static final Property<GameResultDBBean> extend = null;
    public static final Property<GameResultDBBean> extendMap = null;
    public static final Property<GameResultDBBean> extendTwo = null;
    public static final Property<GameResultDBBean> gameid = null;
    public static final Property<GameResultDBBean> id = null;
    public static final Property<GameResultDBBean> isExitFromGame = null;
    public static final Property<GameResultDBBean> loses = null;
    public static final Property<GameResultDBBean> playTime = null;
    public static final Property<GameResultDBBean> users = null;
    public static final Property<GameResultDBBean> winners = null;

    @Internal
    static final class a implements io.objectbox.internal.c<GameResultDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(GameResultDBBean r3) {
            return b(r3);
        }

        public long b(GameResultDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = GameResultDBBean.class;
        __CURSOR_FACTORY = new GameResultDBBeanCursor.a();
        __ID_GETTER = new a();
        GameResultDBBean_ r0 = new GameResultDBBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<GameResultDBBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<GameResultDBBean> r7 = new Property(r0, 1, 2, String.class, "gameid");
        gameid = r7;
        Property<GameResultDBBean> r8 = new Property(r0, 2, 3, String.class, "users");
        users = r8;
        Property<GameResultDBBean> r11 = new Property(r0, 3, 4, String.class, "winners");
        winners = r11;
        Property<GameResultDBBean> r12 = new Property(r0, 4, 5, String.class, "loses");
        loses = r12;
        Property<GameResultDBBean> r13 = new Property(r0, 5, 6, r10, "playTime");
        playTime = r13;
        Property<GameResultDBBean> r14 = new Property(r0, 6, 7, String.class, "extend");
        extend = r14;
        Property<GameResultDBBean> r15 = new Property(r0, 7, 8, String.class, "extendTwo");
        extendTwo = r15;
        Property<GameResultDBBean> r16 = new Property(r0, 8, 9, String.class, "extendMap");
        extendMap = r16;
        Property<GameResultDBBean> r17 = new Property(r0, 9, 10, Boolean.TYPE, "isExitFromGame");
        isExitFromGame = r17;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11, r12, r13, r14, r15, r16, r17};
        __ID_PROPERTY = r9;
    }

    public GameResultDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<GameResultDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<GameResultDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "GameResultDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<GameResultDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 2;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "GameResultDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<GameResultDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<GameResultDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
