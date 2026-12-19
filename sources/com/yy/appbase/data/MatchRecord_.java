package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class MatchRecord_ implements EntityInfo<MatchRecord> {
    public static final Property<MatchRecord>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<MatchRecord> __CURSOR_FACTORY = null;
    public static final Class<MatchRecord> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<MatchRecord> __ID_PROPERTY = null;
    public static final MatchRecord_ __INSTANCE = null;
    public static final Property<MatchRecord> createAt = null;
    public static final Property<MatchRecord> id = null;
    public static final Property<MatchRecord> isFree = null;
    public static final Property<MatchRecord> isSponsorByMe = null;
    public static final Property<MatchRecord> matchType = null;
    public static final Property<MatchRecord> targetUid = null;

    @Internal
    static final class a implements io.objectbox.internal.c<MatchRecord> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(MatchRecord r3) {
            return b(r3);
        }

        public long b(MatchRecord r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = MatchRecord.class;
        __CURSOR_FACTORY = new MatchRecordCursor.a();
        __ID_GETTER = new a();
        MatchRecord_ r0 = new MatchRecord_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<MatchRecord> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<MatchRecord> r7 = new Property(r0, 1, 2, r10, "targetUid");
        targetUid = r7;
        Property<MatchRecord> r8 = new Property(r0, 2, 3, Integer.TYPE, "matchType");
        matchType = r8;
        Class r12 = Boolean.TYPE;
        Property<MatchRecord> r11 = new Property(r0, 3, 4, r12, "isSponsorByMe");
        isSponsorByMe = r11;
        Property<MatchRecord> r13 = new Property(r0, 4, 5, r12, "isFree");
        isFree = r13;
        Property<MatchRecord> r14 = new Property(r0, 5, 6, r10, "createAt");
        createAt = r14;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11, r13, r14};
        __ID_PROPERTY = r9;
    }

    public MatchRecord_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<MatchRecord>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<MatchRecord> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "MatchRecord";
    }

    @Override // io.objectbox.EntityInfo
    public Class<MatchRecord> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 65;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "MatchRecord";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<MatchRecord> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<MatchRecord> getIdProperty() {
        return __ID_PROPERTY;
    }
}
