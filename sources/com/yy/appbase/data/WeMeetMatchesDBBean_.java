package com.yy.appbase.data;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class WeMeetMatchesDBBean_ implements EntityInfo<WeMeetMatchesDBBean> {
    public static final Property<WeMeetMatchesDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<WeMeetMatchesDBBean> __CURSOR_FACTORY = null;
    public static final Class<WeMeetMatchesDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<WeMeetMatchesDBBean> __ID_PROPERTY = null;
    public static final WeMeetMatchesDBBean_ __INSTANCE = null;
    public static final Property<WeMeetMatchesDBBean> avatar = null;
    public static final Property<WeMeetMatchesDBBean> id = null;
    public static final Property<WeMeetMatchesDBBean> isOnline = null;
    public static final Property<WeMeetMatchesDBBean> isRead = null;
    public static final Property<WeMeetMatchesDBBean> isSendToMsg = null;
    public static final Property<WeMeetMatchesDBBean> nick = null;
    public static final Property<WeMeetMatchesDBBean> sex = null;
    public static final Property<WeMeetMatchesDBBean> time = null;
    public static final Property<WeMeetMatchesDBBean> uid = null;

    @Internal
    static final class a implements io.objectbox.internal.c<WeMeetMatchesDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(WeMeetMatchesDBBean r3) {
            return b(r3);
        }

        public long b(WeMeetMatchesDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = WeMeetMatchesDBBean.class;
        __CURSOR_FACTORY = new WeMeetMatchesDBBeanCursor.a();
        __ID_GETTER = new a();
        WeMeetMatchesDBBean_ r0 = new WeMeetMatchesDBBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<WeMeetMatchesDBBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<WeMeetMatchesDBBean> r7 = new Property(r0, 1, 2, r10, "uid");
        uid = r7;
        Property<WeMeetMatchesDBBean> r8 = new Property(r0, 2, 3, r10, CrashHianalyticsData.TIME);
        time = r8;
        Property<WeMeetMatchesDBBean> r11 = new Property(r0, 3, 4, String.class, "avatar");
        avatar = r11;
        Property<WeMeetMatchesDBBean> r12 = new Property(r0, 4, 5, String.class, "nick");
        nick = r12;
        Property<WeMeetMatchesDBBean> r13 = new Property(r0, 5, 6, Integer.TYPE, "sex");
        sex = r13;
        Class r14 = Boolean.TYPE;
        Property<WeMeetMatchesDBBean> r15 = new Property(r0, 6, 7, r14, "isOnline");
        isOnline = r15;
        Property<WeMeetMatchesDBBean> r16 = new Property(r0, 7, 8, r14, "isRead");
        isRead = r16;
        Property<WeMeetMatchesDBBean> r17 = new Property(r0, 8, 9, r14, "isSendToMsg");
        isSendToMsg = r17;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11, r12, r13, r15, r16, r17};
        __ID_PROPERTY = r9;
    }

    public WeMeetMatchesDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<WeMeetMatchesDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<WeMeetMatchesDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "WeMeetMatchesDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<WeMeetMatchesDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 15;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "WeMeetMatchesDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<WeMeetMatchesDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<WeMeetMatchesDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
