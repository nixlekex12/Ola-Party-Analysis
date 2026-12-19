package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class NoticeStartShowDBBean_ implements EntityInfo<NoticeStartShowDBBean> {
    public static final Property<NoticeStartShowDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<NoticeStartShowDBBean> __CURSOR_FACTORY = null;
    public static final Class<NoticeStartShowDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<NoticeStartShowDBBean> __ID_PROPERTY = null;
    public static final NoticeStartShowDBBean_ __INSTANCE = null;
    public static final Property<NoticeStartShowDBBean> avatar = null;
    public static final Property<NoticeStartShowDBBean> birthday = null;
    public static final Property<NoticeStartShowDBBean> id = null;
    public static final Property<NoticeStartShowDBBean> mIndex = null;
    public static final Property<NoticeStartShowDBBean> nick = null;
    public static final Property<NoticeStartShowDBBean> sex = null;
    public static final Property<NoticeStartShowDBBean> ts = null;
    public static final Property<NoticeStartShowDBBean> uid = null;

    @Internal
    static final class a implements io.objectbox.internal.c<NoticeStartShowDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(NoticeStartShowDBBean r3) {
            return b(r3);
        }

        public long b(NoticeStartShowDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = NoticeStartShowDBBean.class;
        __CURSOR_FACTORY = new NoticeStartShowDBBeanCursor.a();
        __ID_GETTER = new a();
        NoticeStartShowDBBean_ r0 = new NoticeStartShowDBBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<NoticeStartShowDBBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<NoticeStartShowDBBean> r7 = new Property(r0, 1, 2, r10, "mIndex");
        mIndex = r7;
        Property<NoticeStartShowDBBean> r8 = new Property(r0, 2, 3, String.class, "nick");
        nick = r8;
        Property<NoticeStartShowDBBean> r11 = new Property(r0, 3, 4, String.class, "avatar");
        avatar = r11;
        Property<NoticeStartShowDBBean> r12 = new Property(r0, 4, 5, r10, "ts");
        ts = r12;
        Property<NoticeStartShowDBBean> r13 = new Property(r0, 5, 6, String.class, "birthday");
        birthday = r13;
        Property<NoticeStartShowDBBean> r14 = new Property(r0, 6, 7, r10, "uid");
        uid = r14;
        Property<NoticeStartShowDBBean> r15 = new Property(r0, 7, 8, Integer.TYPE, "sex");
        sex = r15;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11, r12, r13, r14, r15};
        __ID_PROPERTY = r9;
    }

    public NoticeStartShowDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<NoticeStartShowDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<NoticeStartShowDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "NoticeStartShowDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<NoticeStartShowDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 51;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "NoticeStartShowDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<NoticeStartShowDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<NoticeStartShowDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
