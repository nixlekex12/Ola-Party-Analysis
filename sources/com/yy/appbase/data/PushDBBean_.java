package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class PushDBBean_ implements EntityInfo<PushDBBean> {
    public static final Property<PushDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<PushDBBean> __CURSOR_FACTORY = null;
    public static final Class<PushDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<PushDBBean> __ID_PROPERTY = null;
    public static final PushDBBean_ __INSTANCE = null;
    public static final Property<PushDBBean> channelType = null;
    public static final Property<PushDBBean> id = null;
    public static final Property<PushDBBean> payload = null;
    public static final Property<PushDBBean> pushContent = null;
    public static final Property<PushDBBean> pushId = null;
    public static final Property<PushDBBean> pushTitle = null;
    public static final Property<PushDBBean> receivedTime = null;

    @Internal
    static final class a implements io.objectbox.internal.c<PushDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(PushDBBean r3) {
            return b(r3);
        }

        public long b(PushDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = PushDBBean.class;
        __CURSOR_FACTORY = new PushDBBeanCursor.a();
        __ID_GETTER = new a();
        PushDBBean_ r0 = new PushDBBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<PushDBBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<PushDBBean> r7 = new Property(r0, 1, 2, r10, "pushId");
        pushId = r7;
        Property<PushDBBean> r8 = new Property(r0, 2, 6, String.class, "pushTitle");
        pushTitle = r8;
        Property<PushDBBean> r11 = new Property(r0, 3, 7, String.class, "pushContent");
        pushContent = r11;
        Property<PushDBBean> r12 = new Property(r0, 4, 3, String.class, "channelType");
        channelType = r12;
        Property<PushDBBean> r13 = new Property(r0, 5, 4, String.class, "payload");
        payload = r13;
        Property<PushDBBean> r14 = new Property(r0, 6, 5, r10, "receivedTime");
        receivedTime = r14;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11, r12, r13, r14};
        __ID_PROPERTY = r9;
    }

    public PushDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<PushDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<PushDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "PushDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<PushDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 46;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "PushDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<PushDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<PushDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
