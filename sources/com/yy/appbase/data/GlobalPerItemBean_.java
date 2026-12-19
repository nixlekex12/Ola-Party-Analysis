package com.yy.appbase.data;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class GlobalPerItemBean_ implements EntityInfo<GlobalPerItemBean> {
    public static final Property<GlobalPerItemBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<GlobalPerItemBean> __CURSOR_FACTORY = null;
    public static final Class<GlobalPerItemBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<GlobalPerItemBean> __ID_PROPERTY = null;
    public static final GlobalPerItemBean_ __INSTANCE = null;
    public static final Property<GlobalPerItemBean> actI = null;
    public static final Property<GlobalPerItemBean> actT = null;
    public static final Property<GlobalPerItemBean> appRT = null;
    public static final Property<GlobalPerItemBean> cTime = null;
    public static final Property<GlobalPerItemBean> curWST = null;
    public static final Property<GlobalPerItemBean> eCode = null;
    public static final Property<GlobalPerItemBean> endW = null;
    public static final Property<GlobalPerItemBean> firstO = null;
    public static final Property<GlobalPerItemBean> foreG = null;
    public static final Property<GlobalPerItemBean> foreT = null;
    public static final Property<GlobalPerItemBean> id = null;
    public static final Property<GlobalPerItemBean> index = null;
    public static final Property<GlobalPerItemBean> isMT = null;
    public static final Property<GlobalPerItemBean> isSUF = null;
    public static final Property<GlobalPerItemBean> netType = null;
    public static final Property<GlobalPerItemBean> perfType = null;
    public static final Property<GlobalPerItemBean> queueSize = null;
    public static final Property<GlobalPerItemBean> result = null;
    public static final Property<GlobalPerItemBean> size = null;
    public static final Property<GlobalPerItemBean> startW = null;
    public static final Property<GlobalPerItemBean> subPT = null;
    public static final Property<GlobalPerItemBean> time = null;
    public static final Property<GlobalPerItemBean> uid = null;

    @Internal
    static final class a implements io.objectbox.internal.c<GlobalPerItemBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(GlobalPerItemBean r3) {
            return b(r3);
        }

        public long b(GlobalPerItemBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = GlobalPerItemBean.class;
        __CURSOR_FACTORY = new GlobalPerItemBeanCursor.a();
        __ID_GETTER = new a();
        GlobalPerItemBean_ r0 = new GlobalPerItemBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<GlobalPerItemBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<GlobalPerItemBean> r7 = new Property(r0, 1, 2, r10, "index");
        index = r7;
        Property<GlobalPerItemBean> r8 = new Property(r0, 2, 3, String.class, CrashHianalyticsData.TIME);
        time = r8;
        Class r12 = Integer.TYPE;
        Property<GlobalPerItemBean> r11 = new Property(r0, 3, 4, r12, "perfType");
        perfType = r11;
        Property<GlobalPerItemBean> r13 = new Property(r0, 4, 5, r12, "subPT");
        subPT = r13;
        Property<GlobalPerItemBean> r14 = new Property(r0, 5, 6, r12, "actT");
        actT = r14;
        Property<GlobalPerItemBean> r15 = new Property(r0, 6, 7, String.class, "actI");
        actI = r15;
        Property<GlobalPerItemBean> r16 = new Property(r0, 7, 8, r12, "cTime");
        cTime = r16;
        Property<GlobalPerItemBean> r17 = new Property(r0, 8, 9, r12, "result");
        result = r17;
        Property<GlobalPerItemBean> r18 = new Property(r0, 9, 10, r12, "size");
        size = r18;
        Property<GlobalPerItemBean> r19 = new Property(r0, 10, 11, String.class, "startW");
        startW = r19;
        Property<GlobalPerItemBean> r20 = new Property(r0, 11, 12, String.class, "endW");
        endW = r20;
        Property<GlobalPerItemBean> r21 = new Property(r0, 12, 13, r12, "isMT");
        isMT = r21;
        Property<GlobalPerItemBean> r22 = new Property(r0, 13, 14, r12, "appRT");
        appRT = r22;
        Property<GlobalPerItemBean> r23 = new Property(r0, 14, 15, r12, "foreT");
        foreT = r23;
        Property<GlobalPerItemBean> r24 = new Property(r0, 15, 16, r12, "curWST");
        curWST = r24;
        Property<GlobalPerItemBean> r25 = new Property(r0, 16, 17, r12, "foreG");
        foreG = r25;
        Property<GlobalPerItemBean> r26 = new Property(r0, 17, 18, r12, "firstO");
        firstO = r26;
        Property<GlobalPerItemBean> r27 = new Property(r0, 18, 19, r12, "netType");
        netType = r27;
        Property<GlobalPerItemBean> r28 = new Property(r0, 19, 20, r12, "isSUF");
        isSUF = r28;
        Property<GlobalPerItemBean> r110 = new Property(r0, 20, 21, String.class, "eCode");
        eCode = r110;
        Property<GlobalPerItemBean> r29 = new Property(r0, 21, 22, r10, "uid");
        uid = r29;
        Property<GlobalPerItemBean> r30 = new Property(r0, 22, 23, r10, "queueSize");
        queueSize = r30;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r110, r29, r30};
        __ID_PROPERTY = r9;
    }

    public GlobalPerItemBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<GlobalPerItemBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<GlobalPerItemBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "GlobalPerItemBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<GlobalPerItemBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 11;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "GlobalPerItemBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<GlobalPerItemBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<GlobalPerItemBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
