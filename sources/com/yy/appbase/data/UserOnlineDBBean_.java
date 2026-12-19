package com.yy.appbase.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class UserOnlineDBBean_ implements EntityInfo<UserOnlineDBBean> {
    public static final Property<UserOnlineDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<UserOnlineDBBean> __CURSOR_FACTORY = null;
    public static final Class<UserOnlineDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<UserOnlineDBBean> __ID_PROPERTY = null;
    public static final UserOnlineDBBean_ __INSTANCE = null;
    public static final Property<UserOnlineDBBean> channelId = null;
    public static final Property<UserOnlineDBBean> channelPlugin = null;
    public static final Property<UserOnlineDBBean> gameId = null;
    public static final Property<UserOnlineDBBean> id = null;
    public static final Property<UserOnlineDBBean> isBackground = null;
    public static final Property<UserOnlineDBBean> isInGame = null;
    public static final Property<UserOnlineDBBean> isInRoom = null;
    public static final Property<UserOnlineDBBean> isOnline = null;
    public static final Property<UserOnlineDBBean> uid = null;
    public static final Property<UserOnlineDBBean> updateTimestamp = null;

    @Internal
    static final class a implements io.objectbox.internal.c<UserOnlineDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(UserOnlineDBBean r3) {
            return b(r3);
        }

        public long b(UserOnlineDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = UserOnlineDBBean.class;
        __CURSOR_FACTORY = new UserOnlineDBBeanCursor.a();
        __ID_GETTER = new a();
        UserOnlineDBBean_ r0 = new UserOnlineDBBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<UserOnlineDBBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<UserOnlineDBBean> r11 = new Property(r0, 1, 2, r10, "uid");
        uid = r11;
        Class r13 = Boolean.TYPE;
        Property<UserOnlineDBBean> r12 = new Property(r0, 2, 3, r13, "isOnline", false, "online");
        isOnline = r12;
        Property<UserOnlineDBBean> r14 = new Property(r0, 3, 4, r13, "isBackground", false, "background");
        isBackground = r14;
        Property<UserOnlineDBBean> r15 = new Property(r0, 4, 5, r13, "isInGame", false, "in_game");
        isInGame = r15;
        Property<UserOnlineDBBean> r16 = new Property(r0, 5, 6, String.class, "gameId", false, "game_id");
        gameId = r16;
        Property<UserOnlineDBBean> r17 = new Property(r0, 6, 7, r13, "isInRoom", false, "in_room");
        isInRoom = r17;
        Property<UserOnlineDBBean> r18 = new Property(r0, 7, 8, String.class, RemoteMessageConst.Notification.CHANNEL_ID, false, "channel_id");
        channelId = r18;
        Property<UserOnlineDBBean> r19 = new Property(r0, 8, 9, String.class, "channelPlugin", false, "channel_plugin");
        channelPlugin = r19;
        Property<UserOnlineDBBean> r110 = new Property(r0, 9, 10, r10, "updateTimestamp", false, "update_timestamp");
        updateTimestamp = r110;
        __ALL_PROPERTIES = new Property[]{r9, r11, r12, r14, r15, r16, r17, r18, r19, r110};
        __ID_PROPERTY = r9;
    }

    public UserOnlineDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<UserOnlineDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<UserOnlineDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "UserOnlineDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<UserOnlineDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 49;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "UserOnlineDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<UserOnlineDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<UserOnlineDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
