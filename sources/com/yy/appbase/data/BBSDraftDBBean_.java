package com.yy.appbase.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class BBSDraftDBBean_ implements EntityInfo<BBSDraftDBBean> {
    public static final Property<BBSDraftDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<BBSDraftDBBean> __CURSOR_FACTORY = null;
    public static final Class<BBSDraftDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<BBSDraftDBBean> __ID_PROPERTY = null;
    public static final BBSDraftDBBean_ __INSTANCE = null;
    public static final Property<BBSDraftDBBean> atIndexList = null;
    public static final Property<BBSDraftDBBean> atNickList = null;
    public static final Property<BBSDraftDBBean> atType = null;
    public static final Property<BBSDraftDBBean> atUidList = null;
    public static final Property<BBSDraftDBBean> audioPath = null;
    public static final Property<BBSDraftDBBean> content = null;
    public static final Property<BBSDraftDBBean> coverUrl = null;
    public static final Property<BBSDraftDBBean> id = null;
    public static final Property<BBSDraftDBBean> index = null;
    public static final Property<BBSDraftDBBean> mtvSongId = null;
    public static final Property<BBSDraftDBBean> photoPathList = null;
    public static final Property<BBSDraftDBBean> songName = null;
    public static final Property<BBSDraftDBBean> tagContent = null;
    public static final Property<BBSDraftDBBean> tagID = null;
    public static final Property<BBSDraftDBBean> title = null;
    public static final Property<BBSDraftDBBean> type = null;
    public static final Property<BBSDraftDBBean> videoDuration = null;
    public static final Property<BBSDraftDBBean> videoFrom = null;
    public static final Property<BBSDraftDBBean> videoPath = null;

    @Internal
    static final class a implements io.objectbox.internal.c<BBSDraftDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(BBSDraftDBBean r3) {
            return b(r3);
        }

        public long b(BBSDraftDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = BBSDraftDBBean.class;
        __CURSOR_FACTORY = new BBSDraftDBBeanCursor.a();
        __ID_GETTER = new a();
        BBSDraftDBBean_ r0 = new BBSDraftDBBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<BBSDraftDBBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Class r8 = Integer.TYPE;
        Property<BBSDraftDBBean> r7 = new Property(r0, 1, 2, r8, "type");
        type = r7;
        Property<BBSDraftDBBean> r11 = new Property(r0, 2, 3, String.class, "photoPathList");
        photoPathList = r11;
        Property<BBSDraftDBBean> r12 = new Property(r0, 3, 4, String.class, "audioPath");
        audioPath = r12;
        Property<BBSDraftDBBean> r13 = new Property(r0, 4, 5, String.class, "videoPath");
        videoPath = r13;
        Property<BBSDraftDBBean> r14 = new Property(r0, 5, 6, String.class, "title");
        title = r14;
        Property<BBSDraftDBBean> r15 = new Property(r0, 6, 7, String.class, RemoteMessageConst.Notification.CONTENT);
        content = r15;
        Property<BBSDraftDBBean> r16 = new Property(r0, 7, 8, String.class, "tagID");
        tagID = r16;
        Property<BBSDraftDBBean> r17 = new Property(r0, 8, 9, String.class, "tagContent");
        tagContent = r17;
        Property<BBSDraftDBBean> r18 = new Property(r0, 9, 10, String.class, "coverUrl");
        coverUrl = r18;
        Property<BBSDraftDBBean> r19 = new Property(r0, 10, 11, r8, "videoDuration");
        videoDuration = r19;
        Property<BBSDraftDBBean> r20 = new Property(r0, 11, 13, String.class, "atNickList");
        atNickList = r20;
        Property<BBSDraftDBBean> r21 = new Property(r0, 12, 14, String.class, "atIndexList");
        atIndexList = r21;
        Property<BBSDraftDBBean> r22 = new Property(r0, 13, 15, String.class, "atUidList");
        atUidList = r22;
        Property<BBSDraftDBBean> r23 = new Property(r0, 14, 16, r8, "atType");
        atType = r23;
        Property<BBSDraftDBBean> r24 = new Property(r0, 15, 17, String.class, "mtvSongId");
        mtvSongId = r24;
        Property<BBSDraftDBBean> r25 = new Property(r0, 16, 18, String.class, "songName");
        songName = r25;
        Property<BBSDraftDBBean> r26 = new Property(r0, 17, 19, r10, "videoFrom");
        videoFrom = r26;
        Property<BBSDraftDBBean> r27 = new Property(r0, 18, 12, r10, "index");
        index = r27;
        __ALL_PROPERTIES = new Property[]{r9, r7, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27};
        __ID_PROPERTY = r9;
    }

    public BBSDraftDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<BBSDraftDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<BBSDraftDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "BBSDraftDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<BBSDraftDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 31;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "BBSDraftDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<BBSDraftDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<BBSDraftDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
