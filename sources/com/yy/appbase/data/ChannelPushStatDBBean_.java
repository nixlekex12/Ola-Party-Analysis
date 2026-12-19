package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class ChannelPushStatDBBean_ implements EntityInfo<ChannelPushStatDBBean> {
    public static final Property<ChannelPushStatDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<ChannelPushStatDBBean> __CURSOR_FACTORY = null;
    public static final Class<ChannelPushStatDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<ChannelPushStatDBBean> __ID_PROPERTY = null;
    public static final ChannelPushStatDBBean_ __INSTANCE = null;
    public static final Property<ChannelPushStatDBBean> cid = null;
    public static final Property<ChannelPushStatDBBean> clickCount = null;
    public static final Property<ChannelPushStatDBBean> date = null;
    public static final Property<ChannelPushStatDBBean> id = null;
    public static final Property<ChannelPushStatDBBean> itemId = null;
    public static final Property<ChannelPushStatDBBean> recCount = null;

    @Internal
    static final class a implements io.objectbox.internal.c<ChannelPushStatDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(ChannelPushStatDBBean r3) {
            return b(r3);
        }

        public long b(ChannelPushStatDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = ChannelPushStatDBBean.class;
        __CURSOR_FACTORY = new ChannelPushStatDBBeanCursor.a();
        __ID_GETTER = new a();
        ChannelPushStatDBBean_ r0 = new ChannelPushStatDBBean_();
        __INSTANCE = r0;
        Property<ChannelPushStatDBBean> r9 = new Property(r0, 0, 1, Long.TYPE, "id", true, "id");
        id = r9;
        Property<ChannelPushStatDBBean> r10 = new Property(r0, 1, 2, String.class, "itemId", false, "item_id");
        itemId = r10;
        Property<ChannelPushStatDBBean> r7 = new Property(r0, 2, 3, String.class, "cid");
        cid = r7;
        Class r11 = Integer.TYPE;
        Property<ChannelPushStatDBBean> r8 = new Property(r0, 3, 4, r11, "date");
        date = r8;
        Property<ChannelPushStatDBBean> r12 = new Property(r0, 4, 5, r11, "recCount");
        recCount = r12;
        Property<ChannelPushStatDBBean> r13 = new Property(r0, 5, 6, r11, "clickCount");
        clickCount = r13;
        __ALL_PROPERTIES = new Property[]{r9, r10, r7, r8, r12, r13};
        __ID_PROPERTY = r9;
    }

    public ChannelPushStatDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<ChannelPushStatDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<ChannelPushStatDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "ChannelPushStatDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<ChannelPushStatDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 53;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "ChannelPushStatDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<ChannelPushStatDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<ChannelPushStatDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
