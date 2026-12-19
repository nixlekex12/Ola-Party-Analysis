package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.relation.RelationInfo;

/* JADX INFO: loaded from: classes5.dex */
public final class LocalEffectMaskBDBean_ implements EntityInfo<LocalEffectMaskBDBean> {
    public static final Property<LocalEffectMaskBDBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<LocalEffectMaskBDBean> __CURSOR_FACTORY = null;
    public static final Class<LocalEffectMaskBDBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<LocalEffectMaskBDBean> __ID_PROPERTY = null;
    public static final LocalEffectMaskBDBean_ __INSTANCE = null;
    public static final Property<LocalEffectMaskBDBean> classify = null;
    public static final Property<LocalEffectMaskBDBean> effectPath = null;
    public static final Property<LocalEffectMaskBDBean> entityId = null;
    public static final Property<LocalEffectMaskBDBean> id = null;
    public static final Property<LocalEffectMaskBDBean> index = null;
    public static final Property<LocalEffectMaskBDBean> isNew = null;
    public static final RelationInfo<LocalEffectMaskBDBean, EffectMaskDBBean> mEffectItem = null;
    public static final Property<LocalEffectMaskBDBean> mEffectItemId = null;
    public static final Property<LocalEffectMaskBDBean> unzipPath = null;
    public static final Property<LocalEffectMaskBDBean> zipPath = null;

    @Internal
    static final class a implements io.objectbox.internal.c<LocalEffectMaskBDBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(LocalEffectMaskBDBean r3) {
            return b(r3);
        }

        public long b(LocalEffectMaskBDBean r3) {
            return r3.entityId;
        }
    }

    static {
        __ENTITY_CLASS = LocalEffectMaskBDBean.class;
        __CURSOR_FACTORY = new LocalEffectMaskBDBeanCursor.a();
        __ID_GETTER = new a();
        LocalEffectMaskBDBean_ r0 = new LocalEffectMaskBDBean_();
        __INSTANCE = r0;
        Property<LocalEffectMaskBDBean> r9 = new Property(r0, 0, 1, String.class, "zipPath");
        zipPath = r9;
        Property<LocalEffectMaskBDBean> r10 = new Property(r0, 1, 2, String.class, "unzipPath");
        unzipPath = r10;
        Property<LocalEffectMaskBDBean> r11 = new Property(r0, 2, 3, String.class, "effectPath");
        effectPath = r11;
        Class r13 = Long.TYPE;
        Property<LocalEffectMaskBDBean> r12 = new Property(r0, 3, 4, r13, "entityId", true, "entityId");
        entityId = r12;
        Class r7 = Integer.TYPE;
        Property<LocalEffectMaskBDBean> r8 = new Property(r0, 4, 5, r7, "id");
        id = r8;
        Property<LocalEffectMaskBDBean> r14 = new Property(r0, 5, 6, r13, "index");
        index = r14;
        Property<LocalEffectMaskBDBean> r15 = new Property(r0, 6, 8, Boolean.TYPE, "isNew");
        isNew = r15;
        Property<LocalEffectMaskBDBean> r16 = new Property(r0, 7, 10, r7, "classify");
        classify = r16;
        Property<LocalEffectMaskBDBean> r17 = new Property(r0, 8, 7, r13, "mEffectItemId", true);
        mEffectItemId = r17;
        __ALL_PROPERTIES = new Property[]{r9, r10, r11, r12, r8, r14, r15, r16, r17};
        __ID_PROPERTY = r12;
        mEffectItem = new RelationInfo(r0, EffectMaskDBBean_.__INSTANCE, r17, new AnonymousClass1());
    }

    public LocalEffectMaskBDBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<LocalEffectMaskBDBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<LocalEffectMaskBDBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "LocalEffectMaskBDBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<LocalEffectMaskBDBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 37;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "LocalEffectMaskBDBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<LocalEffectMaskBDBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<LocalEffectMaskBDBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
