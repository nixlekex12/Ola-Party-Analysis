package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class SubAccountDBBean_ implements EntityInfo<SubAccountDBBean> {
    public static final Property<SubAccountDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<SubAccountDBBean> __CURSOR_FACTORY = null;
    public static final Class<SubAccountDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<SubAccountDBBean> __ID_PROPERTY = null;
    public static final SubAccountDBBean_ __INSTANCE = null;
    public static final Property<SubAccountDBBean> bulletin = null;
    public static final Property<SubAccountDBBean> createdTime = null;
    public static final Property<SubAccountDBBean> iconUrl = null;
    public static final Property<SubAccountDBBean> id = null;
    public static final Property<SubAccountDBBean> name = null;
    public static final Property<SubAccountDBBean> ownerId = null;
    public static final Property<SubAccountDBBean> status = null;
    public static final Property<SubAccountDBBean> subAccountId = null;
    public static final Property<SubAccountDBBean> subAccountType = null;

    @Internal
    static final class a implements io.objectbox.internal.c<SubAccountDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(SubAccountDBBean r3) {
            return b(r3);
        }

        public long b(SubAccountDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = SubAccountDBBean.class;
        __CURSOR_FACTORY = new SubAccountDBBeanCursor.a();
        __ID_GETTER = new a();
        SubAccountDBBean_ r0 = new SubAccountDBBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<SubAccountDBBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<SubAccountDBBean> r7 = new Property(r0, 1, 2, String.class, "subAccountId");
        subAccountId = r7;
        Class r11 = Integer.TYPE;
        Property<SubAccountDBBean> r8 = new Property(r0, 2, 3, r11, "subAccountType");
        subAccountType = r8;
        Property<SubAccountDBBean> r12 = new Property(r0, 3, 4, String.class, "ownerId");
        ownerId = r12;
        Property<SubAccountDBBean> r13 = new Property(r0, 4, 5, String.class, "name");
        name = r13;
        Property<SubAccountDBBean> r14 = new Property(r0, 5, 6, String.class, "bulletin");
        bulletin = r14;
        Property<SubAccountDBBean> r15 = new Property(r0, 6, 7, String.class, "iconUrl");
        iconUrl = r15;
        Property<SubAccountDBBean> r16 = new Property(r0, 7, 8, r10, "createdTime");
        createdTime = r16;
        Property<SubAccountDBBean> r17 = new Property(r0, 8, 9, r11, "status");
        status = r17;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r12, r13, r14, r15, r16, r17};
        __ID_PROPERTY = r9;
    }

    public SubAccountDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<SubAccountDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<SubAccountDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "SubAccountDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<SubAccountDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 33;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "SubAccountDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<SubAccountDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<SubAccountDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
