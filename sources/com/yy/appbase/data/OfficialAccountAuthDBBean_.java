package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class OfficialAccountAuthDBBean_ implements EntityInfo<OfficialAccountAuthDBBean> {
    public static final Property<OfficialAccountAuthDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<OfficialAccountAuthDBBean> __CURSOR_FACTORY = null;
    public static final Class<OfficialAccountAuthDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<OfficialAccountAuthDBBean> __ID_PROPERTY = null;
    public static final OfficialAccountAuthDBBean_ __INSTANCE = null;
    public static final Property<OfficialAccountAuthDBBean> id = null;
    public static final Property<OfficialAccountAuthDBBean> uid = null;
    public static final Property<OfficialAccountAuthDBBean> updateTimeMills = null;

    @Internal
    static final class a implements io.objectbox.internal.c<OfficialAccountAuthDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(OfficialAccountAuthDBBean r3) {
            return b(r3);
        }

        public long b(OfficialAccountAuthDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = OfficialAccountAuthDBBean.class;
        __CURSOR_FACTORY = new OfficialAccountAuthDBBeanCursor.a();
        __ID_GETTER = new a();
        OfficialAccountAuthDBBean_ r0 = new OfficialAccountAuthDBBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<OfficialAccountAuthDBBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<OfficialAccountAuthDBBean> r7 = new Property(r0, 1, 2, r10, "uid");
        uid = r7;
        Property<OfficialAccountAuthDBBean> r8 = new Property(r0, 2, 3, r10, "updateTimeMills");
        updateTimeMills = r8;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8};
        __ID_PROPERTY = r9;
    }

    public OfficialAccountAuthDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<OfficialAccountAuthDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<OfficialAccountAuthDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "OfficialAccountAuthDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<OfficialAccountAuthDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 55;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "OfficialAccountAuthDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<OfficialAccountAuthDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<OfficialAccountAuthDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
