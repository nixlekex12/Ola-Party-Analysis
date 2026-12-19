package com.yy.appbase.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.relation.RelationInfo;

/* JADX INFO: loaded from: classes5.dex */
public final class CMsgSectionBean_ implements EntityInfo<CMsgSectionBean> {
    public static final Property<CMsgSectionBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<CMsgSectionBean> __CURSOR_FACTORY = null;
    public static final Class<CMsgSectionBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<CMsgSectionBean> __ID_PROPERTY = null;
    public static final CMsgSectionBean_ __INSTANCE = null;
    public static final Property<CMsgSectionBean> color = null;
    public static final Property<CMsgSectionBean> content = null;
    public static final Property<CMsgSectionBean> ext = null;
    public static final Property<CMsgSectionBean> extTwo = null;
    public static final Property<CMsgSectionBean> extention = null;
    public static final RelationInfo<CMsgSectionBean, BaseCImMsgBean> groupMsgBean = null;
    public static final Property<CMsgSectionBean> groupMsgBeanId = null;
    public static final Property<CMsgSectionBean> id = null;
    public static final Property<CMsgSectionBean> jump = null;
    public static final Property<CMsgSectionBean> type = null;

    @Internal
    static final class a implements io.objectbox.internal.c<CMsgSectionBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(CMsgSectionBean r3) {
            return b(r3);
        }

        public long b(CMsgSectionBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = CMsgSectionBean.class;
        __CURSOR_FACTORY = new CMsgSectionBeanCursor.a();
        __ID_GETTER = new a();
        CMsgSectionBean_ r0 = new CMsgSectionBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<CMsgSectionBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<CMsgSectionBean> r8 = new Property(r0, 1, 2, Integer.TYPE, "type");
        type = r8;
        Property<CMsgSectionBean> r11 = new Property(r0, 2, 3, String.class, RemoteMessageConst.Notification.COLOR);
        color = r11;
        Property<CMsgSectionBean> r12 = new Property(r0, 3, 4, String.class, RemoteMessageConst.Notification.CONTENT);
        content = r12;
        Property<CMsgSectionBean> r13 = new Property(r0, 4, 5, String.class, "extention");
        extention = r13;
        Property<CMsgSectionBean> r14 = new Property(r0, 5, 6, String.class, "jump");
        jump = r14;
        Property<CMsgSectionBean> r15 = new Property(r0, 6, 7, String.class, "ext");
        ext = r15;
        Property<CMsgSectionBean> r16 = new Property(r0, 7, 8, String.class, "extTwo");
        extTwo = r16;
        Property<CMsgSectionBean> r7 = new Property(r0, 8, 9, r10, "groupMsgBeanId", true);
        groupMsgBeanId = r7;
        __ALL_PROPERTIES = new Property[]{r9, r8, r11, r12, r13, r14, r15, r16, r7};
        __ID_PROPERTY = r9;
        groupMsgBean = new RelationInfo(r0, BaseCImMsgBean_.__INSTANCE, r7, new AnonymousClass1());
    }

    public CMsgSectionBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<CMsgSectionBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<CMsgSectionBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "CMsgSectionBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<CMsgSectionBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 30;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "CMsgSectionBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<CMsgSectionBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<CMsgSectionBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
