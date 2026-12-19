package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.relation.RelationInfo;

/* JADX INFO: loaded from: classes5.dex */
public final class ImSessionDBBean_ implements EntityInfo<ImSessionDBBean> {
    public static final Property<ImSessionDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<ImSessionDBBean> __CURSOR_FACTORY = null;
    public static final Class<ImSessionDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<ImSessionDBBean> __ID_PROPERTY = null;
    public static final ImSessionDBBean_ __INSTANCE = null;
    public static final Property<ImSessionDBBean> id = null;
    public static final RelationInfo<ImSessionDBBean, ImMessageDBBean> message = null;
    public static final Property<ImSessionDBBean> sessionId = null;
    public static final Property<ImSessionDBBean> toUserId = null;
    public static final Property<ImSessionDBBean> uid = null;

    @Internal
    static final class a implements io.objectbox.internal.c<ImSessionDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(ImSessionDBBean r3) {
            return b(r3);
        }

        public long b(ImSessionDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = ImSessionDBBean.class;
        __CURSOR_FACTORY = new ImSessionDBBeanCursor.a();
        __ID_GETTER = new a();
        ImSessionDBBean_ r0 = new ImSessionDBBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<ImSessionDBBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<ImSessionDBBean> r7 = new Property(r0, 1, 2, String.class, "sessionId");
        sessionId = r7;
        Property<ImSessionDBBean> r8 = new Property(r0, 2, 3, r10, "uid");
        uid = r8;
        Property<ImSessionDBBean> r11 = new Property(r0, 3, 4, r10, "toUserId");
        toUserId = r11;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11};
        __ID_PROPERTY = r9;
        message = new RelationInfo(r0, ImMessageDBBean_.__INSTANCE, new AnonymousClass1(), ImMessageDBBean_.imSessionId, new AnonymousClass2());
    }

    public ImSessionDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<ImSessionDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<ImSessionDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "ImSessionDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<ImSessionDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 10;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "ImSessionDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<ImSessionDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<ImSessionDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
