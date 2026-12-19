package com.yy.appbase.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class GameIConNotifyDBBean_ implements EntityInfo<GameIConNotifyDBBean> {
    public static final Property<GameIConNotifyDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<GameIConNotifyDBBean> __CURSOR_FACTORY = null;
    public static final Class<GameIConNotifyDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<GameIConNotifyDBBean> __ID_PROPERTY = null;
    public static final GameIConNotifyDBBean_ __INSTANCE = null;
    public static final Property<GameIConNotifyDBBean> content = null;
    public static final Property<GameIConNotifyDBBean> endTs = null;
    public static final Property<GameIConNotifyDBBean> gameId = null;
    public static final Property<GameIConNotifyDBBean> hasRead = null;
    public static final Property<GameIConNotifyDBBean> iconUrl = null;
    public static final Property<GameIConNotifyDBBean> id = null;
    public static final Property<GameIConNotifyDBBean> intervalLimit = null;
    public static final Property<GameIConNotifyDBBean> key = null;
    public static final Property<GameIConNotifyDBBean> limit = null;
    public static final Property<GameIConNotifyDBBean> notifySendTime = null;
    public static final Property<GameIConNotifyDBBean> priority = null;
    public static final Property<GameIConNotifyDBBean> seq = null;
    public static final Property<GameIConNotifyDBBean> startTs = null;

    @Internal
    static final class a implements io.objectbox.internal.c<GameIConNotifyDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(GameIConNotifyDBBean r3) {
            return b(r3);
        }

        public long b(GameIConNotifyDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = GameIConNotifyDBBean.class;
        __CURSOR_FACTORY = new GameIConNotifyDBBeanCursor.a();
        __ID_GETTER = new a();
        GameIConNotifyDBBean_ r0 = new GameIConNotifyDBBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<GameIConNotifyDBBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<GameIConNotifyDBBean> r7 = new Property(r0, 1, 2, String.class, "seq");
        seq = r7;
        Property<GameIConNotifyDBBean> r8 = new Property(r0, 2, 3, String.class, "gameId");
        gameId = r8;
        Property<GameIConNotifyDBBean> r11 = new Property(r0, 3, 4, String.class, "iconUrl");
        iconUrl = r11;
        Property<GameIConNotifyDBBean> r12 = new Property(r0, 4, 5, String.class, RemoteMessageConst.Notification.CONTENT);
        content = r12;
        Class r14 = Integer.TYPE;
        Property<GameIConNotifyDBBean> r13 = new Property(r0, 5, 6, r14, RemoteMessageConst.Notification.PRIORITY);
        priority = r13;
        Property<GameIConNotifyDBBean> r15 = new Property(r0, 6, 7, r10, "startTs");
        startTs = r15;
        Property<GameIConNotifyDBBean> r16 = new Property(r0, 7, 8, r10, "endTs");
        endTs = r16;
        Property<GameIConNotifyDBBean> r17 = new Property(r0, 8, 9, Boolean.TYPE, "hasRead");
        hasRead = r17;
        Property<GameIConNotifyDBBean> r18 = new Property(r0, 9, 10, r10, "notifySendTime");
        notifySendTime = r18;
        Property<GameIConNotifyDBBean> r19 = new Property(r0, 10, 11, r14, "limit");
        limit = r19;
        Property<GameIConNotifyDBBean> r110 = new Property(r0, 11, 12, String.class, "key");
        key = r110;
        Property<GameIConNotifyDBBean> r20 = new Property(r0, 12, 13, r14, "intervalLimit");
        intervalLimit = r20;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11, r12, r13, r15, r16, r17, r18, r19, r110, r20};
        __ID_PROPERTY = r9;
    }

    public GameIConNotifyDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<GameIConNotifyDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<GameIConNotifyDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "GameIConNotifyDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<GameIConNotifyDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 24;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "GameIConNotifyDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<GameIConNotifyDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<GameIConNotifyDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
