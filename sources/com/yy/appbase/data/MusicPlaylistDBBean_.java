package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class MusicPlaylistDBBean_ implements EntityInfo<MusicPlaylistDBBean> {
    public static final Property<MusicPlaylistDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<MusicPlaylistDBBean> __CURSOR_FACTORY = null;
    public static final Class<MusicPlaylistDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<MusicPlaylistDBBean> __ID_PROPERTY = null;
    public static final MusicPlaylistDBBean_ __INSTANCE = null;
    public static final Property<MusicPlaylistDBBean> addTimestamp = null;
    public static final Property<MusicPlaylistDBBean> contentUri = null;
    public static final Property<MusicPlaylistDBBean> duration = null;
    public static final Property<MusicPlaylistDBBean> id = null;
    public static final Property<MusicPlaylistDBBean> isFileExist = null;
    public static final Property<MusicPlaylistDBBean> musicName = null;
    public static final Property<MusicPlaylistDBBean> musicPath = null;
    public static final Property<MusicPlaylistDBBean> musicSize = null;
    public static final Property<MusicPlaylistDBBean> singer = null;

    @Internal
    static final class a implements io.objectbox.internal.c<MusicPlaylistDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(MusicPlaylistDBBean r3) {
            return b(r3);
        }

        public long b(MusicPlaylistDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = MusicPlaylistDBBean.class;
        __CURSOR_FACTORY = new MusicPlaylistDBBeanCursor.a();
        __ID_GETTER = new a();
        MusicPlaylistDBBean_ r0 = new MusicPlaylistDBBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<MusicPlaylistDBBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<MusicPlaylistDBBean> r7 = new Property(r0, 1, 2, String.class, "musicPath");
        musicPath = r7;
        Property<MusicPlaylistDBBean> r8 = new Property(r0, 2, 3, String.class, "musicName");
        musicName = r8;
        Property<MusicPlaylistDBBean> r11 = new Property(r0, 3, 4, String.class, "musicSize");
        musicSize = r11;
        Property<MusicPlaylistDBBean> r12 = new Property(r0, 4, 5, String.class, "singer");
        singer = r12;
        Property<MusicPlaylistDBBean> r13 = new Property(r0, 5, 9, String.class, "contentUri");
        contentUri = r13;
        Property<MusicPlaylistDBBean> r14 = new Property(r0, 6, 6, Boolean.TYPE, "isFileExist");
        isFileExist = r14;
        Property<MusicPlaylistDBBean> r15 = new Property(r0, 7, 7, r10, "addTimestamp");
        addTimestamp = r15;
        Property<MusicPlaylistDBBean> r16 = new Property(r0, 8, 8, r10, "duration");
        duration = r16;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11, r12, r13, r14, r15, r16};
        __ID_PROPERTY = r9;
    }

    public MusicPlaylistDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<MusicPlaylistDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<MusicPlaylistDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "MusicPlaylistDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<MusicPlaylistDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 22;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "MusicPlaylistDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<MusicPlaylistDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<MusicPlaylistDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
