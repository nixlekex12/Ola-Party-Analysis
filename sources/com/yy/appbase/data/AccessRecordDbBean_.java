package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class AccessRecordDbBean_ implements EntityInfo<AccessRecordDbBean> {
    public static final Property<AccessRecordDbBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<AccessRecordDbBean> __CURSOR_FACTORY = null;
    public static final Class<AccessRecordDbBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<AccessRecordDbBean> __ID_PROPERTY = null;
    public static final AccessRecordDbBean_ __INSTANCE = null;
    public static final Property<AccessRecordDbBean> accessFrom = null;
    public static final Property<AccessRecordDbBean> accessTime = null;
    public static final Property<AccessRecordDbBean> avatar = null;
    public static final Property<AccessRecordDbBean> birthday = null;
    public static final Property<AccessRecordDbBean> hometown = null;
    public static final Property<AccessRecordDbBean> id = null;
    public static final Property<AccessRecordDbBean> nick = null;
    public static final Property<AccessRecordDbBean> sex = null;
    public static final Property<AccessRecordDbBean> uid = null;

    @Internal
    static final class a implements io.objectbox.internal.c<AccessRecordDbBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(AccessRecordDbBean r3) {
            return b(r3);
        }

        public long b(AccessRecordDbBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = AccessRecordDbBean.class;
        __CURSOR_FACTORY = new AccessRecordDbBeanCursor.a();
        __ID_GETTER = new a();
        AccessRecordDbBean_ r0 = new AccessRecordDbBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<AccessRecordDbBean> r9 = new Property(r0, 0, 9, r10, "id", true, "id");
        id = r9;
        Property<AccessRecordDbBean> r7 = new Property(r0, 1, 2, r10, "uid");
        uid = r7;
        Property<AccessRecordDbBean> r8 = new Property(r0, 2, 3, Integer.TYPE, "accessFrom");
        accessFrom = r8;
        Property<AccessRecordDbBean> r11 = new Property(r0, 3, 4, r10, "accessTime");
        accessTime = r11;
        Property<AccessRecordDbBean> r12 = new Property(r0, 4, 5, String.class, "nick");
        nick = r12;
        Property<AccessRecordDbBean> r13 = new Property(r0, 5, 6, String.class, "avatar");
        avatar = r13;
        Property<AccessRecordDbBean> r14 = new Property(r0, 6, 7, String.class, "birthday");
        birthday = r14;
        Property<AccessRecordDbBean> r15 = new Property(r0, 7, 10, String.class, "hometown");
        hometown = r15;
        Property<AccessRecordDbBean> r16 = new Property(r0, 8, 8, r10, "sex");
        sex = r16;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11, r12, r13, r14, r15, r16};
        __ID_PROPERTY = r9;
    }

    public AccessRecordDbBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<AccessRecordDbBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<AccessRecordDbBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "AccessRecordDbBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<AccessRecordDbBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 45;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "AccessRecordDbBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<AccessRecordDbBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<AccessRecordDbBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
