package com.yy.appbase.data.oas;

import com.huawei.hms.push.constant.RemoteMessageConst;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.internal.b;
import io.objectbox.internal.c;
import io.objectbox.relation.RelationInfo;

/* JADX INFO: loaded from: classes5.dex */
public final class OfficialAccountsMsgDb_ implements EntityInfo<OfficialAccountsMsgDb> {
    public static final Property<OfficialAccountsMsgDb>[] __ALL_PROPERTIES = null;
    public static final b<OfficialAccountsMsgDb> __CURSOR_FACTORY = null;
    public static final Class<OfficialAccountsMsgDb> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<OfficialAccountsMsgDb> __ID_PROPERTY = null;
    public static final OfficialAccountsMsgDb_ __INSTANCE = null;
    public static final Property<OfficialAccountsMsgDb> id = null;
    public static final Property<OfficialAccountsMsgDb> imgUrl = null;
    public static final Property<OfficialAccountsMsgDb> jumpUrl = null;
    public static final Property<OfficialAccountsMsgDb> msgId = null;
    public static final Property<OfficialAccountsMsgDb> msgStyle = null;
    public static final RelationInfo<OfficialAccountsMsgDb, OfficialAccountsDb> oaDb = null;
    public static final Property<OfficialAccountsMsgDb> oaDbId = null;
    public static final Property<OfficialAccountsMsgDb> ownerId = null;
    public static final Property<OfficialAccountsMsgDb> param = null;
    public static final Property<OfficialAccountsMsgDb> payload = null;
    public static final Property<OfficialAccountsMsgDb> saType = null;
    public static final Property<OfficialAccountsMsgDb> text = null;
    public static final Property<OfficialAccountsMsgDb> ts = null;

    @Internal
    static final class a implements c<OfficialAccountsMsgDb> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(OfficialAccountsMsgDb r3) {
            return b(r3);
        }

        public long b(OfficialAccountsMsgDb r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = OfficialAccountsMsgDb.class;
        __CURSOR_FACTORY = new OfficialAccountsMsgDbCursor.a();
        __ID_GETTER = new a();
        OfficialAccountsMsgDb_ r0 = new OfficialAccountsMsgDb_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<OfficialAccountsMsgDb> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<OfficialAccountsMsgDb> r8 = new Property(r0, 1, 2, String.class, RemoteMessageConst.MSGID);
        msgId = r8;
        Property<OfficialAccountsMsgDb> r11 = new Property(r0, 2, 3, String.class, "imgUrl");
        imgUrl = r11;
        Property<OfficialAccountsMsgDb> r12 = new Property(r0, 3, 4, String.class, "text");
        text = r12;
        Property<OfficialAccountsMsgDb> r13 = new Property(r0, 4, 5, String.class, "jumpUrl");
        jumpUrl = r13;
        Property<OfficialAccountsMsgDb> r14 = new Property(r0, 5, 10, String.class, "ownerId");
        ownerId = r14;
        Class r7 = Integer.TYPE;
        Property<OfficialAccountsMsgDb> r15 = new Property(r0, 6, 11, r7, "saType");
        saType = r15;
        Property<OfficialAccountsMsgDb> r16 = new Property(r0, 7, 6, r7, "msgStyle");
        msgStyle = r16;
        Property<OfficialAccountsMsgDb> r17 = new Property(r0, 8, 7, String.class, "payload");
        payload = r17;
        Property<OfficialAccountsMsgDb> r18 = new Property(r0, 9, 12, r10, "ts");
        ts = r18;
        Property<OfficialAccountsMsgDb> r19 = new Property(r0, 10, 8, String.class, RemoteMessageConst.MessageBody.PARAM);
        param = r19;
        Property<OfficialAccountsMsgDb> r20 = new Property(r0, 11, 9, r10, "oaDbId", true);
        oaDbId = r20;
        __ALL_PROPERTIES = new Property[]{r9, r8, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20};
        __ID_PROPERTY = r9;
        oaDb = new RelationInfo(r0, OfficialAccountsDb_.__INSTANCE, r20, new AnonymousClass1());
    }

    public OfficialAccountsMsgDb_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<OfficialAccountsMsgDb>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public b<OfficialAccountsMsgDb> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "OfficialAccountsMsgDb";
    }

    @Override // io.objectbox.EntityInfo
    public Class<OfficialAccountsMsgDb> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 41;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "OfficialAccountsMsgDb";
    }

    @Override // io.objectbox.EntityInfo
    public c<OfficialAccountsMsgDb> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<OfficialAccountsMsgDb> getIdProperty() {
        return __ID_PROPERTY;
    }
}
