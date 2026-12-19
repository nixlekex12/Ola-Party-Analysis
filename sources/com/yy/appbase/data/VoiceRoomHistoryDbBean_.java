package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class VoiceRoomHistoryDbBean_ implements EntityInfo<VoiceRoomHistoryDbBean> {
    public static final Property<VoiceRoomHistoryDbBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<VoiceRoomHistoryDbBean> __CURSOR_FACTORY = null;
    public static final Class<VoiceRoomHistoryDbBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<VoiceRoomHistoryDbBean> __ID_PROPERTY = null;
    public static final VoiceRoomHistoryDbBean_ __INSTANCE = null;
    public static final Property<VoiceRoomHistoryDbBean> id = null;
    public static final Property<VoiceRoomHistoryDbBean> roomId = null;
    public static final Property<VoiceRoomHistoryDbBean> timestamp = null;

    @Internal
    static final class a implements io.objectbox.internal.c<VoiceRoomHistoryDbBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(VoiceRoomHistoryDbBean r3) {
            return b(r3);
        }

        public long b(VoiceRoomHistoryDbBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = VoiceRoomHistoryDbBean.class;
        __CURSOR_FACTORY = new VoiceRoomHistoryDbBeanCursor.a();
        __ID_GETTER = new a();
        VoiceRoomHistoryDbBean_ r0 = new VoiceRoomHistoryDbBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<VoiceRoomHistoryDbBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<VoiceRoomHistoryDbBean> r7 = new Property(r0, 1, 2, String.class, "roomId");
        roomId = r7;
        Property<VoiceRoomHistoryDbBean> r8 = new Property(r0, 2, 3, r10, "timestamp");
        timestamp = r8;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8};
        __ID_PROPERTY = r9;
    }

    public VoiceRoomHistoryDbBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<VoiceRoomHistoryDbBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<VoiceRoomHistoryDbBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "VoiceRoomHistoryDbBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<VoiceRoomHistoryDbBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 20;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "VoiceRoomHistoryDbBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<VoiceRoomHistoryDbBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<VoiceRoomHistoryDbBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
