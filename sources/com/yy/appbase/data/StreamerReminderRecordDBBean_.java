package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class StreamerReminderRecordDBBean_ implements EntityInfo<StreamerReminderRecordDBBean> {
    public static final Property<StreamerReminderRecordDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<StreamerReminderRecordDBBean> __CURSOR_FACTORY = null;
    public static final Class<StreamerReminderRecordDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<StreamerReminderRecordDBBean> __ID_PROPERTY = null;
    public static final StreamerReminderRecordDBBean_ __INSTANCE = null;
    public static final Property<StreamerReminderRecordDBBean> id = null;
    public static final Property<StreamerReminderRecordDBBean> recordCode = null;
    public static final Property<StreamerReminderRecordDBBean> recordDate = null;
    public static final Property<StreamerReminderRecordDBBean> uid = null;

    @Internal
    static final class a implements io.objectbox.internal.c<StreamerReminderRecordDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(StreamerReminderRecordDBBean r3) {
            return b(r3);
        }

        public long b(StreamerReminderRecordDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = StreamerReminderRecordDBBean.class;
        __CURSOR_FACTORY = new StreamerReminderRecordDBBeanCursor.a();
        __ID_GETTER = new a();
        StreamerReminderRecordDBBean_ r0 = new StreamerReminderRecordDBBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<StreamerReminderRecordDBBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<StreamerReminderRecordDBBean> r7 = new Property(r0, 1, 2, String.class, "recordCode");
        recordCode = r7;
        Property<StreamerReminderRecordDBBean> r8 = new Property(r0, 2, 3, r10, "uid");
        uid = r8;
        Property<StreamerReminderRecordDBBean> r11 = new Property(r0, 3, 4, String.class, "recordDate");
        recordDate = r11;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11};
        __ID_PROPERTY = r9;
    }

    public StreamerReminderRecordDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<StreamerReminderRecordDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<StreamerReminderRecordDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "StreamerReminderRecordDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<StreamerReminderRecordDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 52;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "StreamerReminderRecordDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<StreamerReminderRecordDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<StreamerReminderRecordDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
