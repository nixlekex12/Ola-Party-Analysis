package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class BbsTagEditCacheDBBean_ implements EntityInfo<BbsTagEditCacheDBBean> {
    public static final Property<BbsTagEditCacheDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<BbsTagEditCacheDBBean> __CURSOR_FACTORY = null;
    public static final Class<BbsTagEditCacheDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<BbsTagEditCacheDBBean> __ID_PROPERTY = null;
    public static final BbsTagEditCacheDBBean_ __INSTANCE = null;
    public static final Property<BbsTagEditCacheDBBean> id = null;
    public static final Property<BbsTagEditCacheDBBean> tagCover = null;
    public static final Property<BbsTagEditCacheDBBean> tagDesc = null;
    public static final Property<BbsTagEditCacheDBBean> tagName = null;
    public static final Property<BbsTagEditCacheDBBean> tid = null;

    @Internal
    static final class a implements io.objectbox.internal.c<BbsTagEditCacheDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(BbsTagEditCacheDBBean r3) {
            return b(r3);
        }

        public long b(BbsTagEditCacheDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = BbsTagEditCacheDBBean.class;
        __CURSOR_FACTORY = new BbsTagEditCacheDBBeanCursor.a();
        __ID_GETTER = new a();
        BbsTagEditCacheDBBean_ r0 = new BbsTagEditCacheDBBean_();
        __INSTANCE = r0;
        Property<BbsTagEditCacheDBBean> r9 = new Property(r0, 0, 1, Long.TYPE, "id", true, "id");
        id = r9;
        Property<BbsTagEditCacheDBBean> r7 = new Property(r0, 1, 2, String.class, "tid");
        tid = r7;
        Property<BbsTagEditCacheDBBean> r8 = new Property(r0, 2, 3, String.class, "tagName");
        tagName = r8;
        Property<BbsTagEditCacheDBBean> r10 = new Property(r0, 3, 4, String.class, "tagCover");
        tagCover = r10;
        Property<BbsTagEditCacheDBBean> r11 = new Property(r0, 4, 5, String.class, "tagDesc");
        tagDesc = r11;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r10, r11};
        __ID_PROPERTY = r9;
    }

    public BbsTagEditCacheDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<BbsTagEditCacheDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<BbsTagEditCacheDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "BbsTagEditCacheDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<BbsTagEditCacheDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 43;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "BbsTagEditCacheDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<BbsTagEditCacheDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<BbsTagEditCacheDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
