package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class RecommendGameRecordDbBean_ implements EntityInfo<RecommendGameRecordDbBean> {
    public static final Property<RecommendGameRecordDbBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<RecommendGameRecordDbBean> __CURSOR_FACTORY = null;
    public static final Class<RecommendGameRecordDbBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<RecommendGameRecordDbBean> __ID_PROPERTY = null;
    public static final RecommendGameRecordDbBean_ __INSTANCE = null;
    public static final Property<RecommendGameRecordDbBean> clicked = null;
    public static final Property<RecommendGameRecordDbBean> gid = null;
    public static final Property<RecommendGameRecordDbBean> id = null;
    public static final Property<RecommendGameRecordDbBean> showTimes = null;

    @Internal
    static final class a implements io.objectbox.internal.c<RecommendGameRecordDbBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(RecommendGameRecordDbBean r3) {
            return b(r3);
        }

        public long b(RecommendGameRecordDbBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = RecommendGameRecordDbBean.class;
        __CURSOR_FACTORY = new RecommendGameRecordDbBeanCursor.a();
        __ID_GETTER = new a();
        RecommendGameRecordDbBean_ r0 = new RecommendGameRecordDbBean_();
        __INSTANCE = r0;
        Property<RecommendGameRecordDbBean> r9 = new Property(r0, 0, 1, Long.TYPE, "id", true, "id");
        id = r9;
        Property<RecommendGameRecordDbBean> r7 = new Property(r0, 1, 2, String.class, "gid");
        gid = r7;
        Property<RecommendGameRecordDbBean> r8 = new Property(r0, 2, 3, Integer.TYPE, "showTimes");
        showTimes = r8;
        Property<RecommendGameRecordDbBean> r10 = new Property(r0, 3, 4, Boolean.TYPE, "clicked");
        clicked = r10;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r10};
        __ID_PROPERTY = r9;
    }

    public RecommendGameRecordDbBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<RecommendGameRecordDbBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<RecommendGameRecordDbBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "RecommendGameRecordDbBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<RecommendGameRecordDbBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 42;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "RecommendGameRecordDbBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<RecommendGameRecordDbBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<RecommendGameRecordDbBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
