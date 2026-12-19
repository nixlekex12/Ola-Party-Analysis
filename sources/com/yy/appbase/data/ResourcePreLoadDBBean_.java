package com.yy.appbase.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class ResourcePreLoadDBBean_ implements EntityInfo<ResourcePreLoadDBBean> {
    public static final Property<ResourcePreLoadDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<ResourcePreLoadDBBean> __CURSOR_FACTORY = null;
    public static final Class<ResourcePreLoadDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<ResourcePreLoadDBBean> __ID_PROPERTY = null;
    public static final ResourcePreLoadDBBean_ __INSTANCE = null;
    public static final Property<ResourcePreLoadDBBean> id = null;
    public static final Property<ResourcePreLoadDBBean> lastUpdatedTime = null;
    public static final Property<ResourcePreLoadDBBean> url = null;

    @Internal
    static final class a implements io.objectbox.internal.c<ResourcePreLoadDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(ResourcePreLoadDBBean r3) {
            return b(r3);
        }

        public long b(ResourcePreLoadDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = ResourcePreLoadDBBean.class;
        __CURSOR_FACTORY = new ResourcePreLoadDBBeanCursor.a();
        __ID_GETTER = new a();
        ResourcePreLoadDBBean_ r0 = new ResourcePreLoadDBBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<ResourcePreLoadDBBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<ResourcePreLoadDBBean> r7 = new Property(r0, 1, 2, String.class, RemoteMessageConst.Notification.URL);
        url = r7;
        Property<ResourcePreLoadDBBean> r8 = new Property(r0, 2, 3, r10, "lastUpdatedTime");
        lastUpdatedTime = r8;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8};
        __ID_PROPERTY = r9;
    }

    public ResourcePreLoadDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<ResourcePreLoadDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<ResourcePreLoadDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "ResourcePreLoadDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<ResourcePreLoadDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 56;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "ResourcePreLoadDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<ResourcePreLoadDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<ResourcePreLoadDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
