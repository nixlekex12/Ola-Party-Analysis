package com.yy.appbase.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.relation.RelationInfo;

/* JADX INFO: loaded from: classes5.dex */
public final class BaseCImMsgBean_ implements EntityInfo<BaseCImMsgBean> {
    public static final Property<BaseCImMsgBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<BaseCImMsgBean> __CURSOR_FACTORY = null;
    public static final Class<BaseCImMsgBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<BaseCImMsgBean> __ID_PROPERTY = null;
    public static final BaseCImMsgBean_ __INSTANCE = null;
    public static final Property<BaseCImMsgBean> avatar = null;
    public static final Property<BaseCImMsgBean> cid = null;
    public static final Property<BaseCImMsgBean> cname = null;
    public static final Property<BaseCImMsgBean> cseq = null;
    public static final Property<BaseCImMsgBean> ext = null;
    public static final Property<BaseCImMsgBean> extTwo = null;
    public static final Property<BaseCImMsgBean> flags = null;
    public static final Property<BaseCImMsgBean> from = null;
    public static final RelationInfo<BaseCImMsgBean, ChannelMsgsBean> groupMsgsBean = null;
    public static final Property<BaseCImMsgBean> groupMsgsBeanId = null;
    public static final Property<BaseCImMsgBean> id = null;
    public static final Property<BaseCImMsgBean> msgId = null;
    public static final Property<BaseCImMsgBean> msgState = null;
    public static final Property<BaseCImMsgBean> nick = null;
    public static final Property<BaseCImMsgBean> pid = null;
    public static final Property<BaseCImMsgBean> role = null;
    public static final RelationInfo<BaseCImMsgBean, CMsgSectionBean> sections = null;
    public static final Property<BaseCImMsgBean> sendTs = null;
    public static final Property<BaseCImMsgBean> sex = null;
    public static final Property<BaseCImMsgBean> ts = null;

    @Internal
    static final class a implements io.objectbox.internal.c<BaseCImMsgBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(BaseCImMsgBean r3) {
            return b(r3);
        }

        public long b(BaseCImMsgBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = BaseCImMsgBean.class;
        __CURSOR_FACTORY = new BaseCImMsgBeanCursor.a();
        __ID_GETTER = new a();
        BaseCImMsgBean_ r0 = new BaseCImMsgBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<BaseCImMsgBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<BaseCImMsgBean> r8 = new Property(r0, 1, 2, r10, RemoteMessageConst.FROM);
        from = r8;
        Class r7 = Integer.TYPE;
        Property<BaseCImMsgBean> r11 = new Property(r0, 2, 3, r7, "role");
        role = r11;
        Property<BaseCImMsgBean> r12 = new Property(r0, 3, 4, r10, "ts");
        ts = r12;
        Property<BaseCImMsgBean> r13 = new Property(r0, 4, 5, String.class, RemoteMessageConst.MSGID);
        msgId = r13;
        Property<BaseCImMsgBean> r14 = new Property(r0, 5, 6, r10, "flags");
        flags = r14;
        Property<BaseCImMsgBean> r15 = new Property(r0, 6, 7, String.class, "cid");
        cid = r15;
        Property<BaseCImMsgBean> r16 = new Property(r0, 7, 8, String.class, "cseq");
        cseq = r16;
        Property<BaseCImMsgBean> r17 = new Property(r0, 8, 9, r7, "msgState");
        msgState = r17;
        Property<BaseCImMsgBean> r18 = new Property(r0, 9, 10, r10, "sendTs");
        sendTs = r18;
        Property<BaseCImMsgBean> r19 = new Property(r0, 10, 11, String.class, "ext");
        ext = r19;
        Property<BaseCImMsgBean> r20 = new Property(r0, 11, 12, String.class, "extTwo");
        extTwo = r20;
        Property<BaseCImMsgBean> r21 = new Property(r0, 12, 14, String.class, "pid");
        pid = r21;
        Property<BaseCImMsgBean> r22 = new Property(r0, 13, 15, String.class, "cname");
        cname = r22;
        Property<BaseCImMsgBean> r23 = new Property(r0, 14, 16, String.class, "nick");
        nick = r23;
        Property<BaseCImMsgBean> r24 = new Property(r0, 15, 17, String.class, "avatar");
        avatar = r24;
        Property<BaseCImMsgBean> r25 = new Property(r0, 16, 18, r7, "sex");
        sex = r25;
        Property<BaseCImMsgBean> r26 = new Property(r0, 17, 13, r10, "groupMsgsBeanId", true);
        groupMsgsBeanId = r26;
        __ALL_PROPERTIES = new Property[]{r9, r8, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26};
        __ID_PROPERTY = r9;
        groupMsgsBean = new RelationInfo(r0, ChannelMsgsBean_.__INSTANCE, r26, new AnonymousClass1());
        sections = new RelationInfo(r0, CMsgSectionBean_.__INSTANCE, new AnonymousClass2(), CMsgSectionBean_.groupMsgBeanId, new AnonymousClass3());
    }

    public BaseCImMsgBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<BaseCImMsgBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<BaseCImMsgBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "BaseCImMsgBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<BaseCImMsgBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 28;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "BaseCImMsgBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<BaseCImMsgBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<BaseCImMsgBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
