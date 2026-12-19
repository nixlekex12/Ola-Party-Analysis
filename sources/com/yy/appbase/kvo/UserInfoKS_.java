package com.yy.appbase.kvo;

import com.yy.appbase.db.StringsConverter;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.internal.c;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class UserInfoKS_ implements EntityInfo<UserInfoKS> {
    public static final Property<UserInfoKS>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<UserInfoKS> __CURSOR_FACTORY = null;
    public static final Class<UserInfoKS> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<UserInfoKS> __ID_PROPERTY = null;
    public static final UserInfoKS_ __INSTANCE = null;
    public static final Property<UserInfoKS> album = null;
    public static final Property<UserInfoKS> atype = null;
    public static final Property<UserInfoKS> avatar = null;
    public static final Property<UserInfoKS> avatar3d = null;
    public static final Property<UserInfoKS> birthday = null;
    public static final Property<UserInfoKS> certification = null;
    public static final Property<UserInfoKS> city = null;
    public static final Property<UserInfoKS> country = null;
    public static final Property<UserInfoKS> finishAll = null;
    public static final Property<UserInfoKS> firstLoginTime = null;
    public static final Property<UserInfoKS> flatBit = null;
    public static final Property<UserInfoKS> hideLocation = null;
    public static final Property<UserInfoKS> hideRecomm = null;
    public static final Property<UserInfoKS> hn = null;
    public static final Property<UserInfoKS> hometown = null;
    public static final Property<UserInfoKS> id = null;
    public static final Property<UserInfoKS> job = null;
    public static final Property<UserInfoKS> label = null;
    public static final Property<UserInfoKS> lastLastLoginTime = null;
    public static final Property<UserInfoKS> lastLoginLocation = null;
    public static final Property<UserInfoKS> lastModifyGenderTime = null;
    public static final Property<UserInfoKS> locationTude = null;
    public static final Property<UserInfoKS> nick = null;
    public static final Property<UserInfoKS> om = null;
    public static final Property<UserInfoKS> ovid = null;
    public static final Property<UserInfoKS> regSource = null;
    public static final Property<UserInfoKS> region = null;
    public static final Property<UserInfoKS> scene = null;
    public static final Property<UserInfoKS> sex = null;
    public static final Property<UserInfoKS> shadowUid = null;
    public static final Property<UserInfoKS> shot3d = null;
    public static final Property<UserInfoKS> sign = null;
    public static final Property<UserInfoKS> uid = null;
    public static final Property<UserInfoKS> updateType = null;
    public static final Property<UserInfoKS> userType = null;
    public static final Property<UserInfoKS> ver = null;
    public static final Property<UserInfoKS> vid = null;
    public static final Property<UserInfoKS> vlv = null;

    @Internal
    static final class a implements c<UserInfoKS> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(UserInfoKS r3) {
            return b(r3);
        }

        public long b(UserInfoKS r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = UserInfoKS.class;
        __CURSOR_FACTORY = new UserInfoKSCursor.a();
        __ID_GETTER = new a();
        UserInfoKS_ r0 = new UserInfoKS_();
        __INSTANCE = r0;
        Class r12 = Long.TYPE;
        Property<UserInfoKS> r11 = new Property(r0, 0, 1, r12, "id", true, "id");
        id = r11;
        Property<UserInfoKS> r13 = new Property(r0, 1, 2, r12, "uid");
        uid = r13;
        Property<UserInfoKS> r14 = new Property(r0, 2, 3, r12, "vid");
        vid = r14;
        Property<UserInfoKS> r15 = new Property(r0, 3, 4, String.class, "avatar");
        avatar = r15;
        Property<UserInfoKS> r16 = new Property(r0, 4, 5, String.class, "country");
        country = r16;
        Property<UserInfoKS> r17 = new Property(r0, 5, 6, String.class, "birthday");
        birthday = r17;
        Property<UserInfoKS> r18 = new Property(r0, 6, 7, String.class, "nick");
        nick = r18;
        Class r7 = Integer.TYPE;
        Property<UserInfoKS> r19 = new Property(r0, 7, 8, r7, "sex");
        sex = r19;
        Property<UserInfoKS> r20 = new Property(r0, 8, 9, String.class, "sign");
        sign = r20;
        Property<UserInfoKS> r21 = new Property(r0, 9, 10, r12, "vlv");
        vlv = r21;
        Property<UserInfoKS> r22 = new Property(r0, 10, 11, r12, "ovid");
        ovid = r22;
        Property<UserInfoKS> r23 = new Property(r0, 11, 12, String.class, "hometown");
        hometown = r23;
        Property<UserInfoKS> r24 = new Property(r0, 12, 13, r12, "om");
        om = r24;
        Property<UserInfoKS> r25 = new Property(r0, 13, 14, r12, "firstLoginTime");
        firstLoginTime = r25;
        Property<UserInfoKS> r26 = new Property(r0, 14, 15, r12, "lastLastLoginTime");
        lastLastLoginTime = r26;
        Property<UserInfoKS> r27 = new Property(r0, 15, 16, String.class, "region");
        region = r27;
        Property<UserInfoKS> r28 = new Property(r0, 16, 17, String.class, "lastLoginLocation");
        lastLoginLocation = r28;
        Property<UserInfoKS> r29 = new Property(r0, 17, 18, String.class, "job");
        job = r29;
        Property<UserInfoKS> r30 = new Property(r0, 18, 19, r12, "hn");
        hn = r30;
        Property<UserInfoKS> r31 = new Property(r0, 19, 20, r12, "hideLocation");
        hideLocation = r31;
        Property<UserInfoKS> r32 = new Property(r0, 20, 21, r12, "hideRecomm");
        hideRecomm = r32;
        Property<UserInfoKS> r33 = new Property(r0, 21, 22, r12, "atype");
        atype = r33;
        Property<UserInfoKS> r34 = new Property(r0, 22, 23, String.class, UserInfoKS.Kvo_locationTude);
        locationTude = r34;
        Property<UserInfoKS> r35 = new Property(r0, 23, 24, String.class, "certification");
        certification = r35;
        Property<UserInfoKS> r36 = new Property(r0, 24, 25, r12, "shadowUid");
        shadowUid = r36;
        Property<UserInfoKS> r37 = new Property(r0, 25, 26, String.class, "label");
        label = r37;
        Property<UserInfoKS> r38 = new Property(r0, 26, 27, String.class, "finishAll");
        finishAll = r38;
        Property<UserInfoKS> r39 = new Property(r0, 27, 28, String.class, "city");
        city = r39;
        Property<UserInfoKS> r40 = new Property(r0, 28, 39, r7, "userType");
        userType = r40;
        Property<UserInfoKS> r41 = new Property(r0, 29, 29, r12, "ver");
        ver = r41;
        Property<UserInfoKS> r42 = new Property(r0, 30, 31, String.class, "album", false, "album", StringsConverter.class, List.class);
        album = r42;
        Property<UserInfoKS> r8 = new Property(r0, 31, 32, r12, "updateType");
        updateType = r8;
        Property<UserInfoKS> r9 = new Property(r0, 32, 33, r12, "flatBit");
        flatBit = r9;
        Property<UserInfoKS> r10 = new Property(r0, 33, 34, String.class, "avatar3d");
        avatar3d = r10;
        Property<UserInfoKS> r110 = new Property(r0, 34, 35, String.class, UserInfoKS.kvo_scene);
        scene = r110;
        Property<UserInfoKS> r43 = new Property(r0, 35, 36, String.class, "shot3d");
        shot3d = r43;
        Property<UserInfoKS> r44 = new Property(r0, 36, 37, Integer.class, "regSource");
        regSource = r44;
        Property<UserInfoKS> r45 = new Property(r0, 37, 38, r12, "lastModifyGenderTime");
        lastModifyGenderTime = r45;
        __ALL_PROPERTIES = new Property[]{r11, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r8, r9, r10, r110, r43, r44, r45};
        __ID_PROPERTY = r11;
    }

    public UserInfoKS_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<UserInfoKS>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<UserInfoKS> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "UserInfoKS";
    }

    @Override // io.objectbox.EntityInfo
    public Class<UserInfoKS> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 50;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "UserInfoKS";
    }

    @Override // io.objectbox.EntityInfo
    public c<UserInfoKS> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<UserInfoKS> getIdProperty() {
        return __ID_PROPERTY;
    }
}
