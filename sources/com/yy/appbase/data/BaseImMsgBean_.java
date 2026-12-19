package com.yy.appbase.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.relation.RelationInfo;

/* JADX INFO: loaded from: classes5.dex */
public final class BaseImMsgBean_ implements EntityInfo<BaseImMsgBean> {
    public static final Property<BaseImMsgBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<BaseImMsgBean> __CURSOR_FACTORY = null;
    public static final Class<BaseImMsgBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<BaseImMsgBean> __ID_PROPERTY = null;
    public static final BaseImMsgBean_ __INSTANCE = null;
    public static final Property<BaseImMsgBean> cseq = null;
    public static final Property<BaseImMsgBean> ext = null;
    public static final Property<BaseImMsgBean> extTwo = null;
    public static final Property<BaseImMsgBean> flags = null;
    public static final Property<BaseImMsgBean> from = null;
    public static final Property<BaseImMsgBean> gid = null;
    public static final RelationInfo<BaseImMsgBean, GroupMsgsBean> groupMsgsBean = null;
    public static final Property<BaseImMsgBean> groupMsgsBeanId = null;
    public static final Property<BaseImMsgBean> id = null;
    public static final Property<BaseImMsgBean> msgId = null;
    public static final Property<BaseImMsgBean> msgState = null;
    public static final Property<BaseImMsgBean> role = null;
    public static final RelationInfo<BaseImMsgBean, MsgSectionBean> sections = null;
    public static final Property<BaseImMsgBean> sendTs = null;
    public static final Property<BaseImMsgBean> ts = null;

    @Internal
    static final class a implements io.objectbox.internal.c<BaseImMsgBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(BaseImMsgBean r3) {
            return b(r3);
        }

        public long b(BaseImMsgBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = BaseImMsgBean.class;
        __CURSOR_FACTORY = new BaseImMsgBeanCursor.a();
        __ID_GETTER = new a();
        BaseImMsgBean_ r0 = new BaseImMsgBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<BaseImMsgBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<BaseImMsgBean> r8 = new Property(r0, 1, 2, r10, RemoteMessageConst.FROM);
        from = r8;
        Class r7 = Integer.TYPE;
        Property<BaseImMsgBean> r11 = new Property(r0, 2, 3, r7, "role");
        role = r11;
        Property<BaseImMsgBean> r12 = new Property(r0, 3, 4, r10, "ts");
        ts = r12;
        Property<BaseImMsgBean> r13 = new Property(r0, 4, 5, String.class, RemoteMessageConst.MSGID);
        msgId = r13;
        Property<BaseImMsgBean> r14 = new Property(r0, 5, 6, r10, "flags");
        flags = r14;
        Property<BaseImMsgBean> r15 = new Property(r0, 6, 7, String.class, "gid");
        gid = r15;
        Property<BaseImMsgBean> r16 = new Property(r0, 7, 8, String.class, "cseq");
        cseq = r16;
        Property<BaseImMsgBean> r17 = new Property(r0, 8, 9, r7, "msgState");
        msgState = r17;
        Property<BaseImMsgBean> r18 = new Property(r0, 9, 10, r10, "sendTs");
        sendTs = r18;
        Property<BaseImMsgBean> r19 = new Property(r0, 10, 11, String.class, "ext");
        ext = r19;
        Property<BaseImMsgBean> r20 = new Property(r0, 11, 12, String.class, "extTwo");
        extTwo = r20;
        Property<BaseImMsgBean> r21 = new Property(r0, 12, 13, r10, "groupMsgsBeanId", true);
        groupMsgsBeanId = r21;
        __ALL_PROPERTIES = new Property[]{r9, r8, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21};
        __ID_PROPERTY = r9;
        groupMsgsBean = new RelationInfo(r0, GroupMsgsBean_.__INSTANCE, r21, new AnonymousClass1());
        sections = new RelationInfo(r0, MsgSectionBean_.__INSTANCE, new AnonymousClass2(), MsgSectionBean_.groupMsgBeanId, new AnonymousClass3());
    }

    public BaseImMsgBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<BaseImMsgBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<BaseImMsgBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "BaseImMsgBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<BaseImMsgBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 25;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "BaseImMsgBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<BaseImMsgBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<BaseImMsgBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
