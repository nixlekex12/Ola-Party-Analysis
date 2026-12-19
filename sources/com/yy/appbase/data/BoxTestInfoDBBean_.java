package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class BoxTestInfoDBBean_ implements EntityInfo<BoxTestInfoDBBean> {
    public static final Property<BoxTestInfoDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<BoxTestInfoDBBean> __CURSOR_FACTORY = null;
    public static final Class<BoxTestInfoDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<BoxTestInfoDBBean> __ID_PROPERTY = null;
    public static final BoxTestInfoDBBean_ __INSTANCE = null;
    public static final Property<BoxTestInfoDBBean> avatar = null;
    public static final Property<BoxTestInfoDBBean> birthday = null;
    public static final Property<BoxTestInfoDBBean> city = null;
    public static final Property<BoxTestInfoDBBean> country = null;
    public static final Property<BoxTestInfoDBBean> extend = null;
    public static final Property<BoxTestInfoDBBean> extendMap = null;
    public static final Property<BoxTestInfoDBBean> height = null;
    public static final Property<BoxTestInfoDBBean> id = null;
    public static final Property<BoxTestInfoDBBean> mAccountType = null;
    public static final Property<BoxTestInfoDBBean> mBindAccount = null;
    public static final Property<BoxTestInfoDBBean> mLastLoginLocation = null;
    public static final Property<BoxTestInfoDBBean> mSexMutable = null;
    public static final Property<BoxTestInfoDBBean> nick = null;
    public static final Property<BoxTestInfoDBBean> province = null;
    public static final Property<BoxTestInfoDBBean> relationship = null;
    public static final Property<BoxTestInfoDBBean> sex = null;
    public static final Property<BoxTestInfoDBBean> sign = null;
    public static final Property<BoxTestInfoDBBean> uid = null;
    public static final Property<BoxTestInfoDBBean> weight = null;
    public static final Property<BoxTestInfoDBBean> zodiac = null;

    @Internal
    static final class a implements io.objectbox.internal.c<BoxTestInfoDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(BoxTestInfoDBBean r3) {
            return b(r3);
        }

        public long b(BoxTestInfoDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = BoxTestInfoDBBean.class;
        __CURSOR_FACTORY = new BoxTestInfoDBBeanCursor.a();
        __ID_GETTER = new a();
        BoxTestInfoDBBean_ r0 = new BoxTestInfoDBBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<BoxTestInfoDBBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<BoxTestInfoDBBean> r7 = new Property(r0, 1, 2, r10, "uid");
        uid = r7;
        Property<BoxTestInfoDBBean> r8 = new Property(r0, 2, 3, String.class, "avatar");
        avatar = r8;
        Class r12 = Integer.TYPE;
        Property<BoxTestInfoDBBean> r11 = new Property(r0, 3, 4, r12, "weight");
        weight = r11;
        Property<BoxTestInfoDBBean> r13 = new Property(r0, 4, 5, r12, "height");
        height = r13;
        Property<BoxTestInfoDBBean> r14 = new Property(r0, 5, 6, String.class, "country");
        country = r14;
        Property<BoxTestInfoDBBean> r15 = new Property(r0, 6, 7, String.class, "province");
        province = r15;
        Property<BoxTestInfoDBBean> r16 = new Property(r0, 7, 8, String.class, "city");
        city = r16;
        Property<BoxTestInfoDBBean> r17 = new Property(r0, 8, 9, r10, "zodiac");
        zodiac = r17;
        Property<BoxTestInfoDBBean> r18 = new Property(r0, 9, 10, String.class, "birthday");
        birthday = r18;
        Property<BoxTestInfoDBBean> r19 = new Property(r0, 10, 11, String.class, "nick");
        nick = r19;
        Property<BoxTestInfoDBBean> r110 = new Property(r0, 11, 12, r12, "sex");
        sex = r110;
        Property<BoxTestInfoDBBean> r20 = new Property(r0, 12, 13, String.class, "sign");
        sign = r20;
        Property<BoxTestInfoDBBean> r21 = new Property(r0, 13, 14, r12, "mSexMutable");
        mSexMutable = r21;
        Property<BoxTestInfoDBBean> r22 = new Property(r0, 14, 15, String.class, "mBindAccount");
        mBindAccount = r22;
        Property<BoxTestInfoDBBean> r23 = new Property(r0, 15, 16, String.class, "mAccountType");
        mAccountType = r23;
        Property<BoxTestInfoDBBean> r24 = new Property(r0, 16, 17, r12, "relationship");
        relationship = r24;
        Property<BoxTestInfoDBBean> r111 = new Property(r0, 17, 18, String.class, "mLastLoginLocation");
        mLastLoginLocation = r111;
        Property<BoxTestInfoDBBean> r25 = new Property(r0, 18, 19, String.class, "extend");
        extend = r25;
        Property<BoxTestInfoDBBean> r26 = new Property(r0, 19, 20, String.class, "extendMap");
        extendMap = r26;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11, r13, r14, r15, r16, r17, r18, r19, r110, r20, r21, r22, r23, r24, r111, r25, r26};
        __ID_PROPERTY = r9;
    }

    public BoxTestInfoDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<BoxTestInfoDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<BoxTestInfoDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "BoxTestInfoDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<BoxTestInfoDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 1;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "BoxTestInfoDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<BoxTestInfoDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<BoxTestInfoDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
