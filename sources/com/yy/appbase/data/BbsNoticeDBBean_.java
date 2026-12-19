package com.yy.appbase.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class BbsNoticeDBBean_ implements EntityInfo<BbsNoticeDBBean> {
    public static final Property<BbsNoticeDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<BbsNoticeDBBean> __CURSOR_FACTORY = null;
    public static final Class<BbsNoticeDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<BbsNoticeDBBean> __ID_PROPERTY = null;
    public static final BbsNoticeDBBean_ __INSTANCE = null;
    public static final Property<BbsNoticeDBBean> age = null;
    public static final Property<BbsNoticeDBBean> atType = null;
    public static final Property<BbsNoticeDBBean> avatar = null;
    public static final Property<BbsNoticeDBBean> channelid = null;
    public static final Property<BbsNoticeDBBean> channelname = null;
    public static final Property<BbsNoticeDBBean> channelop = null;
    public static final Property<BbsNoticeDBBean> city = null;
    public static final Property<BbsNoticeDBBean> content = null;
    public static final Property<BbsNoticeDBBean> currentMills = null;
    public static final Property<BbsNoticeDBBean> id = null;
    public static final Property<BbsNoticeDBBean> info = null;
    public static final Property<BbsNoticeDBBean> inviteAvatar = null;
    public static final Property<BbsNoticeDBBean> inviteFriendData = null;
    public static final Property<BbsNoticeDBBean> isReaded = null;
    public static final Property<BbsNoticeDBBean> jumpType = null;
    public static final Property<BbsNoticeDBBean> jumpUrl = null;
    public static final Property<BbsNoticeDBBean> likeUserUidStr = null;
    public static final Property<BbsNoticeDBBean> nick = null;
    public static final Property<BbsNoticeDBBean> pcontent = null;
    public static final Property<BbsNoticeDBBean> pextend = null;
    public static final Property<BbsNoticeDBBean> postId = null;
    public static final Property<BbsNoticeDBBean> postType = null;
    public static final Property<BbsNoticeDBBean> ppostId = null;
    public static final Property<BbsNoticeDBBean> ppostsource = null;
    public static final Property<BbsNoticeDBBean> pposttype = null;
    public static final Property<BbsNoticeDBBean> ptype = null;
    public static final Property<BbsNoticeDBBean> pushSource = null;
    public static final Property<BbsNoticeDBBean> reserveInt = null;
    public static final Property<BbsNoticeDBBean> reserveLong = null;
    public static final Property<BbsNoticeDBBean> reserveStr = null;
    public static final Property<BbsNoticeDBBean> sex = null;
    public static final Property<BbsNoticeDBBean> showLines = null;
    public static final Property<BbsNoticeDBBean> title = null;
    public static final Property<BbsNoticeDBBean> ts = null;
    public static final Property<BbsNoticeDBBean> type = null;
    public static final Property<BbsNoticeDBBean> typeId = null;
    public static final Property<BbsNoticeDBBean> uid = null;
    public static final Property<BbsNoticeDBBean> url = null;

    @Internal
    static final class a implements io.objectbox.internal.c<BbsNoticeDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(BbsNoticeDBBean r3) {
            return b(r3);
        }

        public long b(BbsNoticeDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = BbsNoticeDBBean.class;
        __CURSOR_FACTORY = new BbsNoticeDBBeanCursor.a();
        __ID_GETTER = new a();
        BbsNoticeDBBean_ r0 = new BbsNoticeDBBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<BbsNoticeDBBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<BbsNoticeDBBean> r7 = new Property(r0, 1, 2, String.class, "ppostId");
        ppostId = r7;
        Property<BbsNoticeDBBean> r8 = new Property(r0, 2, 3, String.class, "postId");
        postId = r8;
        Class r12 = Integer.TYPE;
        Property<BbsNoticeDBBean> r11 = new Property(r0, 3, 19, r12, "postType");
        postType = r11;
        Property<BbsNoticeDBBean> r13 = new Property(r0, 4, 21, r12, "pposttype");
        pposttype = r13;
        Property<BbsNoticeDBBean> r14 = new Property(r0, 5, 4, r12, "type");
        type = r14;
        Property<BbsNoticeDBBean> r15 = new Property(r0, 6, 5, r10, "uid");
        uid = r15;
        Property<BbsNoticeDBBean> r16 = new Property(r0, 7, 6, r12, "sex");
        sex = r16;
        Property<BbsNoticeDBBean> r17 = new Property(r0, 8, 7, String.class, "nick");
        nick = r17;
        Property<BbsNoticeDBBean> r18 = new Property(r0, 9, 8, String.class, "avatar");
        avatar = r18;
        Property<BbsNoticeDBBean> r19 = new Property(r0, 10, 23, r12, "age");
        age = r19;
        Property<BbsNoticeDBBean> r20 = new Property(r0, 11, 24, String.class, "city");
        city = r20;
        Property<BbsNoticeDBBean> r21 = new Property(r0, 12, 16, String.class, RemoteMessageConst.Notification.CONTENT);
        content = r21;
        Property<BbsNoticeDBBean> r22 = new Property(r0, 13, 37, r12, "atType");
        atType = r22;
        Property<BbsNoticeDBBean> r23 = new Property(r0, 14, 9, r10, "ts");
        ts = r23;
        Property<BbsNoticeDBBean> r24 = new Property(r0, 15, 10, r12, "ptype");
        ptype = r24;
        Property<BbsNoticeDBBean> r25 = new Property(r0, 16, 11, String.class, "pcontent");
        pcontent = r25;
        Property<BbsNoticeDBBean> r26 = new Property(r0, 17, 12, String.class, "pextend");
        pextend = r26;
        Property<BbsNoticeDBBean> r27 = new Property(r0, 18, 17, Boolean.TYPE, "isReaded");
        isReaded = r27;
        Property<BbsNoticeDBBean> r28 = new Property(r0, 19, 18, String.class, "info");
        info = r28;
        Property<BbsNoticeDBBean> r29 = new Property(r0, 20, 20, r12, "jumpType");
        jumpType = r29;
        Property<BbsNoticeDBBean> r30 = new Property(r0, 21, 26, r12, "ppostsource");
        ppostsource = r30;
        Property<BbsNoticeDBBean> r31 = new Property(r0, 22, 27, String.class, "channelid");
        channelid = r31;
        Property<BbsNoticeDBBean> r32 = new Property(r0, 23, 28, String.class, "channelname");
        channelname = r32;
        Property<BbsNoticeDBBean> r33 = new Property(r0, 24, 29, r12, "channelop");
        channelop = r33;
        Property<BbsNoticeDBBean> r34 = new Property(r0, 25, 38, r12, "pushSource");
        pushSource = r34;
        Property<BbsNoticeDBBean> r35 = new Property(r0, 26, 13, String.class, "reserveStr");
        reserveStr = r35;
        Property<BbsNoticeDBBean> r36 = new Property(r0, 27, 14, r12, "reserveInt");
        reserveInt = r36;
        Property<BbsNoticeDBBean> r37 = new Property(r0, 28, 15, r10, "reserveLong");
        reserveLong = r37;
        Property<BbsNoticeDBBean> r38 = new Property(r0, 29, 22, String.class, "likeUserUidStr");
        likeUserUidStr = r38;
        Property<BbsNoticeDBBean> r39 = new Property(r0, 30, 25, r12, "typeId");
        typeId = r39;
        Property<BbsNoticeDBBean> r40 = new Property(r0, 31, 30, String.class, "jumpUrl");
        jumpUrl = r40;
        Property<BbsNoticeDBBean> r41 = new Property(r0, 32, 31, String.class, "title");
        title = r41;
        Property<BbsNoticeDBBean> r42 = new Property(r0, 33, 32, String.class, RemoteMessageConst.Notification.URL);
        url = r42;
        Property<BbsNoticeDBBean> r43 = new Property(r0, 34, 34, String.class, "inviteAvatar");
        inviteAvatar = r43;
        Property<BbsNoticeDBBean> r44 = new Property(r0, 35, 35, String.class, "inviteFriendData");
        inviteFriendData = r44;
        Property<BbsNoticeDBBean> r45 = new Property(r0, 36, 36, r12, "showLines");
        showLines = r45;
        Property<BbsNoticeDBBean> r110 = new Property(r0, 37, 33, r10, "currentMills");
        currentMills = r110;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r110};
        __ID_PROPERTY = r9;
    }

    public BbsNoticeDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<BbsNoticeDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<BbsNoticeDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "BbsNoticeDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<BbsNoticeDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 32;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "BbsNoticeDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<BbsNoticeDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<BbsNoticeDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
