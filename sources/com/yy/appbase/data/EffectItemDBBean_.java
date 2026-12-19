package com.yy.appbase.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class EffectItemDBBean_ implements EntityInfo<EffectItemDBBean> {
    public static final Property<EffectItemDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<EffectItemDBBean> __CURSOR_FACTORY = null;
    public static final Class<EffectItemDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<EffectItemDBBean> __ID_PROPERTY = null;
    public static final EffectItemDBBean_ __INSTANCE = null;
    public static final Property<EffectItemDBBean> dynamicThumb = null;
    public static final Property<EffectItemDBBean> entityId = null;
    public static final Property<EffectItemDBBean> expandJson = null;
    public static final Property<EffectItemDBBean> extend = null;
    public static final Property<EffectItemDBBean> id = null;
    public static final Property<EffectItemDBBean> index = null;
    public static final Property<EffectItemDBBean> isDefault = null;
    public static final Property<EffectItemDBBean> md5 = null;
    public static final Property<EffectItemDBBean> name = null;
    public static final Property<EffectItemDBBean> operationType = null;
    public static final Property<EffectItemDBBean> thumb = null;
    public static final Property<EffectItemDBBean> tip = null;
    public static final Property<EffectItemDBBean> url = null;

    @Internal
    static final class a implements io.objectbox.internal.c<EffectItemDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(EffectItemDBBean r3) {
            return b(r3);
        }

        public long b(EffectItemDBBean r3) {
            return r3.entityId;
        }
    }

    static {
        __ENTITY_CLASS = EffectItemDBBean.class;
        __CURSOR_FACTORY = new EffectItemDBBeanCursor.a();
        __ID_GETTER = new a();
        EffectItemDBBean_ r0 = new EffectItemDBBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<EffectItemDBBean> r9 = new Property(r0, 0, 1, r10, "entityId", true, "entityId");
        entityId = r9;
        Property<EffectItemDBBean> r7 = new Property(r0, 1, 2, r10, "index");
        index = r7;
        Property<EffectItemDBBean> r8 = new Property(r0, 2, 3, Integer.TYPE, "id");
        id = r8;
        Property<EffectItemDBBean> r11 = new Property(r0, 3, 4, String.class, "operationType");
        operationType = r11;
        Property<EffectItemDBBean> r12 = new Property(r0, 4, 5, String.class, "extend");
        extend = r12;
        Property<EffectItemDBBean> r13 = new Property(r0, 5, 6, String.class, "name");
        name = r13;
        Property<EffectItemDBBean> r14 = new Property(r0, 6, 7, String.class, "md5");
        md5 = r14;
        Property<EffectItemDBBean> r15 = new Property(r0, 7, 8, String.class, "thumb");
        thumb = r15;
        Property<EffectItemDBBean> r16 = new Property(r0, 8, 9, String.class, "tip");
        tip = r16;
        Property<EffectItemDBBean> r17 = new Property(r0, 9, 10, String.class, RemoteMessageConst.Notification.URL);
        url = r17;
        Property<EffectItemDBBean> r18 = new Property(r0, 10, 11, String.class, "dynamicThumb");
        dynamicThumb = r18;
        Property<EffectItemDBBean> r19 = new Property(r0, 11, 12, String.class, "expandJson");
        expandJson = r19;
        Property<EffectItemDBBean> r110 = new Property(r0, 12, 13, Boolean.TYPE, "isDefault");
        isDefault = r110;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11, r12, r13, r14, r15, r16, r17, r18, r19, r110};
        __ID_PROPERTY = r9;
    }

    public EffectItemDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<EffectItemDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<EffectItemDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "EffectItemDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<EffectItemDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 34;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "EffectItemDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<EffectItemDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<EffectItemDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
