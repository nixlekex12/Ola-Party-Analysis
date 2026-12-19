package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class BBSBlockBean_ implements EntityInfo<BBSBlockBean> {
    public static final Property<BBSBlockBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<BBSBlockBean> __CURSOR_FACTORY = null;
    public static final Class<BBSBlockBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<BBSBlockBean> __ID_PROPERTY = null;
    public static final BBSBlockBean_ __INSTANCE = null;
    public static final Property<BBSBlockBean> id = null;
    public static final Property<BBSBlockBean> postId = null;

    @Internal
    static final class a implements io.objectbox.internal.c<BBSBlockBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(BBSBlockBean r3) {
            return b(r3);
        }

        public long b(BBSBlockBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = BBSBlockBean.class;
        __CURSOR_FACTORY = new BBSBlockBeanCursor.a();
        __ID_GETTER = new a();
        BBSBlockBean_ r0 = new BBSBlockBean_();
        __INSTANCE = r0;
        Property<BBSBlockBean> r9 = new Property(r0, 0, 1, Long.TYPE, "id", true, "id");
        id = r9;
        Property<BBSBlockBean> r7 = new Property(r0, 1, 2, String.class, "postId");
        postId = r7;
        __ALL_PROPERTIES = new Property[]{r9, r7};
        __ID_PROPERTY = r9;
    }

    public BBSBlockBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<BBSBlockBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<BBSBlockBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "BBSBlockBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<BBSBlockBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 58;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "BBSBlockBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<BBSBlockBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<BBSBlockBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
