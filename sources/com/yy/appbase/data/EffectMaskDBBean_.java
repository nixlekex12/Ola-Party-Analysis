package com.yy.appbase.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class EffectMaskDBBean_ implements EntityInfo<EffectMaskDBBean> {
    public static final Property<EffectMaskDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<EffectMaskDBBean> __CURSOR_FACTORY = null;
    public static final Class<EffectMaskDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<EffectMaskDBBean> __ID_PROPERTY = null;
    public static final EffectMaskDBBean_ __INSTANCE = null;
    public static final Property<EffectMaskDBBean> entityId = null;
    public static final Property<EffectMaskDBBean> expandJson = null;
    public static final Property<EffectMaskDBBean> expireTime = null;
    public static final Property<EffectMaskDBBean> id = null;
    public static final Property<EffectMaskDBBean> index = null;
    public static final Property<EffectMaskDBBean> md5 = null;
    public static final Property<EffectMaskDBBean> name = null;
    public static final Property<EffectMaskDBBean> operationType = null;
    public static final Property<EffectMaskDBBean> privilege = null;
    public static final Property<EffectMaskDBBean> recommendPic = null;
    public static final Property<EffectMaskDBBean> resourceType = null;
    public static final Property<EffectMaskDBBean> thumb = null;
    public static final Property<EffectMaskDBBean> tip = null;
    public static final Property<EffectMaskDBBean> url = null;

    @Internal
    static final class a implements io.objectbox.internal.c<EffectMaskDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(EffectMaskDBBean r3) {
            return b(r3);
        }

        public long b(EffectMaskDBBean r3) {
            return r3.entityId;
        }
    }

    static {
        __ENTITY_CLASS = EffectMaskDBBean.class;
        __CURSOR_FACTORY = new EffectMaskDBBeanCursor.a();
        __ID_GETTER = new a();
        EffectMaskDBBean_ r0 = new EffectMaskDBBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<EffectMaskDBBean> r9 = new Property(r0, 0, 1, r10, "entityId", true, "entityId");
        entityId = r9;
        Property<EffectMaskDBBean> r7 = new Property(r0, 1, 2, r10, "index");
        index = r7;
        Class r11 = Integer.TYPE;
        Property<EffectMaskDBBean> r8 = new Property(r0, 2, 3, r11, "id");
        id = r8;
        Property<EffectMaskDBBean> r12 = new Property(r0, 3, 4, String.class, "operationType");
        operationType = r12;
        Property<EffectMaskDBBean> r13 = new Property(r0, 4, 5, String.class, "name");
        name = r13;
        Property<EffectMaskDBBean> r14 = new Property(r0, 5, 6, String.class, "md5");
        md5 = r14;
        Property<EffectMaskDBBean> r15 = new Property(r0, 6, 7, String.class, "thumb");
        thumb = r15;
        Property<EffectMaskDBBean> r16 = new Property(r0, 7, 8, String.class, "tip");
        tip = r16;
        Property<EffectMaskDBBean> r17 = new Property(r0, 8, 9, String.class, RemoteMessageConst.Notification.URL);
        url = r17;
        Property<EffectMaskDBBean> r18 = new Property(r0, 9, 10, String.class, "resourceType");
        resourceType = r18;
        Property<EffectMaskDBBean> r19 = new Property(r0, 10, 11, String.class, "recommendPic");
        recommendPic = r19;
        Property<EffectMaskDBBean> r20 = new Property(r0, 11, 12, String.class, "expandJson");
        expandJson = r20;
        Property<EffectMaskDBBean> r21 = new Property(r0, 12, 15, r10, "expireTime");
        expireTime = r21;
        Property<EffectMaskDBBean> r110 = new Property(r0, 13, 14, r11, "privilege");
        privilege = r110;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r110};
        __ID_PROPERTY = r9;
    }

    public EffectMaskDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<EffectMaskDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<EffectMaskDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "EffectMaskDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<EffectMaskDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 35;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "EffectMaskDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<EffectMaskDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<EffectMaskDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
