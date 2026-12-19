package com.yy.appbase.data.relation;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.internal.b;
import io.objectbox.internal.c;

/* JADX INFO: loaded from: classes5.dex */
public final class RelationInfo_ implements EntityInfo<RelationInfo> {
    public static final Property<RelationInfo>[] __ALL_PROPERTIES = null;
    public static final b<RelationInfo> __CURSOR_FACTORY = null;
    public static final Class<RelationInfo> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<RelationInfo> __ID_PROPERTY = null;
    public static final RelationInfo_ __INSTANCE = null;
    public static final Property<RelationInfo> id = null;
    public static final Property<RelationInfo> path = null;
    public static final Property<RelationInfo> relation = null;
    public static final Property<RelationInfo> uid = null;

    @Internal
    static final class a implements c<RelationInfo> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(RelationInfo r3) {
            return b(r3);
        }

        public long b(RelationInfo r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = RelationInfo.class;
        __CURSOR_FACTORY = new RelationInfoCursor.a();
        __ID_GETTER = new a();
        RelationInfo_ r0 = new RelationInfo_();
        __INSTANCE = r0;
        Class r9 = Long.TYPE;
        Property<RelationInfo> r11 = new Property(r0, 0, 1, r9, "id", true, "id");
        id = r11;
        Property<RelationInfo> r12 = new Property(r0, 1, 2, r9, "uid");
        uid = r12;
        Class r14 = Integer.TYPE;
        Property<RelationInfo> r13 = new Property(r0, 2, 3, r14, "relation", false, "relation", RelationConverter.class, Relation.class);
        relation = r13;
        Property<RelationInfo> r7 = new Property(r0, 3, 4, r14, "path");
        path = r7;
        __ALL_PROPERTIES = new Property[]{r11, r12, r13, r7};
        __ID_PROPERTY = r11;
    }

    public RelationInfo_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<RelationInfo>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public b<RelationInfo> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "RelationInfo";
    }

    @Override // io.objectbox.EntityInfo
    public Class<RelationInfo> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 61;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "RelationInfo";
    }

    @Override // io.objectbox.EntityInfo
    public c<RelationInfo> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<RelationInfo> getIdProperty() {
        return __ID_PROPERTY;
    }
}
