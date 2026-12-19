package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class ChannelPushFlagDBBean_ implements EntityInfo<ChannelPushFlagDBBean> {
    public static final Property<ChannelPushFlagDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<ChannelPushFlagDBBean> __CURSOR_FACTORY = null;
    public static final Class<ChannelPushFlagDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<ChannelPushFlagDBBean> __ID_PROPERTY = null;
    public static final ChannelPushFlagDBBean_ __INSTANCE = null;
    public static final Property<ChannelPushFlagDBBean> cid = null;
    public static final Property<ChannelPushFlagDBBean> flag = null;
    public static final Property<ChannelPushFlagDBBean> id = null;

    @Internal
    static final class a implements io.objectbox.internal.c<ChannelPushFlagDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(ChannelPushFlagDBBean r3) {
            return b(r3);
        }

        public long b(ChannelPushFlagDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = ChannelPushFlagDBBean.class;
        __CURSOR_FACTORY = new ChannelPushFlagDBBeanCursor.a();
        __ID_GETTER = new a();
        ChannelPushFlagDBBean_ r0 = new ChannelPushFlagDBBean_();
        __INSTANCE = r0;
        Property<ChannelPushFlagDBBean> r9 = new Property(r0, 0, 1, Long.TYPE, "id", true, "id");
        id = r9;
        Property<ChannelPushFlagDBBean> r7 = new Property(r0, 1, 2, String.class, "cid");
        cid = r7;
        Property<ChannelPushFlagDBBean> r8 = new Property(r0, 2, 3, Integer.TYPE, "flag");
        flag = r8;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8};
        __ID_PROPERTY = r9;
    }

    public ChannelPushFlagDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<ChannelPushFlagDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<ChannelPushFlagDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "ChannelPushFlagDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<ChannelPushFlagDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 54;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "ChannelPushFlagDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<ChannelPushFlagDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<ChannelPushFlagDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
