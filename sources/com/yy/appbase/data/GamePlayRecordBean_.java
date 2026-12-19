package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class GamePlayRecordBean_ implements EntityInfo<GamePlayRecordBean> {
    public static final Property<GamePlayRecordBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<GamePlayRecordBean> __CURSOR_FACTORY = null;
    public static final Class<GamePlayRecordBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<GamePlayRecordBean> __ID_PROPERTY = null;
    public static final GamePlayRecordBean_ __INSTANCE = null;
    public static final Property<GamePlayRecordBean> fromPlayTimes = null;
    public static final Property<GamePlayRecordBean> gameId = null;
    public static final Property<GamePlayRecordBean> goldPlaytimes = null;
    public static final Property<GamePlayRecordBean> id = null;
    public static final Property<GamePlayRecordBean> playtimes = null;

    @Internal
    static final class a implements io.objectbox.internal.c<GamePlayRecordBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(GamePlayRecordBean r3) {
            return b(r3);
        }

        public long b(GamePlayRecordBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = GamePlayRecordBean.class;
        __CURSOR_FACTORY = new GamePlayRecordBeanCursor.a();
        __ID_GETTER = new a();
        GamePlayRecordBean_ r0 = new GamePlayRecordBean_();
        __INSTANCE = r0;
        Property<GamePlayRecordBean> r11 = new Property(r0, 0, 1, Long.TYPE, "id", true, "id");
        id = r11;
        Property<GamePlayRecordBean> r12 = new Property(r0, 1, 2, String.class, "gameId");
        gameId = r12;
        Class r14 = Integer.TYPE;
        Property<GamePlayRecordBean> r13 = new Property(r0, 2, 3, r14, "playtimes");
        playtimes = r13;
        Property<GamePlayRecordBean> r15 = new Property(r0, 3, 5, String.class, "fromPlayTimes", false, "fromPlayTimes", MapStringConverter.class, Map.class);
        fromPlayTimes = r15;
        Property<GamePlayRecordBean> r7 = new Property(r0, 4, 4, r14, "goldPlaytimes");
        goldPlaytimes = r7;
        __ALL_PROPERTIES = new Property[]{r11, r12, r13, r15, r7};
        __ID_PROPERTY = r11;
    }

    public GamePlayRecordBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<GamePlayRecordBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<GamePlayRecordBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "GamePlayRecordBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<GamePlayRecordBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 13;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "GamePlayRecordBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<GamePlayRecordBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<GamePlayRecordBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
