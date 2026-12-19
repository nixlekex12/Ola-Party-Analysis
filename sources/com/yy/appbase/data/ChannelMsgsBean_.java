package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.relation.RelationInfo;

/* JADX INFO: loaded from: classes5.dex */
public final class ChannelMsgsBean_ implements EntityInfo<ChannelMsgsBean> {
    public static final Property<ChannelMsgsBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<ChannelMsgsBean> __CURSOR_FACTORY = null;
    public static final Class<ChannelMsgsBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<ChannelMsgsBean> __ID_PROPERTY = null;
    public static final ChannelMsgsBean_ __INSTANCE = null;
    public static final Property<ChannelMsgsBean> groupId = null;
    public static final Property<ChannelMsgsBean> id = null;
    public static final Property<ChannelMsgsBean> lastMsgId = null;
    public static final Property<ChannelMsgsBean> lastNotHiidenMsgId = null;
    public static final Property<ChannelMsgsBean> lastReadMsgId = null;
    public static final RelationInfo<ChannelMsgsBean, BaseCImMsgBean> msgs = null;
    public static final Property<ChannelMsgsBean> unreadNum = null;

    @Internal
    static final class a implements io.objectbox.internal.c<ChannelMsgsBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(ChannelMsgsBean r3) {
            return b(r3);
        }

        public long b(ChannelMsgsBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = ChannelMsgsBean.class;
        __CURSOR_FACTORY = new ChannelMsgsBeanCursor.a();
        __ID_GETTER = new a();
        ChannelMsgsBean_ r0 = new ChannelMsgsBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<ChannelMsgsBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<ChannelMsgsBean> r7 = new Property(r0, 1, 2, String.class, "groupId");
        groupId = r7;
        Property<ChannelMsgsBean> r8 = new Property(r0, 2, 3, String.class, "lastReadMsgId");
        lastReadMsgId = r8;
        Property<ChannelMsgsBean> r11 = new Property(r0, 3, 4, r10, "unreadNum");
        unreadNum = r11;
        Property<ChannelMsgsBean> r12 = new Property(r0, 4, 5, String.class, "lastMsgId");
        lastMsgId = r12;
        Property<ChannelMsgsBean> r13 = new Property(r0, 5, 6, String.class, "lastNotHiidenMsgId");
        lastNotHiidenMsgId = r13;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11, r12, r13};
        __ID_PROPERTY = r9;
        msgs = new RelationInfo(r0, BaseCImMsgBean_.__INSTANCE, new AnonymousClass1(), BaseCImMsgBean_.groupMsgsBeanId, new AnonymousClass2());
    }

    public ChannelMsgsBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<ChannelMsgsBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<ChannelMsgsBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "ChannelMsgsBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<ChannelMsgsBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 29;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "ChannelMsgsBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<ChannelMsgsBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<ChannelMsgsBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
