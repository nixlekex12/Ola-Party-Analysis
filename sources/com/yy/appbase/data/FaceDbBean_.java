package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class FaceDbBean_ implements EntityInfo<FaceDbBean> {
    public static final Property<FaceDbBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<FaceDbBean> __CURSOR_FACTORY = null;
    public static final Class<FaceDbBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<FaceDbBean> __ID_PROPERTY = null;
    public static final FaceDbBean_ __INSTANCE = null;
    public static final Property<FaceDbBean> available = null;
    public static final Property<FaceDbBean> banned = null;
    public static final Property<FaceDbBean> cases = null;
    public static final Property<FaceDbBean> cold = null;
    public static final Property<FaceDbBean> endTime = null;
    public static final Property<FaceDbBean> faceId = null;
    public static final Property<FaceDbBean> id = null;
    public static final Property<FaceDbBean> isOffline = null;
    public static final Property<FaceDbBean> mSvgaurl = null;
    public static final Property<FaceDbBean> md5 = null;
    public static final Property<FaceDbBean> name = null;
    public static final Property<FaceDbBean> randomResult = null;
    public static final Property<FaceDbBean> settle = null;
    public static final Property<FaceDbBean> tabId = null;
    public static final Property<FaceDbBean> tabType = null;
    public static final Property<FaceDbBean> thumbnail = null;
    public static final Property<FaceDbBean> type = null;

    @Internal
    static final class a implements io.objectbox.internal.c<FaceDbBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(FaceDbBean r3) {
            return b(r3);
        }

        public long b(FaceDbBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = FaceDbBean.class;
        __CURSOR_FACTORY = new FaceDbBeanCursor.a();
        __ID_GETTER = new a();
        FaceDbBean_ r0 = new FaceDbBean_();
        __INSTANCE = r0;
        Property<FaceDbBean> r9 = new Property(r0, 0, 1, String.class, "faceId");
        faceId = r9;
        Property<FaceDbBean> r10 = new Property(r0, 1, 2, String.class, "name");
        name = r10;
        Property<FaceDbBean> r11 = new Property(r0, 2, 3, String.class, "thumbnail");
        thumbnail = r11;
        Property<FaceDbBean> r12 = new Property(r0, 3, 4, String.class, "mSvgaurl");
        mSvgaurl = r12;
        Property<FaceDbBean> r13 = new Property(r0, 4, 5, String.class, "md5");
        md5 = r13;
        Class r7 = Boolean.TYPE;
        Property<FaceDbBean> r14 = new Property(r0, 5, 6, r7, "available");
        available = r14;
        Class r8 = Integer.TYPE;
        Property<FaceDbBean> r15 = new Property(r0, 6, 11, r8, "type");
        type = r15;
        Property<FaceDbBean> r16 = new Property(r0, 7, 12, r8, "cases");
        cases = r16;
        Property<FaceDbBean> r17 = new Property(r0, 8, 13, r8, "tabType");
        tabType = r17;
        Class r18 = Long.TYPE;
        Property<FaceDbBean> r19 = new Property(r0, 9, 14, r18, "tabId");
        tabId = r19;
        Property<FaceDbBean> r110 = new Property(r0, 10, 15, r18, "endTime");
        endTime = r110;
        Property<FaceDbBean> r20 = new Property(r0, 11, 16, r7, "isOffline");
        isOffline = r20;
        Property<FaceDbBean> r21 = new Property(r0, 12, 17, r18, "banned");
        banned = r21;
        Property<FaceDbBean> r22 = new Property(r0, 13, 10, String.class, "randomResult");
        randomResult = r22;
        Property<FaceDbBean> r23 = new Property(r0, 14, 9, r7, "cold");
        cold = r23;
        Property<FaceDbBean> r24 = new Property(r0, 15, 8, r7, "settle");
        settle = r24;
        Property<FaceDbBean> r25 = new Property(r0, 16, 7, r18, "id", true, "id");
        id = r25;
        __ALL_PROPERTIES = new Property[]{r9, r10, r11, r12, r13, r14, r15, r16, r17, r19, r110, r20, r21, r22, r23, r24, r25};
        __ID_PROPERTY = r25;
    }

    public FaceDbBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<FaceDbBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<FaceDbBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "FaceDbBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<FaceDbBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 21;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "FaceDbBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<FaceDbBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<FaceDbBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
