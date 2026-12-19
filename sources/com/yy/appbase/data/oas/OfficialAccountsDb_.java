package com.yy.appbase.data.oas;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.internal.b;
import io.objectbox.internal.c;
import io.objectbox.relation.RelationInfo;

/* JADX INFO: loaded from: classes5.dex */
public final class OfficialAccountsDb_ implements EntityInfo<OfficialAccountsDb> {
    public static final Property<OfficialAccountsDb>[] __ALL_PROPERTIES = null;
    public static final b<OfficialAccountsDb> __CURSOR_FACTORY = null;
    public static final Class<OfficialAccountsDb> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<OfficialAccountsDb> __ID_PROPERTY = null;
    public static final OfficialAccountsDb_ __INSTANCE = null;
    public static final Property<OfficialAccountsDb> avatar = null;
    public static final Property<OfficialAccountsDb> id = null;
    public static final Property<OfficialAccountsDb> jumpType = null;
    public static final RelationInfo<OfficialAccountsDb, OfficialAccountsMsgDb> msgs = null;
    public static final Property<OfficialAccountsDb> ownerId = null;
    public static final Property<OfficialAccountsDb> saType = null;
    public static final Property<OfficialAccountsDb> said = null;
    public static final Property<OfficialAccountsDb> ts = null;

    @Internal
    static final class a implements c<OfficialAccountsDb> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(OfficialAccountsDb r3) {
            return b(r3);
        }

        public long b(OfficialAccountsDb r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = OfficialAccountsDb.class;
        __CURSOR_FACTORY = new OfficialAccountsDbCursor.a();
        __ID_GETTER = new a();
        OfficialAccountsDb_ r0 = new OfficialAccountsDb_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<OfficialAccountsDb> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<OfficialAccountsDb> r7 = new Property(r0, 1, 2, String.class, "said");
        said = r7;
        Class r11 = Integer.TYPE;
        Property<OfficialAccountsDb> r8 = new Property(r0, 2, 3, r11, "saType");
        saType = r8;
        Property<OfficialAccountsDb> r12 = new Property(r0, 3, 4, String.class, "ownerId");
        ownerId = r12;
        Property<OfficialAccountsDb> r13 = new Property(r0, 4, 5, r11, "jumpType");
        jumpType = r13;
        Property<OfficialAccountsDb> r14 = new Property(r0, 5, 6, r10, "ts");
        ts = r14;
        Property<OfficialAccountsDb> r15 = new Property(r0, 6, 7, String.class, "avatar");
        avatar = r15;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r12, r13, r14, r15};
        __ID_PROPERTY = r9;
        msgs = new RelationInfo(r0, OfficialAccountsMsgDb_.__INSTANCE, new AnonymousClass1(), OfficialAccountsMsgDb_.oaDbId, new AnonymousClass2());
    }

    public OfficialAccountsDb_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<OfficialAccountsDb>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public b<OfficialAccountsDb> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "OfficialAccountsDb";
    }

    @Override // io.objectbox.EntityInfo
    public Class<OfficialAccountsDb> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 40;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "OfficialAccountsDb";
    }

    @Override // io.objectbox.EntityInfo
    public c<OfficialAccountsDb> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<OfficialAccountsDb> getIdProperty() {
        return __ID_PROPERTY;
    }
}
