package com.yy.appbase.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class GamePlayInfoDBBean_ implements EntityInfo<GamePlayInfoDBBean> {
    public static final Property<GamePlayInfoDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<GamePlayInfoDBBean> __CURSOR_FACTORY = null;
    public static final Class<GamePlayInfoDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<GamePlayInfoDBBean> __ID_PROPERTY = null;
    public static final GamePlayInfoDBBean_ __INSTANCE = null;
    public static final Property<GamePlayInfoDBBean> endTs = null;
    public static final Property<GamePlayInfoDBBean> ext = null;
    public static final Property<GamePlayInfoDBBean> from = null;
    public static final Property<GamePlayInfoDBBean> gameId = null;
    public static final Property<GamePlayInfoDBBean> gameMode = null;
    public static final Property<GamePlayInfoDBBean> gamingTs = null;
    public static final Property<GamePlayInfoDBBean> id = null;
    public static final Property<GamePlayInfoDBBean> lastVersion = null;
    public static final Property<GamePlayInfoDBBean> startTs = null;
    public static final Property<GamePlayInfoDBBean> uid = null;

    @Internal
    static final class a implements io.objectbox.internal.c<GamePlayInfoDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(GamePlayInfoDBBean r3) {
            return b(r3);
        }

        public long b(GamePlayInfoDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = GamePlayInfoDBBean.class;
        __CURSOR_FACTORY = new GamePlayInfoDBBeanCursor.a();
        __ID_GETTER = new a();
        GamePlayInfoDBBean_ r0 = new GamePlayInfoDBBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<GamePlayInfoDBBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<GamePlayInfoDBBean> r7 = new Property(r0, 1, 2, String.class, "gameId");
        gameId = r7;
        Property<GamePlayInfoDBBean> r8 = new Property(r0, 2, 3, r10, "startTs");
        startTs = r8;
        Property<GamePlayInfoDBBean> r11 = new Property(r0, 3, 4, r10, "endTs");
        endTs = r11;
        Property<GamePlayInfoDBBean> r12 = new Property(r0, 4, 5, r10, "gamingTs");
        gamingTs = r12;
        Class r14 = Integer.TYPE;
        Property<GamePlayInfoDBBean> r13 = new Property(r0, 5, 6, r14, "gameMode");
        gameMode = r13;
        Property<GamePlayInfoDBBean> r15 = new Property(r0, 6, 10, r14, RemoteMessageConst.FROM);
        from = r15;
        Property<GamePlayInfoDBBean> r16 = new Property(r0, 7, 7, r10, "uid");
        uid = r16;
        Property<GamePlayInfoDBBean> r17 = new Property(r0, 8, 8, String.class, "ext");
        ext = r17;
        Property<GamePlayInfoDBBean> r18 = new Property(r0, 9, 9, String.class, "lastVersion");
        lastVersion = r18;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11, r12, r13, r15, r16, r17, r18};
        __ID_PROPERTY = r9;
    }

    public GamePlayInfoDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<GamePlayInfoDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<GamePlayInfoDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "GamePlayInfoDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<GamePlayInfoDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 12;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "GamePlayInfoDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<GamePlayInfoDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<GamePlayInfoDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
