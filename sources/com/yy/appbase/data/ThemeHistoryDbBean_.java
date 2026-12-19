package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class ThemeHistoryDbBean_ implements EntityInfo<ThemeHistoryDbBean> {
    public static final Property<ThemeHistoryDbBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<ThemeHistoryDbBean> __CURSOR_FACTORY = null;
    public static final Class<ThemeHistoryDbBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<ThemeHistoryDbBean> __ID_PROPERTY = null;
    public static final ThemeHistoryDbBean_ __INSTANCE = null;
    public static final Property<ThemeHistoryDbBean> id = null;
    public static final Property<ThemeHistoryDbBean> themeId = null;
    public static final Property<ThemeHistoryDbBean> timestamp = null;

    @Internal
    static final class a implements io.objectbox.internal.c<ThemeHistoryDbBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(ThemeHistoryDbBean r3) {
            return b(r3);
        }

        public long b(ThemeHistoryDbBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = ThemeHistoryDbBean.class;
        __CURSOR_FACTORY = new ThemeHistoryDbBeanCursor.a();
        __ID_GETTER = new a();
        ThemeHistoryDbBean_ r0 = new ThemeHistoryDbBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<ThemeHistoryDbBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<ThemeHistoryDbBean> r11 = new Property(r0, 1, 2, String.class, "themeId", false, "theme_id");
        themeId = r11;
        Property<ThemeHistoryDbBean> r7 = new Property(r0, 2, 3, r10, "timestamp");
        timestamp = r7;
        __ALL_PROPERTIES = new Property[]{r9, r11, r7};
        __ID_PROPERTY = r9;
    }

    public ThemeHistoryDbBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<ThemeHistoryDbBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<ThemeHistoryDbBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "ThemeHistoryDbBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<ThemeHistoryDbBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 59;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "ThemeHistoryDbBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<ThemeHistoryDbBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<ThemeHistoryDbBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
