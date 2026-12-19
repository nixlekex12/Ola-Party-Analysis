package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatSessionDBBean_ implements EntityInfo<ChatSessionDBBean> {
    public static final Property<ChatSessionDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<ChatSessionDBBean> __CURSOR_FACTORY = null;
    public static final Class<ChatSessionDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<ChatSessionDBBean> __ID_PROPERTY = null;
    public static final ChatSessionDBBean_ __INSTANCE = null;
    public static final Property<ChatSessionDBBean> canShowDuring = null;
    public static final Property<ChatSessionDBBean> draft = null;
    public static final Property<ChatSessionDBBean> expiredTime = null;
    public static final Property<ChatSessionDBBean> extend = null;
    public static final Property<ChatSessionDBBean> extendMap = null;
    public static final Property<ChatSessionDBBean> extendTwo = null;
    public static final Property<ChatSessionDBBean> id = null;
    public static final Property<ChatSessionDBBean> isFirstShow = null;
    public static final Property<ChatSessionDBBean> isStickTop = null;
    public static final Property<ChatSessionDBBean> lastMsg = null;
    public static final Property<ChatSessionDBBean> lastReqPostTime = null;
    public static final Property<ChatSessionDBBean> msgNotExposed = null;
    public static final Property<ChatSessionDBBean> notArchiveInStrangerSessionContainer = null;
    public static final Property<ChatSessionDBBean> presentWeight = null;
    public static final Property<ChatSessionDBBean> presentationTime = null;
    public static final Property<ChatSessionDBBean> sessionId = null;
    public static final Property<ChatSessionDBBean> sessionType = null;
    public static final Property<ChatSessionDBBean> timestamp = null;
    public static final Property<ChatSessionDBBean> uid = null;
    public static final Property<ChatSessionDBBean> unReadCount = null;
    public static final Property<ChatSessionDBBean> unReadType = null;

    @Internal
    static final class a implements io.objectbox.internal.c<ChatSessionDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(ChatSessionDBBean r3) {
            return b(r3);
        }

        public long b(ChatSessionDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = ChatSessionDBBean.class;
        __CURSOR_FACTORY = new ChatSessionDBBeanCursor.a();
        __ID_GETTER = new a();
        ChatSessionDBBean_ r0 = new ChatSessionDBBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<ChatSessionDBBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<ChatSessionDBBean> r7 = new Property(r0, 1, 2, String.class, "sessionId");
        sessionId = r7;
        Class r11 = Integer.TYPE;
        Property<ChatSessionDBBean> r8 = new Property(r0, 2, 3, r11, "unReadCount");
        unReadCount = r8;
        Property<ChatSessionDBBean> r12 = new Property(r0, 3, 4, r10, "timestamp");
        timestamp = r12;
        Property<ChatSessionDBBean> r13 = new Property(r0, 4, 13, r10, "canShowDuring");
        canShowDuring = r13;
        Property<ChatSessionDBBean> r14 = new Property(r0, 5, 14, r10, "expiredTime");
        expiredTime = r14;
        Property<ChatSessionDBBean> r15 = new Property(r0, 6, 5, r11, "sessionType");
        sessionType = r15;
        Property<ChatSessionDBBean> r16 = new Property(r0, 7, 6, r10, "uid");
        uid = r16;
        Property<ChatSessionDBBean> r17 = new Property(r0, 8, 7, String.class, "lastMsg");
        lastMsg = r17;
        Property<ChatSessionDBBean> r18 = new Property(r0, 9, 8, String.class, "extend");
        extend = r18;
        Property<ChatSessionDBBean> r19 = new Property(r0, 10, 9, String.class, "extendTwo");
        extendTwo = r19;
        Property<ChatSessionDBBean> r20 = new Property(r0, 11, 10, String.class, "extendMap");
        extendMap = r20;
        Property<ChatSessionDBBean> r21 = new Property(r0, 12, 11, String.class, "draft");
        draft = r21;
        Property<ChatSessionDBBean> r22 = new Property(r0, 13, 12, r11, "unReadType");
        unReadType = r22;
        Property<ChatSessionDBBean> r23 = new Property(r0, 14, 15, r10, "lastReqPostTime");
        lastReqPostTime = r23;
        Class r25 = Boolean.TYPE;
        Property<ChatSessionDBBean> r24 = new Property(r0, 15, 16, r25, "isFirstShow");
        isFirstShow = r24;
        Property<ChatSessionDBBean> r26 = new Property(r0, 16, 17, r25, "isStickTop");
        isStickTop = r26;
        Property<ChatSessionDBBean> r27 = new Property(r0, 17, 18, r11, "presentWeight");
        presentWeight = r27;
        Property<ChatSessionDBBean> r110 = new Property(r0, 18, 19, r10, "presentationTime");
        presentationTime = r110;
        Property<ChatSessionDBBean> r111 = new Property(r0, 19, 20, r25, "msgNotExposed");
        msgNotExposed = r111;
        Property<ChatSessionDBBean> r28 = new Property(r0, 20, 21, r25, "notArchiveInStrangerSessionContainer");
        notArchiveInStrangerSessionContainer = r28;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r26, r27, r110, r111, r28};
        __ID_PROPERTY = r9;
    }

    public ChatSessionDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<ChatSessionDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<ChatSessionDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "ChatSessionDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<ChatSessionDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 4;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "ChatSessionDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<ChatSessionDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<ChatSessionDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
