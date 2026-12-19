package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class ChannelPlayInfoBean_ implements EntityInfo<ChannelPlayInfoBean> {
    public static final Property<ChannelPlayInfoBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<ChannelPlayInfoBean> __CURSOR_FACTORY = null;
    public static final Class<ChannelPlayInfoBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<ChannelPlayInfoBean> __ID_PROPERTY = null;
    public static final ChannelPlayInfoBean_ __INSTANCE = null;
    public static final Property<ChannelPlayInfoBean> cid = null;
    public static final Property<ChannelPlayInfoBean> endTs = null;
    public static final Property<ChannelPlayInfoBean> enterCode = null;
    public static final Property<ChannelPlayInfoBean> extJson = null;
    public static final Property<ChannelPlayInfoBean> id = null;
    public static final Property<ChannelPlayInfoBean> mode = null;
    public static final Property<ChannelPlayInfoBean> startOfDay = null;
    public static final Property<ChannelPlayInfoBean> startTs = null;

    @Internal
    static final class a implements io.objectbox.internal.c<ChannelPlayInfoBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(ChannelPlayInfoBean r3) {
            return b(r3);
        }

        public long b(ChannelPlayInfoBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = ChannelPlayInfoBean.class;
        __CURSOR_FACTORY = new ChannelPlayInfoBeanCursor.a();
        __ID_GETTER = new a();
        ChannelPlayInfoBean_ r0 = new ChannelPlayInfoBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<ChannelPlayInfoBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<ChannelPlayInfoBean> r7 = new Property(r0, 1, 2, r10, "startTs");
        startTs = r7;
        Property<ChannelPlayInfoBean> r8 = new Property(r0, 2, 3, r10, "startOfDay");
        startOfDay = r8;
        Property<ChannelPlayInfoBean> r11 = new Property(r0, 3, 4, r10, "endTs");
        endTs = r11;
        Property<ChannelPlayInfoBean> r12 = new Property(r0, 4, 5, String.class, "cid");
        cid = r12;
        Class r13 = Integer.TYPE;
        Property<ChannelPlayInfoBean> r14 = new Property(r0, 5, 6, r13, "mode");
        mode = r14;
        Property<ChannelPlayInfoBean> r15 = new Property(r0, 6, 7, String.class, "extJson");
        extJson = r15;
        Property<ChannelPlayInfoBean> r16 = new Property(r0, 7, 8, r13, "enterCode");
        enterCode = r16;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11, r12, r14, r15, r16};
        __ID_PROPERTY = r9;
    }

    public ChannelPlayInfoBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<ChannelPlayInfoBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<ChannelPlayInfoBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "ChannelPlayInfoBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<ChannelPlayInfoBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 39;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "ChannelPlayInfoBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<ChannelPlayInfoBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<ChannelPlayInfoBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
