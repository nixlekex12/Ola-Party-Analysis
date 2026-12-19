package com.yy.appbase.data;

import com.yy.appbase.db.StringsConverter;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class UserInfoBean_ implements EntityInfo<UserInfoBean> {
    public static final Property<UserInfoBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<UserInfoBean> __CURSOR_FACTORY = null;
    public static final Class<UserInfoBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<UserInfoBean> __ID_PROPERTY = null;
    public static final UserInfoBean_ __INSTANCE = null;
    public static final Property<UserInfoBean> album = null;
    public static final Property<UserInfoBean> atype = null;
    public static final Property<UserInfoBean> avatar = null;
    public static final Property<UserInfoBean> birthday = null;
    public static final Property<UserInfoBean> certification = null;
    public static final Property<UserInfoBean> city = null;
    public static final Property<UserInfoBean> country = null;
    public static final Property<UserInfoBean> extend = null;
    public static final Property<UserInfoBean> extendMap = null;
    public static final Property<UserInfoBean> firstLoginTime = null;
    public static final Property<UserInfoBean> height = null;
    public static final Property<UserInfoBean> hn = null;
    public static final Property<UserInfoBean> hometown = null;
    public static final Property<UserInfoBean> id = null;
    public static final Property<UserInfoBean> job = null;
    public static final Property<UserInfoBean> label = null;
    public static final Property<UserInfoBean> lastLastLoginTime = null;
    public static final Property<UserInfoBean> mAccountType = null;
    public static final Property<UserInfoBean> mBindAccount = null;
    public static final Property<UserInfoBean> mHideLocation = null;
    public static final Property<UserInfoBean> mHideRecomm = null;
    public static final Property<UserInfoBean> mLastLoginLocation = null;
    public static final Property<UserInfoBean> mSexMutable = null;
    public static final Property<UserInfoBean> mUpdateType = null;
    public static final Property<UserInfoBean> nick = null;
    public static final Property<UserInfoBean> om = null;
    public static final Property<UserInfoBean> ovid = null;
    public static final Property<UserInfoBean> province = null;
    public static final Property<UserInfoBean> region = null;
    public static final Property<UserInfoBean> relationship = null;
    public static final Property<UserInfoBean> sex = null;
    public static final Property<UserInfoBean> sign = null;
    public static final Property<UserInfoBean> uid = null;
    public static final Property<UserInfoBean> ver = null;
    public static final Property<UserInfoBean> vid = null;
    public static final Property<UserInfoBean> vlv = null;
    public static final Property<UserInfoBean> weight = null;
    public static final Property<UserInfoBean> zodiac = null;

    @Internal
    static final class a implements io.objectbox.internal.c<UserInfoBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(UserInfoBean r3) {
            return b(r3);
        }

        public long b(UserInfoBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = UserInfoBean.class;
        __CURSOR_FACTORY = new UserInfoBeanCursor.a();
        __ID_GETTER = new a();
        UserInfoBean_ r0 = new UserInfoBean_();
        __INSTANCE = r0;
        Class r12 = Long.TYPE;
        Property<UserInfoBean> r11 = new Property(r0, 0, 1, r12, "id", true, "id");
        id = r11;
        Property<UserInfoBean> r13 = new Property(r0, 1, 2, r12, "uid");
        uid = r13;
        Property<UserInfoBean> r14 = new Property(r0, 2, 21, r12, "vid");
        vid = r14;
        Property<UserInfoBean> r15 = new Property(r0, 3, 3, String.class, "avatar");
        avatar = r15;
        Class r17 = Integer.TYPE;
        Property<UserInfoBean> r16 = new Property(r0, 4, 4, r17, "weight");
        weight = r16;
        Property<UserInfoBean> r18 = new Property(r0, 5, 5, r17, "height");
        height = r18;
        Property<UserInfoBean> r19 = new Property(r0, 6, 6, String.class, "country");
        country = r19;
        Property<UserInfoBean> r20 = new Property(r0, 7, 7, String.class, "province");
        province = r20;
        Property<UserInfoBean> r21 = new Property(r0, 8, 8, String.class, "city");
        city = r21;
        Property<UserInfoBean> r22 = new Property(r0, 9, 9, r12, "zodiac");
        zodiac = r22;
        Property<UserInfoBean> r23 = new Property(r0, 10, 10, String.class, "birthday");
        birthday = r23;
        Property<UserInfoBean> r24 = new Property(r0, 11, 11, String.class, "nick");
        nick = r24;
        Property<UserInfoBean> r25 = new Property(r0, 12, 12, r17, "sex");
        sex = r25;
        Property<UserInfoBean> r26 = new Property(r0, 13, 13, String.class, "sign");
        sign = r26;
        Property<UserInfoBean> r27 = new Property(r0, 14, 14, r17, "mSexMutable");
        mSexMutable = r27;
        Property<UserInfoBean> r28 = new Property(r0, 15, 15, String.class, "mBindAccount");
        mBindAccount = r28;
        Property<UserInfoBean> r29 = new Property(r0, 16, 16, String.class, "mAccountType");
        mAccountType = r29;
        Property<UserInfoBean> r30 = new Property(r0, 17, 17, r17, "relationship");
        relationship = r30;
        Property<UserInfoBean> r31 = new Property(r0, 18, 18, String.class, "mLastLoginLocation");
        mLastLoginLocation = r31;
        Property<UserInfoBean> r32 = new Property(r0, 19, 22, r12, "mHideLocation");
        mHideLocation = r32;
        Property<UserInfoBean> r33 = new Property(r0, 20, 23, r12, "mHideRecomm");
        mHideRecomm = r33;
        Property<UserInfoBean> r34 = new Property(r0, 21, 26, r12, "hn");
        hn = r34;
        Property<UserInfoBean> r35 = new Property(r0, 22, 30, r12, "firstLoginTime");
        firstLoginTime = r35;
        Property<UserInfoBean> r36 = new Property(r0, 23, 31, r12, "lastLastLoginTime");
        lastLastLoginTime = r36;
        Property<UserInfoBean> r37 = new Property(r0, 24, 32, r12, "vlv");
        vlv = r37;
        Property<UserInfoBean> r38 = new Property(r0, 25, 33, r12, "ovid");
        ovid = r38;
        Property<UserInfoBean> r39 = new Property(r0, 26, 39, String.class, "album", false, "album", StringsConverter.class, List.class);
        album = r39;
        Property<UserInfoBean> r7 = new Property(r0, 27, 19, String.class, "extend");
        extend = r7;
        Property<UserInfoBean> r8 = new Property(r0, 28, 20, String.class, "extendMap");
        extendMap = r8;
        Property<UserInfoBean> r9 = new Property(r0, 29, 24, String.class, "hometown");
        hometown = r9;
        Property<UserInfoBean> r10 = new Property(r0, 30, 25, String.class, "job");
        job = r10;
        Property<UserInfoBean> r40 = new Property(r0, 31, 27, r12, "ver");
        ver = r40;
        Property<UserInfoBean> r41 = new Property(r0, 32, 28, r12, "atype");
        atype = r41;
        Property<UserInfoBean> r42 = new Property(r0, 33, 29, r12, "om");
        om = r42;
        Property<UserInfoBean> r110 = new Property(r0, 34, 38, r17, "mUpdateType");
        mUpdateType = r110;
        Property<UserInfoBean> r111 = new Property(r0, 35, 34, String.class, "region");
        region = r111;
        Property<UserInfoBean> r43 = new Property(r0, 36, 35, String.class, "label");
        label = r43;
        Property<UserInfoBean> r44 = new Property(r0, 37, 37, String.class, "certification");
        certification = r44;
        __ALL_PROPERTIES = new Property[]{r11, r13, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r7, r8, r9, r10, r40, r41, r42, r110, r111, r43, r44};
        __ID_PROPERTY = r11;
    }

    public UserInfoBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<UserInfoBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<UserInfoBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "UserInfoBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<UserInfoBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 9;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "UserInfoBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<UserInfoBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<UserInfoBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
