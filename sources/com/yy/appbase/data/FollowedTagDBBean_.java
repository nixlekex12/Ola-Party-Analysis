package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class FollowedTagDBBean_ implements EntityInfo<FollowedTagDBBean> {
    public static final Property<FollowedTagDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<FollowedTagDBBean> __CURSOR_FACTORY = null;
    public static final Class<FollowedTagDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<FollowedTagDBBean> __ID_PROPERTY = null;
    public static final FollowedTagDBBean_ __INSTANCE = null;
    public static final Property<FollowedTagDBBean> id = null;
    public static final Property<FollowedTagDBBean> tid = null;

    @Internal
    static final class a implements io.objectbox.internal.c<FollowedTagDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(FollowedTagDBBean r3) {
            return b(r3);
        }

        public long b(FollowedTagDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = FollowedTagDBBean.class;
        __CURSOR_FACTORY = new FollowedTagDBBeanCursor.a();
        __ID_GETTER = new a();
        FollowedTagDBBean_ r0 = new FollowedTagDBBean_();
        __INSTANCE = r0;
        Property<FollowedTagDBBean> r9 = new Property(r0, 0, 1, Long.TYPE, "id", true, "id");
        id = r9;
        Property<FollowedTagDBBean> r7 = new Property(r0, 1, 2, String.class, "tid");
        tid = r7;
        __ALL_PROPERTIES = new Property[]{r9, r7};
        __ID_PROPERTY = r9;
    }

    public FollowedTagDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<FollowedTagDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<FollowedTagDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "FollowedTagDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<FollowedTagDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 44;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "FollowedTagDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<FollowedTagDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<FollowedTagDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
