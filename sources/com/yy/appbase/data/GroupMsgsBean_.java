package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.relation.RelationInfo;

/* JADX INFO: loaded from: classes5.dex */
public final class GroupMsgsBean_ implements EntityInfo<GroupMsgsBean> {
    public static final Property<GroupMsgsBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<GroupMsgsBean> __CURSOR_FACTORY = null;
    public static final Class<GroupMsgsBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<GroupMsgsBean> __ID_PROPERTY = null;
    public static final GroupMsgsBean_ __INSTANCE = null;
    public static final Property<GroupMsgsBean> groupId = null;
    public static final Property<GroupMsgsBean> id = null;
    public static final Property<GroupMsgsBean> lastMsgId = null;
    public static final Property<GroupMsgsBean> lastNotHiidenMsgId = null;
    public static final Property<GroupMsgsBean> lastReadMsgId = null;
    public static final RelationInfo<GroupMsgsBean, BaseImMsgBean> msgs = null;
    public static final Property<GroupMsgsBean> unreadNum = null;

    @Internal
    static final class a implements io.objectbox.internal.c<GroupMsgsBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(GroupMsgsBean r3) {
            return b(r3);
        }

        public long b(GroupMsgsBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = GroupMsgsBean.class;
        __CURSOR_FACTORY = new GroupMsgsBeanCursor.a();
        __ID_GETTER = new a();
        GroupMsgsBean_ r0 = new GroupMsgsBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<GroupMsgsBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<GroupMsgsBean> r7 = new Property(r0, 1, 2, String.class, "groupId");
        groupId = r7;
        Property<GroupMsgsBean> r8 = new Property(r0, 2, 3, String.class, "lastReadMsgId");
        lastReadMsgId = r8;
        Property<GroupMsgsBean> r11 = new Property(r0, 3, 4, r10, "unreadNum");
        unreadNum = r11;
        Property<GroupMsgsBean> r12 = new Property(r0, 4, 5, String.class, "lastMsgId");
        lastMsgId = r12;
        Property<GroupMsgsBean> r13 = new Property(r0, 5, 6, String.class, "lastNotHiidenMsgId");
        lastNotHiidenMsgId = r13;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11, r12, r13};
        __ID_PROPERTY = r9;
        msgs = new RelationInfo(r0, BaseImMsgBean_.__INSTANCE, new AnonymousClass1(), BaseImMsgBean_.groupMsgsBeanId, new AnonymousClass2());
    }

    public GroupMsgsBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<GroupMsgsBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<GroupMsgsBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "GroupMsgsBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<GroupMsgsBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 26;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "GroupMsgsBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<GroupMsgsBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<GroupMsgsBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
