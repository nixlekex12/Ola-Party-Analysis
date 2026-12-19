package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.relation.RelationInfo;

/* JADX INFO: loaded from: classes5.dex */
public final class LocalEffectItemBDBean_ implements EntityInfo<LocalEffectItemBDBean> {
    public static final Property<LocalEffectItemBDBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<LocalEffectItemBDBean> __CURSOR_FACTORY = null;
    public static final Class<LocalEffectItemBDBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<LocalEffectItemBDBean> __ID_PROPERTY = null;
    public static final LocalEffectItemBDBean_ __INSTANCE = null;
    public static final Property<LocalEffectItemBDBean> effectPath = null;
    public static final Property<LocalEffectItemBDBean> entityId = null;
    public static final Property<LocalEffectItemBDBean> id = null;
    public static final Property<LocalEffectItemBDBean> index = null;
    public static final RelationInfo<LocalEffectItemBDBean, EffectItemDBBean> mEffectItem = null;
    public static final Property<LocalEffectItemBDBean> mEffectItemId = null;
    public static final Property<LocalEffectItemBDBean> unzipPath = null;
    public static final Property<LocalEffectItemBDBean> zipPath = null;

    @Internal
    static final class a implements io.objectbox.internal.c<LocalEffectItemBDBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(LocalEffectItemBDBean r3) {
            return b(r3);
        }

        public long b(LocalEffectItemBDBean r3) {
            return r3.entityId;
        }
    }

    static {
        __ENTITY_CLASS = LocalEffectItemBDBean.class;
        __CURSOR_FACTORY = new LocalEffectItemBDBeanCursor.a();
        __ID_GETTER = new a();
        LocalEffectItemBDBean_ r0 = new LocalEffectItemBDBean_();
        __INSTANCE = r0;
        Property<LocalEffectItemBDBean> r9 = new Property(r0, 0, 1, String.class, "zipPath");
        zipPath = r9;
        Property<LocalEffectItemBDBean> r10 = new Property(r0, 1, 2, String.class, "unzipPath");
        unzipPath = r10;
        Property<LocalEffectItemBDBean> r11 = new Property(r0, 2, 3, String.class, "effectPath");
        effectPath = r11;
        Class r13 = Long.TYPE;
        Property<LocalEffectItemBDBean> r12 = new Property(r0, 3, 4, r13, "entityId", true, "entityId");
        entityId = r12;
        Property<LocalEffectItemBDBean> r8 = new Property(r0, 4, 5, Integer.TYPE, "id");
        id = r8;
        Property<LocalEffectItemBDBean> r14 = new Property(r0, 5, 6, r13, "index");
        index = r14;
        Property<LocalEffectItemBDBean> r15 = new Property(r0, 6, 7, r13, "mEffectItemId", true);
        mEffectItemId = r15;
        __ALL_PROPERTIES = new Property[]{r9, r10, r11, r12, r8, r14, r15};
        __ID_PROPERTY = r12;
        mEffectItem = new RelationInfo(r0, EffectItemDBBean_.__INSTANCE, r15, new AnonymousClass1());
    }

    public LocalEffectItemBDBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<LocalEffectItemBDBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<LocalEffectItemBDBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "LocalEffectItemBDBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<LocalEffectItemBDBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 36;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "LocalEffectItemBDBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<LocalEffectItemBDBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<LocalEffectItemBDBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
