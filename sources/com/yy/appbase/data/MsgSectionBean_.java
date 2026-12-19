package com.yy.appbase.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.relation.RelationInfo;

/* JADX INFO: loaded from: classes5.dex */
public final class MsgSectionBean_ implements EntityInfo<MsgSectionBean> {
    public static final Property<MsgSectionBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<MsgSectionBean> __CURSOR_FACTORY = null;
    public static final Class<MsgSectionBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<MsgSectionBean> __ID_PROPERTY = null;
    public static final MsgSectionBean_ __INSTANCE = null;
    public static final Property<MsgSectionBean> color = null;
    public static final Property<MsgSectionBean> content = null;
    public static final Property<MsgSectionBean> ext = null;
    public static final Property<MsgSectionBean> extTwo = null;
    public static final Property<MsgSectionBean> extention = null;
    public static final RelationInfo<MsgSectionBean, BaseImMsgBean> groupMsgBean = null;
    public static final Property<MsgSectionBean> groupMsgBeanId = null;
    public static final Property<MsgSectionBean> id = null;
    public static final Property<MsgSectionBean> jump = null;
    public static final Property<MsgSectionBean> type = null;

    @Internal
    static final class a implements io.objectbox.internal.c<MsgSectionBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(MsgSectionBean r3) {
            return b(r3);
        }

        public long b(MsgSectionBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = MsgSectionBean.class;
        __CURSOR_FACTORY = new MsgSectionBeanCursor.a();
        __ID_GETTER = new a();
        MsgSectionBean_ r0 = new MsgSectionBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<MsgSectionBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<MsgSectionBean> r8 = new Property(r0, 1, 2, Integer.TYPE, "type");
        type = r8;
        Property<MsgSectionBean> r11 = new Property(r0, 2, 3, String.class, RemoteMessageConst.Notification.COLOR);
        color = r11;
        Property<MsgSectionBean> r12 = new Property(r0, 3, 4, String.class, RemoteMessageConst.Notification.CONTENT);
        content = r12;
        Property<MsgSectionBean> r13 = new Property(r0, 4, 5, String.class, "extention");
        extention = r13;
        Property<MsgSectionBean> r14 = new Property(r0, 5, 6, String.class, "jump");
        jump = r14;
        Property<MsgSectionBean> r15 = new Property(r0, 6, 7, String.class, "ext");
        ext = r15;
        Property<MsgSectionBean> r16 = new Property(r0, 7, 8, String.class, "extTwo");
        extTwo = r16;
        Property<MsgSectionBean> r7 = new Property(r0, 8, 9, r10, "groupMsgBeanId", true);
        groupMsgBeanId = r7;
        __ALL_PROPERTIES = new Property[]{r9, r8, r11, r12, r13, r14, r15, r16, r7};
        __ID_PROPERTY = r9;
        groupMsgBean = new RelationInfo(r0, BaseImMsgBean_.__INSTANCE, r7, new AnonymousClass1());
    }

    public MsgSectionBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<MsgSectionBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<MsgSectionBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "MsgSectionBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<MsgSectionBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 27;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "MsgSectionBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<MsgSectionBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<MsgSectionBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
