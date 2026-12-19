package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class OutOfLineBean_ implements EntityInfo<OutOfLineBean> {
    public static final Property<OutOfLineBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<OutOfLineBean> __CURSOR_FACTORY = null;
    public static final Class<OutOfLineBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<OutOfLineBean> __ID_PROPERTY = null;
    public static final OutOfLineBean_ __INSTANCE = null;
    public static final Property<OutOfLineBean> id = null;
    public static final Property<OutOfLineBean> invalidType = null;
    public static final Property<OutOfLineBean> isNeverShow = null;
    public static final Property<OutOfLineBean> isShowInUi = null;
    public static final Property<OutOfLineBean> outOfLineSeq = null;
    public static final Property<OutOfLineBean> seq = null;
    public static final Property<OutOfLineBean> sessionId = null;
    public static final Property<OutOfLineBean> uid = null;

    @Internal
    static final class a implements io.objectbox.internal.c<OutOfLineBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(OutOfLineBean r3) {
            return b(r3);
        }

        public long b(OutOfLineBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = OutOfLineBean.class;
        __CURSOR_FACTORY = new OutOfLineBeanCursor.a();
        __ID_GETTER = new a();
        OutOfLineBean_ r0 = new OutOfLineBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<OutOfLineBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<OutOfLineBean> r7 = new Property(r0, 1, 2, String.class, "seq");
        seq = r7;
        Property<OutOfLineBean> r8 = new Property(r0, 2, 3, String.class, "sessionId");
        sessionId = r8;
        Property<OutOfLineBean> r11 = new Property(r0, 3, 4, Integer.TYPE, "invalidType");
        invalidType = r11;
        Property<OutOfLineBean> r12 = new Property(r0, 4, 5, r10, "uid");
        uid = r12;
        Property<OutOfLineBean> r13 = new Property(r0, 5, 6, String.class, "outOfLineSeq");
        outOfLineSeq = r13;
        Class r14 = Boolean.TYPE;
        Property<OutOfLineBean> r15 = new Property(r0, 6, 7, r14, "isShowInUi");
        isShowInUi = r15;
        Property<OutOfLineBean> r16 = new Property(r0, 7, 8, r14, "isNeverShow");
        isNeverShow = r16;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11, r12, r13, r15, r16};
        __ID_PROPERTY = r9;
    }

    public OutOfLineBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<OutOfLineBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<OutOfLineBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "OutOfLineBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<OutOfLineBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 16;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "OutOfLineBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<OutOfLineBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<OutOfLineBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
