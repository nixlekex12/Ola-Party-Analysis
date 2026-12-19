package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class RecentMatchPeopleDBBean_ implements EntityInfo<RecentMatchPeopleDBBean> {
    public static final Property<RecentMatchPeopleDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<RecentMatchPeopleDBBean> __CURSOR_FACTORY = null;
    public static final Class<RecentMatchPeopleDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<RecentMatchPeopleDBBean> __ID_PROPERTY = null;
    public static final RecentMatchPeopleDBBean_ __INSTANCE = null;
    public static final Property<RecentMatchPeopleDBBean> avatar = null;
    public static final Property<RecentMatchPeopleDBBean> extend = null;
    public static final Property<RecentMatchPeopleDBBean> extendMap = null;
    public static final Property<RecentMatchPeopleDBBean> extendTwo = null;
    public static final Property<RecentMatchPeopleDBBean> gameIcon = null;
    public static final Property<RecentMatchPeopleDBBean> gameId = null;
    public static final Property<RecentMatchPeopleDBBean> id = null;
    public static final Property<RecentMatchPeopleDBBean> name = null;
    public static final Property<RecentMatchPeopleDBBean> online = null;
    public static final Property<RecentMatchPeopleDBBean> sex = null;
    public static final Property<RecentMatchPeopleDBBean> timestamp = null;
    public static final Property<RecentMatchPeopleDBBean> uid = null;

    @Internal
    static final class a implements io.objectbox.internal.c<RecentMatchPeopleDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(RecentMatchPeopleDBBean r3) {
            return b(r3);
        }

        public long b(RecentMatchPeopleDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = RecentMatchPeopleDBBean.class;
        __CURSOR_FACTORY = new RecentMatchPeopleDBBeanCursor.a();
        __ID_GETTER = new a();
        RecentMatchPeopleDBBean_ r0 = new RecentMatchPeopleDBBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<RecentMatchPeopleDBBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<RecentMatchPeopleDBBean> r7 = new Property(r0, 1, 2, r10, "uid");
        uid = r7;
        Property<RecentMatchPeopleDBBean> r8 = new Property(r0, 2, 3, String.class, "avatar");
        avatar = r8;
        Property<RecentMatchPeopleDBBean> r11 = new Property(r0, 3, 4, String.class, "name");
        name = r11;
        Property<RecentMatchPeopleDBBean> r12 = new Property(r0, 4, 5, r10, "timestamp");
        timestamp = r12;
        Property<RecentMatchPeopleDBBean> r13 = new Property(r0, 5, 6, String.class, "gameId");
        gameId = r13;
        Property<RecentMatchPeopleDBBean> r14 = new Property(r0, 6, 7, String.class, "gameIcon");
        gameIcon = r14;
        Property<RecentMatchPeopleDBBean> r15 = new Property(r0, 7, 8, Boolean.TYPE, "online");
        online = r15;
        Property<RecentMatchPeopleDBBean> r16 = new Property(r0, 8, 9, Integer.TYPE, "sex");
        sex = r16;
        Property<RecentMatchPeopleDBBean> r17 = new Property(r0, 9, 10, String.class, "extend");
        extend = r17;
        Property<RecentMatchPeopleDBBean> r18 = new Property(r0, 10, 11, String.class, "extendTwo");
        extendTwo = r18;
        Property<RecentMatchPeopleDBBean> r19 = new Property(r0, 11, 12, String.class, "extendMap");
        extendMap = r19;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11, r12, r13, r14, r15, r16, r17, r18, r19};
        __ID_PROPERTY = r9;
    }

    public RecentMatchPeopleDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<RecentMatchPeopleDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<RecentMatchPeopleDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "RecentMatchPeopleDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<RecentMatchPeopleDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 8;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "RecentMatchPeopleDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<RecentMatchPeopleDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<RecentMatchPeopleDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
