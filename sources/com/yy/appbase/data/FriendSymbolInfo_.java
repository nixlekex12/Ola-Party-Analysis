package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class FriendSymbolInfo_ implements EntityInfo<FriendSymbolInfo> {
    public static final Property<FriendSymbolInfo>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<FriendSymbolInfo> __CURSOR_FACTORY = null;
    public static final Class<FriendSymbolInfo> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<FriendSymbolInfo> __ID_PROPERTY = null;
    public static final FriendSymbolInfo_ __INSTANCE = null;
    public static final Property<FriendSymbolInfo> hasShowPermit = null;
    public static final Property<FriendSymbolInfo> id = null;
    public static final Property<FriendSymbolInfo> isWearing = null;
    public static final Property<FriendSymbolInfo> level = null;
    public static final Property<FriendSymbolInfo> symbolIcon = null;
    public static final Property<FriendSymbolInfo> type = null;
    public static final Property<FriendSymbolInfo> uid = null;

    @Internal
    static final class a implements io.objectbox.internal.c<FriendSymbolInfo> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(FriendSymbolInfo r3) {
            return b(r3);
        }

        public long b(FriendSymbolInfo r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = FriendSymbolInfo.class;
        __CURSOR_FACTORY = new FriendSymbolInfoCursor.a();
        __ID_GETTER = new a();
        FriendSymbolInfo_ r0 = new FriendSymbolInfo_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<FriendSymbolInfo> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<FriendSymbolInfo> r7 = new Property(r0, 1, 2, r10, "uid");
        uid = r7;
        Class r11 = Integer.TYPE;
        Property<FriendSymbolInfo> r8 = new Property(r0, 2, 3, r11, "type");
        type = r8;
        Property<FriendSymbolInfo> r12 = new Property(r0, 3, 4, r11, "level");
        level = r12;
        Property<FriendSymbolInfo> r13 = new Property(r0, 4, 5, String.class, "symbolIcon");
        symbolIcon = r13;
        Class r14 = Boolean.TYPE;
        Property<FriendSymbolInfo> r15 = new Property(r0, 5, 6, r14, "isWearing");
        isWearing = r15;
        Property<FriendSymbolInfo> r16 = new Property(r0, 6, 7, r14, "hasShowPermit");
        hasShowPermit = r16;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r12, r13, r15, r16};
        __ID_PROPERTY = r9;
    }

    public FriendSymbolInfo_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<FriendSymbolInfo>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<FriendSymbolInfo> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "FriendSymbolInfo";
    }

    @Override // io.objectbox.EntityInfo
    public Class<FriendSymbolInfo> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 66;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "FriendSymbolInfo";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<FriendSymbolInfo> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<FriendSymbolInfo> getIdProperty() {
        return __ID_PROPERTY;
    }
}
